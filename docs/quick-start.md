## 📋 Требования
Базовое понимание принципов 
[**Domain-Driven Design** и **Clean Architecture**](ddd-principles.md)

Перед запуском убедитесь, что установлены следующие инструменты:

### ✅ Gradle 9.0.0

Используется для сборки проекта и управления зависимостями.

```bash
gradle --version
```

Установка:

MacOS / Linux / Windows → https://gradle.org/install/

---

### ✅ Kotlin 2.2.10

```bash
kotlinc -version
```

Установка:  
https://kotlinlang.org/docs/command-line.html

---

### ✅ Java SDK 21

```bash
java -version
```

Установка:  
https://adoptium.net/

---

### ✅ Docker
Для запуска приложения и интеграционных тестов.

```bash
docker --version
```

Установка:

- Linux → https://docs.docker.com/engine/install/
- MacOS / Windows → https://www.docker.com/products/docker-desktop

---

### ✅ Make

Используется для запуска скриптов проекта.

```bash
make --version
```

Установка Make

### 🍎 MacOS
Make обычно уже установлен.  
Если нет:

```bash
xcode-select --install
```

### 🐧 Linux

Обычно установлен по умолчанию. Если нет:

### Ubuntu / Debian
```bash
sudo apt install make
```

### Fedora
```bash
sudo dnf install make
```

### 🪟 Windows

Make не установлен по умолчанию.

Make входит в состав Git for Windows:  
https://git-scm.com/downloads

---

## ▶️ Запуск проекта

```bash
make run
```
⚠️ Важно: для запуска приложения должен быть запущен Docker

После запуска откройте браузер:

👉 http://localhost:8080

Если отображается:

```
Hello World!
```

Приложение успешно запущено!

---

## 📚 REST API документация

Доступна по адресу:

👉 http://localhost:8080/swagger-ui/index.html

---

## 🧪 Запуск тестов

```bash
make tests
```

⚠️ Важно: для запуска тестов должен быть запущен Docker, так как интеграционные тесты выполняются внутри контейнеров.

## 🛑 Остановка приложения

```bash
make stop
```

## 🧹 Очистка Docker образов

```bash
make clean
```

---

# 🧰 Полезные команды

| Команда | Описание             |
|----------|----------------------|
| make compile | Компиляция классов   |
| make build | Сборка проекта       | 
| make detekt | Проверка codestyle   |
| make tests | Запуск тестов        |
| make run | Запуск приложения    |
| make stop | Остановка приложения |
| make clean | Очистка Docker образов |
