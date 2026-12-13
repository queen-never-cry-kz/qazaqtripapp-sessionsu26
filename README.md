<div align="center">

<img src="app/src/main/ic_launcher-playstore.png" width="150" alt="QazaqTrip Logo">

# QazaqTrip

### Қазақстанды бірге зерттейік!

Қазақстанның туристік орындарын зерттеуге және саяхаттарды жоспарлауға арналған Android мобильді қосымшасы.

![Kotlin](https://img.shields.io/badge/Kotlin-2.1.20-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Room](https://img.shields.io/badge/Room-2.7.2-145C46?style=for-the-badge)
![SQLite](https://img.shields.io/badge/SQLite-Database-003B57?style=for-the-badge&logo=sqlite)
![Material Design](https://img.shields.io/badge/Material_Design-3-D4A853?style=for-the-badge)
![Version](https://img.shields.io/badge/Version-1.0-blue?style=for-the-badge)

**Satbayev University**

**2026–2027 оқу жылы | Қысқы сессия**

</div>

---

## Мазмұны

- [Жоба туралы](#жоба-туралы)
- [Жобаның мақсаты](#жобаның-мақсаты)
- [Негізгі мүмкіндіктер](#негізгі-мүмкіндіктер)
- [Туристік бағыттар](#туристік-бағыттар)
- [Қолданылған технологиялар](#қолданылған-технологиялар)
- [Жоба архитектурасы](#жоба-архитектурасы)
- [Деректер базасы](#деректер-базасы)
- [Бюджетті есептеу](#бюджетті-есептеу)
- [Жоба құрылымы](#жоба-құрылымы)
- [Скриншоттар](#скриншоттар)
- [Тестілеу](#тестілеу)
- [Орнату нұсқаулығы](#орнату-нұсқаулығы)
- [APK жүктеу](#apk-жүктеу)
- [Әзірлеушілер](#әзірлеушілер)

---

## Жоба туралы

**QazaqTrip** — Қазақстанның көрікті туристік орындарымен танысуға, жеке саяхаттарды жоспарлауға, сапар бюджетін есептеуге және саяхатқа дайындалуға арналған мобильді қосымша.

Қосымша пайдаланушыға туристік бағыттарды бір жерден қарап, өз саяхаттарын ұйымдастыруға мүмкіндік береді.

Жоба Android Studio ортасында Kotlin бағдарламалау тілі және XML интерфейстері арқылы әзірленді.

Саяхат деректері құрылғының жергілікті Room және SQLite деректер базасында сақталады.

---

## Жобаның мақсаты

Қазақстандағы ішкі туризмді дамытуға үлес қосу және саяхаттарды жоспарлау үдерісін жеңілдететін ыңғайлы мобильді қосымша әзірлеу.

### Жобаның міндеттері

- Қазақстанның туристік орындарын таныстыру.
- Туристік бағыттарды іздеу мүмкіндігін жасау.
- Жеке саяхаттарды жоспарлау жүйесін әзірлеу.
- Саяхат шығындарын автоматты түрде есептеу.
- Деректерді жергілікті деректер базасында сақтау.
- Саяхатқа дайындық тізімін ұйымдастыру.
- Смартфондар мен планшеттерді қолдау.
- Заманауи және ыңғайлы пайдаланушы интерфейсін жасау.
- Қосымшаның негізгі функцияларын тестілеу.

---

## Негізгі мүмкіндіктер

| № | Функционал | Сипаттамасы |
|---|---|---|
| 1 | Welcome Screen | Қосымшаның қарсы алу экраны |
| 2 | Onboarding | Жаңа пайдаланушыға қосымшаны таныстыру |
| 3 | Splash Screen | Фирмалық жүктелу экраны |
| 4 | Туристік каталог | Қазақстанның көрікті орындары |
| 5 | Іздеу | Атауы, аймағы және санаты бойынша іздеу |
| 6 | Толық ақпарат | Туристік орынның сипаттамасы мен суреті |
| 7 | Карта | Туристік орынның орналасқан жерін ашу |
| 8 | Share | Туристік орын туралы ақпаратпен бөлісу |
| 9 | Favorites | Таңдаулы туристік орындарды сақтау |
| 10 | Trip Planner | Жеке саяхаттарды жоспарлау |
| 11 | CRUD | Саяхаттарды құру, оқу, өңдеу және жою |
| 12 | Budget Calculator | Саяхат бюджетін автоматты есептеу |
| 13 | Checklist | Саяхатқа дайындық тізімі |
| 14 | Statistics | Саяхаттар бойынша статистика |
| 15 | Dark Mode | Жарық және қараңғы режимдер |
| 16 | Master-Detail | Планшеттерге бейімделген интерфейс |
| 17 | Offline Mode | Негізгі функцияларды интернетсіз пайдалану |
| 18 | About App | Жоба және әзірлеушілер туралы ақпарат |

Карта қызметінің жұмысы сыртқы карта қосымшасына және интернет байланысына тәуелді болуы мүмкін.

---

## Туристік бағыттар

Қосымшада Қазақстанның алты туристік бағыты ұсынылған.

| Туристік орын | Аймақ |
|---|---|
| Көлсай көлдері | Алматы облысы |
| Шарын шатқалы | Алматы облысы |
| Қайыңды көлі | Алматы облысы |
| Бурабай | Ақмола облысы |
| Бозжыра | Маңғыстау облысы |
| Түркістан | Түркістан облысы |

Туристік орындар үшін суреттер, сипаттамалар, санаттар және бастапқы болжамды бағалар көрсетіледі.

Бағалар ақпараттық және демонстрациялық мақсатта берілген.

---

## Қолданылған технологиялар

| Технология | Нұсқасы / сипаттамасы |
|---|---|
| Android Studio | 2025.2.3 |
| Kotlin | 2.1.20 |
| XML | Android Layout |
| JDK | Oracle JDK 21.0.2 |
| JVM Target | 17 |
| Gradle | 8.11.1 |
| Android Gradle Plugin | 8.9.2 |
| KSP | 2.1.20-1.0.32 |
| Minimum SDK | API 24 |
| Compile SDK | API 35 |
| Target SDK | API 35 |
| AndroidX Core KTX | 1.13.1 |
| Room | 2.7.2 |
| SQLite | Жергілікті деректер базасы |
| Material Components | 1.12.0 |
| RecyclerView | 1.3.2 |
| ViewPager2 | 1.1.0 |
| SplashScreen API | 1.0.1 |
| View Binding | Интерфейспен байланыс |
| Kotlin Coroutines | Асинхронды операциялар |
| Flow | Реактивті деректер ағыны |
| SharedPreferences | Баптауларды сақтау |
| JUnit | Unit Testing |
| AndroidX Test | Instrumented Testing |
| Git және GitHub | Нұсқаларды басқару |

---

## Жоба архитектурасы

QazaqTrip қосымшасының құрылымы интерфейс, бизнес-логика және деректерді сақтау компоненттеріне бөлінген.

### Архитектуралық диаграмма

```mermaid
flowchart TD
    A[Пайдаланушы] --> B[Activity және Fragment]
    B --> C[View Binding және Adapter]
    B --> D[BudgetCalculator]
    B --> E[PlaceRepository]
    B --> F[TripDao]
    B --> G[ChecklistRepository]
    B --> H[ThemeManager]
    F --> I[Room AppDatabase]
    I --> J[(SQLite)]
    G --> K[SharedPreferences]
    H --> K
    B --> K
```

### Presentation Layer

Пайдаланушы интерфейсіне жауап береді:

- Activity
- Fragment
- XML Layout
- RecyclerView
- Adapter
- View Binding
- Material Components

### Business Logic

Қосымшаның негізгі логикасын орындайды:

- Саяхат бюджетін есептеу.
- Енгізілген деректерді тексеру.
- Туристік орындарды іздеу.
- Саяхат статистикасын есептеу.
- Checklist прогресін есептеу.

### Data Layer

Деректерді сақтау және оқу операцияларын орындайды:

- Room Database
- SQLite
- TripDao
- PlaceRepository
- ChecklistRepository
- SharedPreferences

---

## Деректер базасы

Қосымшада Room Persistence Library арқылы SQLite деректер базасы қолданылады.

**Деректер базасының атауы:** `qazaqtrip.db`

**Деректер базасының нұсқасы:** `1`

### trips кестесі

| Өріс | Деректер типі | Сипаттамасы |
|---|---|---|
| id | INTEGER | Бірегей идентификатор, Primary Key |
| title | TEXT | Саяхат атауы |
| destination | TEXT | Саяхат бағыты |
| date | TEXT | Саяхат күні |
| people | INTEGER | Адам саны |
| days | INTEGER | Күн саны |
| transport | INTEGER | Көлік шығыны |
| hotel | INTEGER | Қонақүй шығыны |
| food | INTEGER | Тамақтану шығыны |
| extra | INTEGER | Қосымша шығындар |
| totalBudget | INTEGER | Жалпы бюджет |
| completed | INTEGER | Саяхаттың аяқталу күйі |

### ER диаграммасы

```mermaid
erDiagram
    TRIPS {
        INTEGER id PK
        TEXT title
        TEXT destination
        TEXT date
        INTEGER people
        INTEGER days
        INTEGER transport
        INTEGER hotel
        INTEGER food
        INTEGER extra
        INTEGER totalBudget
        INTEGER completed
    }
```

### CRUD операциялары

| Операция | Сипаттамасы |
|---|---|
| Create | Жаңа саяхат қосу |
| Read | Сақталған саяхаттарды оқу |
| Update | Саяхат деректерін өзгерту |
| Delete | Саяхатты жою |

### SharedPreferences

SharedPreferences арқылы келесі деректер сақталады:

- Таңдаулы туристік орындар.
- Қараңғы режим баптаулары.
- Onboarding аяқталу күйі.
- Саяхатқа дайындық тізімдері.

---

## Бюджетті есептеу

Саяхаттың жалпы бюджеті BudgetCalculator компоненті арқылы автоматты түрде есептеледі.

### Формула

```text
Жалпы бюджет =
(Көлік × Адам саны)
+
(Қонақүй × Адам саны × (Күн саны − 1))
+
(Тамақ × Адам саны × Күн саны)
+
Қосымша шығындар
```

### Есептеу мысалы

| Параметр | Мәні |
|---|---:|
| Адам саны | 2 |
| Күн саны | 3 |
| Көлік | 15 000 ₸ |
| Қонақүй | 8 000 ₸ |
| Тамақтану | 4 000 ₸ |
| Қосымша шығындар | 5 000 ₸ |

```text
Көлік:       15 000 × 2     = 30 000 ₸
Қонақүй:      8 000 × 2 × 2 = 32 000 ₸
Тамақтану:    4 000 × 2 × 3 = 24 000 ₸
Қосымша:                       5 000 ₸
---------------------------------------
Жалпы бюджет:                 91 000 ₸
```

---

## Жоба құрылымы

```text
QazaqTrip/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/appai/qazaqtrip/
│   │   │   │   ├── AboutActivity.kt
│   │   │   │   ├── AppDatabase.kt
│   │   │   │   ├── BudgetCalculator.kt
│   │   │   │   ├── ChecklistActivity.kt
│   │   │   │   ├── ChecklistAdapter.kt
│   │   │   │   ├── ChecklistItem.kt
│   │   │   │   ├── ChecklistRepository.kt
│   │   │   │   ├── CreateTripActivity.kt
│   │   │   │   ├── DetailActivity.kt
│   │   │   │   ├── FavoritesFragment.kt
│   │   │   │   ├── HomeFragment.kt
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── OnboardingActivity.kt
│   │   │   │   ├── OnboardingAdapter.kt
│   │   │   │   ├── OnboardingItem.kt
│   │   │   │   ├── Place.kt
│   │   │   │   ├── PlaceAdapter.kt
│   │   │   │   ├── PlaceDetailFragment.kt
│   │   │   │   ├── PlaceRepository.kt
│   │   │   │   ├── ProfileFragment.kt
│   │   │   │   ├── QazaqTripApp.kt
│   │   │   │   ├── ThemeManager.kt
│   │   │   │   ├── Trip.kt
│   │   │   │   ├── TripAdapter.kt
│   │   │   │   ├── TripDao.kt
│   │   │   │   ├── TripsFragment.kt
│   │   │   │   └── WelcomeActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   ├── drawable-nodpi/
│   │   │   │   ├── layout/
│   │   │   │   ├── layout-sw600dp/
│   │   │   │   ├── menu/
│   │   │   │   ├── mipmap/
│   │   │   │   ├── values/
│   │   │   │   └── values-night/
│   │   │   └── AndroidManifest.xml
│   │   ├── test/
│   │   └── androidTest/
│   └── build.gradle.kts
├── gradle/
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
└── README.md
```

---

## Скриншоттар

### Қарсы алу және басты экран

<div align="center">

| Welcome Screen | Onboarding | Басты бет |
| :---: | :---: | :---: |
| <img src="screenshots/welcome.jpg" width="250"> | <img src="screenshots/onboarding.jpg" width="250"> | <img src="screenshots/home.jpg" width="250"> |

</div>

### Туристік орындар және саяхат жоспарлау

<div align="center">

| Туристік орын | Саяхат құру | Саяхаттар |
| :---: | :---: | :---: |
| <img src="screenshots/details.jpg" width="250"> | <img src="screenshots/create_trip.jpg" width="250"> | <img src="screenshots/trips.jpg" width="250"> |

</div>

### Таңдаулылар, дайындық тізімі және статистика

<div align="center">

| Таңдаулылар | Checklist | Профиль |
| :---: | :---: | :---: |
| <img src="screenshots/favorites.jpg" width="250"> | <img src="screenshots/checklist.jpg" width="250"> | <img src="screenshots/profile.jpg" width="250"> |

</div>

### Қосымша интерфейстер

<div align="center">

| Dark Mode | Қосымша туралы | Толық басты бет |
| :---: | :---: | :---: |
| <img src="screenshots/dark_mode.jpg" width="250"> | <img src="screenshots/about.jpg" width="250"> | <img src="screenshots/home_full.jpg" width="250"> |

</div>

### Планшетке арналған Master-Detail интерфейсі

Планшеттерде туристік орындар тізімі мен таңдалған орын туралы толық ақпарат бір экранда көрсетіледі.

<div align="center">

<img src="screenshots/tablet.png" width="850" alt="QazaqTrip Tablet Master-Detail">

**QazaqTrip — Tablet Interface**

</div>

---

## Тестілеу

Қосымшаның негізгі функционалы модульдік, интеграциялық және қолмен тестілеу арқылы тексерілді.

### Unit Testing

BudgetCalculatorTest арқылы келесі жағдайлар тексерілді:

- Қалыпты бюджет есептеу.
- Бір күндік саяхат.
- Нөлдік шығындар.
- Топтық саяхат.
- Теріс мәндер.
- Адам саны нөл болған жағдай.
- Күн саны нөл болған жағдай.
- Үлкен сандық мәндер.

### Database Testing

AppDatabaseTest арқылы Room деректер базасының операциялары тексерілді:

- Саяхат қосу.
- Саяхаттарды оқу.
- Саяхатты өңдеу.
- Саяхатты жою.
- Саяхатты аяқталған деп белгілеу.
- Саяхаттар санын есептеу.
- Аяқталған саяхаттар санын есептеу.
- Жалпы бюджетті есептеу.
- Саяхаттарды іздеу.

### Тестілеу командалары

Windows PowerShell:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest
```

```powershell
.\gradlew.bat :app:lintDebug
```

```powershell
.\gradlew.bat :app:assembleDebug
```

### Тестілеу құрылғылары

| Құрылғы | Android нұсқасы |
|---|---|
| Android Emulator | Android 7.0 — API 24 |
| Medium Tablet Emulator | Android 7.0 — API 24 |
| Xiaomi 2201117TG | Android 11 |

Қосымшаны POCO X6 Pro (HyperOS 3) смартфонында тестілеу барысында RecyclerView элементтерінің бастапқы көрсетілуіне байланысты ақау анықталды. Ақауды жою мақсатында ScrollView компоненті NestedScrollView компонентіне ауыстырылып, RecyclerView өлшемін қайта есептеу механизмі енгізілді. Қайта тестілеу нәтижесінде барлық туристік бағыттардың дұрыс көрсетілуі қамтамасыз етілді.

---

## Орнату нұсқаулығы

### Жүйелік талаптар

- Android Studio
- JDK 21
- Android SDK 35
- Git
- Android 7.0 немесе одан жоғары нұсқадағы құрылғы

### 1. Репозиторийді көшіру

```bash
git clone https://github.com/queen-never-cry-kz/qazaqtripapp-sessionsu26.git
```

### 2. Жоба папкасына өту

```bash
cd qazaqtripapp-sessionsu26
```

### 3. Android Studio арқылы ашу

1. Android Studio бағдарламасын іске қосу.
2. Open батырмасын басу.
3. Жүктелген жоба папкасын таңдау.
4. Gradle Sync аяқталғанын күту.
5. Эмуляторды немесе смартфонды қосу.
6. Run батырмасын басу.

### 4. APK құрастыру

```powershell
.\gradlew.bat :app:assembleDebug
```

Дайын Debug APK файлы:

```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## APK жүктеу

Қосымшаның дайын APK нұсқасы GitHub Releases бөлімінде жарияланады.

[GitHub Releases](https://github.com/queen-never-cry-kz/qazaqtripapp-sessionsu26/releases)

---

## Әзірлеушілер

<div align="center">

### Satbayev University

**2026–2027 оқу жылы**

**Қысқы сессиялық жоба**

| Студенттер |
|---|
| Худабаев Еркін |
| Сабажан Бекжан |

**Сабақ күні:** Сенбі

**Жоба:** QazaqTrip Android Application

</div>

---

## Қорытынды

QazaqTrip жобасы Қазақстанның туристік орындарын таныстыруға және саяхаттарды жоспарлауға арналған мобильді қосымша ретінде әзірленді.

Жобада Android бағдарламалаудың негізгі технологиялары, жергілікті деректер базасы, асинхронды операциялар, адаптивті интерфейс және автоматтандырылған тестілеу қолданылды.

Қосымша пайдаланушыларға туристік бағыттарды зерттеуге, саяхат шығындарын есептеуге және сапарларын тиімді ұйымдастыруға мүмкіндік береді.

---

<div align="center">

<img src="app/src/main/ic_launcher-playstore.png" width="80" alt="QazaqTrip">

### QazaqTrip

**Қазақстанды бірге зерттейік!**

Satbayev University | 2026

</div>