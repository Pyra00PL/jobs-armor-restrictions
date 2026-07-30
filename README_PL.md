# Jobs+ Armor Restrictions 1.2.0

[English version](README.md)

Serwerowy dodatek NeoForge, który egzekwuje restrykcje `use_item` z moda
Item Restrictions, gdy pancerz jest zakładany bezpośrednio przez sloty
ekwipunku.

## Zgodność

- Minecraft 1.21.1
- NeoForge 21.1.244 lub nowszy z gałęzi 1.21.1
- Item Restrictions 9.x
- Arc 9.x
- konfiguracja/datapack Jobs+ 9.x

Mod i jego wymagane zależności należy zainstalować na serwerze oraz klientach.

## Działanie

Item Restrictions potrafi blokować zwykłe czynności przedmiotu, ale pancerz
włożony bezpośrednio do slotu wyposażenia może ominąć oczekiwane sprawdzenie.
Dodatek kilka razy na sekundę kontroluje wszystkie sloty pancerza po stronie
serwera. Niedozwolony pancerz zostaje zdjęty i zwrócony do ekwipunku, a gdy
ekwipunek jest pełny — bezpiecznie upuszczony obok gracza.

Wersja 1.2.0 rozdziela również sprawdzanie craftingu i używania. Wymaganie
Smitha nie może dzięki temu spełnić restrykcji używania przypisanej do Huntera,
Minera, Lumberjacka lub Farmera.

Obsługiwane są między innymi:

- przeciąganie do slotu pancerza
- shift-click
- zakładanie prawym przyciskiem
- inne mechanizmy umieszczające przedmiot w standardowym slocie pancerza

## Instalacja

1. Zainstaluj Jobs+, Item Restrictions, Arc oraz ich wymagane zależności.
2. Skopiuj `jobsarmorrestrictions-1.2.0.jar` do folderu `mods`.
3. Pozostaw w datapacku świata reguły `use_item` wygenerowane przez Jobs
   Generator.

## Kompilacja ze źródeł

Wymagane jest JDK 21. Wyłącznie na potrzeby kompilacji utwórz lokalny folder
`libs` i umieść w nim:

- `itemrestrictions-9.0.0-neoforge.jar`
- `arc-9.0.0-neoforge.jar`
- `architectury-13.0.11-neoforge.jar`

Te pliki innych autorów celowo nie są dołączone do repozytorium. Następnie
uruchom:

```powershell
.\gradlew.bat build
```

Gotowy plik JAR pojawi się w `build/libs`.

## Powiązane projekty

- [Jobs Generator](https://github.com/Pyra00PL/jobs-generator)
- [Jobs+ Requirement Tooltips](https://github.com/Pyra00PL/jobs-requirement-tooltips)

## Licencja

MIT. Jest to niezależny dodatek, niepowiązany z autorami Jobs+, Item
Restrictions ani Arc.

TO NIE JEST OFICJALNY PRODUKT MINECRAFT. PROJEKT NIE JEST ZATWIERDZONY ANI
POWIĄZANY Z MOJANG LUB MICROSOFT.
