package com.example.data.seed

import com.example.data.model.ChapterDoc
import com.example.data.model.McqDoc
import com.example.data.model.PastPaperDoc
import com.example.data.model.QuestionDoc
import com.example.data.model.SubjectDoc

object CurriculumYear1Seed {
    val subjects = listOf(
        SubjectDoc(
            id = "sub_y1_et115",
            year = 1,
            code = "ET-115",
            titleUrdu = "اصولِ برقیات",
            titleEnglish = "Principles of Electrical Engineering",
            descriptionUrdu = "برقی چارج، اوہم کا قانون، ڈی سی سرکٹس، مقناطیسیت اور اے سی بنیادی تصورات کی مکمل اردو تشریح۔",
            bookSummaryUrdu = "یہ کتاب ڈی اے ای الیکٹریکل سالِ اول کا بنیادی ستون ہے جس میں وولٹیج، کرنٹ، مزاحمت، کرچوف کے قوانین، برقی طاقت، مقناطیسی سرکٹس اور الٹرنیٹنگ کرنٹ کے اصول مع حل شدہ حسابی سوالات شامل ہیں۔",
            orderIndex = 1,
            published = true,
            authorId = "system_curriculum"
        ),
        SubjectDoc(
            id = "sub_y1_et123",
            year = 1,
            code = "ET-123",
            titleUrdu = "برقی وائرنگ اور عملی کام",
            titleEnglish = "Electrical Wiring & Installation",
            descriptionUrdu = "حفاظتی اصول، ارتھنگ، گھریلو و صنعتی وائرنگ، فیوز، ایم سی بی اور آلات کا عملی استعمال۔",
            bookSummaryUrdu = "اس کتاب میں برقی حفاظت، گھریلو اور صنعتی وائرنگ کے طریقے، ارتھنگ کی اقسام، سرکٹ بریکرز اور برقی تنصیبات کے قوانین بیان کیے گئے ہیں۔",
            orderIndex = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        SubjectDoc(
            id = "sub_y1_math113",
            year = 1,
            code = "MATH-113",
            titleUrdu = "اطلاقی ریاضی اور برقی حساب",
            titleEnglish = "Applied Mathematics & Electrical Calculations",
            descriptionUrdu = "الیکٹریکل انجینئرنگ میں استعمال ہونے والی مثلثیات، لوگارتھم، ویکٹرز اور مساوات کا حل۔",
            bookSummaryUrdu = "اے سی سرکٹس، فیزر ڈایاگرام اور میش انالیسس کو سمجھنے کے لیے مثلثیات، پیچیدہ اعداد (Complex Numbers) اور ڈیٹرمیننٹس پر مشتمل مکمل نصاب۔",
            orderIndex = 3,
            published = true,
            authorId = "system_curriculum"
        )
    )

    val chapters = listOf(
        ChapterDoc(
            id = "ch_y1_et115_1",
            subjectId = "sub_y1_et115",
            year = 1,
            chapterNumber = 1,
            titleUrdu = "اوہم کا قانون اور بنیادی برقی مقداریں",
            titleEnglish = "Ohm's Law & Basic Electrical Quantities",
            explanationUrdu = "برقی سرکٹ (Electrical Circuit) میں تین بنیادی مقداریں سب سے اہم ہیں: وولٹیج (Voltage)، کرنٹ (Current) اور مزاحمت (Resistance)۔\n\n" +
                "1. کرنٹ (Current): کسی موصل (Conductor) میں برقی چارج (Electric Charge) کے بہاؤ کی شرح کو کرنٹ کہتے ہیں۔ اس کی علامت I اور اکائی ایمپیئر (Ampere - A) ہے۔\n" +
                "2. وولٹیج (Voltage): دو نقاط کے درمیان برقی دباؤ یا پوٹینشل ڈفرنس (Potential Difference) کو وولٹیج کہتے ہیں جو کرنٹ کو بہنے پر مجبور کرتا ہے۔ اس کی اکائی وولٹ (Volt - V) ہے۔\n" +
                "3. مزاحمت (Resistance): کسی مادے کی وہ خصوصیت جو کرنٹ کے بہاؤ میں رکاوٹ پیدا کرے مزاحمت کہلاتی ہے۔ اس کی اکائی اوہم (Ohm - Ω) ہے۔\n\n" +
                "اوہم کا قانون (Ohm's Law): جارج سائمن اوہم کے مطابق اگر درجہ حرارت اور طبیعی حالات یکساں رہیں تو کسی موصل میں سے گزرنے والا کرنٹ اس کے سروں پر لگائے گئے وولٹیج کے راست متناسب (Directly Proportional) اور مزاحمت کے بالعکس متناسب (Inversely Proportional) ہوتا ہے۔",
            definitionsUrdu = "• وولٹ (Volt): اگر 1 کولمب چارج کو ایک نقطے سے دوسرے نقطے تک لے جانے میں 1 جول کام کرنا پڑے تو پوٹینشل ڈفرنس 1 وولٹ ہوگا۔\n" +
                "• ایمپیئر (Ampere): اگر کسی موصل کے کراس سیکشن سے 1 سیکنڈ میں 1 کولمب چارج گزرے تو کرنٹ 1 ایمپیئر ہوگا۔\n" +
                "• اوہم (Ohm): اگر 1 وولٹ کے دباؤ سے سرکٹ میں 1 ایمپیئر کرنٹ بہے تو مزاحمت 1 اوہم ہوگی۔\n" +
                "• برقی طاقت (Electric Power): کام کرنے کی شرح کو طاقت کہتے ہیں، اس کی اکائی واٹ (Watt) ہے۔",
            formulasText = "I = Q / t   (Ampere)\nV = I × R   (Volt)\nI = V / R   (Ampere)\nR = V / I   (Ohm)\nP = V × I = I² × R = V² / R   (Watt)\nR = ρ × (L / A)   (Ohm)",
            numericalsText = "مثال 1: ایک برقی ہیٹر 220V سپلائی پر کام کرتا ہے اور اس کی مزاحمت 44Ω ہے۔ ہیٹر کا کرنٹ اور طاقت معلوم کریں۔\n" +
                "حل:\n" +
                "دی گئی مقداریں: V = 220 V ، R = 44 Ω\n" +
                "فارمولا: I = V / R\n" +
                "I = 220 / 44 = 5 A\n" +
                "طاقت (Power): P = V × I = 220 × 5 = 1100 W (یا 1.1 kW)\n" +
                "جواب: کرنٹ = 5 ایمپیئر، طاقت = 1100 واٹ\n\n" +
                "مثال 2: ایک 100W، 220V کے بلب کی گرم حالت میں مزاحمت معلوم کریں۔\n" +
                "حل:\n" +
                "P = V² / R  =>  R = V² / P\n" +
                "R = (220 × 220) / 100 = 48400 / 100 = 484 Ω\n" +
                "جواب: مزاحمت = 484 اوہم",
            practicalDiagramType = "OHM_CIRCUIT",
            practicalExplanationUrdu = "عملی تجربہ: اوہم کے قانون کی تصدیق کے لیے ایمیٹر (Ammeter) کو ہمیشہ لوڈ کے ساتھ سیریز (Series) میں اور وولٹ میٹر (Voltmeter) کو لوڈ کے متوازی (Parallel) لگایا جاتا ہے۔ ریوسٹیٹ (Rheostat) کی مدد سے وولٹیج تبدیل کر کے کرنٹ نوٹ کریں، V/I کی نسبت ہمیشہ مستقل (مزاحمت کے برابر) رہے گی۔",
            summaryUrdu = "اس باب میں ہم نے وولٹیج، کرنٹ، مزاحمت، برقی طاقت اور اوہم کے قانون کا تفصیلی مطالعہ کیا اور عملی سرکٹ میں پیمائشی آلات لگانے کا طریقہ سیکھا۔",
            notesUrdu = "امتحانی نکتہ: اوہم کا قانون غیر خطی (Non-linear) اجزاء جیسے ڈائیوڈ اور ٹرانزسٹر پر لاگو نہیں ہوتا۔ سیریز میں ایمیٹر کی مزاحمت کم سے کم اور متوازی میں وولٹ میٹر کی مزاحمت زیادہ سے زیادہ ہونی چاہیے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y1_et115_2",
            subjectId = "sub_y1_et115",
            year = 1,
            chapterNumber = 2,
            titleUrdu = "سیریز، پیرالل سرکٹس اور کرچوف کے قوانین",
            titleEnglish = "Series, Parallel Circuits & Kirchhoff's Laws",
            explanationUrdu = "ڈی سی سرکٹس (DC Circuits) میں مزاحمتوں کو دو بنیادی طریقوں سے جوڑا جاتا ہے:\n\n" +
                "1. سیریز سرکٹ (Series Circuit): تمام مزاحمتیں ایک ہی راستے میں سلسلہ وار جڑی ہوتی ہیں۔ ہر مزاحمت میں سے یکساں کرنٹ گزرتا ہے جبکہ کل وولٹیج ہر مزاحمت کے وولٹیج ڈراپ کے مجموعے کے برابر ہوتا ہے۔\n" +
                "2. پیرالل سرکٹ (Parallel Circuit): تمام مزاحمتوں کے دونوں سرے مشترکہ نقاط سے جڑے ہوتے ہیں۔ ہر شاخ پر وولٹیج یکساں رہتا ہے جبکہ کل کرنٹ تمام شاخوں کے کرنٹ کے مجموعے کے برابر ہوتا ہے۔\n\n" +
                "کرچوف کا کرنٹ کا قانون (KCL): کسی جنکشن یا نوڈ (Node) پر آنے والے تمام کرنٹس کا مجموعہ جانے والے تمام کرنٹس کے مجموعے کے برابر ہوتا ہے (ΣI = 0)۔\n" +
                "کرچوف کا وولٹیج کا قانون (KVL): کسی بند لوپ (Closed Loop) میں تمام برقی قوتِ محرکہ (EMF) اور وولٹیج ڈراپس کا الجبرائی مجموعہ صفر ہوتا ہے (ΣV = 0)۔",
            definitionsUrdu = "• سیریز سرکٹ: ایسا سرکٹ جس میں کرنٹ کے گزرنے کا صرف ایک راستہ ہو۔\n" +
                "• پیرالل سرکٹ: ایسا سرکٹ جس میں کرنٹ کے گزرنے کے ایک سے زیادہ متوازی راستے ہوں۔\n" +
                "• نوڈ (Node): سرکٹ کا وہ نقطہ جہاں دو یا زیادہ شاخیں آپس میں ملتی ہیں۔",
            formulasText = "Series: R_total = R₁ + R₂ + R₃\nSeries Current: I = I₁ = I₂ = I₃\nParallel: 1/R_total = 1/R₁ + 1/R₂ + 1/R₃\nTwo Resistors Parallel: R_p = (R₁ × R₂) / (R₁ + R₂)\nKCL: ΣI_in = ΣI_out\nKVL: ΣE - Σ(I × R) = 0",
            numericalsText = "مثال: 12Ω اور 6Ω کی دو مزاحمتیں پیرالل میں جڑی ہیں اور ان کے ساتھ 4Ω کی مزاحمت سیریز میں لگی ہے۔ اگر سپلائی 24V ہو تو کل مزاحمت اور کل کرنٹ معلوم کریں۔\n" +
                "حل:\n" +
                "پیرالل حصہ: R_p = (12 × 6) / (12 + 6) = 72 / 18 = 4 Ω\n" +
                "کل مزاحمت: R_total = R_p + 4 = 4 + 4 = 8 Ω\n" +
                "کل کرنٹ: I = V / R_total = 24 / 8 = 3 A\n" +
                "جواب: کل مزاحمت = 8 اوہم، کل کرنٹ = 3 ایمپیئر",
            practicalDiagramType = "SERIES_PARALLEL",
            practicalExplanationUrdu = "گھریلو وائرنگ ہمیشہ پیرالل (Parallel) سرکٹ میں کی جاتی ہے تاکہ ہر آلے کو پورا 220V ملے اور ایک بلب خراب ہونے پر باقی آلات چلتے رہیں، جبکہ فیوز اور سوئچ ہمیشہ فیز تار کے ساتھ سیریز میں لگائے جاتے ہیں۔",
            summaryUrdu = "اس باب میں سیریز اور پیرالل سرکٹس کے فرق، کل مزاحمت نکالنے کے فارمولوں اور کرچوف کے قوانین کی عملی اہمیت بیان کی گئی ہے۔",
            notesUrdu = "پیرالل سرکٹ میں کل مزاحمت ہمیشہ سب سے چھوٹی مزاحمت سے بھی کم ہوتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y1_et115_3",
            subjectId = "sub_y1_et115",
            year = 1,
            chapterNumber = 3,
            titleUrdu = "الٹرنیٹنگ کرنٹ (AC) کے بنیادی اصول",
            titleEnglish = "AC Fundamentals & Sinusoidal Waveforms",
            explanationUrdu = "الٹرنیٹنگ کرنٹ (AC) وہ کرنٹ ہے جو وقت کے ساتھ مسلسل اپنی مقدار اور سمت تبدیل کرتا رہتا ہے۔ پاکستان میں گھریلو اور صنعتی اے سی سپلائی کی فریکوئنسی 50 ہرتز (50 Hz) ہے۔\n\n" +
                "1. سائیکل (Cycle): مثبت اور منفی نصف چکر کا ایک مکمل مجموعہ۔\n" +
                "2. فریکوئنسی (Frequency): ایک سیکنڈ میں مکمل ہونے والے سائیکلز کی تعداد (f = 1/T)۔\n" +
                "3. آر ایم ایس ویلیو (RMS Value): اے سی کی وہ مؤثر قدر جو اتنی ہی حرارت پیدا کرے جتنی مساوی ڈی سی کرنٹ پیدا کرتا ہے۔ عام وولٹ میٹر اور ایمیٹر ہمیشہ RMS قدر پڑھتے ہیں۔",
            definitionsUrdu = "• ٹائم پیریڈ (Time Period - T): ایک مکمل سائیکل طے کرنے میں لگنے والا وقت۔\n" +
                "• پیک ویلیو (Peak Value - Vm): سائیکل کے دوران وولٹیج یا کرنٹ کی زیادہ سے زیادہ قدر۔\n" +
                "• فارم فیکٹر (Form Factor): سائن ویو کے لیے RMS قدر اور اوسط قدر کی نسبت 1.11 ہوتی ہے۔",
            formulasText = "f = 1 / T   (Hz)\nV_rms = 0.707 × V_max = V_max / √2\nV_avg = 0.637 × V_max\nForm Factor = V_rms / V_avg = 1.11\nPeak Factor = V_max / V_rms = 1.414\nω = 2πf   (rad/sec)",
            numericalsText = "مثال: ایک اے سی سائن ویو وولٹیج کی پیک ویلیو 311V اور فریکوئنسی 50Hz ہے۔ اس کی RMS ویلیو اور ٹائم پیریڈ معلوم کریں۔\n" +
                "حل:\n" +
                "V_rms = 0.707 × V_max = 0.707 × 311 = 219.88 V ≈ 220 V\n" +
                "T = 1 / f = 1 / 50 = 0.02 s = 20 ms\n" +
                "جواب: RMS وولٹیج = 220 وولٹ، ٹائم پیریڈ = 20 ملی سیکنڈ",
            practicalDiagramType = "OHM_CIRCUIT",
            practicalExplanationUrdu = "اے سی سائن ویو کا مشاہدہ کیتھوڈ رے آسیلوسکوپ (CRO) پر کیا جاتا ہے جہاں عمودی محور وولٹیج اور افقی محور وقت کو ظاہر کرتا ہے۔",
            summaryUrdu = "اے سی ویو فارم کے پیرامیٹرز مثلاً فریکوئنسی، ٹائم پیریڈ، پیک اور آر ایم ایس ویلیوز برقی مشینوں کو سمجھنے کے لیے لازمی ہیں۔",
            notesUrdu = "گھریلو 220V سپلائی کی پیک ویلیو تقریباً 311V ہوتی ہے، اس لیے کیبل کی انسولیشن پیک وولٹیج کے مطابق رکھی جاتی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y1_et123_1",
            subjectId = "sub_y1_et123",
            year = 1,
            chapterNumber = 1,
            titleUrdu = "برقی حفاظت، ارتھنگ اور حفاظتی آلات",
            titleEnglish = "Electrical Safety, Earthing & Protective Devices",
            explanationUrdu = "برقی کام کے دوران انسانی جان اور آلات کی حفاظت اولین ترجیح ہے۔\n\n" +
                "ارتھنگ (Earthing): برقی آلات کے غیر کرنٹ بردار دھاتی حصوں کو کم مزاحمتی تار کے ذریعے زمین سے جوڑنے کے عمل کو ارتھنگ کہتے ہیں۔ اگر کسی فالٹ کی وجہ سے لائیو تار باڈی کو چھو جائے تو ارتھنگ کے ذریعے کرنٹ فوراً زمین میں چلا جاتا ہے اور فیوز یا ایم سی بی ٹرپ ہو جاتا ہے۔\n\n" +
                "حفاظتی آلات:\n" +
                "• فیوز (Fuse): کم پگھلاؤ والی دھات کا تار جو اوور کرنٹ پر پگھل کر سرکٹ منقطع کر دیتا ہے۔\n" +
                "• ایم سی بی (MCB - Miniature Circuit Breaker): خودکار سوئچ جو اوور لوڈ اور شارٹ سرکٹ دونوں سے حفاظت کرتا ہے۔\n" +
                "• آر سی سی بی / ای ایل سی بی (RCCB / ELCB): ارتھ لیکیج کرنٹ (عام طور پر 30mA) محسوس کرتے ہی فوراً سرکٹ بند کر کے انسانی جان بچاتا ہے۔",
            definitionsUrdu = "• ارتھنگ (Earthing): دھاتی باڈی کو زمین سے جوڑنا۔\n" +
                "• نیوٹرل (Neutral): کرنٹ کی واپسی کا راستہ جو ٹرانسفارمر کے سٹار پوائنٹ پر ارتھ ہوتا ہے۔\n" +
                "• ارتھ مزاحمت (Earth Resistance): گھریلو ارتھ کی مزاحمت عام طور پر 1 سے 5 اوہم سے کم ہونی چاہیے۔",
            formulasText = "E (Units / kWh) = (Power in Watts × Hours) / 1000\nEarth Resistance (I.E.E standard) < 1 Ω (Substation) & < 5 Ω (Domestic)",
            numericalsText = "مثال: ایک گھر میں 2000W کا ہیٹر روزانہ 3 گھنٹے چلتا ہے۔ 30 دنوں میں کتنے یونٹ (kWh) بجلی خرچ ہوگی؟\n" +
                "حل:\n" +
                "P = 2000 W = 2 kW\n" +
                "کل وقت = 3 × 30 = 90 گھنٹے\n" +
                "خرچ شدہ یونٹس = 2 × 90 = 180 kWh (یونٹس)",
            practicalDiagramType = "EARTHING_SYSTEM",
            practicalExplanationUrdu = "پلیٹ ارتھنگ (Plate Earthing) میں تانبے یا جی آئی کی پلیٹ زمین میں کم از کم 1.5 سے 3 میٹر گہرائی میں کوئلے اور نمک کی تہوں کے درمیان دبائی جاتی ہے اور نمی برقرار رکھنے کے لیے فنل پائپ لگایا جاتا ہے۔",
            summaryUrdu = "برقی جھٹکے سے بچاؤ کے لیے مناسب ارتھنگ، پی پی ای کٹ (ربڑ کے دستانے اور جوتے) اور ایم سی بی کا درست انتخاب انتہائی ضروری ہے۔",
            notesUrdu = "لائیو (Phase) تار کے لیے بھورا یا سرخ، نیوٹرل کے لیے نیلا یا کالا اور ارتھ کے لیے سبز/پیلا رنگ استعمال کیا جاتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        ChapterDoc(
            id = "ch_y1_math113_1",
            subjectId = "sub_y1_math113",
            year = 1,
            chapterNumber = 1,
            titleUrdu = "مثلثیات اور اے سی امپیڈینس ٹرائی اینگل",
            titleEnglish = "Trigonometry & AC Impedance Triangle",
            explanationUrdu = "الیکٹریکل انجینئرنگ میں اے سی سرکٹس کی مزاحمت، انڈکٹیو ری ایکٹینس (XL) اور امپیڈینس (Z) کو حل کرنے کے لیے قائمۃ الزاویہ مثلث (Right-Angled Triangle) اور فیثاغورث کا مسئلہ استعمال کیا جاتا ہے۔\n\n" +
                "امپیڈینس مثلث میں:\n" +
                "• قاعدہ (Base) = مزاحمت R\n" +
                "• عمود (Perpendicular) = ری ایکٹینس XL\n" +
                "• وتر (Hypotenuse) = امپیڈینس Z\n" +
                "• زاویہ φ = پاور فیکٹر اینگل",
            definitionsUrdu = "• پاور فیکٹر (Power Factor): حقیقی طاقت اور ظاہری طاقت کی نسبت یا cos φ۔\n" +
                "• امپیڈینس (Impedance - Z): اے سی سرکٹ میں کرنٹ کے بہاؤ میں کل رکاوٹ۔",
            formulasText = "Z = √(R² + X_L²)\ncos φ = R / Z   (Power Factor)\nsin φ = X_L / Z\ntan φ = X_L / R\nS (kVA) = √(P² + Q²)",
            numericalsText = "مثال: ایک آر ایل سیریز سرکٹ میں R = 6Ω اور XL = 8Ω ہے۔ سرکٹ کی امپیڈینس (Z) اور پاور فیکٹر (cos φ) معلوم کریں۔\n" +
                "حل:\n" +
                "Z = √(6² + 8²) = √(36 + 64) = √100 = 10 Ω\n" +
                "Power Factor = cos φ = R / Z = 6 / 10 = 0.6 (Lagging)",
            practicalDiagramType = "SERIES_PARALLEL",
            practicalExplanationUrdu = "امپیڈینس مثلث کی مدد سے کسی موٹر یا کوائل کا پاور فیکٹر آسانی سے معلوم کیا جا سکتا ہے۔",
            summaryUrdu = "مثلثی نسبتیں (sin, cos, tan) اے سی سرکٹس اور تھری فیز پاور کے حسابات کی بنیاد ہیں۔",
            notesUrdu = "یاد رکھیں: خالص مزاحمتی سرکٹ کا پاور فیکٹر 1 (Unity) ہوتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )

    val questions = listOf(
        QuestionDoc(
            id = "q_y1_1",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_1",
            year = 1,
            questionType = "SHORT",
            questionUrdu = "اوہم کا قانون (Ohm's Law) بیان کریں اور اس کی حدود لکھیں۔",
            answerUrdu = "اگر کسی موصل کا درجہ حرارت اور دیگر طبیعی حالات تبدیل نہ ہوں تو اس میں سے گزرنے والا کرنٹ اس کے سروں پر موجود وولٹیج کے راست متناسب ہوتا ہے: V = I × R۔\nحدود: یہ قانون غیر خطی اجزاء (جیسے ڈائیوڈ، تھرمسٹر، ویکیوم ٹیوب) اور متغیر درجہ حرارت پر لاگو نہیں ہوتا۔",
            important = true,
            frequentInPastPapers = true,
            marks = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y1_2",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_2",
            year = 1,
            questionType = "SHORT",
            questionUrdu = "کرچوف کا کرنٹ کا قانون (KCL) اور وولٹیج کا قانون (KVL) بیان کریں۔",
            answerUrdu = "KCL: کسی برقی جنکشن پر آنے والے کرنٹس کا مجموعہ جانے والے کرنٹس کے مجموعے کے برابر ہوتا ہے (ΣI = 0)۔\nKVL: کسی بھی بند برقی لوپ میں تمام برقی ذرائع (EMF) اور وولٹیج ڈراپس کا الجبرائی مجموعہ صفر ہوتا ہے (ΣV = 0)۔",
            important = true,
            frequentInPastPapers = true,
            marks = 2,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y1_3",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_2",
            year = 1,
            questionType = "LONG",
            questionUrdu = "سیریز اور پیرالل سرکٹس کا موازنہ کریں اور کل مزاحمت کے فارمولے اخذ کریں۔",
            answerUrdu = "سیریز سرکٹ میں:\n1. کرنٹ تمام مزاحمتوں میں برابر رہتا ہے (I = I₁ = I₂)۔\n2. وولٹیج تقسیم ہو جاتا ہے (V = V₁ + V₂)۔\n3. کل مزاحمت R_T = R₁ + R₂ + ... ہوتی ہے۔\n\nپیرالل سرکٹ میں:\n1. وولٹیج تمام شاخوں پر برابر رہتا ہے (V = V₁ = V₂)۔\n2. کرنٹ تقسیم ہو جاتا ہے (I = I₁ + I₂)۔\n3. کل مزاحمت کا فارمولا 1/R_T = 1/R₁ + 1/R₂ ہوتا ہے۔ گھریلو وائرنگ پیرالل میں کی جاتی ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 8,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y1_4",
            subjectId = "sub_y1_et123",
            chapterId = "ch_y1_et123_1",
            year = 1,
            questionType = "LONG",
            questionUrdu = "ارتھنگ (Earthing) سے کیا مراد ہے؟ اس کی ضرورت اور پلیٹ ارتھنگ کا طریقہ بیان کریں۔",
            answerUrdu = "برقی مشینوں اور آلات کے دھاتی ڈھانچوں کو موٹے کم مزاحمتی تار کے ذریعے زمین سے جوڑنے کو ارتھنگ کہتے ہیں۔\nضرورت: لیکیج کرنٹ کی صورت میں انسان کو برقی جھٹکے سے بچانا اور حفاظتی ریلے/ایم سی بی کو فوری ٹرپ کرانا۔\nپلیٹ ارتھنگ: 60cm × 60cm تانبے یا GI پلیٹ کو زمین میں 2-3 میٹر گہرا دبا کر اس کے گرد نمک اور کوئلے کی تہہ لگائی جاتی ہے اور پانی ڈالنے کے لیے پائپ لگایا جاتا ہے۔",
            important = true,
            frequentInPastPapers = true,
            marks = 8,
            published = true,
            authorId = "system_curriculum"
        ),
        QuestionDoc(
            id = "q_y1_5",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_1",
            year = 1,
            questionType = "NUMERICAL",
            questionUrdu = "ایک 220V سپلائی کے ساتھ 22Ω اور 22Ω کی دو مزاحمتیں پیرالل میں لگائی گئی ہیں۔ کل مزاحمت اور کل کرنٹ معلوم کریں۔",
            answerUrdu = "دیا گیا ہے: R₁ = 22 Ω, R₂ = 22 Ω, V = 220 V\n1. کل مزاحمت: R_p = (R₁ × R₂) / (R₁ + R₂) = (22 × 22) / 44 = 11 Ω\n2. کل کرنٹ: I = V / R_p = 220 / 11 = 20 A\nجواب: کل مزاحمت = 11 اوہم، کل کرنٹ = 20 ایمپیئر",
            important = true,
            frequentInPastPapers = false,
            marks = 4,
            published = true,
            authorId = "system_curriculum"
        )
    )

    val mcqs = listOf(
        McqDoc(
            id = "mcq_y1_1",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_1",
            year = 1,
            questionUrdu = "مزاحمت (Resistance) کی ایس آئی (SI) اکائی کیا ہے؟",
            options = listOf("وولٹ (Volt)", "ایمپیئر (Ampere)", "اوہم (Ohm)", "واٹ (Watt)"),
            correctIndex = 2,
            explanationUrdu = "مزاحمت کی بین الاقوامی اکائی اوہم (Ω) ہے، جبکہ وولٹ وولٹیج کی، ایمپیئر کرنٹ کی اور واٹ طاقت کی اکائی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_2",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_1",
            year = 1,
            questionUrdu = "اگر کسی سرکٹ میں وولٹیج 100V اور مزاحمت 25Ω ہو تو کرنٹ کتنا ہوگا؟",
            options = listOf("2 ایمپیئر", "4 ایمپیئر", "25 ایمپیئر", "0.25 ایمپیئر"),
            correctIndex = 1,
            explanationUrdu = "اوہم کے قانون کے مطابق I = V / R = 100 / 25 = 4 ایمپیئر۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_3",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_2",
            year = 1,
            questionUrdu = "کرچوف کا پہلا قانون (KCL) کس اصول کے تحفظ پر مبنی ہے؟",
            options = listOf("توانائی کا تحفظ", "چارج کا تحفظ", "ماس کا تحفظ", "مومینٹم کا تحفظ"),
            correctIndex = 1,
            explanationUrdu = "کرچوف کا کرنٹ کا قانون (KCL) برقی چارج کے تحفظ (Conservation of Charge) کے اصول پر مبنی ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_4",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_2",
            year = 1,
            questionUrdu = "10Ω کی دو مزاحمتیں پیرالل (Parallel) میں جڑی ہوں تو کل مزاحمت کتنی ہوگی؟",
            options = listOf("20 اوہم", "10 اوہم", "5 اوہم", "2 اوہم"),
            correctIndex = 2,
            explanationUrdu = "یکساں مزاحمتیں پیرالل میں ہوں تو R_p = R / n = 10 / 2 = 5 اوہم۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_5",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_3",
            year = 1,
            questionUrdu = "پاکستان میں گھریلو اے سی سپلائی کی معیاری فریکوئنسی کتنی ہے؟",
            options = listOf("60 ہرتز", "50 ہرتز", "100 ہرتز", "25 ہرتز"),
            correctIndex = 1,
            explanationUrdu = "پاکستان میں پاور گرڈ کی معیاری فریکوئنسی 50Hz اور سنگل فیز وولٹیج 220-230V ہے۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_6",
            subjectId = "sub_y1_et115",
            chapterId = "ch_y1_et115_3",
            year = 1,
            questionUrdu = "سائن ویو اے سی کے لیے فارم فیکٹر (Form Factor) کی قیمت کیا ہوتی ہے؟",
            options = listOf("1.414", "0.707", "1.11", "0.637"),
            correctIndex = 2,
            explanationUrdu = "فارم فیکٹر = V_rms / V_avg = 0.707 / 0.637 = 1.11۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_7",
            subjectId = "sub_y1_et123",
            chapterId = "ch_y1_et123_1",
            year = 1,
            questionUrdu = "گھریلو وائرنگ میں تمام بلب اور پنکھے کس ترتیب میں لگائے جاتے ہیں؟",
            options = listOf("سیریز میں", "پیرالل میں", "سیریز پیرالل میں", "ڈیلٹا میں"),
            correctIndex = 1,
            explanationUrdu = "ہر آلے کو پورا وولٹیج فراہم کرنے اور آزادانہ کنٹرول کے لیے گھریلو لوڈ ہمیشہ پیرالل میں لگائے جاتے ہیں۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_8",
            subjectId = "sub_y1_et123",
            chapterId = "ch_y1_et123_1",
            year = 1,
            questionUrdu = "1 کلو واٹ آور (1 kWh / 1 یونٹ) کتنے واٹ سیکنڈ (جول) کے برابر ہوتا ہے؟",
            options = listOf("3600 جول", "3.6 × 10⁶ جول", "1000 جول", "36000 جول"),
            correctIndex = 1,
            explanationUrdu = "1 kWh = 1000 W × 3600 s = 3,600,000 جول = 3.6 × 10⁶ جول۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_9",
            subjectId = "sub_y1_math113",
            chapterId = "ch_y1_math113_1",
            year = 1,
            questionUrdu = "اگر R = 3Ω اور XL = 4Ω ہو تو اے سی سرکٹ کی امپیڈینس (Z) کیا ہوگی؟",
            options = listOf("7 اوہم", "5 اوہم", "12 اوہم", "1 اوہم"),
            correctIndex = 1,
            explanationUrdu = "Z = √(R² + XL²) = √(3² + 4²) = √(9 + 16) = √25 = 5 اوہم۔",
            published = true,
            authorId = "system_curriculum"
        ),
        McqDoc(
            id = "mcq_y1_10",
            subjectId = "sub_y1_et123",
            chapterId = "ch_y1_et123_1",
            year = 1,
            questionUrdu = "فیوز کو ہمیشہ کس تار کے ساتھ لگایا جاتا ہے؟",
            options = listOf("ارتھ تار", "نیوٹرل تار", "لائیو (Phase) تار", "کسی کے بھی ساتھ"),
            correctIndex = 2,
            explanationUrdu = "حفاظتی اصول کے تحت فیوز اور سوئچ کو ہمیشہ لائیو (Phase) تار کے سیریز میں لگایا جاتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )

    val pastPapers = listOf(
        PastPaperDoc(
            id = "pp_y1_et115_2024",
            subjectId = "sub_y1_et115",
            subjectNameUrdu = "اصولِ برقیات (ET-115)",
            year = 1,
            examYear = 2024,
            sessionUrdu = "سالانہ امتحان",
            titleUrdu = "سابقہ پرچہ اصولِ برقیات (ET-115) — سالانہ 2024",
            questionsUrdu = "حصہ معروضی:\n1. مخصوص مزاحمت (Resistivity) کی اکائی کیا ہے؟\n2. آر ایم ایس (RMS) قدر سے کیا مراد ہے؟\n\nحصہ انشائیہ (مختصر سوالات):\n1. اوہم کا قانون بیان کریں اور ریاضیاتی شکل لکھیں۔\n2. کرچوف کے قوانین کی تعریف کریں۔\n3. سیریز اور پیرالل سرکٹ میں دو فرق لکھیں۔\n\nتفصیلی و حسابی سوالات:\n1. 10Ω، 20Ω اور 30Ω کی مزاحمتیں 120V کے ساتھ پیرالل میں جڑی ہیں۔ ہر شاخ کا کرنٹ اور کل طاقت معلوم کریں۔",
            solutionsUrdu = "معروضی جوابات:\n1. مخصوص مزاحمت کی اکائی اوہم-میٹر (Ω·m) ہے۔\n2. V_rms = 0.707 × V_max۔\n\nحسابی سوال کا حل:\nہر شاخ پر وولٹیج V = 120V یکساں ہے:\nI₁ = 120 / 10 = 12 A\nI₂ = 120 / 20 = 6 A\nI₃ = 120 / 30 = 4 A\nکل کرنٹ I = 12 + 6 + 4 = 22 A\nکل طاقت P = V × I = 120 × 22 = 2640 W (2.64 kW)",
            published = true,
            authorId = "system_curriculum"
        ),
        PastPaperDoc(
            id = "pp_y1_et123_2023",
            subjectId = "sub_y1_et123",
            subjectNameUrdu = "برقی وائرنگ (ET-123)",
            year = 1,
            examYear = 2023,
            sessionUrdu = "سالانہ امتحان",
            titleUrdu = "سابقہ پرچہ برقی وائرنگ اور عملی کام (ET-123) — 2023",
            questionsUrdu = "مختصر سوالات:\n1. MCB اور RCCB میں بنیادی فرق کیا ہے؟\n2. IEE قوانین کے مطابق لائٹ سرکٹ میں زیادہ سے زیادہ کتنے پوائنٹس ہوتے ہیں؟\n\nتفصیلی سوال:\n1. پلیٹ ارتھنگ کا خاکہ بنا کر مکمل طریقہ کار تحریر کریں۔\n2. کنڈوئٹ وائرنگ کے فوائد اور نقصانات بیان کریں۔",
            solutionsUrdu = "1. MCB اوور لوڈ اور شارٹ سرکٹ سے بچاتا ہے جبکہ RCCB ارتھ لیکیج کرنٹ پر ٹرپ ہو کر کرنٹ لگنے سے بچاتا ہے۔\n2. عام لائٹ اور فین سرکٹ میں زیادہ سے زیادہ 10 پوائنٹس یا 800W لوڈ رکھا جاتا ہے۔",
            published = true,
            authorId = "system_curriculum"
        )
    )
}
