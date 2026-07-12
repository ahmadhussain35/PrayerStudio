
# Part 2: User Stories for the Development Team

> These are organized by feature epics. Each story follows the format:

> **As a persona**, I want to action, so that benefit.

## Epic 1: Onboarding & Profile Management

> **As a new Muslim**, I want to select my level (“I’m new to Islam / I want to refine my prayer”) so that the app shows me the most relevant content first.

> **As a user**, I want to create a profile with my name, avatar, and preferred language (English, Urdu, Arabic, etc.), so that the app is personalized.

> **As a user**, I want to choose a madhhab preference (Hanafi, Shafi‘i, etc.) or select “Sahih Evidence-Based Only,” so that the app reflects the fiqhi differences I may follow (e.g., hand placement, women’s prayer postures).

> **As a parent**, I want to create a child profile under my account with limited settings and a kid-friendly interface, so that my child learns safely.

## Epic 2: Prayer Studio (Step-by-Step Salah Learning)

> **As a beginner**, I want to see an animated 3D/2D avatar performing each prayer posture with labels, so I can visually copy the correct movements.

> **As a learner**, I want the Prayer Studio to automatically sequence the rak‘ahs for the selected prayer (Fajr, Zuhr, etc.), so I don’t have to remember the number of rak‘ahs or when to sit.

> **As a user**, I want to tap on any posture (e.g., Ruku) and see the exact Arabic text, transliteration, translation, and audio, so I can recite correctly.

> **As a user**, I want a “Why?” button next to every action that displays the relevant Sahih Hadith, so I know the evidence behind what I’m doing.

> **As a user**, I want the option to play the entire prayer from start to finish in real-time or step-by-step with a pause after each phase, so I can follow along at my own pace.

> **As a visually impaired user**, I want the app to read out posture names and du‘as clearly and accept voice commands to navigate, so I can use it independently.

## Epic 3: Supplication Vault & Customization

> **As a user**, I want to browse all authentic du‘as by posture (e.g., Sujood, Tashahhud) with filtering by source (Sahih Bukhari/Muslim) and tags (forgiveness, protection), so I can choose what to learn next.

> **As a user**, I want to “star” favorite du‘as and add them to my personal prayer list, so the app remembers my choices.

> **As a user**, I want to customize my prayer by selecting which optional du‘as to recite in each posture (e.g., multiple supplications in Sujood), and the Prayer Studio should display them in order, so I can practice my personalized Sunnah.

> **As a user**, I want the app to allow me to add my own Quranic du‘a or personal supplication (in Arabic/transliteration) to my list, with a note that it’s a personal addition, so I can incorporate my heartfelt du‘as while remaining aware of what is Sunnah.

> **As a new Muslim**, I want a “Minimal Valid Prayer” pre-configured profile with only the obligatory pillars, so I can start praying immediately and add extra du‘as later.

## Epic 4: Recitation Trainer

> **As a learner**, I want to see Surah Al-Fatiha verse by verse, with audio and word-by-word highlighting, so I can memorize correct pronunciation.

> **As a user**, I want the app to listen to my recitation of Fatiha and highlight any mispronounced letters (with my permission), so I can correct my Tajweed.

> **As a user**, I want a library of short surahs (Ikhlas, Falaq, Nas, etc.) with the same word-by-word learning feature, so I can learn what to recite after Fatiha.

> **As a teacher**, I want to assign specific surahs or du‘as to my students and see their practice frequency, so I can track their progress.

## Epic 5: Progress, Motivation & Reminders

> **As a user**, I want the app to track which du‘as I have memorized and show me a “Memorized” badge, so I feel a sense of achievement.

> **As a user**, I want daily gentle goals like “Try adding a new du‘a in Sujood today,” so I gradually improve without feeling overwhelmed.

> **As a user**, I want to receive prayer time reminders with the option to launch straight into the Prayer Studio for that specific prayer, so I can pray on time and learn simultaneously.

> **As a parent**, I want my child to earn stars and certificates for completing prayer practice sessions, so they stay motivated.

## Epic 6: Content Authenticity & Reference Engine

> **As a knowledge-seeker,** I want every du‘a and action to display its grading (Sahih/Hasan) and source (e.g., Bukhari 761), so I can trust the authenticity.

> **As a user**, I want to tap on a Hadith reference and see the full Arabic text and translation, so I can read the evidence myself.

> **As an advanced user**, I want to see alternative opinions (e.g., “Some scholars raise hands to shoulders, some to earlobes – both are Sahih”) for actions where multiple authentic practices exist, so I understand the flexibility.

> **As an admin/content editor**, I want a CMS to add/update du‘as, translations, and Hadith references easily, so the app remains accurate and up-to-date.

## Epic 7: Accessibility & Kids’ Mode

> **As a child**, I want colorful animated characters that guide me through prayer with simple words and cheerful sounds, so learning is fun.

> **As a child**, I want to tap a “Replay” button on any posture to see and hear it again, so I can practice.

> **As a user** with hearing difficulties, I want all audio to have captions and visual indicators (vibration/flash) for posture changes, so I can follow along.

> **As an elderly user**, I want large text, high-contrast themes, and the ability to slow down recitation to 0.5x speed, so I can read and hear comfortably.

## Epic 8: Technical & Admin

> **As a developer**, I want a RESTful API or Firestore functions to serve du‘a content, user configs, and audio, so the frontend can consume it efficiently.

> **As a product owner**, I want analytics (anonymous) on which du‘as are most saved and which prayers are practiced most, so I can prioritize improvements.

### Next Steps for the Development Team

> **Schema Validation:** Implement the above du‘a schema as a JSON schema validator in the backend.

> **Seed Data:** Populate the database with the primary du‘as from your research, with all Hadith references graded by a scholar.

> **MVP Sprint:** Build the Prayer Studio for Fajr with the minimal valid prayer configuration, one du‘a per posture, one translation, and one reciter. Then expand.

> **Scholarly Review:** Before release, have an independent ‘Alim verify all content and the presentation of scholarly differences.

> **User Testing:** Run beta tests with new Muslims and practicing Muslims to validate the UX.
May Allah put barakah in this effort. Let me know if you’d like me to elaborate on any specific schema or user story, or if you need a sample API contract.

..


