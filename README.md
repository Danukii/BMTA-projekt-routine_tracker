# ✨ Routine Tracker

Mobilní aplikace pro Android napsaná v jazyce **Kotlin** pomocí **Jetpack Compose**. Slouží jako komplexní osobní organizér pro sledování denních rutin, návyků, péče o sebe, cvičení, nákupů i osobních financí. Projekt vznikl jako semestrální práce do předmětu *Mobile technologies and applications (BMTA)*.

---

## 📱 Hlavní funkce a obrazovky

Aplikace je rozdělena do 9 tematických záložek s jednotným minimalistickým designem:

- **Today** – Denní přehled s celkovým procentem splnění dne, přepínáním dnů v týdnu, hodinovým rozvrhem, trackery (voda, doplňky, nálada, energie) a návyky.
- **Work** – Správa pracovních a studijních úkolů s ukazatelem progresu.
- **Calendar** – Měsíční kalendář s přehledem událostí a zvýrazněním důležitých dnů.
- **Groceries** – Nákupní seznamy s množstvím položek a týdenním plánovačem jídelníčku.
- **Self-care** – Ranní, večerní a vlasová rutina s odškrtáváním kroků a seznamem produktů.
- **Fitness** – Týdenní cíl tréninků, záznam aktivit, série (streak) a měsíční přehled tréninkových dnů.
- **Notebook** – Jednoduchý prostor pro osobní poznámky a myšlenky.
- **Money** – Sledování měsíčního rozpočtu, příjmů, výdajů podle kategorií a pravidelných plateb.
- **Rules** – Osobní pravidla a nastavení aplikace.

### Další vlastnosti
- 🌗 **Světlý a tmavý režim** (přepínatelný přímo v aplikaci i podle systému)
- 🔄 **Podpora otočení obrazovky** (responzivní rozložení na výšku i na šířku)
- 💾 **Offline ukládání dat** (veškerá data zůstávají uložena v zařízení)

---

## 🛠️ Použité technologie a pojmy

- **Kotlin** – Moderní programovací jazyk pro vývoj Android aplikací.
- **Jetpack Compose** – Deklarativní nástroj pro tvorbu uživatelského rozhraní přímo v Kotlinu (bez klasických XML layoutů).
- **Architektura MVVM (Model–View–ViewModel)** – Návrhový vzor, který odděluje vzhled aplikace (*View*), logiku a stav obrazovky (*ViewModel*) a práci s daty (*Model / Repository*). Díky tomu aplikace neztrácí stav ani při otočení obrazovky.
- **Room Database** – Knihovna nad lokální SQLite databází, která zajišťuje trvalé uložení záznamů v telefonu.
- **Coroutines & StateFlow** – Nástroje pro asynchronní operace na pozadí (práce s databází nezamrzá obrazovku) a reaktivní aktualizaci UI při změně dat.
- **Navigation Compose** – Knihovna pro plynulé přepínání mezi obrazovkami a záložkami.

---

## 📂 Struktura projektu

```text
app/src/main/java/com/example/glowtracker/
├── data/
│   ├── local/          # Room databáze, Entity (tabulky) a DAO (dotazy)
│   └── repository/     # Repozitáře pro sjednocený přístup k datům
├── viewmodel/          # ViewModely držící stav obrazovek (UI State)
├── ui/
│   ├── theme/          # Barvy (Light/Dark), typografie a tvary
│   ├── components/     # Znovupoužitelné prvky (karty, horní lišta, progress bar)
│   └── screens/        # Jednotlivé obrazovky (Today, Work, Calendar, ...)
└── MainActivity.kt     # Vstupní bod aplikace a hlavní navigace
