# Original README
**Workshop for the Integration Tests Webinar.**

In this workshop, we have our own service which calls external dependency - Google Translation Service. The goal of the workshop is to create tests by mocking external dependency, making sure it gets called whenever expected, and that it is not - when it shouldn't be.

`MyTranslationServiceTest_TODO` has the test templates created. The task is to fill those templates with corresponding code.

# My README
# IntegrationTestsWorkshop
Домашнее задание по теме "Основы интеграционного тестирования" (ProductStar)

# Постановка задачи
Домашнее задание
- В домашнем задании к этому уроку предлагаем вам самим выполнить задание из воркшопа: написать интеграционный тест, замокировав вызов Google Translate API.
- Напишите код для всех трех тестовых методов в соответствии с документацией к каждому методу. На проверку вышлите ссылку на свой репозиторий или предоставьте полностью код файла src/test/java/org/mycompany/MyTranslationServiceTest_TODO.java.
- Ссылка на оригинальное задание https://github.com/EkaterinaMikrukova/IntegrationTestsWorkshop

## Подключенные зависимости и плагины
- junit-jupiter - это основной движок тестирования для JUnit 5, отвечающий за запуск тестов
- junit-bom - это артефакт для управления зависимостями в проектах с JUnit 5, опубликованный как org.junit:junit-bom. Это спецификация, которая упрощает управление зависимостями при использовании нескольких компонентов JUnit 5
- mockito-junit-jupiter расширение для фреймворка JUnit 5 («Jupiter»), которое позволяет интегрировать фреймворк Mockito для создания фиктивных объектов (моков) в тесты

## Описание основных файлов
- main/java/org/mycompany/MyTranslationService.java - основной класс для обращения к Google Api
- main/java/org/mycompany/MyTranslationServiceException.java - класс для исключения(RuntimeException) по обращению к сервису Google API
- main/java/org/mycompany/Main.java - исполняемая программа для пробного перевода("Hello world." чисто для себя, побаловаться)

- test/java/org/mycompany/MyTranslationServiceTest_TODO.java - интеграционные тесты задания

## Дополнительная информация

Скачал проект с инета, дописал тестирование, выставил в своём репозитарии под тем же названием.
