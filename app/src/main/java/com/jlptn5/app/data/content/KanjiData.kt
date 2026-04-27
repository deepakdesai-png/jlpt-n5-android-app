package com.jlptn5.app.data.content

import com.jlptn5.app.data.model.KanjiCharacter

object KanjiData {
    val characters: List<KanjiCharacter> = listOf(
        // Numbers
        KanjiCharacter(1, "一", "イチ", "ひと(つ)", "One", 1, listOf("一つ (ひとつ) - one thing", "一人 (ひとり) - one person")),
        KanjiCharacter(2, "二", "ニ", "ふた(つ)", "Two", 2, listOf("二つ (ふたつ) - two things", "二人 (ふたり) - two people")),
        KanjiCharacter(3, "三", "サン", "みっ(つ)", "Three", 3, listOf("三つ (みっつ) - three things", "三月 (さんがつ) - March")),
        KanjiCharacter(4, "四", "シ", "よっ(つ)、よん", "Four", 5, listOf("四つ (よっつ) - four things", "四月 (しがつ) - April")),
        KanjiCharacter(5, "五", "ゴ", "いつ(つ)", "Five", 4, listOf("五つ (いつつ) - five things", "五月 (ごがつ) - May")),
        KanjiCharacter(6, "六", "ロク", "むっ(つ)", "Six", 4, listOf("六つ (むっつ) - six things", "六月 (ろくがつ) - June")),
        KanjiCharacter(7, "七", "シチ", "なな(つ)", "Seven", 2, listOf("七つ (ななつ) - seven things", "七月 (しちがつ) - July")),
        KanjiCharacter(8, "八", "ハチ", "やっ(つ)", "Eight", 2, listOf("八つ (やっつ) - eight things", "八月 (はちがつ) - August")),
        KanjiCharacter(9, "九", "キュウ、ク", "ここの(つ)", "Nine", 2, listOf("九つ (ここのつ) - nine things", "九月 (くがつ) - September")),
        KanjiCharacter(10, "十", "ジュウ", "とお", "Ten", 2, listOf("十 (じゅう) - ten", "十月 (じゅうがつ) - October")),
        KanjiCharacter(11, "百", "ヒャク", "", "Hundred", 6, listOf("百 (ひゃく) - hundred", "三百 (さんびゃく) - three hundred")),
        KanjiCharacter(12, "千", "セン", "ち", "Thousand", 3, listOf("千 (せん) - thousand", "三千 (さんぜん) - three thousand")),
        KanjiCharacter(13, "万", "マン", "", "Ten thousand", 3, listOf("一万 (いちまん) - ten thousand")),

        // Time
        KanjiCharacter(14, "日", "ニチ、ジツ", "ひ、か", "Day / Sun", 4, listOf("日曜日 (にちようび) - Sunday", "毎日 (まいにち) - every day")),
        KanjiCharacter(15, "月", "ゲツ、ガツ", "つき", "Month / Moon", 4, listOf("月曜日 (げつようび) - Monday", "一月 (いちがつ) - January")),
        KanjiCharacter(16, "火", "カ", "ひ", "Fire", 4, listOf("火曜日 (かようび) - Tuesday")),
        KanjiCharacter(17, "水", "スイ", "みず", "Water", 4, listOf("水曜日 (すいようび) - Wednesday", "水 (みず) - water")),
        KanjiCharacter(18, "木", "モク、ボク", "き", "Tree / Wood", 4, listOf("木曜日 (もくようび) - Thursday", "木 (き) - tree")),
        KanjiCharacter(19, "金", "キン、コン", "かね", "Gold / Money", 8, listOf("金曜日 (きんようび) - Friday", "お金 (おかね) - money")),
        KanjiCharacter(20, "土", "ド、ト", "つち", "Earth / Soil", 3, listOf("土曜日 (どようび) - Saturday")),
        KanjiCharacter(21, "年", "ネン", "とし", "Year", 6, listOf("今年 (ことし) - this year", "去年 (きょねん) - last year")),
        KanjiCharacter(22, "時", "ジ", "とき", "Time / Hour", 10, listOf("時間 (じかん) - time", "一時 (いちじ) - one o'clock")),
        KanjiCharacter(23, "分", "ブン、フン", "わ(かる)", "Minute / Part", 4, listOf("十分 (じゅっぷん) - ten minutes", "分かる (わかる) - to understand")),
        KanjiCharacter(24, "半", "ハン", "なか(ば)", "Half", 5, listOf("半分 (はんぶん) - half", "三時半 (さんじはん) - 3:30")),
        KanjiCharacter(25, "今", "コン、キン", "いま", "Now / Present", 4, listOf("今日 (きょう) - today", "今 (いま) - now")),
        KanjiCharacter(26, "先", "セン", "さき", "Previous / Ahead", 6, listOf("先生 (せんせい) - teacher", "先週 (せんしゅう) - last week")),
        KanjiCharacter(27, "後", "ゴ、コウ", "あと、うし(ろ)", "After / Behind", 9, listOf("午後 (ごご) - afternoon", "後ろ (うしろ) - behind")),
        KanjiCharacter(28, "午", "ゴ", "", "Noon", 4, listOf("午前 (ごぜん) - morning/AM", "午後 (ごご) - afternoon/PM")),
        KanjiCharacter(29, "前", "ゼン", "まえ", "Before / Front", 9, listOf("午前 (ごぜん) - morning/AM", "前 (まえ) - in front of")),
        KanjiCharacter(30, "週", "シュウ", "", "Week", 11, listOf("今週 (こんしゅう) - this week", "毎週 (まいしゅう) - every week")),
        KanjiCharacter(31, "毎", "マイ", "", "Every", 6, listOf("毎日 (まいにち) - every day", "毎朝 (まいあさ) - every morning")),

        // People
        KanjiCharacter(32, "人", "ジン、ニン", "ひと", "Person", 2, listOf("日本人 (にほんじん) - Japanese person", "一人 (ひとり) - one person")),
        KanjiCharacter(33, "子", "シ、ス", "こ", "Child", 3, listOf("子供 (こども) - child", "女の子 (おんなのこ) - girl")),
        KanjiCharacter(34, "女", "ジョ", "おんな", "Woman", 3, listOf("女の人 (おんなのひと) - woman", "女子 (じょし) - girl/woman")),
        KanjiCharacter(35, "男", "ダン", "おとこ", "Man", 7, listOf("男の人 (おとこのひと) - man", "男子 (だんし) - boy/man")),
        KanjiCharacter(36, "父", "フ", "ちち", "Father", 4, listOf("お父さん (おとうさん) - father (polite)", "父 (ちち) - my father")),
        KanjiCharacter(37, "母", "ボ", "はは", "Mother", 5, listOf("お母さん (おかあさん) - mother (polite)", "母 (はは) - my mother")),
        KanjiCharacter(38, "友", "ユウ", "とも", "Friend", 4, listOf("友達 (ともだち) - friend", "友人 (ゆうじん) - friend (formal)")),
        KanjiCharacter(39, "学", "ガク", "まな(ぶ)", "Study / Learn", 8, listOf("学生 (がくせい) - student", "学校 (がっこう) - school")),
        KanjiCharacter(40, "生", "セイ、ショウ", "い(きる)、う(まれる)", "Life / Birth", 5, listOf("学生 (がくせい) - student", "先生 (せんせい) - teacher")),

        // Nature
        KanjiCharacter(41, "山", "サン、ザン", "やま", "Mountain", 3, listOf("山 (やま) - mountain", "富士山 (ふじさん) - Mt. Fuji")),
        KanjiCharacter(42, "川", "セン", "かわ", "River", 3, listOf("川 (かわ) - river")),
        KanjiCharacter(43, "花", "カ", "はな", "Flower", 7, listOf("花 (はな) - flower", "花見 (はなみ) - flower viewing")),
        KanjiCharacter(44, "天", "テン", "あま、あめ", "Heaven / Sky", 4, listOf("天気 (てんき) - weather")),
        KanjiCharacter(45, "気", "キ、ケ", "", "Spirit / Energy", 6, listOf("天気 (てんき) - weather", "元気 (げんき) - healthy")),
        KanjiCharacter(46, "雨", "ウ", "あめ", "Rain", 8, listOf("雨 (あめ) - rain", "大雨 (おおあめ) - heavy rain")),
        KanjiCharacter(47, "空", "クウ", "そら、あ(く)", "Sky / Empty", 8, listOf("空 (そら) - sky")),

        // Actions
        KanjiCharacter(48, "見", "ケン", "み(る)", "See / Look", 7, listOf("見る (みる) - to see", "花見 (はなみ) - flower viewing")),
        KanjiCharacter(49, "聞", "ブン、モン", "き(く)", "Hear / Listen", 14, listOf("聞く (きく) - to listen", "新聞 (しんぶん) - newspaper")),
        KanjiCharacter(50, "読", "ドク、トク", "よ(む)", "Read", 14, listOf("読む (よむ) - to read", "読書 (どくしょ) - reading")),
        KanjiCharacter(51, "書", "ショ", "か(く)", "Write", 10, listOf("書く (かく) - to write", "辞書 (じしょ) - dictionary")),
        KanjiCharacter(52, "話", "ワ", "はな(す)、はなし", "Talk / Story", 13, listOf("話す (はなす) - to speak", "電話 (でんわ) - telephone")),
        KanjiCharacter(53, "食", "ショク", "た(べる)", "Eat / Food", 9, listOf("食べる (たべる) - to eat", "食事 (しょくじ) - meal")),
        KanjiCharacter(54, "飲", "イン", "の(む)", "Drink", 12, listOf("飲む (のむ) - to drink", "飲み物 (のみもの) - beverage")),
        KanjiCharacter(55, "行", "コウ、ギョウ", "い(く)", "Go", 6, listOf("行く (いく) - to go", "旅行 (りょこう) - travel")),
        KanjiCharacter(56, "来", "ライ", "く(る)", "Come", 7, listOf("来る (くる) - to come", "来年 (らいねん) - next year")),
        KanjiCharacter(57, "入", "ニュウ", "い(る)、はい(る)", "Enter", 2, listOf("入る (はいる) - to enter", "入口 (いりぐち) - entrance")),
        KanjiCharacter(58, "出", "シュツ", "で(る)、だ(す)", "Exit / Go out", 5, listOf("出る (でる) - to go out", "出口 (でぐち) - exit")),
        KanjiCharacter(59, "立", "リツ", "た(つ)", "Stand", 5, listOf("立つ (たつ) - to stand")),
        KanjiCharacter(60, "休", "キュウ", "やす(む)", "Rest", 6, listOf("休む (やすむ) - to rest", "休み (やすみ) - holiday")),
        KanjiCharacter(61, "買", "バイ", "か(う)", "Buy", 12, listOf("買う (かう) - to buy", "買い物 (かいもの) - shopping")),

        // Directions & Position
        KanjiCharacter(62, "上", "ジョウ", "うえ、あ(がる)", "Above / Up", 3, listOf("上 (うえ) - above", "上手 (じょうず) - skillful")),
        KanjiCharacter(63, "下", "カ、ゲ", "した、さ(がる)", "Below / Down", 3, listOf("下 (した) - below", "下手 (へた) - unskillful")),
        KanjiCharacter(64, "中", "チュウ", "なか", "Inside / Middle", 4, listOf("中 (なか) - inside", "中国 (ちゅうごく) - China")),
        KanjiCharacter(65, "外", "ガイ、ゲ", "そと、ほか", "Outside", 5, listOf("外 (そと) - outside", "外国 (がいこく) - foreign country")),
        KanjiCharacter(66, "左", "サ", "ひだり", "Left", 5, listOf("左 (ひだり) - left")),
        KanjiCharacter(67, "右", "ウ、ユウ", "みぎ", "Right", 5, listOf("右 (みぎ) - right")),
        KanjiCharacter(68, "北", "ホク", "きた", "North", 5, listOf("北 (きた) - north")),
        KanjiCharacter(69, "南", "ナン", "みなみ", "South", 9, listOf("南 (みなみ) - south")),
        KanjiCharacter(70, "東", "トウ", "ひがし", "East", 8, listOf("東京 (とうきょう) - Tokyo")),
        KanjiCharacter(71, "西", "セイ、サイ", "にし", "West", 6, listOf("西 (にし) - west")),

        // Size & Amount
        KanjiCharacter(72, "大", "ダイ、タイ", "おお(きい)", "Big", 3, listOf("大きい (おおきい) - big", "大学 (だいがく) - university")),
        KanjiCharacter(73, "小", "ショウ", "ちい(さい)、こ", "Small", 3, listOf("小さい (ちいさい) - small", "小学校 (しょうがっこう) - elementary school")),
        KanjiCharacter(74, "高", "コウ", "たか(い)", "High / Expensive", 10, listOf("高い (たかい) - expensive/tall", "高校 (こうこう) - high school")),
        KanjiCharacter(75, "安", "アン", "やす(い)", "Cheap / Peaceful", 6, listOf("安い (やすい) - cheap")),
        KanjiCharacter(76, "長", "チョウ", "なが(い)", "Long", 8, listOf("長い (ながい) - long")),
        KanjiCharacter(77, "多", "タ", "おお(い)", "Many / Much", 6, listOf("多い (おおい) - many")),
        KanjiCharacter(78, "少", "ショウ", "すく(ない)、すこ(し)", "Few / Little", 4, listOf("少ない (すくない) - few", "少し (すこし) - a little")),
        KanjiCharacter(79, "新", "シン", "あたら(しい)", "New", 13, listOf("新しい (あたらしい) - new", "新聞 (しんぶん) - newspaper")),
        KanjiCharacter(80, "古", "コ", "ふる(い)", "Old", 5, listOf("古い (ふるい) - old")),

        // Places & Things
        KanjiCharacter(81, "国", "コク", "くに", "Country", 8, listOf("国 (くに) - country", "外国 (がいこく) - foreign country")),
        KanjiCharacter(82, "校", "コウ", "", "School", 10, listOf("学校 (がっこう) - school", "高校 (こうこう) - high school")),
        KanjiCharacter(83, "店", "テン", "みせ", "Shop / Store", 8, listOf("店 (みせ) - shop", "喫茶店 (きっさてん) - cafe")),
        KanjiCharacter(84, "道", "ドウ", "みち", "Road / Way", 12, listOf("道 (みち) - road")),
        KanjiCharacter(85, "車", "シャ", "くるま", "Car", 7, listOf("車 (くるま) - car", "電車 (でんしゃ) - train")),
        KanjiCharacter(86, "電", "デン", "", "Electricity", 13, listOf("電話 (でんわ) - telephone", "電車 (でんしゃ) - train")),
        KanjiCharacter(87, "本", "ホン", "もと", "Book / Origin", 5, listOf("本 (ほん) - book", "日本 (にほん) - Japan")),

        // Colors & Misc
        KanjiCharacter(88, "白", "ハク、ビャク", "しろ(い)", "White", 5, listOf("白い (しろい) - white")),
        KanjiCharacter(89, "語", "ゴ", "かた(る)", "Language / Word", 14, listOf("日本語 (にほんご) - Japanese language", "英語 (えいご) - English")),
        KanjiCharacter(90, "何", "カ", "なに、なん", "What", 7, listOf("何 (なに) - what", "何時 (なんじ) - what time")),
        KanjiCharacter(91, "円", "エン", "まる(い)", "Circle / Yen", 4, listOf("百円 (ひゃくえん) - 100 yen")),
        KanjiCharacter(92, "名", "メイ、ミョウ", "な", "Name", 6, listOf("名前 (なまえ) - name")),
        KanjiCharacter(93, "手", "シュ", "て", "Hand", 4, listOf("手 (て) - hand", "上手 (じょうず) - skillful")),
        KanjiCharacter(94, "足", "ソク", "あし、た(りる)", "Foot / Leg", 7, listOf("足 (あし) - foot/leg")),
        KanjiCharacter(95, "口", "コウ、ク", "くち", "Mouth", 3, listOf("口 (くち) - mouth", "入口 (いりぐち) - entrance")),
        KanjiCharacter(96, "目", "モク", "め", "Eye", 5, listOf("目 (め) - eye")),
        KanjiCharacter(97, "耳", "ジ", "みみ", "Ear", 6, listOf("耳 (みみ) - ear")),
        KanjiCharacter(98, "間", "カン、ケン", "あいだ、ま", "Between / Interval", 12, listOf("時間 (じかん) - time", "間 (あいだ) - between")),
        KanjiCharacter(99, "会", "カイ", "あ(う)", "Meet", 6, listOf("会う (あう) - to meet", "会社 (かいしゃ) - company")),
        KanjiCharacter(100, "社", "シャ", "やしろ", "Company / Shrine", 7, listOf("会社 (かいしゃ) - company", "社会 (しゃかい) - society"))
    )
}
