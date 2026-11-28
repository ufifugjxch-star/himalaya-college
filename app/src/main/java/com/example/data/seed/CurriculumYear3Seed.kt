package com.example.data.seed

import com.example.data.model.AnnouncementDoc
import com.example.data.model.ChapterDoc
import com.example.data.model.CustomTestDoc
import com.example.data.model.McqDoc
import com.example.data.model.PastPaperDoc
import com.example.data.model.QuestionDoc
import com.example.data.model.SubjectDoc

object CurriculumYear3Seed {
    val subjects = listOf(
        SubjectDoc(
            id = "sub_y3_et316",
            year = 3,
            code = "ET-316",
            titleUrdu = "اے سی مشینیں",
            titleEnglish = "AC Machines",
            descriptionUrdu = "تھری فیز انڈکشن موٹر، سلپ، ٹارک، سٹار ڈیلٹا سٹارٹر، سنگل فیز موٹریں اور آلٹرنیٹرز۔",
            bookSummaryUrdu = "ڈی اے ای الیکٹریکل سالِ سوم کی مرکزی کتاب جس میں گھومنے والا مقناطیسی میدان، انڈکشن موٹرز، سنکرونس جنریٹرز (Alternators) اور پاور فیکٹر کی اصلاح کا تفصیلی مطالعہ شامل ہے۔",
            orderIndex = 1,
            published = true,
            authorId = "system_curriculum"
        ),
        SubjectDoc(
            id = "sub_y3_et323",
            year = 3,
            code = "ET-323",
            titleUrdu = "برقی طاقت کی ترسیل اور تقسیم",
            titleEnglish = "Transmission & Distribution of Electrical Power",
            descriptionUrdu = "اوور ہیڈ لائنز، سیگ اور ٹینشن، سکن ایفیکٹ، انسولیٹرز، انڈر گراؤنڈ کیبلز اور سب سٹیشنز۔",
            bookSummaryUrdu = "پاور ہاؤس سے صارفین تک ہائی وولٹیج ٹرانسمیشن، فیریںٹی اور سکن ایفیکٹ، لائن انسولیٹرز اور ڈسٹری بیوشن سسٹمز کی مکمل اردو تشریح۔",
            orderIndex = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        SubjectDoc(
            id = "sub_y3_et333",
            year = 3,
            code = "ET-333",
            titleUrdu = "سوئچ گیئر اور پروٹیکشن",
            titleEnglish = "Switchgear & Protection",
            descriptionUrdu = "سرکٹ بریکرز (SF6, VCB, OCB)، پروٹیکٹو ریلے، بُخولز ریلے، لائٹننگ اریسٹرز اور فالٹ انالیسس۔",
            bookSummaryUrdu = "برقی نظام کی حفاظت کے جدید آلات، سرکٹ بریکرز میں آرک بجھانے کے طریقے، اوور کرنٹ و ڈفرینشل ریلے اور پاور سسٹم پروٹیکشن کا مکمل نصاب۔",
            orderIndex = 3,
            published = true,
            authorId = "system_curriculum"
        )
    )

    val chapters = listOf(
        ChapterDoc(
            id = "ch_y3_et316_1",
            subjectId = "sub_y3_et316",
            year = 3,
            chapterNumber = 1,
            titleUrdu = "تھری فیز انڈکشن موٹر، سلپ اور سٹار ڈیلٹا سٹارٹر",
            titleEnglish = "3-Phase Induction Motor, Slip & Star-Delta Starter",
            explanationUrdu = "تھری فیز انڈکشن موٹر صنعتوں میں سب سے زیادہ استعمال ہونے والی موٹر ہے۔ جب سٹیٹر (Stator) کی تین وائنڈنگز کو تھری فیز سپلائی دی جاتی ہے تو 120 ڈگری کے فرق سے ایک گھومنے والا مقناطیسی میدان (Rotating Magnetic Field - RMF) پیدا ہوتا ہے جو سنکرونس رفتار (Ns) سے گھومتا ہے۔\n\n" +
                "سلپ (Slip): روٹر ہمیشہ سنکرونس رفتار (Ns) سے کچھ کم رفتار (N) پر گھومتا ہے۔ ان دونوں کے فرق کو سلپ کہتے ہیں۔ اگر روٹر سنکرونس رفتار پر پہنچ جائے تو کٹاؤ صفر ہونے سے ٹارک صفر ہو جائے گا۔\n\n" +
                "سٹار ڈیلٹا سٹارٹر: 5 HP سے بڑی موٹروں کا ابتدائی کرنٹ کم کرنے کے لیے انہیں شروع میں Star (1/√3 گنا کم وولٹیج) میں چلایا جاتا ہے اور رفتار پکڑنے پر Delta میں منتقل کر دیا جاتا ہے۔",
            definitionsUrdu = "• سنکرونس سپیڈ (Ns): مقناطیسی میدان کے گھومنے کی رفتار (120f / P)۔\n" +
                "• سلپ (Slip - s): (Ns - N) / Ns۔ عام فل لوڈ پر سلپ 2% سے 5% ہوتی ہے۔\n" +
                "• آلٹرنیٹر (Alternator): سنکرونس رفتار پر AC پیدا کرنے والا جنریٹر۔",
            formulasText = "N_s = (120 × f) / P   (RPM)\ns = (N_s - N) / N_s\n% Slip = ((N_s - N) / N_s) × 100\nRotor Frequency: f_r = s × f   (Hz)",
            numericalsText = "مثال: ایک 4 پول، 50Hz تھری فیز انڈکشن موٹر 1440 RPM پر چل رہی ہے۔ اس کی سنکرونس رفتار، فیصد سلپ اور روٹر کرنٹ کی فریکوئنسی معلوم کریں۔\n" +
                "حل:\n" +
                "1. N_s = (120 × 50) / 4 = 1500 RPM\n" +
                "2. s = (1500 - 1440) / 1500 = 60 / 1500 = 0.04 (یا 4%)\n" +
                "3. f_r = s × f = 0.04 × 50 = 2 Hz\n" +
                "جواب: سنکرونس سپیڈ = 1500 RPM، سلپ = 4%، روٹر فریکوئنسی = 2 ہرتز",
            practicalDiagramType = "STAR_DELTA",
            practicalExplanationUrdu = "تھری فیز انڈکشن موٹر کی گھومنے کی سمت بدلنے کے لیے کسی بھی دو سپلائی فیز تاروں (مثلاً R اور Y) کو آپس میں تبدیل کر دیا جاتا ہے۔",
            summaryUrdu = "انڈکشن موٹر مضبوط، سستی اور کم مرمت والی موٹر ہے؛ سٹار ڈیلٹا سٹارٹر شروع ہونے والے کرنٹ کو ایک تہائی کر دیتا ہے۔",
            notesUrdu = "اوور ایکسائیٹڈ سنکرونس موٹر کو سنکرونس کنڈینسر کے طور پر پاور فیکٹر بہتر بنانے کے لیے استعمال کیا جاتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y3_et323_1",
            subjectId = "sub_y3_et323",
            year = 3,
            chapterNumber = 1,
            titleUrdu = "اوور ہیڈ ٹرانسمیشن لائنز، سیگ اور انسولیٹرز",
            titleEnglish = "Overhead Transmission Lines, Sag & Insulators",
            explanationUrdu = "بجلی کو زیادہ فاصلے تک کم نقصان کے ساتھ منتقل کرنے کے لیے وولٹیج کو سٹیپ اپ کیا جاتا ہے کیونکہ زیادہ وولٹیج پر کرنٹ کم ہو جاتا ہے اور I²R نقصانات و تار کا خرچ کم ہو جاتا ہے۔\n\n" +
                "اہم مظاہر:\n" +
                "• سکن ایفیکٹ (Skin Effect): اے سی کرنٹ کا موصل کی اندرونی تہہ کے بجائے بیرونی سطح پر بہنے کا رجحان۔\n" +
                "• فیریںٹی ایفیکٹ (Ferranti Effect): ہلکے لوڈ یا نو لوڈ پر لمبی ٹرانسمیشن لائن کے وصول کنندہ سرے پر وولٹیج کا بھیجنے والے سرے سے زیادہ ہو جانا۔\n" +
                "• سیگ (Sag): دو کھمبوں کے درمیان لٹکنے والے کنڈکٹر کا درمیانی جھکاؤ۔",
            definitionsUrdu = "• کورونا ایفیکٹ (Corona): ہائی وولٹیج پر تار کے گرد ہوا کا آئنائز ہو کر جامنی روشنی اور سنسناہٹ پیدا کرنا۔\n" +
                "• سسپنشن انسولیٹر: 33kV سے زیادہ وولٹیج کے لیے چینی مٹی کی ڈسکس کی لڑی۔",
            formulasText = "Sag (Level Supports): S = (w × L²) / (8 × T)   (meters)\nLine Loss = 3 × I² × R\nString Efficiency = V_total / (n × V_nearest_disc)",
            numericalsText = "مثال: دو ٹاورز کے درمیان فاصلہ (Span) 200 میٹر ہے، کنڈکٹر کا وزن 0.8 kg/m اور ورکنگ ٹینشن 1600 kg ہے۔ لائن کا سیگ (Sag) معلوم کریں۔\n" +
                "حل:\n" +
                "L = 200 m ، w = 0.8 kg/m ، T = 1600 kg\n" +
                "S = (w × L²) / (8 × T) = (0.8 × 200 × 200) / (8 × 1600)\n" +
                "S = 32000 / 12800 = 2.5 میٹر\n" +
                "جواب: سیگ = 2.5 میٹر",
            practicalDiagramType = "TRANSMISSION_SAG",
            practicalExplanationUrdu = "سردیوں میں تار سکڑنے سے ٹینشن بڑھتی ہے اور گرمیوں میں تار پھیلنے سے سیگ بڑھ جاتا ہے، اس لیے لائن بچھاتے وقت موسم کے مطابق مناسب سیگ رکھا جاتا ہے۔",
            summaryUrdu = "ہائی وولٹیج ٹرانسمیشن نقصانات کم کرتی ہے جبکہ درست سیگ اور انسولیشن لائن کو طوفان و فالٹس سے بچاتی ہے۔",
            notesUrdu = "ACSR (Aluminium Conductor Steel Reinforced) میں درمیان میں سٹیل مضبوطی کے لیے اور باہر ایلومینیم کرنٹ گزارنے کے لیے ہوتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y3_et333_1",
            subjectId = "sub_y3_et333",
            year = 3,
            chapterNumber = 1,
            titleUrdu = "سرکٹ بریکرز اور پروٹیکٹو ریلے سسٹم",
            titleEnglish = "Circuit Breakers & Protective Relays",
            explanationUrdu = "پاور سسٹم میں شارٹ سرکٹ یا فالٹ آنے پر متاثرہ حصے کو فوری الگ کرنا ضروری ہوتا ہے۔\n\n" +
                "پروٹیکٹو ریلے (Protective Relay): یہ سسٹم کا دماغ ہے جو CT اور PT سے سگنل لے کر فالٹ کو پہچانتا ہے اور سرکٹ بریکر کو ٹرپ کمانڈ بھیجتا ہے۔\n" +
                "سرکٹ بریکر (Circuit Breaker): یہ سسٹم کا ہاتھ ہے جو لوڈ یا فالٹ کرنٹ کی حالت میں سرکٹ کو کھول کر پیدا ہونے والے برقی شعلے (Arc) کو محفوظ طریقے سے بجھاتا ہے۔\n\n" +
                "بُخولز ریلے (Buchholz Relay): یہ گیس سے چلنے والا ریلے ہے جو آئل میں ڈوبے ہوئے ٹرانسفارمر کے مین ٹینک اور کنزرویٹر کے درمیان لگایا جاتا ہے اور اندرونی فالٹس سے بچاتا ہے۔",
            definitionsUrdu = "• SF6 بریکر: سلفر ہیکسا فلورائیڈ گیس استعمال کرنے والا ہائی وولٹیج بریکر (132kV تا 500kV)۔\n" +
                "• VCB (Vacuum Circuit Breaker): 11kV اور 33kV سسٹمز کے لیے بہترین بریکر۔\n" +
                "• لائٹننگ اریسٹر: آسمانی بجلی کی سرج کو زمین میں منتقل کرنے والا آلہ۔",
            formulasText = "Short Circuit MVA = Base MVA × (100 / %X)\nBreaking Capacity = √3 × V_L × I_breaking",
            numericalsText = "مثال: ایک 10 MVA ٹرانسفارمر کی پرسنٹیج ری ایکٹینس (%X) 10% ہے۔ اس کے سیکنڈری پر آنے والا شارٹ سرکٹ MVA معلوم کریں۔\n" +
                "حل:\n" +
                "Short Circuit MVA = Base MVA × (100 / %X)\n" +
                "= 10 × (100 / 10) = 100 MVA\n" +
                "جواب: شارٹ سرکٹ صلاحیت = 100 ایم وی اے",
            practicalDiagramType = "CIRCUIT_BREAKER",
            practicalExplanationUrdu = "SF6 گیس غیر زہریلی، غیر آتش گیر اور ہوا سے تقریباً 2.5 سے 3 گنا زیادہ ڈائی الیکٹرک مضبوطی رکھتی ہے، اس لیے یہ گرڈ سٹیشنز میں آرک بجھانے کے لیے مثالی ہے۔",
            summaryUrdu = "پروٹیکٹو ریلے اور سرکٹ بریکر مل کر پاور سسٹم کو تباہ کن شارٹ سرکٹ کرنٹس سے محفوظ رکھتے ہیں۔",
            notesUrdu = "بُخولز ریلے صرف آئل ٹرانسفارمرز میں استعمال ہوتا ہے اور ابتدائی خرابی پر الارم اور بڑے فالٹ پر ٹرپ کراتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )

    val questions = listOf(
        QuestionDoc(
            id = "q_y3_1",
            subjectId = "sub_y3_et316",
            chapterId = "ch_y3_et316_1",
            year = 3,
            questionType = "SHORT",
            questionUrdu = "تھری فیز انڈکشن موٹر میں سلپ (Slip) سے کیا مراد ہے؟ اس کا فارمولا لکھیں۔",
            answerUrdu = "سنکرونس رفتار (Ns) اور روٹر کی اصل رفتار (N) کے فرق کو سلپ کہتے ہیں۔ فارمولا: s = (Ns - N) / Ns۔ موٹر کے چلنے کے لیے سلپ کا ہونا لازمی ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y3_2",
            subjectId = "sub_y3_et323",
            chapterId = "ch_y3_et323_1",
            year = 3,
            questionType = "SHORT",
            questionUrdu = "سکن ایفیکٹ (Skin Effect) اور فیریںٹی ایفیکٹ (Ferranti Effect) کی تعریف کریں۔",
            answerUrdu = "سکن ایفیکٹ: اے سی کرنٹ کا موصل کی اندرونی تہہ کے بجائے بیرونی سطح کے قریب بہنے کا رجحان۔\nفیریںٹی ایفیکٹ: ہلکے لوڈ پر لمبی ٹرانسمیشن لائن کے وصول کنندہ سرے کا وولٹیج بھیجنے والے سرے سے بڑھ جانا۔",
            important = true,
            frequentInPastPapers = true,
            marks = 3,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y3_3",
            subjectId = "sub_y3_et333",
            chapterId = "ch_y3_et333_1",
            year = 3,
            questionType = "LONG",
            questionUrdu = "بُخولز ریلے (Buchholz Relay) کی ساخت اور کام کرنے کا اصول بیان کریں۔",
            answerUrdu = "یہ ایک گیس ایکچوئیٹڈ ریلے ہے جو 500 kVA سے بڑے آئل ٹرانسفارمرز کے مین ٹینک اور کنزرویٹر کے درمیان پائپ میں لگائی جاتی ہے۔ اس میں دو فلوٹ (اوپری الارم کے لیے اور نچلا ٹرپ سرکٹ کے لیے) ہوتے ہیں۔ معمولی فالٹ سے گیس جمع ہونے پر اوپری فلوٹ جھک کر الارم بجاتا ہے اور بڑے شارٹ سرکٹ پر تیل کا تیز دباؤ نچلے فلوٹ کو گرا کر سرکٹ بریکر ٹرپ کرا دیتا ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 8,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y3_4",
            subjectId = "sub_y3_et316",
            chapterId = "ch_y3_et316_1",
            year = 3,
            questionType = "NUMERICAL",
            questionUrdu = "ایک 6 پول، 50Hz آلٹرنیٹر کس سنکرونس رفتار (RPM) پر چلے گا؟",
            answerUrdu = "دیا گیا ہے: P = 6 ، f = 50 Hz\nفارمولا: Ns = (120 × f) / P\nNs = (120 × 50) / 6 = 6000 / 6 = 1000 RPM\nجواب: 1000 چکر فی منٹ",
            important = true,
            frequentInPastPapers = true,
            marks = 3,
            published = true,
            authorId = "system_curriculum"
        )
    )

    val mcqs = listOf(
        McqDoc(
            id = "mcq_y3_1",
            subjectId = "sub_y3_et316",
            chapterId = "ch_y3_et316_1",
            year = 3,
            questionUrdu = "ایک 4 پول، 50Hz انڈکشن موٹر کی سنکرونس رفتار کیا ہوگی؟",
            options = listOf("1000 RPM", "1500 RPM", "3000 RPM", "750 RPM"),
            correctIndex = 1,
            explanationUrdu = "Ns = 120f / P = (120 × 50) / 4 = 1500 RPM۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y3_2",
            subjectId = "sub_y3_et316",
            chapterId = "ch_y3_et316_1",
            year = 3,
            questionUrdu = "تھری فیز انڈکشن موٹر کی سمت بدلنے کے لیے کیا کیا جاتا ہے؟",
            options = listOf("تینوں فیز بدلیں", "کسی بھی دو فیزوں کو آپس میں بدلیں", "فریکوئنسی بدلیں", "وولٹیج کم کریں"),
            correctIndex = 1,
            explanationUrdu = "تین فیزوں میں سے کوئی سے دو فیز بدلنے سے گھومنے والے مقناطیسی میدان کی سمت الٹ جاتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y3_3",
            subjectId = "sub_y3_et323",
            chapterId = "ch_y3_et323_1",
            year = 3,
            questionUrdu = "اوور ہیڈ ٹرانسمیشن لائن میں سیگ (Sag) کس کے راست متناسب ہوتا ہے؟",
            options = listOf("ٹینشن کے", "سپین کے مربع (L²) کے", "درجہ حرارت کے بالعکس", "پول کی اونچائی کے"),
            correctIndex = 1,
            explanationUrdu = "فارمولا S = wL² / 8T کے مطابق سیگ کھمبوں کے درمیان فاصلے (Span) کے مربع کے راست متناسب ہوتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y3_4",
            subjectId = "sub_y3_et323",
            chapterId = "ch_y3_et323_1",
            year = 3,
            questionUrdu = "سکن ایفیکٹ (Skin Effect) کس سپلائی میں پایا جاتا ہے؟",
            options = listOf("صرف DC میں", "صرف AC میں", "بیٹری سرکٹ میں", "اوپن سرکٹ میں"),
            correctIndex = 1,
            explanationUrdu = "سکن ایفیکٹ صرف AC میں ہوتا ہے اور فریکوئنسی بڑھنے کے ساتھ بڑھتا ہے۔ DC میں کرنٹ پورے کراس سیکشن میں یکساں بہتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y3_5",
            subjectId = "sub_y3_et333",
            chapterId = "ch_y3_et333_1",
            year = 3,
            questionUrdu = "بُخولز ریلے (Buchholz Relay) کس کی حفاظت کے لیے استعمال ہوتی ہے؟",
            options = listOf("آلٹرنیٹر", "انڈکشن موٹر", "آئل پاور ٹرانسفارمر", "ٹرانسمیشن لائن"),
            correctIndex = 2,
            explanationUrdu = "بُخولز ریلے آئل میں ڈوبے ہوئے ٹرانسفارمر کے اندرونی فالٹس سے پیدا ہونے والی گیسوں کو محسوس کرتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y3_6",
            subjectId = "sub_y3_et333",
            chapterId = "ch_y3_et333_1",
            year = 3,
            questionUrdu = "11kV گرڈ اور ڈسٹری بیوشن سسٹم کے لیے کون سا سرکٹ بریکر سب سے زیادہ استعمال ہوتا ہے؟",
            options = listOf("فیوز بکس", "ویکیوم سرکٹ بریکر (VCB)", "آئل ایم سی بی", "ڈائیوڈ بریکر"),
            correctIndex = 1,
            explanationUrdu = "میڈیم وولٹیج (11kV اور 33kV) میں کم مرمت اور تیز آرک بجھانے کی وجہ سے VCB سب سے زیادہ مقبول ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y3_7",
            subjectId = "sub_y3_et316",
            chapterId = "ch_y3_et316_1",
            year = 3,
            questionUrdu = "سٹار ڈیلٹا سٹارٹر شروع ہونے والے لائن کرنٹ کو براہِ راست ڈیلٹا کے مقابلے میں کتنا کم کر دیتا ہے؟",
            options = listOf("نصف (1/2)", "ایک تہائی (1/3)", "دو گنا", "چوتھائی (1/4)"),
            correctIndex = 1,
            explanationUrdu = "سٹار کنکشن میں فیز وولٹیج 1/√3 گنا کم ہونے سے لائن کرنٹ براہِ راست ڈیلٹا کے مقابلے میں 1/3 رہ جاتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y3_8",
            subjectId = "sub_y3_et333",
            chapterId = "ch_y3_et333_1",
            year = 3,
            questionUrdu = "ایس ایف سکس (SF6) گیس کی برقی انسولیشن مضبوطی ہوا کے مقابلے میں کتنی ہوتی ہے؟",
            options = listOf("ہوا سے کم", "ہوا کے برابر", "تقریباً 2.5 سے 3 گنا زیادہ", "10 گنا کم"),
            correctIndex = 2,
            explanationUrdu = "SF6 گیس کی ڈائی الیکٹرک طاقت عام ہوا سے تقریباً 2.5 تا 3 گنا زیادہ ہوتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )

    val pastPapers = listOf(
        PastPaperDoc(
            id = "pp_y3_et316_2024",
            subjectId = "sub_y3_et316",
            subjectNameUrdu = "اے سی مشینیں (ET-316)",
            year = 3,
            examYear = 2024,
            sessionUrdu = "سالانہ امتحان",
            titleUrdu = "سابقہ پرچہ اے سی مشینیں (ET-316) — سالانہ 2024",
            questionsUrdu = "مختصر سوالات:\n1. روٹر فریکوئنسی اور سلپ کا تعلق لکھیں۔\n2. سنکرونس موٹر خود سے سٹارٹ کیوں نہیں ہوتی؟\n\nحسابی سوال:\nایک 6 پول، 50Hz تھری فیز انڈکشن موٹر 960 RPM پر چلتی ہے۔ فیصد سلپ اور روٹر فریکوئنسی معلوم کریں۔",
            solutionsUrdu = "1. روٹر فریکوئنسی fr = s × f ہوتی ہے۔\n2. متبادل ٹارک اور روٹر کے جمود (Inertia) کی وجہ سے سنکرونس موٹر خود سٹارٹ نہیں ہوتی۔\n\nحسابی حل:\nNs = (120 × 50) / 6 = 1000 RPM\n% Slip = ((1000 - 960) / 1000) × 100 = 4%\nfr = 0.04 × 50 = 2 Hz",
            published = true,
            authorId = "system_curriculum"
        ),
        PastPaperDoc(
            id = "pp_y3_et333_2023",
            subjectId = "sub_y3_et333",
            subjectNameUrdu = "سوئچ گیئر اور پروٹیکشن (ET-333)",
            year = 3,
            examYear = 2023,
            sessionUrdu = "سالانہ امتحان",
            titleUrdu = "سابقہ پرچہ سوئچ گیئر اور پروٹیکشن (ET-333) — 2023",
            questionsUrdu = "1. SF6 سرکٹ بریکر کے فوائد بیان کریں۔\n2. بُخولز ریلے پر جامع نوٹ لکھیں۔\n3. ڈفرینشل پروٹیکشن کیسے کام کرتی ہے؟",
            solutionsUrdu = "1. SF6 گیس غیر آتش گیر ہے، آرک کو تیزی سے بجھاتی ہے اور کم جگہ گھیرتی ہے۔\n2. بُخولز ریلے آئل ٹرانسفارمر کے اندرونی فالٹس میں الارم اور ٹرپنگ دونوں سہولیات فراہم کرتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )

    val customTests = listOf(
        CustomTestDoc(
            id = "test_official_y1",
            year = 1,
            subjectId = "sub_y1_et115",
            subjectNameUrdu = "اصولِ برقیات (ET-115)",
            titleUrdu = "ہمالیا کالج ماڈل ٹیسٹ — سالِ اول",
            instructionsUrdu = "ہر سوال کے 4 جوابات دیے گئے ہیں۔ وقت ختم ہونے پر ٹیسٹ خودکار طور پر جمع ہو جائے گا۔",
            durationMinutes = 10,
            questionCount = 8,
            mcqIds = listOf("mcq_y1_1", "mcq_y1_2", "mcq_y1_3", "mcq_y1_4", "mcq_y1_5", "mcq_y1_6", "mcq_y1_7", "mcq_y1_8"),
            published = true,
            authorId = "system_curriculum"
        ),
        CustomTestDoc(
            id = "test_official_y2",
            year = 2,
            subjectId = "sub_y2_et213",
            subjectNameUrdu = "ڈی سی مشینیں و انسٹرومینٹس",
            titleUrdu = "ہمالیا کالج ماڈل ٹیسٹ — سالِ دوم",
            instructionsUrdu = "ڈی سی مشینیں، ٹرانسفارمر، میٹرز اور بیسک الیکٹرانکس کے اہم کثیر الانتخابی سوالات۔",
            durationMinutes = 10,
            questionCount = 8,
            mcqIds = listOf("mcq_y2_1", "mcq_y2_2", "mcq_y2_3", "mcq_y2_4", "mcq_y2_5", "mcq_y2_6", "mcq_y2_7", "mcq_y2_8"),
            published = true,
            authorId = "system_curriculum"
        ),
        CustomTestDoc(
            id = "test_official_y3",
            year = 3,
            subjectId = "sub_y3_et316",
            subjectNameUrdu = "اے سی مشینیں و پروٹیکشن",
            titleUrdu = "ہمالیا کالج ماڈل ٹیسٹ — سالِ سوم",
            instructionsUrdu = "تھری فیز انڈکشن موٹر، ٹرانسمیشن لائنز اور سوئچ گیئر کا جامع ٹیسٹ۔",
            durationMinutes = 10,
            questionCount = 8,
            mcqIds = listOf("mcq_y3_1", "mcq_y3_2", "mcq_y3_3", "mcq_y3_4", "mcq_y3_5", "mcq_y3_6", "mcq_y3_7", "mcq_y3_8"),
            published = true,
            authorId = "system_curriculum"
        )
    )

    val announcements = listOf(
        AnnouncementDoc(
            id = "ann_welcome_1",
            titleUrdu = "ہمالیا ڈگری کالج ڈی اے ای الیکٹریکل پورٹل میں خوش آمدید",
            bodyUrdu = "تمام سالِ اول، سالِ دوم اور سالِ سوم کے طلبہ کے لیے اردو کتب، حل شدہ حسابی سوالات، کثیر الانتخابی سوالات، آن لائن ٹیسٹ اور سابقہ پرچہ جات اب ایک ہی جگہ دستیاب ہیں۔",
            yearFilter = 0,
            priority = "IMPORTANT",
            published = true,
            authorId = "system_curriculum"
        ),
        AnnouncementDoc(
            id = "ann_exam_prep_2",
            titleUrdu = "سابقہ پرچہ جات اور ماڈل ٹیسٹ سے امتحانی تیاری",
            bodyUrdu = "طلبہ اپنے سال کے تمام مضامین کے ابواب آف لائن محفوظ کر سکتے ہیں اور آن لائن ٹیسٹ سیکشن میں ٹائمر کے ساتھ اپنی تیاری کا جائزہ لے سکتے ہیں۔",
            yearFilter = 0,
            priority = "NORMAL",
            published = true,
            authorId = "system_curriculum"
        )
    )
}
