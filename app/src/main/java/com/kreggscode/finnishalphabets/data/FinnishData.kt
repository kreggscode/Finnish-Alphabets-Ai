package com.kreggscode.finnishalphabets.data

data class FinnishLetter(
    val letter: String,
    val name: String,
    val pronunciation: String,
    val example: String,
    val exampleTranslation: String
)

data class FinnishWord(
    val finnish: String,
    val english: String,
    val pronunciation: String,
    val category: String
)

data class CultureItem(
    val title: String,
    val description: String,
    val category: String // History, Cuisine, Grammar, Traditions
)

object FinnishAlphabetData {
    val letters = listOf(
        FinnishLetter("A", "aa", "ah", "auto", "car"),
        FinnishLetter("B", "bee", "beh", "bussi", "bus"),
        FinnishLetter("C", "see", "seh", "celsius", "celsius"),
        FinnishLetter("D", "dee", "deh", "radio", "radio"),
        FinnishLetter("E", "ee", "eh", "elefantti", "elephant"),
        FinnishLetter("F", "äf", "ef", "filmi", "film"),
        FinnishLetter("G", "gee", "geh", "grilli", "grill"),
        FinnishLetter("H", "hoo", "hah", "hevonen", "horse"),
        FinnishLetter("I", "ii", "ee", "ilma", "air"),
        FinnishLetter("J", "jii", "yeh", "jää", "ice"),
        FinnishLetter("K", "koo", "kah", "kissa", "cat"),
        FinnishLetter("L", "äl", "el", "lammas", "sheep"),
        FinnishLetter("M", "äm", "em", "maa", "earth"),
        FinnishLetter("N", "än", "en", "nainen", "woman"),
        FinnishLetter("O", "oo", "oh", "omena", "apple"),
        FinnishLetter("P", "pee", "peh", "puu", "tree"),
        FinnishLetter("Q", "kuu", "koo", "Qatar", "Qatar"),
        FinnishLetter("R", "är", "er", "raha", "money"),
        FinnishLetter("S", "äs", "es", "susi", "wolf"),
        FinnishLetter("T", "tee", "teh", "talo", "house"),
        FinnishLetter("U", "uu", "oo", "uusi", "new"),
        FinnishLetter("V", "vee", "veh", "vesi", "water"),
        FinnishLetter("W", "kaksois-vee", "double-veh", "wifi", "wifi"),
        FinnishLetter("X", "äks", "eks", "taxi", "taxi"),
        FinnishLetter("Y", "yy", "ew", "yö", "night"),
        FinnishLetter("Z", "tset", "tset", "pizza", "pizza"),
        FinnishLetter("Å", "ruotsalainen oo", "swedish oh", "Åland", "Åland"),
        FinnishLetter("Ä", "ää", "ah (front)", "äiti", "mother"),
        FinnishLetter("Ö", "öö", "uh (rounded)", "öljy", "oil")
    )
    
    val commonWords = listOf(
        FinnishWord("Hei", "Hello", "hay", "Greetings"),
        FinnishWord("Kiitos", "Thank you", "kee-tos", "Greetings"),
        FinnishWord("Anteeksi", "Sorry/Excuse me", "ahn-tek-si", "Greetings"),
        FinnishWord("Kyllä", "Yes", "kewl-lah", "Basic"),
        FinnishWord("Ei", "No", "ay", "Basic"),
        FinnishWord("Hyvää päivää", "Good day", "hew-vah pai-vah", "Greetings"),
        FinnishWord("Näkemiin", "Goodbye", "nah-ke-meen", "Greetings"),
        FinnishWord("Vesi", "Water", "veh-si", "Food"),
        FinnishWord("Kahvi", "Coffee", "kah-vi", "Food"),
        FinnishWord("Ruoka", "Food", "roo-ka", "Food"),
        FinnishWord("Koira", "Dog", "koy-ra", "Animals"),
        FinnishWord("Kissa", "Cat", "kis-sa", "Animals"),
        FinnishWord("Talo", "House", "tah-lo", "Places"),
        FinnishWord("Kauppa", "Store", "kaup-pa", "Places"),
        FinnishWord("Koulu", "School", "ko-loo", "Places"),
        FinnishWord("Yksi", "One", "ewk-si", "Numbers"),
        FinnishWord("Kaksi", "Two", "kahk-si", "Numbers"),
        FinnishWord("Kolme", "Three", "kol-meh", "Numbers"),
        FinnishWord("Neljä", "Four", "nel-yah", "Numbers"),
        FinnishWord("Viisi", "Five", "vee-si", "Numbers"),
        FinnishWord("Sininen", "Blue", "si-ni-nen", "Colors"),
        FinnishWord("Punainen", "Red", "poo-nai-nen", "Colors"),
        FinnishWord("Vihreä", "Green", "vih-reh-ah", "Colors"),
        FinnishWord("Keltainen", "Yellow", "kel-tai-nen", "Colors"),
        FinnishWord("Musta", "Black", "mus-ta", "Colors"),
        FinnishWord("Valkoinen", "White", "val-koi-nen", "Colors"),
        FinnishWord("Minä rakastan sinua", "I love you", "mi-nah rah-kas-tan si-noo-ah", "Phrases"),
        FinnishWord("Puhutko englantia?", "Do you speak English?", "poo-hoot-ko eng-lan-tia", "Phrases"),
        FinnishWord("Paljonko tämä maksaa?", "How much does this cost?", "pal-yon-ko tah-mah mak-saa", "Phrases"),
        FinnishWord("Missä on vessa?", "Where is the bathroom?", "mis-sah on ves-sa", "Phrases")
    )
    
