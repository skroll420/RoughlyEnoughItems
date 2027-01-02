<div align="center">

<img src="fabric/src/main/resources/assets/drimsrecipes/icon.png" width="96" height="96" alt="Drim's Recipes">

# Drim's Recipes

**Minecraft 26.3 · Fabric · Java 25**

[**English**](#english)　·　[**Українська**](#українська)

[Download 1.0.0 · Завантажити JAR](https://github.com/itdrim/DrimsRecipes/releases/download/v1.0.0/DrimsRecipes-1.0.0.jar)　·　[Releases](https://github.com/itdrim/DrimsRecipes/releases)　·　[Issues](https://github.com/itdrim/DrimsRecipes/issues)

</div>

<a name="gallery"></a>

## Gallery · Галерея

Click a screenshot to view it at full size. · Натисніть на знімок, щоб відкрити його в повному розмірі.

<table>
  <tr>
    <td width="50%" align="center" valign="top">
      <a href="docs/screenshots/01-copper.png"><img src="docs/screenshots/01-copper.png" width="100%" alt="Copper blocks, tools and ingot recipes · Мідні блоки, інструменти й рецепти зі зливками"></a>
      <br>
      <strong>Explore copper recipes</strong><br>
      Рецепти з мідними зливками
    </td>
    <td width="50%" align="center" valign="top">
      <a href="docs/screenshots/02-diamonds.png"><img src="docs/screenshots/02-diamonds.png" width="100%" alt="Crafting recipes that use diamonds · Рецепти з діамантами"></a>
      <br>
      <strong>Press <kbd>U</kbd> to see what diamonds can make</strong><br>
      Натисніть <kbd>U</kbd>, щоб побачити, що можна зробити з діамантів
    </td>
  </tr>
  <tr>
    <td width="50%" align="center" valign="top">
      <a href="docs/screenshots/03-inventory.png"><img src="docs/screenshots/03-inventory.png" width="100%" alt="Inventory search results for diamond · Результати пошуку діамантів в інвентарі"></a>
      <br>
      <strong>Search without leaving your inventory</strong><br>
      Шукайте предмети прямо в інвентарі
    </td>
    <td width="50%" align="center" valign="top">
      <a href="docs/screenshots/04-pickaxe.png"><img src="docs/screenshots/04-pickaxe.png" width="100%" alt="Three diamonds and two sticks in a crafting grid · Три діаманти й дві палиці в сітці крафту"></a>
      <br>
      <strong>Press <kbd>R</kbd> to see the diamond pickaxe recipe</strong><br>
      Натисніть <kbd>R</kbd>, щоб побачити рецепт діамантової кирки
    </td>
  </tr>
</table>

---

## English

**Drim's Recipes** lets you look up recipes without leaving your inventory. Hover over a chest to see how to craft it, then hover over a plank to find everything you can make with it. Save the items you use most as favorites.

This Fabric fork of [Roughly Enough Items](https://github.com/shedaniel/RoughlyEnoughItems) loads recipes on your client by default. You can browse crafting and brewing recipes even when the server doesn't have Drim's Recipes installed.

[Gallery](#gallery) · [Install](#installation) · [Search and controls](#search-and-controls) · [Multiplayer](#multiplayer) · [Item grants](#item-grants) · [Build and credits](#build-and-credits)

### Installation

1. Use **Minecraft 26.3**, **Java 25** and [Fabric Loader](https://fabricmc.net/use/installer/) **0.19.0 or newer**.
2. Download versions of [Fabric API](https://modrinth.com/mod/fabric-api), [Architectury API](https://modrinth.com/mod/architectury-api) **22.0.0+** and [Cloth Config](https://modrinth.com/mod/cloth-config) built for **Fabric 26.3**.
3. Put the three dependencies and [DrimsRecipes-1.0.0.jar](https://github.com/itdrim/DrimsRecipes/releases/tag/v1.0.0) in your instance's `mods` folder. Remove the original REI and any older Drim's Recipes JAR before launching.

> [!TIP]
> **Empty item list?** Open your inventory and type `stone` in the search field at the bottom. By default, the item panel stays hidden until you search. You can change this behavior, the dark theme, continuous scrolling and search bar position in settings.

### Search and controls

Try `minecraft:chest` for an item ID, `@minecraft` for a mod or `$planks` for an item tag. Hover over an item before using the default shortcuts.

| Key | Action |
| :---: | --- |
| <kbd>R</kbd> | Show recipes that make this item |
| <kbd>U</kbd> | Show recipes that use this item |
| <kbd>A</kbd> | Add or remove a favorite |
| <kbd>Backspace</kbd> | Return to the previous recipe screen |

### Multiplayer

| Recipe source | What you see |
| --- | --- |
| **Local** · default | Recipes available to your client. The mod keeps local recipe tags separate from server tags. |
| **Auto** | Uses local recipes until the server sends its REI recipe list. |
| **Server** | Shows only recipes sent by the server, with no local fallback. |
| **Hybrid** · experimental | Local recipes plus compatible updates from the vanilla recipe book and REI server packets. The mod keeps these updates through local reloads and clears them on disconnect. |

Choose a mode in **Settings → Filtering → Advanced → Recipe source** and reconnect to apply it. Server-only recipes can be missing if the server never sends them. The server decides whether you can craft an item.

### Item grants

Item grants are **off by default**. For Survival, enable commands in your world or make sure you have permission to use `/give` on the server.

1. In **Cheats**, turn on **Enable item cheat feature**. Set **Mode** to enabled for Survival as well as Creative.
2. Set **Method → Give** to send items to your inventory. **Grab** places them on the cursor.
3. Click an item for one, or hold <kbd>Shift</kbd> while clicking for a stack with the default amount setting.

If your server uses a custom command, click **Cheats → Advanced → Give Command** to edit the template. The default is `/give {player_name} {item_identifier}{nbt} {count}`.

### Build and credits

<details>
<summary>Build from source, report a bug or check attribution</summary>

Run `./gradlew :fabric:build :runtime:test` with Java 25, or `gradlew.bat :fabric:build :runtime:test` on Windows. The installable JAR is in `fabric/build/libs/`. Skip files ending in `-raw.jar` or `-sources.jar`.

[Check builds](https://github.com/itdrim/DrimsRecipes/actions) · [Report a bug](https://github.com/itdrim/DrimsRecipes/issues). Include versions, game mode and steps to reproduce. Remove private details from logs and screenshots.

- [itDrim](https://www.twitch.tv/itdrim) founded and maintains the fork, directs development and tests it in game.
- **shedaniel and REI contributors** created the original code and assets. The [MIT license](LICENSE) and original notices are preserved.
- Tag isolation adapts [REI #2125](https://github.com/shedaniel/RoughlyEnoughItems/pull/2125) by NineOfGaming. The source retains credit to JEI and mezz.
- Generative AI assisted with code, translations, documentation, test planning and the programmatically drawn in-game icon. The icon is intended for in-game use only. This independent fork has no official affiliation with or endorsement from the original REI author.

</details>

[Українська ↓](#українська)

---

## Українська

**Drim's Recipes** дає змогу переглядати рецепти прямо в інвентарі. Наведіть курсор на скриню, щоб дізнатися, як її зробити, а потім на дошку, щоб побачити, що ще можна з неї змайструвати. Предмети, якими часто користуєтеся, додавайте до обраного.

Цей форк [Roughly Enough Items](https://github.com/shedaniel/RoughlyEnoughItems) для Fabric за замовчуванням завантажує рецепти на вашому клієнті. Ви можете переглядати рецепти крафту й зіллєваріння, навіть якщо на сервері немає Drim's Recipes.

[Галерея](#gallery) · [Встановлення](#встановлення) · [Пошук і керування](#пошук-і-керування) · [Гра на сервері](#гра-на-сервері) · [Видача предметів](#видача-предметів) · [Збірка й авторство](#збірка-й-авторство)

### Встановлення

1. Виберіть **Minecraft 26.3**, **Java 25** і [Fabric Loader](https://fabricmc.net/use/installer/) **версії 0.19.0 або новішої**.
2. Завантажте [Fabric API](https://modrinth.com/mod/fabric-api), [Architectury API](https://modrinth.com/mod/architectury-api) **22.0.0+** і [Cloth Config](https://modrinth.com/mod/cloth-config). Для кожної бібліотеки виберіть версію під **Fabric 26.3**.
3. Покладіть три бібліотеки й [DrimsRecipes-1.0.0.jar](https://github.com/itdrim/DrimsRecipes/releases/tag/v1.0.0) у папку `mods` своєї збірки. Перед запуском приберіть оригінальний REI та попередні версії Drim's Recipes.

> [!TIP]
> **Список предметів порожній?** Відкрийте інвентар і введіть `камінь` у поле пошуку внизу. За замовчуванням панель предметів з’являється лише після початку пошуку. У налаштуваннях можна змінити цю поведінку, темну тему, безперервне прокручування та розташування поля пошуку.

### Пошук і керування

Спробуйте `minecraft:chest` для пошуку за ідентифікатором, `@minecraft` для пошуку за модом або `$planks` для пошуку за тегом. Щоб скористатися стандартними клавішами, наведіть курсор на предмет.

| Клавіша | Дія |
| :---: | --- |
| <kbd>R</kbd> | Показати, як створити предмет |
| <kbd>U</kbd> | Показати рецепти, у яких потрібен цей предмет |
| <kbd>A</kbd> | Додати предмет до обраного або вилучити його звідти |
| <kbd>Backspace</kbd> | Повернутися до попереднього екрана рецептів |

### Гра на сервері

| Джерело рецептів | Що відображається |
| --- | --- |
| **Локальний (типовий)** | Рецепти, доступні на вашому клієнті. Мод зберігає локальні теги рецептів окремо від серверних. |
| **Авто** | Мод використовує локальні рецепти, доки сервер не надішле список рецептів REI. |
| **Серверний** | У каталозі є лише рецепти, які надіслав сервер. |
| **Гібридний (експериментальний)** | Локальні рецепти й сумісні оновлення зі стандартної книги рецептів та серверних пакетів REI. Мод зберігає ці оновлення під час перезавантаження каталогу й очищає їх після виходу із сервера. |

Виберіть режим у меню **Налаштування → Фільтрація → Розширені → Джерело рецептів**. Щоб зміни набули чинності, під’єднайтеся до сервера знову. Якщо сервер не передає власні рецепти, вони можуть не з’явитися в каталозі. Чи можна створити предмет, визначає сервер.

### Видача предметів

За замовчуванням видачу **вимкнено**. Для виживання увімкніть команди у своєму світі або переконайтеся, що на сервері маєте дозвіл на `/give`.

1. У розділі **Чити** увімкніть **Дозволити режим видачі предметів**. У полі **Режим** увімкніть видачу також для виживання.
2. Виберіть **Спосіб → Видача**, щоб отримувати предмети в інвентар. **Захоплення** кладе предмет під курсор.
3. За стандартних налаштувань звичайне клацання дає один предмет, а клацання з <kbd>Shift</kbd> — цілий стос.

Якщо на сервері діє інша команда, відкрийте **Чити → Розширені → Команда видачі** й натисніть на шаблон, щоб змінити його. Стандартний шаблон — `/give {player_name} {item_identifier}{nbt} {count}`.

### Збірка й авторство

<details>
<summary>Як зібрати мод, повідомити про помилку та переглянути авторство</summary>

З Java 25 виконайте `./gradlew :fabric:build :runtime:test`, а у Windows — `gradlew.bat :fabric:build :runtime:test`. Готовий JAR з’явиться в `fabric/build/libs/`. Для гри виберіть файл без суфіксів `-raw.jar` та `-sources.jar`.

[Перевірити збірки](https://github.com/itdrim/DrimsRecipes/actions) · [Повідомити про помилку](https://github.com/itdrim/DrimsRecipes/issues). Вкажіть версії, режим гри й кроки для відтворення проблеми. Приберіть приватні дані з журналів і знімків екрана.

- [itDrim](https://www.twitch.tv/itdrim) заснував і підтримує форк, визначає напрям розробки й тестує мод у грі.
- **shedaniel та учасники REI** створили оригінальний код і ресурси. [Ліцензію MIT](LICENSE) та згадки про авторів збережено.
- Ізоляцію тегів адаптовано з [REI #2125](https://github.com/shedaniel/RoughlyEnoughItems/pull/2125) від NineOfGaming. У коді збережено згадки про JEI та mezz.
- Генеративний ШІ допомагав із кодом, перекладами, документацією, плануванням тестів і програмним створенням ігрової іконки. Іконка призначена для гри й не розрахована на сторінку Modrinth. Це незалежний форк без офіційного зв’язку з автором REI чи його схвалення.

</details>

[↑ English](#english)
