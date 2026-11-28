package com.example.data.seed

import com.example.data.model.ChapterDoc
import com.example.data.model.McqDoc
import com.example.data.model.PastPaperDoc
import com.example.data.model.QuestionDoc
import com.example.data.model.SubjectDoc

object CurriculumYear2Seed {
    val subjects = listOf(
        SubjectDoc(
            id = "sub_y2_et213",
            year = 2,
            code = "ET-213",
            titleUrdu = "ڈی سی مشینیں اور ٹرانسفارمر",
            titleEnglish = "DC Machines & Transformers",
            descriptionUrdu = "ڈی سی جنریٹر، ڈی سی موٹر، ٹارک، بیک ای ایم ایف، سنگل فیز اور تھری فیز ٹرانسفارمرز کا مکمل نصاب۔",
            bookSummaryUrdu = "ڈی اے ای الیکٹریکل سالِ دوم کی یہ اہم کتاب ڈی سی جنریٹرز اور موٹرز کی ساخت، ای ایم ایف مساوات، سٹارٹرز، ٹرانسفارمر کے اصول، ٹیسٹنگ اور کارکردگی (Efficiency) پر مشتمل ہے۔",
            orderIndex = 1,
            published = true,
            authorId = "system_curriculum"
        ),
        SubjectDoc(
            id = "sub_y2_et223",
            year = 2,
            code = "ET-223",
            titleUrdu = "الیکٹریکل انسٹرومینٹس اور پیمائش",
            titleEnglish = "Electrical Instruments & Measurements",
            descriptionUrdu = "پی ایم ایم سی اور موونگ آئرن میٹرز، شنٹ و ملٹی پلائر، واٹ میٹر، انرجی میٹر اور میگر۔",
            bookSummaryUrdu = "برقی مقداروں (وولٹیج، کرنٹ، پاور، انرجی اور انسولیشن مزاحمت) کی درست پیمائش کے آلات، ان کی رینج بڑھانے کے طریقے اور برجز کا تفصیلی مطالعہ۔",
            orderIndex = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        SubjectDoc(
            id = "sub_y2_et243",
            year = 2,
            code = "ET-243",
            titleUrdu = "بیسک الیکٹرانکس",
            titleEnglish = "Basic Electronics",
            descriptionUrdu = "سیمی کنڈکٹرز، پی این جنکشن ڈائیوڈ، ریکٹیفائرز، زینر ڈائیوڈ اور بی جے ٹی ٹرانزسٹرز۔",
            bookSummaryUrdu = "الیکٹرانک سرکٹس کی بنیاد یعنی پی ٹائپ اور این ٹائپ مواد، ہاف ویو و فل ویو برج ریکٹیفائر، وولٹیج ریگولیشن اور ٹرانزسٹر ایمپلیفائرز کا اردو نصاب۔",
            orderIndex = 3,
            published = true,
            authorId = "system_curriculum"
        )
    )

    val chapters = listOf(
        ChapterDoc(
            id = "ch_y2_et213_1",
            subjectId = "sub_y2_et213",
            year = 2,
            chapterNumber = 1,
            titleUrdu = "ڈی سی جنریٹر اور موٹر کے اصول",
            titleEnglish = "DC Generator & DC Motor Principles",
            explanationUrdu = "ڈی سی جنریٹر (DC Generator) میکانی توانائی کو برقی توانائی میں تبدیل کرتا ہے اور یہ فیراڈے کے برقی مقناطیسی امالہ (Electromagnetic Induction) کے قانون پر کام کرتا ہے۔\n\n" +
                "اہم اجزاء: یوک (Yoke)، فیلڈ پولز، آرمیچر کور و وائنڈنگ، کمیوٹیٹر (Commutator - جو آرمیچر میں بننے والے AC کو بیرونی سرکٹ میں DC میں بدلتا ہے) اور کاربن برشز۔\n\n" +
                "ڈی سی موٹر (DC Motor) برقی توانائی کو میکانی توانائی میں تبدیل کرتی ہے۔ جب کرنٹ بردار موصل کو مقناطیسی میدان میں رکھا جاتا ہے تو اس پر قوت (F = BIl) لگتی ہے۔ موٹر کے گھومنے سے آرمیچر میں پیدا ہونے والی مخالف وولٹیج کو بیک ای ایم ایف (Back EMF - Eb) کہتے ہیں جو آرمیچر کرنٹ کو کنٹرول کرتی ہے۔",
            definitionsUrdu = "• کمیوٹیٹر (Commutator): تانبے کے ٹکڑوں کا سلنڈر جو AC کو DC (میکانیکل ریکٹیفائر) میں تبدیل کرتا ہے۔\n" +
                "• لیپ وائنڈنگ (Lap Winding): زیادہ کرنٹ اور کم وولٹیج کے لیے (A = P)۔\n" +
                "• ویو وائنڈنگ (Wave Winding): زیادہ وولٹیج اور کم کرنٹ کے لیے (A = 2)۔\n" +
                "• بیک ای ایم ایف (Back EMF): موٹر کی رفتار کو خودکار طور پر متوازن رکھنے والی مخالف وولٹیج۔",
            formulasText = "E_g = (Φ × Z × N / 60) × (P / A)   (Volt)\nDC Motor Voltage: V = E_b + (I_a × R_a)\nArmature Current: I_a = (V - E_b) / R_a\nTorque: T_a = 0.159 × Φ × Z × I_a × (P / A)   (N·m)",
            numericalsText = "مثال: ایک 4 پول، لیپ واؤنڈ ڈی سی جنریٹر میں 400 آرمیچر کنڈکٹرز ہیں۔ اگر فی پول فلکس 0.02 Weber اور رفتار 1500 RPM ہو تو پیدا ہونے والی EMF معلوم کریں۔\n" +
                "حل:\n" +
                "P = 4 ، لیپ وائنڈنگ کے لیے A = P = 4\n" +
                "Z = 400 ، Φ = 0.02 Wb ، N = 1500 RPM\n" +
                "E = (Φ × Z × N / 60) × (P / A)\n" +
                "E = (0.02 × 400 × 1500 / 60) × (4 / 4)\n" +
                "E = (12000 / 60) × 1 = 200 V\n" +
                "جواب: پیدا شدہ EMF = 200 وولٹ",
            practicalDiagramType = "INDUCTION_MOTOR",
            practicalExplanationUrdu = "عملی نکتہ: ڈی سی موٹر کو چلاتے وقت شروع میں رفتار صفر ہونے کی وجہ سے بیک ای ایم ایف (Eb) صفر ہوتی ہے، اس لیے زیادہ کرنٹ سے بچاؤ کے لیے تھری پوائنٹ یا فور پوائنٹ سٹارٹر استعمال کیا جاتا ہے۔",
            summaryUrdu = "ڈی سی جنریٹر اور موٹر کی ساخت ایک جیسی ہے، لیپ اور ویو وائنڈنگ کرنٹ و وولٹیج کی ضروریات کے مطابق منتخب کی جاتی ہیں۔",
            notesUrdu = "ڈی سی سیریز موٹر کو کبھی بھی بغیر لوڈ کے نہیں چلانا چاہیے ورنہ اس کی رفتار خطرناک حد تک بڑھ جاتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y2_et213_2",
            subjectId = "sub_y2_et213",
            year = 2,
            chapterNumber = 2,
            titleUrdu = "ٹرانسفارمر کا اصول، نقصانات اور کارکردگی",
            titleEnglish = "Transformer Principle, Losses & Efficiency",
            explanationUrdu = "ٹرانسفارمر (Transformer) ایک ساکن (Static) برقی آلہ ہے جو باہمی امالہ (Mutual Induction) کے اصول پر اے سی وولٹیج کو فریکوئنسی تبدیل کیے بغیر کم یا زیادہ (Step-up یا Step-down) کرتا ہے۔\n\n" +
                "نقصانات (Losses):\n" +
                "1. کور یا آئرن لاسز (Iron/Core Losses): ہسٹیریسس اور ایڈی کرنٹ نقصانات پر مشتمل ہوتے ہیں جو لوڈ سے آزاد (مستقل) رہتے ہیں۔ انہیں کم کرنے کے لیے سلیکون سٹیل کی باریک لیمینیشنز استعمال ہوتی ہیں۔\n" +
                "2. کاپر لاسز (Copper Losses): وائنڈنگ کی مزاحمت کی وجہ سے (I²R) نقصانات، جو لوڈ کے مربع کے ساتھ بدلتے ہیں۔",
            definitionsUrdu = "• سٹیپ اپ ٹرانسفارمر: جس کی سیکنڈری کے چکر پرائمری سے زیادہ ہوں (N2 > N1)۔\n" +
                "• ٹرانسفارمیشن ریشو (K): سیکنڈری اور پرائمری وولٹیج یا چکروں کی نسبت (V2/V1 = N2/N1)۔\n" +
                "• اوپن سرکٹ ٹیسٹ: آئرن لاسز معلوم کرنے کے لیے۔\n" +
                "• شارٹ سرکٹ ٹیسٹ: فل لوڈ کاپر لاسز معلوم کرنے کے لیے۔",
            formulasText = "E = 4.44 × f × N × Φ_m   (Volt)\nV₂ / V₁ = N₂ / N₁ = I₁ / I₂ = K\nEfficiency η = (Output Power / (Output + Core Loss + Copper Loss)) × 100%\nMax Efficiency Condition: Iron Loss = Copper Loss",
            numericalsText = "مثال: ایک 10 kVA، 2200V/220V سنگل فیز ٹرانسفارمر کی پرائمری میں 1000 چکر (Turns) ہیں۔ سیکنڈری کے چکر اور فل لوڈ سیکنڈری کرنٹ معلوم کریں۔\n" +
                "حل:\n" +
                "N₂ = N₁ × (V₂ / V₁) = 1000 × (220 / 2200) = 100 چکر\n" +
                "I₂ = (kVA × 1000) / V₂ = 10000 / 220 = 45.45 A\n" +
                "جواب: سیکنڈری چکر = 100، سیکنڈری کرنٹ = 45.45 ایمپیئر",
            practicalDiagramType = "TRANSFORMER_CORE",
            practicalExplanationUrdu = "پاور ٹرانسفارمرز میں ٹھنڈک اور انسولیشن کے لیے منرل آئل، کنزرویٹر ٹینک اور نمی روکنے کے لیے سلیکا جیل بریتھر (Silica Gel Breather) لگایا جاتا ہے۔ خشک سلیکا جیل کا رنگ نیلا اور نمی جذب کرنے پر گلابی ہو جاتا ہے۔",
            summaryUrdu = "ٹرانسفارمر کی زیادہ سے زیادہ کارکردگی اس وقت حاصل ہوتی ہے جب آئرن لاسز اور کاپر لاسز آپس میں برابر ہو جائیں۔",
            notesUrdu = "ٹرانسفارمر کبھی بھی DC سپلائی پر کام نہیں کرتا کیونکہ DC میں فلکس تبدیل نہیں ہوتا اور پرائمری وائنڈنگ جل سکتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y2_et223_1",
            subjectId = "sub_y2_et223",
            year = 2,
            chapterNumber = 1,
            titleUrdu = "پی ایم ایم سی میٹر، شنٹ اور ملٹی پلائر",
            titleEnglish = "PMMC Instruments, Shunts & Multipliers",
            explanationUrdu = "پی ایم ایم سی (PMMC - Permanent Magnet Moving Coil) آلہ صرف ڈی سی (DC) کی پیمائش کے لیے استعمال ہوتا ہے اور اس کا پیمانہ یکساں (Linear) ہوتا ہے۔\n\n" +
                "رینج بڑھانا:\n" +
                "• ایمیٹر کی رینج بڑھانے کے لیے میٹر کوائل کے پیرالل میں ایک بہت کم مزاحمت لگائی جاتی ہے جسے شنٹ (Shunt) کہتے ہیں۔\n" +
                "• وولٹ میٹر کی رینج بڑھانے کے لیے میٹر کوائل کے سیریز میں ایک بہت زیادہ مزاحمت لگائی جاتی ہے جسے ملٹی پلائر (Multiplier) کہتے ہیں۔",
            definitionsUrdu = "• ڈیفلیکٹنگ ٹارک: سوئی کو صفر سے آگے حرکت دینے والی قوت۔\n" +
                "• کنٹرولنگ ٹارک: سوئی کو درست ریڈنگ پر روکنے والی قوت (ہیئر اسپرنگ کے ذریعے)۔\n" +
                "• میگر (Megger): میگا اوہم میں ہائی انسولیشن مزاحمت ناپنے کا آلہ۔",
            formulasText = "Shunt: R_sh = (I_m × R_m) / (I - I_m)\nMultiplier: R_se = (V / I_m) - R_m",
            numericalsText = "مثال: ایک میٹر کوائل کی مزاحمت 20Ω اور فل سکیل ڈیفلیکشن کرنٹ 5mA ہے۔ اسے 5A کا ایمیٹر بنانے کے لیے کتنا شنٹ درکار ہوگا؟\n" +
                "حل:\n" +
                "I_m = 5 mA = 0.005 A ، R_m = 20 Ω ، I = 5 A\n" +
                "R_sh = (0.005 × 20) / (5 - 0.005) = 0.1 / 4.995 ≈ 0.02 Ω\n" +
                "جواب: شنٹ مزاحمت = 0.02 اوہم",
            practicalDiagramType = "PMMC_METER",
            practicalExplanationUrdu = "شنٹ عموماً مینگنن (Manganin) کے تار سے بنایا جاتا ہے کیونکہ اس کا ٹمپریچر کوایفیشینٹ نہایت کم ہوتا ہے۔",
            summaryUrdu = "PMMC آلات کی درستگی سب سے زیادہ ہوتی ہے جبکہ Moving Iron آلات AC اور DC دونوں ناپ سکتے ہیں۔",
            notesUrdu = "سی ٹی (CT) کی سیکنڈری کو لوڈ کی حالت میں کبھی کھلا نہیں چھوڑنا چاہیے ورنہ خطرناک ہائی وولٹیج پیدا ہو سکتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y2_et243_1",
            subjectId = "sub_y2_et243",
            year = 2,
            chapterNumber = 1,
            titleUrdu = "پی این جنکشن ڈائیوڈ اور برج ریکٹیفائر",
            titleEnglish = "PN Junction Diode & Bridge Rectifier",
            explanationUrdu = "سیمی کنڈکٹر (جیسے سلیکون اور جرمینیم) کی موصلیت کنڈکٹر اور انسولیٹر کے درمیان ہوتی ہے۔ پی ٹائپ اور این ٹائپ سیمی کنڈکٹر کو ملانے سے پی این جنکشن ڈائیوڈ بنتا ہے جو کرنٹ کو صرف ایک سمت (فارورڈ بائیس) میں گزرنے دیتا ہے۔\n\n" +
                "ریکٹیفکیشن (Rectification): اے سی کو ڈی سی میں تبدیل کرنے کا عمل۔ فل ویو برج ریکٹیفائر میں چار ڈائیوڈ استعمال ہوتے ہیں اور دونوں نصف چکروں میں یکساں سمت کا ڈی سی حاصل ہوتا ہے۔",
            definitionsUrdu = "• بیریئر پوٹینشل: سلیکون ڈائیوڈ کے لیے 0.7V اور جرمینیم کے لیے 0.3V۔\n" +
                "• زینر ڈائیوڈ: ریورس بریک ڈاؤن ریجن میں وولٹیج ریگولیشن کے لیے استعمال ہوتا ہے۔",
            formulasText = "Bridge Rectifier: V_dc = (2 × V_m) / π = 0.637 × V_m\nHalf-Wave: V_dc = V_m / π = 0.318 × V_m\nTransistor: I_E = I_B + I_C\nβ = I_C / I_B",
            numericalsText = "مثال: ایک برج ریکٹیفائر کو 20V RMS اے سی سپلائی دی گئی ہے۔ حاصل ہونے والا اوسط ڈی سی وولٹیج معلوم کریں۔\n" +
                "حل:\n" +
                "V_m = V_rms × 1.414 = 20 × 1.414 = 28.28 V\n" +
                "V_dc = 0.637 × V_m = 0.637 × 28.28 ≈ 18.0 V\n" +
                "جواب: اوسط ڈی سی وولٹیج = 18 وولٹ",
            practicalDiagramType = "BRIDGE_RECTIFIER",
            practicalExplanationUrdu = "برج ریکٹیفائر کے آؤٹ پٹ پر پلسیشن (Ripple) کم کرنے کے لیے پیرالل میں فلٹر کیپیسٹر لگایا جاتا ہے۔",
            summaryUrdu = "ڈائیوڈ یک طرفہ والو کی طرح کام کرتا ہے اور پاور سپلائیز میں AC سے DC بنانے کے لیے لازمی ہے۔",
            notesUrdu = "کامن ایمیٹر (CE) ٹرانزسٹر کنفیگریشن میں وولٹیج اور کرنٹ گین دونوں زیادہ ملتے ہیں۔",
            published = true,
            authorId = "system_curriculum"
        )
    )

    val questions = listOf(
        QuestionDoc(
            id = "q_y2_1",
            subjectId = "sub_y2_et213",
            chapterId = "ch_y2_et213_1",
            year = 2,
            questionType = "SHORT",
            questionUrdu = "ڈی سی جنریٹر میں کمیوٹیٹر (Commutator) کا کیا کام ہے؟",
            answerUrdu = "ڈی سی جنریٹر کے آرمیچر میں بننے والا کرنٹ AC ہوتا ہے۔ کمیوٹیٹر ایک میکانیکل ریکٹیفائر کے طور پر کام کر کے اس AC کو بیرونی سرکٹ کے لیے DC میں تبدیل کرتا ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y2_2",
            subjectId = "sub_y2_et213",
            chapterId = "ch_y2_et213_2",
            year = 2,
            questionType = "LONG",
            questionUrdu = "ٹرانسفارمر میں ہونے والے نقصانات (Losses) کی اقسام بیان کریں اور انہیں کم کرنے کے طریقے لکھیں۔",
            answerUrdu = "1. آئرن لاسز (Core Losses): الف) ہسٹیریسس لاس: کم کرنے کے لیے اعلیٰ معیار کا سلیکون سٹیل استعمال کیا جاتا ہے۔ ب) ایڈی کرنٹ لاس: کم کرنے کے لیے کور کو باریک وارنش شدہ پتریوں (Laminations) سے بنایا جاتا ہے۔\n2. کاپر لاسز (I²R Losses): وائنڈنگ کی مزاحمت کی وجہ سے ہوتے ہیں، کم کرنے کے لیے خالص تانبے کا مناسب موٹائی والا تار استعمال کیا جاتا ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 8,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y2_3",
            subjectId = "sub_y2_et223",
            chapterId = "ch_y2_et223_1",
            year = 2,
            questionType = "SHORT",
            questionUrdu = "میگر (Megger) کس کام آتا ہے اور یہ کیسے چلتا ہے؟",
            answerUrdu = "میگر کیبلز، موٹرز اور ٹرانسفارمرز کی ہائی انسولیشن مزاحمت (Mega-ohms میں) اور تسلسل ٹیسٹ کرنے کے لیے استعمال ہوتا ہے۔ اس میں اندرونی ہینڈ جنریٹر یا بیٹری سے 500V تا 1000V DC پیدا کی جاتی ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y2_4",
            subjectId = "sub_y2_et243",
            chapterId = "ch_y2_et243_1",
            year = 2,
            questionType = "LONG",
            questionUrdu = "فل ویو برج ریکٹیفائر کی ساخت اور طریقہ کار سرکٹ ڈایاگرام کے ساتھ بیان کریں۔",
            answerUrdu = "برج ریکٹیفائر میں چار ڈائیوڈ (D1, D2, D3, D4) برج کی شکل میں جڑے ہوتے ہیں۔ مثبت نصف چکر میں D1 اور D2 فارورڈ بائیس ہو کر لوڈ سے کرنٹ گزارتے ہیں، جبکہ منفی نصف چکر میں D3 اور D4 کنڈکٹ کرتے ہیں لیکن لوڈ میں کرنٹ کی سمت یکساں رہتی ہے۔ اس کی کارکردگی 81.2% ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 8,
            published = true,
            authorId = "system_curriculum"
        )
    )

    val mcqs = listOf(
        McqDoc(
            id = "mcq_y2_1",
            subjectId = "sub_y2_et213",
            chapterId = "ch_y2_et213_2",
            year = 2,
            questionUrdu = "ٹرانسفارمر کس اصول پر کام کرتا ہے؟",
            options = listOf("سیلف انڈکشن", "میوچل انڈکشن", "اوہم کا قانون", "تھرمل ایفیکٹ"),
            correctIndex = 1,
            explanationUrdu = "ٹرانسفارمر دو وائنڈنگز کے درمیان باہمی امالہ (Mutual Induction) کے اصول پر پاور منتقل کرتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y2_2",
            subjectId = "sub_y2_et213",
            chapterId = "ch_y2_et213_2",
            year = 2,
            questionUrdu = "ٹرانسفارمر کی کور کو لیمینیٹ (Laminate) کیوں کیا جاتا ہے؟",
            options = listOf("کاپر لاس کم کرنے کے لیے", "ایڈی کرنٹ لاس کم کرنے کے لیے", "وزن کم کرنے کے لیے", "فریکوئنسی بڑھانے کے لیے"),
            correctIndex = 1,
            explanationUrdu = "باریک انسولیٹڈ لیمینیشنز ایڈی کرنٹ (Eddy Current) کے راستے میں مزاحمت بڑھا کر نقصانات کو کم کرتی ہیں۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y2_3",
            subjectId = "sub_y2_et213",
            chapterId = "ch_y2_et213_1",
            year = 2,
            questionUrdu = "ڈی سی جنریٹر میں لیپ وائنڈنگ کے لیے متوازی راستوں (A) کی تعداد کس کے برابر ہوتی ہے؟",
            options = listOf("2", "پولز کی تعداد P", "پولز کا نصف", "4"),
            correctIndex = 1,
            explanationUrdu = "لیپ وائنڈنگ میں متوازی راستوں کی تعداد پولز کے برابر (A = P) جبکہ ویو وائنڈنگ میں A = 2 ہوتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y2_4",
            subjectId = "sub_y2_et223",
            chapterId = "ch_y2_et223_1",
            year = 2,
            questionUrdu = "ایمیٹر کی رینج بڑھانے کے لیے شنٹ کو میٹر کے ساتھ کیسے لگایا جاتا ہے؟",
            options = listOf("سیریز میں", "پیرالل میں", "ڈیلٹا میں", "اوپن سرکٹ میں"),
            correctIndex = 1,
            explanationUrdu = "اضافی کرنٹ کو بائی پاس کرنے کے لیے کم مزاحمتی شنٹ کو میٹر کوائل کے پیرالل (متوازی) میں لگایا جاتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y2_5",
            subjectId = "sub_y2_et223",
            chapterId = "ch_y2_et223_1",
            year = 2,
            questionUrdu = "پی ایم ایم سی (PMMC) آلہ کس کرنٹ کی پیمائش کر سکتا ہے؟",
            options = listOf("صرف AC", "صرف DC", "AC اور DC دونوں", "صرف ہائی فریکوئنسی"),
            correctIndex = 1,
            explanationUrdu = "PMMC مستقل مقناطیس کی وجہ سے صرف یک سمتی DC کی پیمائش کرتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y2_6",
            subjectId = "sub_y2_et243",
            chapterId = "ch_y2_et243_1",
            year = 2,
            questionUrdu = "سلیکون پی این جنکشن ڈائیوڈ کا بیریئر پوٹینشل کتنا ہوتا ہے؟",
            options = listOf("0.3 وولٹ", "0.7 وولٹ", "1.2 وولٹ", "5.0 وولٹ"),
            correctIndex = 1,
            explanationUrdu = "کمرے کے درجہ حرارت پر سلیکون کا بیریئر پوٹینشل 0.7V اور جرمینیم کا 0.3V ہوتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y2_7",
            subjectId = "sub_y2_et243",
            chapterId = "ch_y2_et243_1",
            year = 2,
            questionUrdu = "فل ویو برج ریکٹیفائر میں کم از کم کتنے ڈائیوڈ استعمال ہوتے ہیں؟",
            options = listOf("1", "2", "4", "6"),
            correctIndex = 2,
            explanationUrdu = "برج ریکٹیفائر میں چار ڈائیوڈ استعمال ہوتے ہیں جبکہ سینٹر ٹیپڈ فل ویو میں دو ڈائیوڈ لگتے ہیں۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y2_8",
            subjectId = "sub_y2_et213",
            chapterId = "ch_y2_et213_2",
            year = 2,
            questionUrdu = "ٹرانسفارمر میں بریتھر (Breather) کے اندر سلیکا جیل نمی جذب کرنے کے بعد کس رنگ کی ہو جاتی ہے؟",
            options = listOf("نیلی", "گلابی یا سفید", "کالی", "سبز"),
            correctIndex = 1,
            explanationUrdu = "تازہ خشک سلیکا جیل نیلی ہوتی ہے اور نمی جذب کرنے کے بعد گلابی ہو جاتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )

    val pastPapers = listOf(
        PastPaperDoc(
            id = "pp_y2_et213_2024",
            subjectId = "sub_y2_et213",
            subjectNameUrdu = "ڈی سی مشینیں اور ٹرانسفارمر (ET-213)",
            year = 2,
            examYear = 2024,
            sessionUrdu = "سالانہ امتحان",
            titleUrdu = "سابقہ پرچہ ڈی سی مشینیں اور ٹرانسفارمر (ET-213) — 2024",
            questionsUrdu = "مختصر سوالات:\n1. ڈی سی موٹر میں بیک ای ایم ایف کا کردار بیان کریں۔\n2. آٹو ٹرانسفارمر اور دو وائنڈنگ ٹرانسفارمر میں فرق لکھیں۔\n\nحسابی سوال:\nایک 50 kVA ٹرانسفارمر میں آئرن لاسز 500W اور فل لوڈ کاپر لاسز 800W ہیں۔ 0.8 پاور فیکٹر پر فل لوڈ کارکردگی معلوم کریں۔",
            solutionsUrdu = "حسابی سوال کا حل:\nآؤٹ پٹ پاور = kVA × 1000 × cos φ = 50 × 1000 × 0.8 = 40,000 W\nکل نقصانات = 500 + 800 = 1300 W\nان پٹ پاور = 40,000 + 1300 = 41,300 W\nکارکردگی η = (40000 / 41300) × 100 = 96.85%",
            published = true,
            authorId = "system_curriculum"
        ),
        PastPaperDoc(
            id = "pp_y2_et223_2023",
            subjectId = "sub_y2_et223",
            subjectNameUrdu = "الیکٹریکل انسٹرومینٹس (ET-223)",
            year = 2,
            examYear = 2023,
            sessionUrdu = "سالانہ امتحان",
            titleUrdu = "سابقہ پرچہ الیکٹریکل انسٹرومینٹس اور پیمائش (ET-223) — 2023",
            questionsUrdu = "1. ٹو واٹ میٹر طریقہ (Two Wattmeter Method) سے تھری فیز پاور کیسے ناپی جاتی ہے؟\n2. وھیٹ سٹون برج کا اصول اور فارمولا تحریر کریں۔",
            solutionsUrdu = "1. ٹو واٹ میٹر طریقے میں کل تھری فیز پاور P = W1 + W2 اور پاور فیکٹر اینگل tan φ = √3 (W1 - W2) / (W1 + W2) سے معلوم کیا جاتا ہے۔\n2. متوازن برج کی حالت میں P/Q = R/S ہوتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )
}