    val cultureItems = listOf(
        CultureItem(
            "Sauna Culture",
            "Finland has over 3 million saunas for a population of 5.5 million. Sauna is an integral part of Finnish culture and is used for relaxation, socializing, and even business meetings. The word 'sauna' is one of the few Finnish words adopted into English.",
            "Traditions"
        ),
        CultureItem(
            "Independence Day",
            "Finland gained independence from Russia on December 6, 1917. Independence Day is celebrated with formal receptions, concerts, and the lighting of two candles in every window.",
            "History"
        ),
        CultureItem(
            "Kalevala Epic",
            "The Kalevala is Finland's national epic, compiled by Elias Lönnrot in the 19th century from Finnish oral folklore. It has 50 runos (cantos) and over 22,000 verses, influencing Finnish identity and inspiring artists worldwide, including J.R.R. Tolkien.",
            "History"
        ),
        CultureItem(
            "Karjalanpiirakka",
            "Karelian pasties are traditional Finnish pastries made from rye crust filled with rice porridge. They're typically served with egg butter (munavoi) and are a staple of Finnish breakfast and coffee tables.",
            "Cuisine"
        ),
        CultureItem(
            "Korvapuusti",
            "Finnish cinnamon buns are a beloved treat, often enjoyed with coffee. The name literally means 'slap on the ear' due to their shape. Finland has one of the highest coffee consumption rates in the world.",
            "Cuisine"
        ),
        CultureItem(
            "Midsummer Festival",
            "Juhannus (Midsummer) is one of Finland's most important holidays, celebrated around June 21. Finns traditionally head to summer cottages, light bonfires, and celebrate the midnight sun with family and friends.",
            "Traditions"
        ),
        CultureItem(
            "15 Grammatical Cases",
            "Finnish has 15 grammatical cases, making it one of the most complex languages to learn. These cases replace many prepositions used in English. For example: 'talossa' (in the house), 'talosta' (from the house), 'taloon' (to the house).",
            "Grammar"
        ),
        CultureItem(
            "No Articles",
            "Finnish doesn't have articles like 'a', 'an', or 'the'. Context determines whether something is definite or indefinite. For example, 'koira' can mean 'a dog', 'the dog', or just 'dog' depending on the sentence.",
            "Grammar"
        ),
        CultureItem(
            "Vowel Harmony",
            "Finnish follows vowel harmony rules where front vowels (ä, ö, y) and back vowels (a, o, u) don't mix in the same word. This affects suffixes and makes Finnish sound melodious.",
            "Grammar"
        ),
        CultureItem(
            "Sisu Spirit",
            "Sisu is a Finnish concept describing extraordinary determination, courage, and resilience in the face of adversity. It's a core part of Finnish national character and has no direct English translation.",
            "Traditions"
        ),
        CultureItem(
            "Salmiakki",
            "Salmiakki (salty licorice) is a uniquely Finnish candy flavored with ammonium chloride. It's an acquired taste that Finns love, available in various forms from candy to ice cream to vodka.",
            "Cuisine"
        ),
        CultureItem(
            "Midnight Sun & Polar Night",
            "In northern Finland (Lapland), the sun doesn't set for about 70 days in summer (midnight sun) and doesn't rise for about 50 days in winter (polar night/kaamos). This dramatically affects Finnish culture and lifestyle.",
            "History"
        )
    )
}
