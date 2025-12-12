# Инструкция по запуску проекта в IntelliJ IDEA

## 📋 Предварительные требования

1. **IntelliJ IDEA** (Community или Ultimate версия)
2. **Java JDK 17** или выше
3. **PostgreSQL** установлен и запущен
4. **Maven** (обычно встроен в IntelliJ IDEA)

---

## 🚀 Пошаговая инструкция

### Шаг 1: Открытие проекта

1. Запустите **IntelliJ IDEA**
2. Выберите **File → Open** (или **File → Open Project**)
3. Перейдите в папку `delivery-service` (не в корень DeliveryApp, а именно в delivery-service)
4. Нажмите **OK**

### Шаг 2: Настройка JDK

1. Откройте **File → Project Structure** (или нажмите `Ctrl+Alt+Shift+S`)
2. В разделе **Project**:
   - **Project SDK**: Выберите **JDK 17** или выше
   - Если JDK не установлен, нажмите **New...** и укажите путь к JDK
3. **Project language level**: Выберите **17** или выше
4. Нажмите **OK**

### Шаг 3: Настройка базы данных PostgreSQL

#### 3.1. Создание базы данных

1. Откройте **pgAdmin** или любой другой клиент PostgreSQL
2. Подключитесь к серверу PostgreSQL
3. Создайте новую базу данных:
   ```sql
   CREATE DATABASE deliveryapp;
   ```
4. Запомните:
   - **Имя базы данных**: `deliveryapp`
   - **Порт**: обычно `5432`
   - **Имя пользователя**: обычно `postgres`
   - **Пароль**: ваш пароль PostgreSQL

#### 3.2. Настройка подключения в проекте

1. Откройте файл `src/main/resources/application.properties`
2. Обновите следующие строки:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/deliveryapp
   spring.datasource.username=postgres
   spring.datasource.password=ваш_пароль
   ```
3. Замените `ваш_пароль` на реальный пароль от PostgreSQL

### Шаг 4: Настройка Maven

1. Откройте **File → Settings** (или `Ctrl+Alt+S`)
2. Перейдите в **Build, Execution, Deployment → Build Tools → Maven**
3. Убедитесь что:
   - **Maven home path**: Указан путь к Maven (или используется встроенный)
   - **User settings file**: Указан путь к `settings.xml` (опционально)
   - **Local repository**: Указан путь к локальному репозиторию Maven
4. Нажмите **OK**

### Шаг 5: Загрузка зависимостей

1. IntelliJ IDEA автоматически обнаружит файл `pom.xml` и предложит загрузить зависимости
2. Если этого не произошло:
   - Откройте файл `pom.xml`
   - В правом верхнем углу появится уведомление **"Maven projects need to be imported"**
   - Нажмите **Import Maven Project** или **Enable Auto-Import**
3. Дождитесь завершения загрузки зависимостей (прогресс в правом нижнем углу)

### Шаг 6: Настройка конфигурации запуска

#### Вариант 1: Автоматическая настройка (рекомендуется)

1. Откройте файл `src/main/java/com/deliveryapp/backend/DeliveryServiceApplication.java`
2. Найдите метод `main()` с аннотацией `@SpringBootApplication`
3. Нажмите на зеленую стрелку слева от метода `main()`
4. Выберите **Run 'DeliveryServiceApplication'**
5. IntelliJ IDEA автоматически создаст конфигурацию запуска

#### Вариант 2: Ручная настройка

1. Нажмите **Run → Edit Configurations...** (или `Shift+Alt+F10` → `Edit Configurations`)
2. Нажмите **+** (Add New Configuration)
3. Выберите **Spring Boot**
4. Заполните поля:
   - **Name**: `DeliveryService`
   - **Main class**: `com.deliveryapp.backend.DeliveryServiceApplication`
   - **Working directory**: `$PROJECT_DIR$/delivery-service`
   - **Use classpath of module**: `delivery-service`
5. Нажмите **OK**

### Шаг 7: Запуск приложения

1. Убедитесь что PostgreSQL запущен и база данных `deliveryapp` создана
2. Выберите конфигурацию **DeliveryService** в выпадающем списке запуска (вверху справа)
3. Нажмите кнопку **Run** (зеленая стрелка) или нажмите `Shift+F10`
4. Дождитесь запуска приложения

### Шаг 8: Проверка запуска

После запуска вы должны увидеть в консоли:
```
Started DeliveryServiceApplication in X.XXX seconds
```

Приложение будет доступно по адресу: **http://localhost:8080**

---

## 🧪 Тестирование API

### Использование встроенного HTTP клиента IntelliJ IDEA

1. Создайте файл `test-api.http` в корне проекта `delivery-service`
2. Добавьте следующие запросы:

```http
### Регистрация пользователя
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "name": "Иван Иванов",
  "phoneNumber": "+79991234567",
  "password": "password123",
  "userType": "USER"
}

### Регистрация курьера
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
  "name": "Петр Петров",
  "phoneNumber": "+79997654321",
  "password": "password123",
  "userType": "COURIER",
  "transportType": "BIKE",
  "transportNumber": "AB1234"
}

