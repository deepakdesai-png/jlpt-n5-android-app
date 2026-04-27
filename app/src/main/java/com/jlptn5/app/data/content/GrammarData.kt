package com.jlptn5.app.data.content

import com.jlptn5.app.data.model.GrammarExample
import com.jlptn5.app.data.model.GrammarPoint

object GrammarData {
    val points: List<GrammarPoint> = listOf(
        GrammarPoint(
            1, "~は~です", "A is B",
            "The most basic sentence pattern. は (wa) marks the topic, です (desu) is the polite copula.",
            listOf(
                GrammarExample("わたしはがくせいです。", "Watashi wa gakusei desu.", "I am a student."),
                GrammarExample("これはほんです。", "Kore wa hon desu.", "This is a book."),
                GrammarExample("田中さんはにほんじんです。", "Tanaka-san wa nihonjin desu.", "Mr. Tanaka is Japanese.")
            )
        ),
        GrammarPoint(
            2, "~は~じゃないです", "A is not B",
            "Negative form of です. じゃないです or ではありません negates the copula.",
            listOf(
                GrammarExample("わたしはせんせいじゃないです。", "Watashi wa sensei ja nai desu.", "I am not a teacher."),
                GrammarExample("これはわたしのかばんじゃないです。", "Kore wa watashi no kaban ja nai desu.", "This is not my bag.")
            )
        ),
        GrammarPoint(
            3, "~を~ます", "Object + Verb (polite)",
            "を (wo) marks the direct object of an action verb. ~ます is the polite verb ending.",
            listOf(
                GrammarExample("ごはんをたべます。", "Gohan wo tabemasu.", "I eat rice/a meal."),
                GrammarExample("みずをのみます。", "Mizu wo nomimasu.", "I drink water."),
                GrammarExample("ほんをよみます。", "Hon wo yomimasu.", "I read a book.")
            )
        ),
        GrammarPoint(
            4, "~に いきます / きます", "Go/Come to ~",
            "に marks the destination when used with movement verbs like いきます and きます.",
            listOf(
                GrammarExample("がっこうにいきます。", "Gakkou ni ikimasu.", "I go to school."),
                GrammarExample("にほんにきました。", "Nihon ni kimashita.", "I came to Japan."),
                GrammarExample("ともだちのうちにいきます。", "Tomodachi no uchi ni ikimasu.", "I go to my friend's house.")
            )
        ),
        GrammarPoint(
            5, "~で~ます", "Do ~ at/by means of",
            "で marks the location of an action or the means/tool used.",
            listOf(
                GrammarExample("としょかんでべんきょうします。", "Toshokan de benkyou shimasu.", "I study at the library."),
                GrammarExample("でんしゃでいきます。", "Densha de ikimasu.", "I go by train."),
                GrammarExample("にほんごではなします。", "Nihongo de hanashimasu.", "I speak in Japanese.")
            )
        ),
        GrammarPoint(
            6, "~が あります / います", "There is/are ~",
            "あります for non-living things, います for living things. が marks the subject.",
            listOf(
                GrammarExample("つくえのうえにほんがあります。", "Tsukue no ue ni hon ga arimasu.", "There is a book on the desk."),
                GrammarExample("こうえんにこどもがいます。", "Kouen ni kodomo ga imasu.", "There are children in the park."),
                GrammarExample("じかんがありません。", "Jikan ga arimasen.", "There is no time.")
            )
        ),
        GrammarPoint(
            7, "~が すきです / きらいです", "Like / Dislike ~",
            "が marks the object of preference with すき (like) and きらい (dislike).",
            listOf(
                GrammarExample("すしがすきです。", "Sushi ga suki desu.", "I like sushi."),
                GrammarExample("にほんごがすきです。", "Nihongo ga suki desu.", "I like Japanese."),
                GrammarExample("なっとうがきらいです。", "Nattou ga kirai desu.", "I dislike natto.")
            )
        ),
        GrammarPoint(
            8, "~が じょうずです / へたです", "Good at / Bad at ~",
            "Express ability. じょうず means skillful, へた means unskillful.",
            listOf(
                GrammarExample("田中さんはえいごがじょうずです。", "Tanaka-san wa eigo ga jouzu desu.", "Mr. Tanaka is good at English."),
                GrammarExample("わたしはりょうりがへたです。", "Watashi wa ryouri ga heta desu.", "I am bad at cooking.")
            )
        ),
        GrammarPoint(
            9, "~から~まで", "From ~ to ~",
            "から marks a starting point, まで marks an ending point. Used for time and place.",
            listOf(
                GrammarExample("くじからごじまではたらきます。", "Kuji kara goji made hatarakimasu.", "I work from 9 to 5."),
                GrammarExample("うちからえきまであるきます。", "Uchi kara eki made arukimasu.", "I walk from home to the station.")
            )
        ),
        GrammarPoint(
            10, "~ましょう", "Let's ~",
            "Suggestion/invitation form. Replace ~ます with ~ましょう.",
            listOf(
                GrammarExample("いっしょにたべましょう。", "Issho ni tabemashou.", "Let's eat together."),
                GrammarExample("にほんごをべんきょうしましょう。", "Nihongo wo benkyou shimashou.", "Let's study Japanese.")
            )
        ),
        GrammarPoint(
            11, "~たいです", "Want to ~",
            "Express desire. Attach ~たい to the verb stem (ます form without ます).",
            listOf(
                GrammarExample("にほんにいきたいです。", "Nihon ni ikitai desu.", "I want to go to Japan."),
                GrammarExample("すしをたべたいです。", "Sushi wo tabetai desu.", "I want to eat sushi."),
                GrammarExample("にほんごをはなしたいです。", "Nihongo wo hanashitai desu.", "I want to speak Japanese.")
            )
        ),
        GrammarPoint(
            12, "~てください", "Please do ~",
            "Polite request form. Attach ください to the て-form of a verb.",
            listOf(
                GrammarExample("ここにすわってください。", "Koko ni suwatte kudasai.", "Please sit here."),
                GrammarExample("もういちどいってください。", "Mou ichido itte kudasai.", "Please say it one more time."),
                GrammarExample("にほんごではなしてください。", "Nihongo de hanashite kudasai.", "Please speak in Japanese.")
            )
        ),
        GrammarPoint(
            13, "~ています", "Is doing ~ / State",
            "Ongoing action or resulting state. て-form + います.",
            listOf(
                GrammarExample("いまべんきょうしています。", "Ima benkyou shiteimasu.", "I am studying now."),
                GrammarExample("とうきょうにすんでいます。", "Toukyou ni sundeimasu.", "I live in Tokyo."),
                GrammarExample("けっこんしています。", "Kekkon shiteimasu.", "I am married.")
            )
        ),
        GrammarPoint(
            14, "~てもいいですか", "May I ~?",
            "Asking permission. て-form + もいいですか.",
            listOf(
                GrammarExample("しゃしんをとってもいいですか。", "Shashin wo tottemo ii desu ka.", "May I take a photo?"),
                GrammarExample("ここにすわってもいいですか。", "Koko ni suwattemo ii desu ka.", "May I sit here?")
            )
        ),
        GrammarPoint(
            15, "~ないでください", "Please don't ~",
            "Negative request. ない-form + でください.",
            listOf(
                GrammarExample("ここでたばこをすわないでください。", "Koko de tabako wo suwanaide kudasai.", "Please don't smoke here."),
                GrammarExample("しんぱいしないでください。", "Shinpai shinaide kudasai.", "Please don't worry.")
            )
        ),
        GrammarPoint(
            16, "~ことができます", "Can do ~",
            "Express ability. Dictionary form + ことができます.",
            listOf(
                GrammarExample("にほんごをはなすことができます。", "Nihongo wo hanasu koto ga dekimasu.", "I can speak Japanese."),
                GrammarExample("かんじをよむことができます。", "Kanji wo yomu koto ga dekimasu.", "I can read kanji.")
            )
        ),
        GrammarPoint(
            17, "~たことがあります", "Have done ~ (experience)",
            "Express past experience. た-form + ことがあります.",
            listOf(
                GrammarExample("にほんにいったことがあります。", "Nihon ni itta koto ga arimasu.", "I have been to Japan."),
                GrammarExample("すしをたべたことがあります。", "Sushi wo tabeta koto ga arimasu.", "I have eaten sushi.")
            )
        ),
        GrammarPoint(
            18, "~とおもいます", "I think ~",
            "Express opinion. Plain form + とおもいます.",
            listOf(
                GrammarExample("あしたはあめだとおもいます。", "Ashita wa ame da to omoimasu.", "I think it will rain tomorrow."),
                GrammarExample("にほんごはおもしろいとおもいます。", "Nihongo wa omoshiroi to omoimasu.", "I think Japanese is interesting.")
            )
        ),
        GrammarPoint(
            19, "Adj + くないです / じゃないです", "Negative adjectives",
            "い-adjectives: remove い, add くない. な-adjectives: add じゃない.",
            listOf(
                GrammarExample("このりょうりはおいしくないです。", "Kono ryouri wa oishikunai desu.", "This food is not delicious."),
                GrammarExample("あのへやはしずかじゃないです。", "Ano heya wa shizuka ja nai desu.", "That room is not quiet.")
            )
        ),
        GrammarPoint(
            20, "~のが すきです", "Like doing ~",
            "Express liking an activity. Dictionary form + のがすきです.",
            listOf(
                GrammarExample("ほんをよむのがすきです。", "Hon wo yomu no ga suki desu.", "I like reading books."),
                GrammarExample("おんがくをきくのがすきです。", "Ongaku wo kiku no ga suki desu.", "I like listening to music.")
            )
        )
    )
}
