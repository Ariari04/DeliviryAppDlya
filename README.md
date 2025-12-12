# Delivery Service - Backend API

Сервис для управления доставкой с поддержкой клиентов и курьеров.

## 📚 Документация

- **[API_DOCUMENTATION.md](./API_DOCUMENTATION.md)** - Полная документация по API
- **[ANDROID_INTEGRATION_GUIDE.md](./ANDROID_INTEGRATION_GUIDE.md)** - Руководство по интеграции Android приложения
- **[MISSING_COMPONENTS.md](./MISSING_COMPONENTS.md)** - Список отсутствующих компонентов

## 🚀 Быстрый старт

### Требования
- Java 17+
- PostgreSQL
- Maven 3.6+

### Установка

1. **Клонируйте репозиторий**
```bash
git clone <repository-url>
cd delivery-service
```

2. **Настройте базу данных**
```sql
CREATE DATABASE deliveryapp;
```

3. **Обновите `application.properties`**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/deliveryapp
spring.datasource.username=your_username
spring.datasource.password=your_password
```

4. **Запустите приложение**
```bash
./mvnw spring-boot:run
```

Сервер будет доступен по адресу: `http://localhost:8080`

## 📡 Доступные Endpoints

### Аутентификация (публичные)
- `POST /api/auth/register` - Регистрация пользователя или курьера
- `POST /api/auth/login` - Вход в систему

### Защищенные Endpoints
> ⚠️ **Требуют заголовок**: `Authorization: Bearer <token>`

**В настоящее время защищенные endpoints не реализованы. См. [MISSING_COMPONENTS.md](./MISSING_COMPONENTS.md)**

## 🛠 Технологии

- **Spring Boot** 3.5.7
- **PostgreSQL** - база данных
- **Spring Security** - безопасность
- **JWT** - аутентификация
- **Hibernate/JPA** - ORM

## 📱 Для Android разработчиков

См. подробное руководство: [ANDROID_INTEGRATION_GUIDE.md](./ANDROID_INTEGRATION_GUIDE.md)

### Пример запроса регистрации:
```kotlin
val request = RegistrationRequest(
    name = "Иван Иванов",
    phoneNumber = "+79991234567",
    password = "password123",
    userType = "USER"
)
val response = apiService.register(request)
```

### Пример запроса входа:
```kotlin
val request = LoginRequest(
    phoneNumber = "+79991234567",
    password = "password123",
    userType = "USER"
)
val response = apiService.login(request)
// Сохраните response.body()?.accessToken для дальнейших запросов
```

## ⚠️ Известные проблемы

1. **Отсутствуют контроллеры для заказов** - см. [MISSING_COMPONENTS.md](./MISSING_COMPONENTS.md)
2. **JWT ключ генерируется при каждом запуске** - токены становятся невалидными после перезапуска
3. **Отсутствует валидация уникальности телефонов** при регистрации
4. **CORS настроен слишком открыто** - разрешены запросы с любых доменов

## 📝 Структура проекта

```
delivery-service/
├── src/
│   ├── main/
│   │   ├── java/com/deliveryapp/backend/
│   │   │   ├── config/          # Конфигурация (Security)
│   │   │   ├── controller/      # REST контроллеры
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── enums/           # Перечисления
│   │   │   ├── model/           # JPA сущности
│   │   │   ├── repository/      # JPA репозитории
│   │   │   ├── security/        # JWT и фильтры
│   │   │   └── service/         # Бизнес-логика
│   │   └── resources/
│   │       └── application.properties
│   └── test/                    # Тесты
├── API_DOCUMENTATION.md         # Документация API
├── ANDROID_INTEGRATION_GUIDE.md # Руководство для Android
├── MISSING_COMPONENTS.md        # Отсутствующие компоненты
└── README.md                    # Этот файл
```

## 🔐 Безопасность

- Пароли хешируются с помощью BCrypt
- JWT токены для аутентификации
- Срок действия токена: 24 часа

## 📊 Модели данных

### User (Пользователь)
- id, name, phoneNumber, password, usersBalance

### Courier (Курьер)
- id, name, phoneNumber, password, courierBalance, transportType, transportNumber, courierStatus, courierLatitude, courierLongitude

### Order (Заказ)
- id, userId, courierId, transportType, pointALatitude, pointALongitude, pointBLatitude, pointBLongitude, orderStatus, createdAt, duration, paymentMethod, paymentAmount, courierComment

## 🐛 Отладка

Включите логирование SQL в `application.properties`:
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## 📞 Поддержка

При возникновении проблем создайте issue в репозитории проекта.

---

**Версия**: 0.0.1-SNAPSHOT  
**Последнее обновление**: 2024-01-15

