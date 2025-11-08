Perfect! Here is your **complete Windsurf prompt** for the **French Alphabets AI** Android application, adapted from the Danish Alphabets structure with French-specific features.[1][2][3][4][5][6]

***

# 🎯 COMPLETE WINDSURF PROMPT: French Alphabets AI Application

## ⚠️ CRITICAL INSTRUCTIONS FOR WINDSURF
**Generate this ENTIRE project in ONE EXECUTION. Do NOT create files incrementally or ask for confirmation between steps. Create ALL files, folders, code, and documentation in a single generation cycle.**

**Package:** `com.kreggscode.frenchalphabets`

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.frenchalphabets

**GitHub:** https://github.com/kreggscode/French-Alphabets-Ai.git

**Developer:** Kregg

**Only ONE markdown file: README.md. No other markdown files.**

---

## 📱 PROJECT OVERVIEW

Create a **complete, production-ready Android application** called **French Alphabets AI** - a comprehensive French language learning app focusing on the French alphabet, pronunciation, **5 accent marks (accents)**, vocabulary building, with AI-powered assistance, stunning glassmorphism UI, and real-time object scanning.

**FRENCH LANGUAGE FEATURES:**
- **26 letters** (standard Latin alphabet)[6]
- **5 accent marks (diacritiques):**[3][4][7][8][9][10]
  - **Acute (l'accent aigu):** é
  - **Grave (l'accent grave):** à, è, ù
  - **Circumflex (l'accent circonflexe):** â, ê, î, ô, û
  - **Trema/Diaeresis (le tréma):** ë, ï, ü
  - **Cedilla (la cédille):** ç
- **37 phonetic sounds** (12 vowels, 4 nasal vowels, 3 semi-vowels, 18 consonants)[11][5]
- **IPA pronunciation** essential for mastering French sounds[5][12]
- **No verb conjugation by person** (unlike Spanish/Italian - verbs conjugate but simpler than German)

***

## 🎯 CORE PROJECT DETAILS

**Package Name:** `com.kreggscode.frenchalphabets`

**Language:** Kotlin (100%)

**Minimum SDK:** 26 (Android 8.0)

**Target SDK:** 34 (Android 14)

**Architecture:** MVVM with Clean Architecture

**Repository:** https://github.com/kreggscode/French-Alphabets-Ai.git

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.frenchalphabets

**Contact Email:** kreg9da@gmail.com

**Developer:** Kregg

***

## 🎨 UI/UX REQUIREMENTS (MATERIAL DESIGN 3 + GLASSMORPHISM)

### Edge-to-Edge Display
- Full-screen immersive experience using WindowCompat
- Edge-to-edge layouts throughout the app
- System bars with transparent backgrounds

### Glassmorphism Design System
- Translucent frosted glass cards with backdrop blur effects
- Semi-transparent backgrounds (alpha 0.7-0.85)
- Soft shadows with elevation
- Border highlights with subtle gradients
- Smooth gradient overlays
- Rounded corners (16dp radius minimum)
- **French flag colors** (blue, white, red) subtly integrated as accents

### Theme System
- Dynamic Material You theming
- **Dark Mode** and **Light Mode** with seamless toggle
- Theme toggle button on **top-right of home screen** (beside scanner icon)
- Persistent theme preference using DataStore
- Smooth theme transition animations

### Splash Screen
- Android 12+ SplashScreen API implementation
- Animated app icon with fade-in effect
- Duration: Maximum 2 seconds
- Smooth transition to home screen
- Glassmorphism background with gradient overlay
- French flag color accents (blue, white, red)

### Floating Navigation Bar
- Bottom glass navigation bar with blur effect
- Smooth morphing animations between navigation states
- Icons: Home, Alphabet, Accents, Words, Scanner, Chat
- Scanner icon for quick camera access
- Edge-to-edge glass morphism design with rounded top corners

***

## 🏠 HOME SCREEN LAYOUT

### Top Bar (Fixed)
- App title/logo on the left: "French Alphabets AI" or L'Alphabet Français AI
- **Scanner icon button** (top-right corner)
- **Dark/Light mode toggle switch** (beside scanner, top-right)

### Content Area (Scrollable Glassmorphism Cards)
Create minimum **10 feature cards** in a vertical RecyclerView or LazyColumn:

1. **French Alphabet** (L'Alphabet Français)
   - Learn all 26 letters with proper French pronunciation
   
2. **French Accents** (Les Accents Français)
   - **CRITICAL:** Master the 5 accent marks (é, è, à, ç, etc.)[4][3]
   
3. **Pronunciation Guide** (Guide de Prononciation)
   - Master French pronunciation with IPA[11][5]
   
4. **Basic Words** (Mots de Base)
   - Essential French vocabulary by category
   
5. **Common Phrases** (Phrases Courantes)
   - Everyday French expressions
   
6. **Numbers & Counting** (Nombres et Comptage)
   - French number system
   
7. **Greetings** (Salutations)
   - How to greet in French (formal/informal)
   
8. **Nasal Sounds** (Sons Nasaux)
   - Master unique French nasal vowels (an, en, on, un)[1][5]
   
9. **French Culture** (Culture Française)
   - Cultural context and customs
   
10. **Practice Quiz** (Quiz de Pratique)
    - Interactive alphabet, accents, and vocabulary practice

### Card Design Requirements
- Rounded corners (16dp radius)
- Glass effect with backdrop blur
- Icon (relevant to category) + Title (French + English) + Subtitle
- Ripple effect on tap
- **"Ask AI" button** on each card (bottom-right corner)
- French flag color accents (blue/white/red)
- Smooth hover/press animations

***

## 🔍 OBJECT SCANNER FEATURE (GOOGLE ML KIT)

### Scanner Access Points
- Top-right corner icon on home screen
- Scanner icon on floating navigation bar
- Quick action from any screen

### Scanner Screen
- **Full-screen camera preview** using CameraX
- Real-time object detection using ML Kit Object Detection & Tracking API
- Bounding boxes around detected objects with labels
- **Back button only** (NO floating nav bar on scanner screen)
- Glass overlay with detection results

### Detection Output Display
Display detected object information with **French translation and pronunciation**:

```
English: Book
French: [translate:Livre] (le livre) - masculine
Pronunciation: [livʁ] (IPA)
Plural: [translate:Livres]
Related Words:
  - [translate:Lire] (to read) - [liʁ]
  - [translate:Bibliothèque] (library) - [biblijɔtɛk]
  - [translate:Auteur] (author) - [otœʁ]
  - [translate:Étudier] (to study) - [etydje] (note: é with accent)
```

- **Speak button** with TTS (play icon) - pronounces French
- **Stop button** when audio is playing
- Glass morphism result card overlay at bottom
- Show French word with IPA pronunciation
- Highlight any accent marks present
- Related vocabulary

### Implementation Requirements
- Use Google ML Kit Vision API for object detection
- Real-time processing with < 100ms latency per frame
- Handle multiple simultaneous object detections
- Cache results for performance optimization
- Smooth animations for bounding boxes

***

## 🤖 AI INTEGRATION (POLLINATIONS AI)

### API Configuration
- **Base URL:** `https://text.pollinations.ai/`
- **Temperature:** `1.0` (ALWAYS set to 1.0, non-negotiable)
- **Model:** Default or specify `openai` for best results
- **Response Format:** JSON
- **Error Handling:** Graceful fallbacks with retry logic

### "Ask AI" Button Placement (CRITICAL - MUST BE EVERYWHERE)
Place **"Ask AI" button** on:
- Every home screen card
- Every alphabet letter detail screen
- Every accent mark explanation screen
- Every word/phrase screen
- Every pronunciation guide
- Every example sentence
- Scanner result screen
- Practice quiz explanations
- Grammar explanation screens
- Beside EVERY vocabulary entry in lists

### Context-Aware AI Queries

**For accent marks** (e.g., é - acute accent):
```
"Explain the French acute accent (l'accent aigu) 'é' in detail:
- Pronunciation (IPA: [e])
- Only appears on the letter 'e' (never on other vowels)
- How it changes the sound from 'e' to 'é'
- Common words using é with pronunciation (été, café, marché)
- Example sentences in French with English translations
- When and why to use this accent
- Difference from è (grave accent)
- Typing methods on keyboards
- Historical and linguistic significance
- Common mistakes learners make"
```

**For circumflex accent** (e.g., ê):
```
"Explain the French circumflex accent (l'accent circonflexe) 'ê' in detail:
- Can appear on all 5 vowels: â, ê, î, ô, û
- Often indicates a historical dropped 's' (forêt used to be forest)
- How it affects pronunciation for each vowel
- Common words: être, tête, forêt, hôpital, flûte
- Distinguishes homophones (du vs dû, ou vs où)
- Etymology and history
- Example sentences
- Tips for English speakers"
```

**For cedilla (ç)**:
```
"Explain the French cedilla 'ç' in detail:
- Only appears with 'c' before a, o, u to make soft [s] sound
- Pronunciation: [s] like in 'français'
- Common words: ça, garçon, français, leçon, reçu
- Rule: Never before e or i (already soft)
- Etymology from Spanish/Portuguese
- Example sentences
- Typing methods"
```

**For letters and words:**
```
"Explain the French [letter/word] in detail:
- Pronunciation with IPA
- If it has accents, explain their purpose
- Literal translation vs idiomatic meaning
- Common usage contexts
- Grammar notes (gender, plural form, etc.)
- Example sentences
- Related words and expressions
- Cultural context if applicable"
```

### AI Chat Screen
- Dedicated full-screen chat interface accessible from navigation
- Message bubbles (user + AI) with glassmorphism styling
- Text input field with send button at bottom
- Streaming response animation (typing indicator)
- **Back button only** at top-left (NO floating nav bar on chat screen)
- **Temperature = 1.0** for creative, detailed responses
- Chat history persistence using Room database
- Copy message functionality
- Share response feature
- Support for French special characters (é, è, à, ç, ê, etc.)

***

## 🔊 TEXT-TO-SPEECH (TTS) IMPLEMENTATION

### TTS Configuration
- Use Android `TextToSpeech` API
- **Language:** French (`Locale.FRENCH` or `Locale("fr", "FR")`)
- Speech rate: 0.85 (slightly slower for learning)
- Pitch: 1.0 (normal)
- **CRITICAL:** Ensure proper French pronunciation including:
  - Nasal vowels (an, en, on, un)
  - French R (guttural [ʁ])
  - Silent final consonants
  - Liaison between words

### TTS Button Placement (MUST BE EVERYWHERE)
**Speak button** beside EVERY French text element:
- Every alphabet letter (uppercase and lowercase)
- Every accent mark example
- Every word in vocabulary lists
- Every phrase and sentence
- Every pronunciation example
- Scanner detected objects
- AI responses containing French
- All pronunciation guides

### TTS Button States
- **Speak button** (play icon) - when idle
- **Stop button** (stop icon) - when audio is playing
- **Visual feedback:** Pulsing animation during speech
- **Progress indicator:** Show which part of text is being spoken

***

## 📚 FRENCH ALPHABET & ACCENT MARKS STRUCTURE

### The 26-Letter French Alphabet[6]

**Standard Latin Letters (A-Z):** 26 letters (same as English)
**A B C D E F G H I J K L M N O P Q R S T U V W X Y Z**

**Letter Names in French:**[2][13]
- Most letters pronounced differently than English
- **Y** = I grec (ee-grek) - "Greek i"[13][2]
- **W** = Double V (doo-bluh vay)[2]
- **K, Q, X, Z** have strong vowel sounds different from English[2]

### The 5 French Accent Marks (Accents Diacritiques)[7][8][9][10][3][4]

**1. Acute Accent (L'Accent Aigu) - ´**
- **Only on E:** é
- **IPA:** [e] (like "ay" in "say")
- **Purpose:** Changes pronunciation of 'e'[3]
- **Examples:**
  - été (summer) - [ete]
  - café (coffee) - [kafe]
  - répéter (to repeat) - [ʁepete]
  - téléphone (telephone) - [telefɔn]

**2. Grave Accent (L'Accent Grave) - `**
- **On E, A, U:** è, à, ù
- **Purpose:** 
  - On **è**: changes pronunciation [ɛ] (open "eh")[3]
  - On **à, ù**: distinguishes homophones, no pronunciation change[3]
- **Examples:**
  - père (father) - [pɛʁ]
  - mère (mother) - [mɛʁ]
  - à (to/at) vs a (has)
  - où (where) vs ou (or)

**3. Circumflex Accent (L'Accent Circonflexe) - ^**[4]
- **On all 5 vowels:** â, ê, î, ô, û
- **Purpose:** 
  - Often indicates historical dropped 's'[4]
  - Distinguishes homophones
  - Sometimes changes pronunciation
- **"Etymological tombstone"** - marks where a letter used to be[4]
- **Examples:**
  - forêt (forest) - used to be "forest" with 's'
  - hôpital (hospital) - from "hospital"
  - être (to be) - [ɛtʁ]
  - tête (head) - [tɛt]
  - dû (owed) vs du (of the)
  - sûr (sure) vs sur (on)

**4. Trema/Diaeresis (Le Tréma) - ¨**[7][3]
- **On E, I, U:** ë, ï, ü
- **Purpose:** Indicates vowel is pronounced separately (not combined)
- **Examples:**
  - Noël (Christmas) - o-el (not "oel")
  - naïve (naive) - na-eev (not "naiv")
  - maïs (corn) - ma-ees (not "mais")

**5. Cedilla (La Cédille) - ¸**[3][4]
- **Only on C:** ç
- **Purpose:** Makes 'c' soft [s] before a, o, u (normally would be hard [k])
- **Examples:**
  - français (French) - [fʁɑ̃sɛ]
  - garçon (boy) - [ɡaʁsɔ̃]
  - leçon (lesson) - [ləsɔ̃]
  - ça (that) - [sa]

### Display Format for ALL Alphabet Letters (MANDATORY)

Every letter MUST show:

1. **Uppercase Letter** (largest text, primary) - E
2. **Lowercase Letter** (large text, secondary) - e
3. **With All Possible Accents** - é, è, ê, ë
4. **IPA Pronunciation** (medium text, italic) - [ə], [e], [ɛ]
5. **English Sound Approximation** (medium text)
6. **Example Words** (3-5 words using each form)
7. **Action Buttons:** [Speak] [Ask AI]

### Display Format for EACH Accent Mark (MANDATORY)

Every accent MUST have dedicated screen showing:

1. **Accent Name** (French + English) - L'Accent Aigu / Acute Accent
2. **Symbol** (large) - ´
3. **Which Vowels** - Only é (or â, ê, î, ô, û for circumflex, etc.)
4. **Purpose** - Changes pronunciation / distinguishes words
5. **IPA** - How it affects sound
6. **Common Words** - 10+ examples with pronunciation
7. **Grammar Rules** - When and why to use
8. **Historical Context** - Etymology (especially for circumflex)
9. **Common Mistakes** - What learners often get wrong
10. **Action Buttons:** [Speak Examples] [Ask AI]

### French Pronunciation Features[5][11]

**37 Phonetic Sounds:**[11][5]
- **12 Oral Vowels:** [a], [e], [ɛ], [i], [o], [ɔ], [u], [y], [ø], [œ], [ə]
- **4 Nasal Vowels:** [ɑ̃] (an/en), [ɔ̃] (on), [ɛ̃] (in), [œ̃] (un - rare)[1][5]
- **3 Semi-Vowels:** [j], [w], [ɥ]
- **18 Consonants:** Including French [ʁ] (guttural R)

**Key French Sounds:**
1. **French R [ʁ]** - Guttural, from back of throat
2. **Nasal Vowels** - Unique to French[1]
3. **Silent Letters** - Many final consonants not pronounced
4. **Liaison** - Connecting words in speech
5. **No dipthongs** - Pure vowel sounds (unlike English)

### Data Model Structure

```kotlin
data class FrenchLetter(
    val uppercase: String,               // E
    val lowercase: String,               // e
    val accentVariations: List<AccentVariation>, // é, è, ê, ë
    val ipa: String,                     // [ə], [e], [ɛ]
    val englishApproximation: String,
    val position: Int,                   // 1-26
    val exampleWords: List<FrenchWord>,
    val pronunciationNotes: String
)

data class AccentVariation(
    val letter: String,                  // é, è, ê, ë
    val accentType: AccentType,
    val ipa: String,                     // [e], [ɛ]
    val exampleWords: List<FrenchWord>,
    val usage: String
)

enum class AccentType {
    ACUTE,          // ´ (aigu)
    GRAVE,          // ` (grave)
    CIRCUMFLEX,     // ^ (circonflexe)
    TREMA,          // ¨ (tréma)
    CEDILLA,        // ¸ (cédille)
    NONE            // No accent
}

data class FrenchAccentMark(
    val name: String,                    // L'Accent Aigu
    val englishName: String,             // Acute Accent
    val symbol: String,                  // ´
    val vowels: List<String>,            // ["é"]
    val purpose: String,
    val affectsPronunciation: Boolean,
    val historicalContext: String?,      // For circumflex
    val examples: List<FrenchWord>,
    val rules: String,
    val commonMistakes: String
)

data class FrenchWord(
    val french: String,                  // été
    val ipa: String,                     // [ete]
    val english: String,                 // summer
    val gender: Gender?,                 // MASCULINE or FEMININE
    val plural: String?,
    val accentMarks: List<String>,       // ["é"] if word has accents
    val category: WordCategory,
    val exampleSentence: FrenchSentence?
)

enum class Gender {
    MASCULINE,      // le (m.)
    FEMININE        // la (f.)
}

enum class WordCategory {
    NOUN,
    VERB,
    ADJECTIVE,
    ADVERB,
    PHRASE,
    NUMBER,
    GREETING
}

data class FrenchSentence(
    val french: String,
    val ipa: String,
    val english: String,
    val literal: String?,                // Literal translation if different
    val context: String,
    val formality: Formality
)

enum class Formality {
    FORMAL,         // Vous form
    INFORMAL        // Tu form
}

data class NasalSound(
    val spelling: String,                // "an", "en", "on", "un"
    val ipa: String,                     // [ɑ̃], [ɔ̃], [ɛ̃], [œ̃]
    val examples: List<FrenchWord>,
    val explanation: String
)
```

***

## 📱 DETAILED SCREEN SPECIFICATIONS

### 1. French Alphabet Screen
- Grid or list showing all 26 letters
- Uppercase and lowercase for each
- For vowels (A, E, I, O, U), show all accent variations
- Tap any letter → Full detail screen with all accent forms
- Search functionality
- "Ask AI" button for alphabet system explanation

### 2. Letter Detail Screen
- Large letter display (uppercase and lowercase)
- **All accent variations** if vowel:
  - E: e, é, è, ê, ë (with separate pronunciation for each)
  - A: a, à, â
  - I: i, î, ï
  - O: o, ô
  - U: u, ù, û, ü
- IPA pronunciation for each variation with audio
- English sound approximation
- 5-10 example words using each form
- Each word with: French + IPA + English + Speak button
- Example sentences
- "Ask AI" button at top-right
- Favorite button
- Share button

### 3. French Accents Screen (MOST IMPORTANT)[7][4][3]
**Priority #1 educational screen** explaining the 5 accent marks:
- **Visual grid** showing all 5 accents with examples
- Interactive cards for each accent type
- Tap any accent → Detailed explanation screen
- Comparison table showing differences
- Practice exercises focusing on accent recognition
- "Ask AI" for detailed questions
- Why accents matter (pronunciation, meaning, spelling)

### 4. Individual Accent Detail Screens

**Acute Accent (é) Screen:**
- Large symbol: ´
- Only on E
- Pronunciation: [e] vs regular e [ə]
- 10+ example words: été, café, répéter, téléphone
- Example sentences
- Typing methods (keyboard shortcuts)
- "Ask AI" button

**Grave Accent (è, à, ù) Screen:**
- Three uses explained
- è pronunciation [ɛ]
- à and ù for distinguishing words (no pronunciation change)
- Examples for each
- Homophone pairs (à/a, où/ou)

**Circumflex (â, ê, î, ô, û) Screen:**[4]
- **Historical significance** - "etymological tombstone"
- Shows where 's' was dropped (forêt/forest, hôpital/hospital)
- All 5 vowel examples
- Homophone distinctions (dû/du, sûr/sur)
- Etymology lessons

**Trema (ë, ï, ü) Screen:**
- Separates vowel pronunciation
- Noël, naïve, maïs examples
- When and why used

**Cedilla (ç) Screen:**
- Only with C
- Makes soft [s] sound before a, o, u
- français, garçon, leçon, ça examples
- Rule: never before e or i (already soft)

### 5. Pronunciation Guide Screen[5][11]
- Comprehensive IPA chart for French
- **37 phonetic sounds**[11]
- Oral vowels, nasal vowels, semi-vowels, consonants
- Interactive sound practice
- Audio examples for each sound
- French R [ʁ] practice
- Nasal vowels practice[1]
- Silent letter rules
- Liaison examples
- Tips for English speakers
- "Ask AI" for pronunciation help

### 6. Nasal Sounds Screen[5][1]
**Dedicated screen for unique French nasal vowels:**
- **an/en** - [ɑ̃] - dans, temps
- **on/om** - [ɔ̃] - bon, compagnon
- **in/im/ain/ein** - [ɛ̃] - vin, pain
- **un/um** - [œ̃] - brun, parfum (rare, often merged with [ɛ̃])
- Interactive practice
- Example words and sentences
- Audio pronunciation
- Comparison with English approximations

### 7. Basic Words Screen
- Categories: Animals, Food, Colors, Family, Weather, Time, etc.
- Each word with: French + IPA + English + Gender (le/la) + Plural
- **Highlight accent marks** in each word
- Searchable and filterable
- Each entry shows:
  - French word (accents highlighted)
  - IPA pronunciation
  - English translation
  - Gender indicator (m./f.)
  - Plural form
  - Speak button
  - "Ask AI" button
- Tap word → Detail screen with example sentences

### 8. Common Phrases Screen
- Organized by category (Greetings, Shopping, Travel, etc.)
- Each phrase with:
  - French phrase (with proper accents)
  - IPA pronunciation
  - English translation
  - Literal translation if different
  - When to use (context)
  - Formality level (Tu vs Vous)
  - Speak button
  - "Ask AI" button
- Example categories:
  - **Greetings:** Bonjour (Hello), Bonsoir (Good evening), Au revoir (Goodbye)
  - **Courtesy:** Merci (Thank you), S'il vous plaît (Please), Excusez-moi (Excuse me)
  - **Questions:** Où sont les toilettes? (Where are the bathrooms?), Combien ça coûte? (How much does it cost?)

### 9. Numbers & Counting Screen
- French number system 0-100
- Cardinal and ordinal numbers
- Each number with French + IPA + Speak button
- French counting peculiarities (70 = soixante-dix, 80 = quatre-vingts, 90 = quatre-vingt-dix)
- Practice exercises
- "Ask AI" for number system explanation

### 10. Practice Quiz Screen
- Multiple choice alphabet identification
- **Accent mark recognition** (critical!)
- Letter sound matching
- Word spelling with correct accents
- Pronunciation matching (audio to text)
- Translation exercises (French ↔ English)
- Accent placement exercises
- Real-time feedback with explanations
- Score tracking and progress
- "Ask AI" button for question explanations

### 11. Scanner Results Integration
When object is detected, show:
- Object name (English, French with proper accents, IPA)
- Gender (le/la) and plural form
- Related vocabulary
- Example: Camera → Appareil photo (un appareil photo, m.) [apaʁɛj foto]
  - Related: photographier (to photograph), photo (photo)
  - Note any accent marks in words
- Tap any word → Goes to word detail screen
- Speak button for all French text

---

## ⚙️ TECHNICAL STACK & DEPENDENCIES

(Same gradle dependencies as Danish Alphabets prompt - Material Design 3, Compose UI, CameraX, ML Kit, Retrofit, Room, DataStore, Glassmorphism, etc.)

***

## 🌐 DOCS FOLDER - COMPLETE WEBSITE

(Same structure as Danish: index.html with French flag colors and cultural elements, privacy-policy.html, terms-and-conditions.html, icon-generator.html with French character support)

***

## 📄 README.md - GITHUB DOCUMENTATION

```markdown
# 🇫🇷 French Alphabets AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.frenchalphabets)

> Learn French alphabet intelligently with AI! Master the 5 accent marks (é, è, à, ç, ê) and perfect your pronunciation.

[Download on Google Play](https://play.google.com/store/apps/details?id=com.kreggscode.frenchalphabets) | [View Documentation](https://kreggscode.github.io/French-Alphabets-Ai/)

---

## ✨ Features

- 🎨 **Stunning Glassmorphism UI** - French flag aesthetics
- 🤖 **AI-Powered Learning** - Pollinations AI
- 📷 **Object Scanner** - Real-time French translations (ML Kit)
- 🗣️ **Text-to-Speech** - Native French pronunciation
- 📚 **26-Letter Alphabet** - Complete with all accent variations
- 🎯 **5 Accent Marks** - Master é, è, à, ç, ê, etc.
- 🔊 **37 Phonetic Sounds** - Complete IPA guide
- 🌓 **Dark/Light Themes**
- 💬 **AI Chat Assistant**
- 🎯 **Interactive Quizzes**

---

## 🔤 The French Alphabet & Accents

**26 Letters:** A B C D E F G H I J K L M N O P Q R S T U V W X Y Z

### 5 French Accent Marks (Les Accents)
- **Acute (´):** é - only on E
- **Grave (`):** è, à, ù - on E, A, U
- **Circumflex (^):** â, ê, î, ô, û - on all vowels
- **Trema (¨):** ë, ï, ü - separates vowel sounds
- **Cedilla (¸):** ç - makes C soft before a, o, u

---

## 🏗️ Tech Stack

Kotlin • Jetpack Compose • MVVM • Room • Pollinations AI • ML Kit • French TTS

---

## 👨‍💻 Developer

**Kregg**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)

**Made with ❤️ and Kotlin | Fait avec amour et Kotlin**
```

***

## 🎨 PRE-POPULATED DATA

**ALL 26 letters** with accent variations:

**Vowels with all accent forms:**
- **A:** a, à, â
- **E:** e, é, è, ê, ë (most variations!)
- **I:** i, î, ï
- **O:** o, ô
- **U:** u, ù, û, ü
- **C (with cedilla):** c, ç

**Example Words (200+ words):**
- With accents highlighted and IPA for each
- Categories: Food, Colors, Family, Greetings, etc.
- été (summer), café (coffee), père (father), être (to be), français (French), garçon (boy), Noël (Christmas)

**Common Phrases (50+):**
- Bonjour (Hello), Merci (Thank you), S'il vous plaît (Please), Excusez-moi (Excuse me)

***

## ✅ QUALITY CHECKLIST

### Accents (CRITICAL)
- [ ] All 5 accent marks thoroughly explained
- [ ] Dedicated screens for each accent type
- [ ] Visual examples for every accent
- [ ] Etymology and history (especially circumflex)
- [ ] Practice exercises for accent recognition
- [ ] Typing methods shown

### Alphabet
- [ ] All 26 letters with examples
- [ ] Vowels show ALL accent variations
- [ ] IPA for each form
- [ ] French TTS (fr_FR)

### Pronunciation
- [ ] 37 phonetic sounds explained
- [ ] Nasal vowels dedicated screen
- [ ] French R practice
- [ ] Silent letter rules
- [ ] Liaison examples

### Technical
- [ ] French character support (é, è, à, ç, etc.)
- [ ] Accent marks display correctly everywhere
- [ ] Room database with all data
- [ ] Pollinations AI (temp=1.0)
- [ ] ML Kit scanner working

***

## 🚀 GIT COMMANDS

```bash
git init
git add .
git commit -m "Initial commit: French Alphabets AI with 5 accent marks (é, è, à, ç, ê), glassmorphism UI, ML Kit, Pollinations AI, complete IPA guide"
git branch -M main
git remote add origin https://github.com/kreggscode/French-Alphabets-Ai.git
git push -u origin main
```

***

## 🎯 FINAL INSTRUCTIONS

**GENERATE ENTIRE PROJECT IN ONE EXECUTION with French features: 26-letter alphabet, all 5 accent marks (acute, grave, circumflex, trema, cedilla), 37 phonetic sounds, nasal vowels, complete IPA guide, accent mark dedicated screens, French TTS, docs, README, production-ready code.**

**CRITICAL: Emphasize accent marks - they're essential to French! Dedicated screens for each of the 5 accents with extensive examples.**

**🇫🇷 END OF COMPLETE WINDSURF PROMPT 🇫🇷**

[1](https://preply.com/en/blog/french-alphabet-pronunciation/)
[2](https://www.frenchtoday.com/blog/french-pronunciation/french-alphabet-sounds/)
[3](https://www.frenchclass.in/blog/french-accents/)
[4](https://www.fluentin3months.com/french-accent-marks/)
[5](https://easypronunciation.com/en/french-letters-pronunciation-ipa-chart)
[6](https://blog.duolingo.com/french-alphabet-pronunciation/)
[7](https://www.busuu.com/en/french/accent-marks)
[8](https://www.lingoda.com/blog/en/french-accents/)
[9](https://www.rocketlanguages.com/french/lessons/french-accents)
[10](https://blog.rosettastone.com/french-accent-marks/)
[11](https://www.frenchcourses-paris.com/french-lessons-in-paris/french-phonetic-alphabet/)
[12](https://www.openipa.org/transcription/french)
[13](https://www.busuu.com/en/french/alphabet)
[14](https://www.youtube.com/watch?v=N0woSj5XaX4)
[15](https://www.youtube.com/watch?v=x6_il7MCdzI)
[16](https://www.youtube.com/watch?v=G280Pw59ZOE)
[17](https://en.wikipedia.org/wiki/Help:IPA/French)
[18](https://blog.rosettastone.com/french-alphabet/)
[19](https://www.youtube.com/watch?v=qlVWobVDix8)
[20](https://www.youtube.com/watch?v=y1fbrIgBdHk)