### Вход пользователя
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "phoneNumber": "+79991234567",
  "password": "password123",
  "userType": "USER"
}

### Вход курьера
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "phoneNumber": "+79997654321",
  "password": "password123",
  "userType": "COURIER"
}

### Создание заказа (требует токен)
POST http://localhost:8080/api/orders
Authorization: Bearer YOUR_TOKEN_HERE
Content-Type: application/json

{
  "pointALatitude": 55.7558,
  "pointALongitude": 37.6173,
  "pointBLatitude": 55.7520,
  "pointBLongitude": 37.6156,
  "transportType": "BIKE",
  "paymentMethod": "CASH",
  "paymentAmount": 250.00
}

### Получение всех заказов
GET http://localhost:8080/api/orders

### Получение профиля пользователя (требует токен)
GET http://localhost:8080/api/users/profile
Authorization: Bearer YOUR_TOKEN_HERE
```

3. Нажмите на зеленую стрелку слева от запроса для его выполнения
4. Замените `YOUR_TOKEN_HERE` на токен из ответа входа

---

## 🐛 Решение проблем

### Проблема: "Cannot resolve symbol"

**Решение**:
1. **File → Invalidate Caches / Restart...**
2. Выберите **Invalidate and Restart**
3. Дождитесь переиндексации проекта

### Проблема: "Port 8080 is already in use"

**Решение**:
1. Измените порт в `application.properties`:
   ```properties
   server.port=8081
   ```
2. Или остановите процесс, использующий порт 8080

### Проблема: "Connection to database failed"

**Решение**:
1. Убедитесь что PostgreSQL запущен
2. Проверьте настройки в `application.properties`
3. Проверьте что база данных `deliveryapp` создана
4. Проверьте правильность пароля

### Проблема: "Maven dependencies not found"

**Решение**:
1. **File → Settings → Build Tools → Maven**
2. Нажмите **Reload All Maven Projects**
3. Или выполните в терминале:
   ```bash
   mvn clean install
   ```

### Проблема: "Lombok annotations not working" или "cannot find symbol: method getName()"

**Решение**:
1. **Установите плагин Lombok** (если еще не установлен):
   - **File → Settings → Plugins** (или `Ctrl+Alt+S` → Plugins)
   - Найдите **Lombok** в Marketplace
   - Нажмите **Install**
   - Перезапустите IntelliJ IDEA

2. **Включите обработку аннотаций**:
   - **File → Settings → Build, Execution, Deployment → Compiler → Annotation Processors**
   - Включите **Enable annotation processing**
   - Нажмите **Apply** и **OK**

3. **Пересоберите проект**:
   - **Build → Rebuild Project** (или `Ctrl+Shift+F9`)
   - Или **File → Invalidate Caches / Restart...** → **Invalidate and Restart**

4. **Если проблема сохраняется**:
   - Убедитесь, что в `pom.xml` есть зависимость Lombok (она есть)
   - Проверьте, что Maven правильно настроен:
     - **File → Settings → Build Tools → Maven → Importing**
     - Включите **Import Maven projects automatically**
   - Выполните **Maven → Reload Project** (правой кнопкой на `pom.xml` → **Maven → Reload Project**)

---

## 📝 Дополнительные настройки

### Настройка форматирования кода

1. **File → Settings → Editor → Code Style → Java**
2. Настройте форматирование по своему вкусу
3. Или импортируйте готовый стиль (например, Google Java Style)

### Настройка автодополнения

1. **File → Settings → Editor → General → Code Completion**
2. Включите все нужные опции автодополнения

### Настройка Git (если используется)

1. **File → Settings → Version Control → Git**
2. Укажите путь к исполняемому файлу Git
3. Нажмите **Test** для проверки

---

## 🎯 Горячие клавиши

- `Shift+F10` - Запустить приложение
- `Shift+F9` - Запустить в режиме отладки
- `Ctrl+Shift+F10` - Запустить текущий класс
- `Ctrl+F9` - Скомпилировать проект
- `Alt+Enter` - Быстрые исправления
- `Ctrl+Space` - Автодополнение
- `Ctrl+Shift+A` - Найти действие
- `Double Shift` - Поиск везде

---

## ✅ Проверка успешной настройки

После выполнения всех шагов вы должны иметь возможность:

1. ✅ Открыть проект в IntelliJ IDEA
2. ✅ Видеть все файлы проекта в структуре
3. ✅ Видеть что все зависимости загружены (нет красных подчеркиваний)
4. ✅ Запустить приложение без ошибок
5. ✅ Видеть в консоли "Started DeliveryServiceApplication"
6. ✅ Выполнить HTTP запросы к API

---

## 📚 Полезные ссылки

- [Документация Spring Boot](https://spring.io/projects/spring-boot)
- [Документация IntelliJ IDEA](https://www.jetbrains.com/help/idea/)
- [Документация PostgreSQL](https://www.postgresql.org/docs/)

---

**Удачи в разработке! 🚀**

