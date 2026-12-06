# UI-тесты «Электронного города»

Учебный проект проверяет главную страницу сайта провайдера и переходы в каталог услуг. Стек — Java, JUnit 5, Selenide, Gradle Wrapper и Allure. [Сайт «Электронного города»](https://2090000.ru/)

## Что покрыто

| Сценарий | Ожидаемый результат |
| --- | --- |
| Открыть главную страницу | Видны логотип, кнопка «Оплатить», ссылка «Личный кабинет» и заголовок. Названия и порядок пяти пунктов меню совпадают с ожидаемыми. |
| Выбрать «Интернет», «ТВ» или «Оборудование» | Проверяются точный адрес раздела (`/internet/`, `/televidenie/` или `/equipment/`) и характерный для него текст. Для каждого пункта выполняется отдельная проверка. |

Итого четыре выполнения в двух методах. Сценарии находятся в [MainPageTests.java](src/test/java/tests/MainPageTests.java), главная страница — в [MainPage.java](src/test/java/pages/MainPage.java), шапка и меню — в [HeaderComponent.java](src/test/java/pages/components/HeaderComponent.java), ожидаемые заголовок и пути — в [TestData.java](src/test/java/testdata/TestData.java). Для FAQ, оплаты, интернета и оборудования заведены классы под будущие сценарии.

## Локальный запуск

Для проверенного варианта нужны JDK 17, Chrome и доступ к сайту. Из корня проекта выполните команду для запуска без окна браузера. На Windows используйте `gradlew.bat` вместо `./gradlew`.

```bash
./gradlew clean test -Dheadless=true
```

Чтобы запустить только навигацию и увидеть окно браузера:

```bash
./gradlew test --tests 'tests.MainPageTests.navigationMenuTest'
```

JUnit-отчёт открывается из `build/reports/tests/test/index.html`. Файлы для Allure и TestOps появляются в `build/allure-results/`. Для просмотра Allure Report локально выполните `./gradlew allureServe`.

## Jenkins и Selenoid

Для подготовленной Jenkins-задачи передайте параметры как системные свойства Gradle. Пример команды для агента Linux:

```bash
./gradlew clean test -Dbrowser=chrome -DbrowserSize=1920x1080 \
  -DremoteUrl="$SELENOID_HOST_PATH" -DremoteCredentials="$SELENOID_CREDENTIALS"
```

| Свойство | Значение |
| --- | --- |
| `browser`, `browserVersion` | По умолчанию `chrome`, версия не задана. Второй поддерживаемый браузер — `firefox`. |
| `browserSize`, `headless` | По умолчанию `1920x1080` и `false`. |
| `baseUrl` | По умолчанию `https://2090000.ru/`. |
| `remoteUrl` | Хост и путь, например `selenoid.example.org/wd/hub`. Код добавляет `https://`. Пустое значение включает локальный запуск. |
| `remoteCredentials` | При необходимости передайте `логин:пароль` из Jenkins Credentials. |

Для публикации Allure Report укажите каталог результатов `build/allure-results`. В карточке теста доступны шаги, скриншот и исходный HTML страницы. При удалённом запуске тест запрашивает запись видео. Ссылка на видео по умолчанию ведёт в `/video/` на хосте Selenoid. Для отдельного видеохранилища передайте `-DvideoBaseUrl=https://video.example.org/video/`. Для Chrome к результату также прикладывается лог браузера.

<!-- Ссылка на Jenkins-задачу после первого прогона -->
<!-- ![Запуск в Jenkins](docs/screenshots/jenkins-build.png) -->
<!-- ![Шаги и вложения теста в Allure Report](docs/screenshots/allure-report.png) -->

## Первый запуск в Allure TestOps

1. Откройте свой проект TestOps. Для первой проверки подойдёт и упавший тест. В **Launches → Import** загрузите содержимое `build/allure-results/` одного свежего прогона вместе с вложениями.
2. Откройте созданный запуск. Проверьте статусы четырёх выполнений и откройте шаги и скриншот одного теста. Закройте запуск через **Close launch**, затем откройте **Test cases** и проверьте созданные автокейсы. [Первый импорт](https://docs.qameta.io/getting-started/first-evaluation/run-an-automated-test/)
3. Для следующих сборок подключите плагин **Allure TestOps** в Jenkins. В глобальных настройках укажите адрес TestOps и учётные данные с API-токеном. Для Freestyle включите **Build Environment → Allure: upload results**. Для Pipeline оберните шаг запуска тестов в `withAllureUpload` через Pipeline Syntax. Выберите сервер, числовой ID проекта и путь `build/allure-results`. Запустите сборку и проверьте, что в **Launches** появился запуск с результатами этой сборки. [Интеграция Jenkins](https://docs.qameta.io/reference/integrations/ci-systems/jenkins/)
4. Для смешанного плана создайте в **Test cases** ручной кейс «Открыть форму оплаты». Шаги — открыть главную, нажать «Оплатить». Ожидаемый результат — открылась страница оплаты. В **Test plans** создайте план «Главная страница» и включите в него ручной кейс и автокейсы навигации. Для запуска автоматической части из TestOps настройте обратную связь с Jenkins по инструкции выше. [Совместный запуск ручных и автоматизированных тестов](https://docs.qameta.io/use-testops/test-plans-and-launches/upload-to-a-single-launch/)

<!-- Ссылка на тест-план после создания -->
<!-- ![Состав тест-плана в Allure TestOps](docs/screenshots/testops-plan.png) -->
<!-- ![Запуск в Allure TestOps](docs/screenshots/testops-launch.png) -->

## Уведомление в Telegram

После первого запуска Jenkins сверьте число выполнений и статусы в сообщении бота с отчётом той же сборки.

<!-- ![Уведомление бота о сборке](docs/screenshots/telegram.png) -->

## Куда загрузить скриншоты

Сохраните PNG в [docs/screenshots/](docs/screenshots/) и снимите HTML-комментарий с соответствующей строки изображения выше. В GitHub файлы можно загрузить через **Add file → Upload files** внутри этой папки.

| Имя файла | Что показать |
| --- | --- |
| `jenkins-build.png` | Номер сборки и её результат |
| `allure-report.png` | Открытый тест с шагами и вложениями |
| `testops-plan.png` | Ручной и автоматизированные кейсы в одном плане |
| `testops-launch.png` | Статусы проверок в запуске |
| `telegram.png` | Сообщение бота по той же сборке |
