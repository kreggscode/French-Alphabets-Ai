package com.kreggscode.frenchalphabets.data.repository

import com.kreggscode.frenchalphabets.data.local.FrenchAccentMarkDao
import com.kreggscode.frenchalphabets.data.local.FrenchLetterDao
import com.kreggscode.frenchalphabets.data.local.FrenchWordDao
import com.kreggscode.frenchalphabets.data.model.FrenchAccentMark
import com.kreggscode.frenchalphabets.data.model.FrenchLetter
import com.kreggscode.frenchalphabets.data.model.FrenchWord
import com.kreggscode.frenchalphabets.data.model.WordCategory
import kotlinx.coroutines.flow.Flow

class FrenchDataRepository(
    private val letterDao: FrenchLetterDao,
    private val accentMarkDao: FrenchAccentMarkDao,
    private val wordDao: FrenchWordDao
) {
    val allLetters: Flow<List<FrenchLetter>> = letterDao.getAllLetters()
    val allAccentMarks: Flow<List<FrenchAccentMark>> = accentMarkDao.getAllAccentMarks()
    val allWords: Flow<List<FrenchWord>> = wordDao.getAllWords()

    suspend fun getLetterByUppercase(letter: String) = letterDao.getLetterByUppercase(letter)
    suspend fun getAccentMarkByName(name: String) = accentMarkDao.getAccentMarkByName(name)
    
    fun getWordsByCategory(category: WordCategory) = wordDao.getWordsByCategory(category)
    fun searchWords(query: String) = wordDao.searchWords(query)

    suspend fun initializeData() {
        if (letterDao.getCount() == 0) {
            letterDao.insertAll(getInitialLetters())
        }
        if (accentMarkDao.getCount() == 0) {
            accentMarkDao.insertAll(getInitialAccentMarks())
        }
        if (wordDao.getCount() == 0) {
            wordDao.insertAll(getInitialWords())
        }
    }

    private fun getInitialLetters(): List<FrenchLetter> {
        return listOf(
            FrenchLetter("A", "a", "[a]", "ah as in father", 1, "Open vowel, can have accents: à, â"),
            FrenchLetter("B", "b", "[be]", "bay", 2, "Pronounced like English B"),
            FrenchLetter("C", "c", "[se]", "say", 3, "Can be hard [k] or soft [s], or with cedilla ç"),
            FrenchLetter("D", "d", "[de]", "day", 4, "Pronounced like English D"),
            FrenchLetter("E", "e", "[ə]", "uh (schwa)", 5, "Most accent variations: e, é, è, ê, ë"),
            FrenchLetter("F", "f", "[ɛf]", "eff", 6, "Pronounced like English F"),
            FrenchLetter("G", "g", "[ʒe]", "zhay", 7, "Can be hard [g] or soft [ʒ]"),
            FrenchLetter("H", "h", "[aʃ]", "ahsh", 8, "Silent in French"),
            FrenchLetter("I", "i", "[i]", "ee as in see", 9, "Can have accents: î, ï"),
            FrenchLetter("J", "j", "[ʒi]", "zhee", 10, "Like 's' in pleasure"),
            FrenchLetter("K", "k", "[ka]", "kah", 11, "Rare in French words"),
            FrenchLetter("L", "l", "[ɛl]", "ell", 12, "Pronounced like English L"),
            FrenchLetter("M", "m", "[ɛm]", "emm", 13, "Pronounced like English M"),
            FrenchLetter("N", "n", "[ɛn]", "enn", 14, "Pronounced like English N"),
            FrenchLetter("O", "o", "[o]", "oh", 15, "Can have accents: ô"),
            FrenchLetter("P", "p", "[pe]", "pay", 16, "Pronounced like English P"),
            FrenchLetter("Q", "q", "[ky]", "kew", 17, "Always followed by U"),
            FrenchLetter("R", "r", "[ɛʁ]", "air (guttural)", 18, "Guttural French R from back of throat"),
            FrenchLetter("S", "s", "[ɛs]", "ess", 19, "Can be [s] or [z] between vowels"),
            FrenchLetter("T", "t", "[te]", "tay", 20, "Pronounced like English T"),
            FrenchLetter("U", "u", "[y]", "ew (rounded)", 21, "Unique French sound, can have accents: ù, û, ü"),
            FrenchLetter("V", "v", "[ve]", "vay", 22, "Pronounced like English V"),
            FrenchLetter("W", "w", "[dublə ve]", "double-vay", 23, "Rare, called 'double V'"),
            FrenchLetter("X", "x", "[iks]", "eeks", 24, "Pronounced like English X"),
            FrenchLetter("Y", "y", "[igʁɛk]", "ee-grek", 25, "Called 'Greek i' (i grec)"),
            FrenchLetter("Z", "z", "[zɛd]", "zed", 26, "Pronounced like English Z")
        )
    }

    private fun getInitialAccentMarks(): List<FrenchAccentMark> {
        return listOf(
            FrenchAccentMark(
                name = "L'Accent Aigu",
                englishName = "Acute Accent",
                symbol = "´",
                vowels = "é",
                purpose = "Changes pronunciation of 'e' to [e] sound (like 'ay' in say)",
                affectsPronunciation = true,
                historicalContext = null,
                rules = "Only appears on the letter E. Makes it sound like 'ay' in English. Common in words like été, café, répéter.",
                commonMistakes = "Confusing é with è. Remember: é is sharper and higher pitched."
            ),
            FrenchAccentMark(
                name = "L'Accent Grave",
                englishName = "Grave Accent",
                symbol = "`",
                vowels = "è,à,ù",
                purpose = "On è: changes pronunciation to [ɛ] (open 'eh'). On à and ù: distinguishes homophones, no pronunciation change",
                affectsPronunciation = true,
                historicalContext = null,
                rules = "Appears on E, A, U. On è: sounds like 'e' in 'bed'. On à: distinguishes à (to/at) from a (has). On ù: distinguishes où (where) from ou (or).",
                commonMistakes = "Forgetting that à and ù don't change pronunciation, only meaning."
            ),
            FrenchAccentMark(
                name = "L'Accent Circonflexe",
                englishName = "Circumflex Accent",
                symbol = "^",
                vowels = "â,ê,î,ô,û",
                purpose = "Often indicates historical dropped 's', distinguishes homophones, sometimes changes pronunciation",
                affectsPronunciation = true,
                historicalContext = "Called the 'etymological tombstone' - marks where a letter (usually 's') used to be. Example: forêt was 'forest', hôpital was 'hospital'",
                rules = "Can appear on all 5 vowels. Often shows where 's' was dropped historically. Distinguishes homophones like dû/du, sûr/sur.",
                commonMistakes = "Not recognizing the historical 's' connection, which helps with spelling."
            ),
            FrenchAccentMark(
                name = "Le Tréma",
                englishName = "Trema/Diaeresis",
                symbol = "¨",
                vowels = "ë,ï,ü",
                purpose = "Indicates vowel is pronounced separately, not combined with previous vowel",
                affectsPronunciation = true,
                historicalContext = null,
                rules = "Appears on E, I, U. Separates vowel sounds. Example: Noël is 'no-el' not 'noel', naïve is 'na-eev' not 'naiv'.",
                commonMistakes = "Combining the vowels when they should be pronounced separately."
            ),
            FrenchAccentMark(
                name = "La Cédille",
                englishName = "Cedilla",
                symbol = "¸",
                vowels = "ç",
                purpose = "Makes 'c' soft [s] before a, o, u (normally would be hard [k])",
                affectsPronunciation = true,
                historicalContext = null,
                rules = "Only appears with C before a, o, u to make soft [s] sound. Never before e or i (already soft). Examples: français, garçon, leçon, ça.",
                commonMistakes = "Using ç before e or i (unnecessary), or forgetting it before a, o, u when needed."
            )
        )
    }

    private fun getInitialWords(): List<FrenchWord> {
        return listOf(
            // Accent examples
            FrenchWord(french = "été", ipa = "[ete]", english = "summer", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "étés", accentMarks = "é", category = WordCategory.NOUN, exampleSentenceFrench = "L'été est chaud", exampleSentenceEnglish = "Summer is hot", exampleSentenceIpa = "[lete ɛ ʃo]"),
            FrenchWord(french = "café", ipa = "[kafe]", english = "coffee", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "cafés", accentMarks = "é", category = WordCategory.FOOD, exampleSentenceFrench = "Je bois du café", exampleSentenceEnglish = "I drink coffee", exampleSentenceIpa = "[ʒə bwa dy kafe]"),
            FrenchWord(french = "père", ipa = "[pɛʁ]", english = "father", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "pères", accentMarks = "è", category = WordCategory.FAMILY, exampleSentenceFrench = "Mon père est gentil", exampleSentenceEnglish = "My father is kind", exampleSentenceIpa = "[mɔ̃ pɛʁ ɛ ʒɑ̃ti]"),
            FrenchWord(french = "mère", ipa = "[mɛʁ]", english = "mother", gender = com.kreggscode.frenchalphabets.data.model.Gender.FEMININE, plural = "mères", accentMarks = "è", category = WordCategory.FAMILY, exampleSentenceFrench = "Ma mère est belle", exampleSentenceEnglish = "My mother is beautiful", exampleSentenceIpa = "[ma mɛʁ ɛ bɛl]"),
            FrenchWord(french = "être", ipa = "[ɛtʁ]", english = "to be", gender = null, plural = null, accentMarks = "ê", category = WordCategory.VERB, exampleSentenceFrench = "Je suis content d'être ici", exampleSentenceEnglish = "I am happy to be here", exampleSentenceIpa = "[ʒə sɥi kɔ̃tɑ̃ dɛtʁ isi]"),
            FrenchWord(french = "tête", ipa = "[tɛt]", english = "head", gender = com.kreggscode.frenchalphabets.data.model.Gender.FEMININE, plural = "têtes", accentMarks = "ê", category = WordCategory.NOUN, exampleSentenceFrench = "J'ai mal à la tête", exampleSentenceEnglish = "I have a headache", exampleSentenceIpa = "[ʒɛ mal a la tɛt]"),
            FrenchWord(french = "français", ipa = "[fʁɑ̃sɛ]", english = "French", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "français", accentMarks = "ç", category = WordCategory.ADJECTIVE, exampleSentenceFrench = "Je parle français", exampleSentenceEnglish = "I speak French", exampleSentenceIpa = "[ʒə paʁl fʁɑ̃sɛ]"),
            FrenchWord(french = "garçon", ipa = "[ɡaʁsɔ̃]", english = "boy", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "garçons", accentMarks = "ç", category = WordCategory.NOUN, exampleSentenceFrench = "Le garçon joue", exampleSentenceEnglish = "The boy plays", exampleSentenceIpa = "[lə ɡaʁsɔ̃ ʒu]"),
            FrenchWord(french = "Noël", ipa = "[nɔɛl]", english = "Christmas", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "Noëls", accentMarks = "ë", category = WordCategory.NOUN, exampleSentenceFrench = "Joyeux Noël!", exampleSentenceEnglish = "Merry Christmas!", exampleSentenceIpa = "[ʒwajø nɔɛl]"),
            FrenchWord(french = "naïve", ipa = "[naiv]", english = "naive", gender = com.kreggscode.frenchalphabets.data.model.Gender.FEMININE, plural = "naïves", accentMarks = "ï", category = WordCategory.ADJECTIVE, exampleSentenceFrench = "Elle est naïve", exampleSentenceEnglish = "She is naive", exampleSentenceIpa = "[ɛl ɛ naiv]"),
            
            // Greetings
            FrenchWord(french = "Bonjour", ipa = "[bɔ̃ʒuʁ]", english = "Hello/Good day", gender = null, plural = null, accentMarks = "", category = WordCategory.GREETING, exampleSentenceFrench = "Bonjour, comment allez-vous?", exampleSentenceEnglish = "Hello, how are you?", exampleSentenceIpa = "[bɔ̃ʒuʁ kɔmɑ̃ ale vu]"),
            FrenchWord(french = "Bonsoir", ipa = "[bɔ̃swaʁ]", english = "Good evening", gender = null, plural = null, accentMarks = "", category = WordCategory.GREETING, exampleSentenceFrench = "Bonsoir madame", exampleSentenceEnglish = "Good evening madam", exampleSentenceIpa = "[bɔ̃swaʁ madam]"),
            FrenchWord(french = "Au revoir", ipa = "[o ʁəvwaʁ]", english = "Goodbye", gender = null, plural = null, accentMarks = "", category = WordCategory.GREETING, exampleSentenceFrench = "Au revoir et à bientôt", exampleSentenceEnglish = "Goodbye and see you soon", exampleSentenceIpa = "[o ʁəvwaʁ e a bjɛ̃to]"),
            FrenchWord(french = "Merci", ipa = "[mɛʁsi]", english = "Thank you", gender = null, plural = null, accentMarks = "", category = WordCategory.PHRASE, exampleSentenceFrench = "Merci beaucoup", exampleSentenceEnglish = "Thank you very much", exampleSentenceIpa = "[mɛʁsi boku]"),
            FrenchWord(french = "S'il vous plaît", ipa = "[sil vu plɛ]", english = "Please", gender = null, plural = null, accentMarks = "", category = WordCategory.PHRASE, exampleSentenceFrench = "Un café, s'il vous plaît", exampleSentenceEnglish = "A coffee, please", exampleSentenceIpa = "[œ̃ kafe sil vu plɛ]"),
            
            // Colors
            FrenchWord(french = "rouge", ipa = "[ʁuʒ]", english = "red", gender = null, plural = "rouges", accentMarks = "", category = WordCategory.COLOR, exampleSentenceFrench = "La pomme est rouge", exampleSentenceEnglish = "The apple is red", exampleSentenceIpa = "[la pɔm ɛ ʁuʒ]"),
            FrenchWord(french = "bleu", ipa = "[blø]", english = "blue", gender = null, plural = "bleus", accentMarks = "", category = WordCategory.COLOR, exampleSentenceFrench = "Le ciel est bleu", exampleSentenceEnglish = "The sky is blue", exampleSentenceIpa = "[lə sjɛl ɛ blø]"),
            FrenchWord(french = "blanc", ipa = "[blɑ̃]", english = "white", gender = null, plural = "blancs", accentMarks = "", category = WordCategory.COLOR, exampleSentenceFrench = "La neige est blanche", exampleSentenceEnglish = "The snow is white", exampleSentenceIpa = "[la nɛʒ ɛ blɑ̃ʃ]"),
            
            // Animals
            FrenchWord(french = "chat", ipa = "[ʃa]", english = "cat", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "chats", accentMarks = "", category = WordCategory.ANIMAL, exampleSentenceFrench = "Le chat dort", exampleSentenceEnglish = "The cat sleeps", exampleSentenceIpa = "[lə ʃa dɔʁ]"),
            FrenchWord(french = "chien", ipa = "[ʃjɛ̃]", english = "dog", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "chiens", accentMarks = "", category = WordCategory.ANIMAL, exampleSentenceFrench = "Le chien aboie", exampleSentenceEnglish = "The dog barks", exampleSentenceIpa = "[lə ʃjɛ̃ abwa]"),
            
            // Food
            FrenchWord(french = "pain", ipa = "[pɛ̃]", english = "bread", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "pains", accentMarks = "", category = WordCategory.FOOD, exampleSentenceFrench = "J'aime le pain", exampleSentenceEnglish = "I like bread", exampleSentenceIpa = "[ʒɛm lə pɛ̃]"),
            FrenchWord(french = "eau", ipa = "[o]", english = "water", gender = com.kreggscode.frenchalphabets.data.model.Gender.FEMININE, plural = "eaux", accentMarks = "", category = WordCategory.FOOD, exampleSentenceFrench = "Je bois de l'eau", exampleSentenceEnglish = "I drink water", exampleSentenceIpa = "[ʒə bwa də lo]"),
            FrenchWord(french = "fromage", ipa = "[fʁɔmaʒ]", english = "cheese", gender = com.kreggscode.frenchalphabets.data.model.Gender.MASCULINE, plural = "fromages", accentMarks = "", category = WordCategory.FOOD, exampleSentenceFrench = "Le fromage est délicieux", exampleSentenceEnglish = "The cheese is delicious", exampleSentenceIpa = "[lə fʁɔmaʒ ɛ delisjø]"),
            
            // Numbers
            FrenchWord(french = "un", ipa = "[œ̃]", english = "one", gender = null, plural = null, accentMarks = "", category = WordCategory.NUMBER, exampleSentenceFrench = "J'ai un chat", exampleSentenceEnglish = "I have one cat", exampleSentenceIpa = "[ʒe œ̃ ʃa]"),
            FrenchWord(french = "deux", ipa = "[dø]", english = "two", gender = null, plural = null, accentMarks = "", category = WordCategory.NUMBER, exampleSentenceFrench = "J'ai deux chiens", exampleSentenceEnglish = "I have two dogs", exampleSentenceIpa = "[ʒe dø ʃjɛ̃]"),
            FrenchWord(french = "trois", ipa = "[tʁwa]", english = "three", gender = null, plural = null, accentMarks = "", category = WordCategory.NUMBER, exampleSentenceFrench = "Il y a trois pommes", exampleSentenceEnglish = "There are three apples", exampleSentenceIpa = "[il i a tʁwa pɔm]")
        )
    }
}
