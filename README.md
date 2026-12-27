# 📚 QA Guru Book Club — UI & API Test Automation

<p align="center">
  <strong>Автоматизация тестирования веб-приложения QA Guru Book Club</strong>
  <br>
  API Testing · UI Testing · Allure · Jenkins
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white">
  <img src="https://img.shields.io/badge/Gradle-8.14.3-02303A?style=for-the-badge&logo=gradle&logoColor=white">
  <img src="https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white">
  <img src="https://img.shields.io/badge/REST_Assured-API-4B9E48?style=for-the-badge">
  <img src="https://img.shields.io/badge/Selenide-UI-4B9E48?style=for-the-badge">
  <img src="https://img.shields.io/badge/Allure-Report-FF6B6B?style=for-the-badge&logo=allure&logoColor=white">
  <img src="https://img.shields.io/badge/Jenkins-CI%2FCD-D24939?style=for-the-badge&logo=jenkins&logoColor=white">
</p>

---

## 🎯 О проекте

Проект автоматизации тестирования веб-приложения [Book Club](https://book-club.qa.guru).

В проекте реализованы API и UI автотесты, проверяющие основные пользовательские сценарии, бизнес-логику приложения и обработку ошибок.

## 🧪 Область тестирования

### 🔌 API Testing

- Регистрация и авторизация пользователей
- Получение, изменение и удаление пользовательских данных
- Создание, получение, редактирование и удаление книжных клубов
- Управление участием в клубах
- Создание и редактирование отзывов
- Проверка валидации и обработки ошибок
- Проверка HTTP-статусов и содержимого ответов

### 🖥 UI Testing

- Создание книжного клуба
- Просмотр списка собственных клубов
- Вступление в книжный клуб
- Просмотр информации о клубе
- Удаление книжного клуба
- Проверка ограничений пользовательских действий
- Создание и редактирование отзывов
- Проверка валидации форм и сообщений об ошибках

## 🛠 Технологический стек

| Инструмент | Назначение |
|:---|:---|
| Java 21 | Язык программирования |
| Gradle 8.14.3 | Сборка проекта |
| JUnit 5 | Организация и запуск тестов |
| REST Assured | API-автоматизация |
| Selenide | UI-автоматизация |
| Allure | Тестовая отчётность |
| Jenkins | CI/CD |
| Selenoid | Удалённый запуск браузеров |

## 📊 Allure Report

Для анализа результатов тестирования используется Allure Report.

Отчёты содержат результаты выполнения тестов, шаги сценариев, информацию об ошибках и дополнительные материалы.

### Примеры отчётов

**Общая статистика**

<p align="center">
  <img src="images/allure-overview.png" width="90%" alt="Allure Overview">
</p>

**Детализация тестового сценария и шагов выполнения**

<p align="center">
  <img src="images/allure-test.png" width="90%" alt="Allure Test Details">
</p>

## ⚙️ CI/CD

Запуск автоматизированных тестов выполняется через Jenkins.

В процессе сборки:
- Запускаются автоматизированные тесты.
- Формируются результаты Allure.
- Сохраняются артефакты выполнения.
- Отчёты доступны для анализа после завершения сборки.

## 🚀 Запуск проекта

Клонировать репозиторий:

```bash
git clone <repository-url>
cd <project-directory>