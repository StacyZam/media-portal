# Система управления контентом

Бэкенд-приложение для управления контентом мультиформатного медиапортала (статьи, видео, подкасты и их эпизоды), дополненное системой вложенных комментариев на MongoDB.

## Стек технологий
- Java 17, Spring Boot 3.3 (Web, Data JPA, Data MongoDB, Validation)
- PostgreSQL 16 + Flyway (основной контент)
- MongoDB 7 (вложенные комментарии и гибкие метаданные)
- Swagger / OpenAPI (springdoc)
- JUnit 5, Mockito, MockMvc (H2 для тестов)
- Docker и Docker Compose

## Требования к окружению
- Docker и Docker Compose (для запуска приложения)
- JDK 17 и Maven 3.9+ (если нужно запускать тесты локально)

## Запуск приложения

Запуск PostgreSQL, MongoDB и приложения одной командой из корня проекта:
```bash
docker compose up --build
```

После запуска:
- **API приложения:** `http://localhost:8080`
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

## Остановка приложения
```bash
docker compose down -v
```
*(флаг `-v` удаляет тома с данными БД, чтобы следующий запуск был на чистой базе)*

## Запуск тестов
```bash
mvn test
```

## Демонстрационный сценарий

Импортируйте файл `postman_collection.json` в Postman или выполните запросы через Swagger UI / `curl`:

1. **Создать статью (PostgreSQL):**
```bash
curl -X POST http://localhost:8080/api/articles \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Введение в Spring Boot",
    "content": "Текст статьи",
    "author": "Иван Петров",
    "publicationDate": "2026-12-10T12:00:00"
  }'
```

2. **Создать комментарий к статье id=1 с произвольными метаданными (MongoDB):**
```bash
curl -X POST http://localhost:8080/api/comments \
  -H "Content-Type: application/json" \
  -d '{
    "contentType": "ARTICLE",
    "contentId": 1,
    "author": "Анна Смирнова",
    "text": "Отличная статья!",
    "metadata": {
      "device": "mobile",
      "rating": 5,
      "tags": ["helpful", "spring"]
    }
  }'
```
*(из ответа скопируйте `id` созданного комментария — подставьте его вместо `<COMMENT_ID>`)*

3. **Добавить вложенный ответ к комментарию:**
```bash
curl -X POST http://localhost:8080/api/comments/<COMMENT_ID>/replies \
  -H "Content-Type: application/json" \
  -d '{
    "author": "Иван Петров",
    "text": "Спасибо за обратную связь!",
    "metadata": {
      "isAuthor": true
    }
  }'
```

4. **Добавить ответ второго уровня (на конкретный ответ, передав `parentReplyId`):**
```bash
curl -X POST http://localhost:8080/api/comments/<COMMENT_ID>/replies \
  -H "Content-Type: application/json" \
  -d '{
    "parentReplyId": "<REPLY_ID>",
    "author": "Анна Смирнова",
    "text": "Ждём новых материалов!",
    "metadata": {
      "verified": true
    }
  }'
```

5. **Получить дерево комментариев для статьи id=1:**
```bash
curl "http://localhost:8080/api/comments?contentType=ARTICLE&contentId=1"
```
