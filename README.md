# Mock-сервис по анализу тональности текста

## Описание
Указанный проект является Spring Boot приложением, имитирующим интеграцию с ИИ-моделью для определения тональности текста, которое возвращает заранее заготовленный Mock-ответ.
<br> 
Данное приложение служит в целях тестового развертывания в кластер Kubernetes (k8s).

## Функциональность

- **Анализ тональности текста** - определяет текст на позитивность
- **REST API** - простой HTTP interface для обращения к приложению
- **Параметризованные запросы** - передача текста через query параметры

## Технологический стек

- **Java 17+**
- **Spring Boot 3.5.8**
- **Gradle Kotlin DSL** (сборка проекта)
- **Spring Web** (REST API)

## Установка и запуск

### Предварительные требования

- Java 17 или выше
- Gradle 8.0+ или используйте встроенный Gradle Wrapper

### Клонирование репозитория

```bash
git clone https://github.com/euchekavelo/sentiment-analyzer-service.git
cd sentiment-analyzer-service
```

### Сборка проекта

```bash
./gradlew build
```

### Запуск приложения

```bash
./gradlew bootRun
```

Приложение запустится на `http://localhost:8080`

### Создание JAR файла

```bash
./gradlew bootJar
java -jar build/libs/sentiment-analyzer-service-0.0.1-SNAPSHOT.jar
```

## API Документация

### Эндпоинт: Анализ тональности

**Запрос:**
```
GET /api/sentiment?text=hello
```

**Параметры:**
- `text` (required, string) - текст для анализа

**Успешный ответ (200 OK):**
```json
{
  "sentiment": "positive"
}
```

**Возможные значения sentiment:**
- `positive` - позитивная тональность
- `can't determine` - не удается определить


### Примеры локального использования

**cURL:**
```bash
curl "http://localhost:8080/api/sentiment?text=hello"
```

## Структура K8s манифестов

Папка `k8s/` содержит следующие манифесты:

- **`deployment.yaml`** - Kubernetes Deployment для развертывания приложения с указанными replicas и resource limits
- **`service.yaml`** - Service для балансировки нагрузки между подами внутри кластера и для доступа по DNS
- **`ingress.yaml`** - Ingress ресурс для маршрутизации HTTP(S) трафика и настройки доменных имен
- **`hpa.yaml`** - HorizontalPodAutoscaler для автоматического масштабирования на основе метрик CPU и памяти
- **`service-monitor.yaml`** - ServiceMonitor для Prometheus для сбора метрик приложения