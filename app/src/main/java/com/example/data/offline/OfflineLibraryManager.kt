package com.example.data.offline

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.model.ChapterDoc
import com.example.data.model.OfflineSavedDoc
import com.example.data.model.PastPaperDoc
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream

class OfflineLibraryManager(private val context: Context) {
    private val baseDir: File by lazy {
        File(context.filesDir, "offline_library").apply { mkdirs() }
    }
    private val indexFile: File by lazy { File(baseDir, "index.json") }

    suspend fun loadSavedItems(): List<OfflineSavedDoc> = withContext(Dispatchers.IO) {
        if (!indexFile.exists()) return@withContext emptyList()
        try {
            val array = JSONArray(indexFile.readText())
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        OfflineSavedDoc(
                            id = obj.optString("id"),
                            docType = obj.optString("docType", "CHAPTER"),
                            titleUrdu = obj.optString("titleUrdu"),
                            subtitleUrdu = obj.optString("subtitleUrdu"),
                            year = obj.optInt("year", 1),
                            bodyText = obj.optString("bodyText"),
                            pdfFilePath = obj.optString("pdfFilePath"),
                            savedAtMillis = obj.optLong("savedAtMillis", 0L)
                        )
                    )
                }
            }.sortedByDescending { it.savedAtMillis }
        } catch (_: Exception) {
            emptyList()
        }
    }

    suspend fun saveChapterOffline(chapter: ChapterDoc, subjectTitleUrdu: String): OfflineSavedDoc =
        withContext(Dispatchers.IO) {
            val fullText = buildString {
                appendLine("مضمون: $subjectTitleUrdu")
                appendLine("باب ${chapter.chapterNumber}: ${chapter.titleUrdu} (${chapter.titleEnglish})")
                appendLine()
                appendLine("تفصیلی وضاحت:")
                appendLine(chapter.explanationUrdu)
                if (chapter.definitionsUrdu.isNotBlank()) {
                    appendLine()
                    appendLine("اہم تعریفیں:")
                    appendLine(chapter.definitionsUrdu)
                }
                if (chapter.formulasText.isNotBlank()) {
                    appendLine()
                    appendLine("برقی فارمولے:")
                    appendLine(chapter.formulasText)
                }
                if (chapter.numericalsText.isNotBlank()) {
                    appendLine()
                    appendLine("حل شدہ حسابی سوالات:")
                    appendLine(chapter.numericalsText)
                }
                if (chapter.notesUrdu.isNotBlank()) {
                    appendLine()
                    appendLine("مطالعہ نوٹس:")
                    appendLine(chapter.notesUrdu)
                }
                if (chapter.summaryUrdu.isNotBlank()) {
                    appendLine()
                    appendLine("باب کا خلاصہ:")
                    appendLine(chapter.summaryUrdu)
                }
            }
            val safeId = "chapter_${chapter.id}".replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
            val pdfFile = generateUrduPdf(
                fileName = "$safeId.pdf",
                headerTitle = "ہمالیا ڈگری کالج — ڈی اے ای الیکٹریکل اردو پورٹل",
                docTitle = "${chapter.titleUrdu} (${chapter.titleEnglish})",
                content = fullText
            )
            val saved = OfflineSavedDoc(
                id = safeId,
                docType = "CHAPTER",
                titleUrdu = chapter.titleUrdu,
                subtitleUrdu = "$subjectTitleUrdu • سالِ ${yearName(chapter.year)}",
                year = chapter.year,
                bodyText = fullText,
                pdfFilePath = pdfFile.absolutePath,
                savedAtMillis = System.currentTimeMillis()
            )
            upsertIndex(saved)
            saved
        }

    suspend fun savePastPaperOffline(paper: PastPaperDoc): OfflineSavedDoc =
        withContext(Dispatchers.IO) {
            val fullText = buildString {
                appendLine(paper.titleUrdu)
                appendLine("${paper.subjectNameUrdu} • ${paper.sessionUrdu} ${paper.examYear}")
                appendLine()
                appendLine("پرچہ سوالات:")
                appendLine(paper.questionsUrdu)
                if (paper.solutionsUrdu.isNotBlank()) {
                    appendLine()
                    appendLine("مکمل اردو حل:")
                    appendLine(paper.solutionsUrdu)
                }
            }
            val safeId = "paper_${paper.id}".replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
            val pdfFile = generateUrduPdf(
                fileName = "$safeId.pdf",
                headerTitle = "ہمالیا ڈگری کالج — سابقہ امتحانی پرچہ",
                docTitle = paper.titleUrdu,
                content = fullText
            )
            val saved = OfflineSavedDoc(
                id = safeId,
                docType = "PAST_PAPER",
                titleUrdu = paper.titleUrdu,
                subtitleUrdu = "${paper.subjectNameUrdu} • ${paper.examYear}",
                year = paper.year,
                bodyText = fullText,
                pdfFilePath = pdfFile.absolutePath,
                savedAtMillis = System.currentTimeMillis()
            )
            upsertIndex(saved)
            saved
        }

    suspend fun deleteOfflineItem(id: String) = withContext(Dispatchers.IO) {
        val current = loadSavedItems().toMutableList()
        val target = current.firstOrNull { it.id == id }
        if (target != null && target.pdfFilePath.isNotBlank()) {
            File(target.pdfFilePath).delete()
        }
        current.removeAll { it.id == id }
        writeIndex(current)
    }

    private suspend fun upsertIndex(item: OfflineSavedDoc) {
        val current = loadSavedItems().filterNot { it.id == item.id }.toMutableList()
        current.add(0, item)
        writeIndex(current)
    }

    private fun writeIndex(items: List<OfflineSavedDoc>) {
        val array = JSONArray()
        items.forEach { item ->
            array.put(
                JSONObject().apply {
                    put("id", item.id)
                    put("docType", item.docType)
                    put("titleUrdu", item.titleUrdu)
                    put("subtitleUrdu", item.subtitleUrdu)
                    put("year", item.year)
                    put("bodyText", item.bodyText)
                    put("pdfFilePath", item.pdfFilePath)
                    put("savedAtMillis", item.savedAtMillis)
                }
            )
        }
        indexFile.writeText(array.toString())
    }

    private fun generateUrduPdf(
        fileName: String,
        headerTitle: String,
        docTitle: String,
        content: String
    ): File {
        val outFile = File(baseDir, fileName)
        val document = PdfDocument()
        val pageWidth = 595
        val pageHeight = 842
        val margin = 40
        val contentWidth = pageWidth - margin * 2

        val urduTypeface: Typeface = try {
            ResourcesCompat.getFont(context, R.font.noto_naskh_arabic) ?: Typeface.DEFAULT
        } catch (_: Exception) {
            Typeface.DEFAULT
        }

        val headerPaint = Paint().apply {
            color = Color.parseColor("#0B1F44")
            style = Paint.Style.FILL
        }
        val headerTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#F5C451")
            textSize = 13f
            typeface = urduTypeface
            textAlign = Paint.Align.CENTER
        }
        val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#0B1F44")
            textSize = 16f
            typeface = Typeface.create(urduTypeface, Typeface.BOLD)
        }
        val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#1E293B")
            textSize = 12f
            typeface = urduTypeface
        }

        val fullLayout = StaticLayout.Builder
            .obtain(content, 0, content.length, bodyPaint, contentWidth)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .setLineSpacing(4f, 1.15f)
            .build()

        val titleLayout = StaticLayout.Builder
            .obtain(docTitle, 0, docTitle.length, titlePaint, contentWidth)
            .setAlignment(Layout.Alignment.ALIGN_NORMAL)
            .build()

        var lineIdx = 0
        var pageNum = 1
        while (lineIdx < fullLayout.lineCount || pageNum == 1) {
            val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create()
            val page = document.startPage(pageInfo)
            val canvas: Canvas = page.canvas

            // Navy Header Banner
            canvas.drawRect(0f, 0f, pageWidth.toFloat(), 54f, headerPaint)
            canvas.drawText(headerTitle, pageWidth / 2f, 34f, headerTextPaint)

            var yCursor = 74f
            if (pageNum == 1) {
                canvas.save()
                canvas.translate(margin.toFloat(), yCursor)
                titleLayout.draw(canvas)
                canvas.restore()
                yCursor += titleLayout.height + 16f
            }

            val maxContentBottom = pageHeight - 48f
            while (lineIdx < fullLayout.lineCount) {
                val lineHeight = (fullLayout.getLineBottom(lineIdx) - fullLayout.getLineTop(lineIdx)).toFloat()
                if (yCursor + lineHeight > maxContentBottom) break
                val start = fullLayout.getLineStart(lineIdx)
                val end = fullLayout.getLineEnd(lineIdx)
                val lineStr = content.substring(start, end)
                val lineLayout = StaticLayout.Builder
                    .obtain(lineStr, 0, lineStr.length, bodyPaint, contentWidth)
                    .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                    .build()
                canvas.save()
                canvas.translate(margin.toFloat(), yCursor)
                lineLayout.draw(canvas)
                canvas.restore()
                yCursor += lineHeight
                lineIdx++
            }

            document.finishPage(page)
            pageNum++
            if (lineIdx >= fullLayout.lineCount) break
        }

        FileOutputStream(outFile).use { fos ->
            document.writeTo(fos)
        }
        document.close()
        return outFile
    }

    private fun yearName(year: Int): String = when (year) {
        1 -> "اول"
        2 -> "دوم"
        3 -> "سوم"
        else -> "اول"
    }
}
