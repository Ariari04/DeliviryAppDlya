# Полная документация API и структура проекта Delivery Service

## 📋 Оглавление

1. [Структура проекта](#структура-проекта)
2. [Базовая информация](#базовая-информация)
3. [Аутентификация](#аутентификация)
4. [API Endpoints](#api-endpoints)
5. [Модели данных](#модели-данных)
6. [DTO (Data Transfer Objects)](#dto-data-transfer-objects)
7. [Enums (Перечисления)](#enums-перечисления)
8. [Обработка ошибок](#обработка-ошибок)
9. [Примеры запросов](#примеры-запросов)

---

## 📁 Структура проекта

```
delivery-service/
├── src/
│   ├── main/
│   │   ├── java/com/deliveryapp/backend/
│   │   │   ├── config/                          # Конфигурация
│   │   │   │   └── SecurityConfig.java          # Настройка Spring Security
│   │   │   │
│   │   │   ├── controller/                      # REST контроллеры
│   │   │   │   ├── RegistrationController.java  # Аутентификация (регистрация/вход)
│   │   │   │   ├── OrderController.java         # Управление заказами
│   │   │   │   ├── UserController.java          # Управление пользователями
│   │   │   │   └── CourierController.java       # Управление курьерами
│   │   │   │
│   │   │   ├── dto/                             # Data Transfer Objects
│   │   │   │   ├── RegistrationRequest.java
│   │   │   │   ├── UserLoginRequestDto.java
│   │   │   │   ├── UserLoginResponseDto.java
│   │   │   │   ├── CourierLoginResponseDto.java
│   │   │   │   ├── LoginResponseBaseDto.java
│   │   │   │   ├── CreateOrderRequest.java
│   │   │   │   ├── OrderResponseDto.java
│   │   │   │   ├── UpdateOrderStatusRequest.java
│   │   │   │   ├── AssignCourierRequest.java
│   │   │   │   ├── UpdateCourierStatusRequest.java
│   │   │   │   ├── UpdateCourierLocationRequest.java
│   │   │   │   └── TopUpBalanceRequest.java
│   │   │   │
│   │   │   ├── enums/                           # Перечисления
│   │   │   │   ├── OrderStatus.java
│   │   │   │   ├── CourierStatus.java
│   │   │   │   ├── TransportType.java
│   │   │   │   └── PaymentMethod.java
│   │   │   │
│   │   │   ├── exception/                       # Исключения
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── OrderNotFoundException.java
│   │   │   │   ├── UserNotFoundException.java
│   │   │   │   ├── CourierNotFoundException.java
│   │   │   │   ├── InsufficientBalanceException.java
│   │   │   │   ├── InvalidOrderStatusException.java
│   │   │   │   └── OrderAlreadyAssignedException.java
│   │   │   │
│   │   │   ├── model/                           # JPA сущности
│   │   │   │   ├── User.java
│   │   │   │   ├── Courier.java
│   │   │   │   └── Order.java
│   │   │   │
│   │   │   ├── repository/                      # JPA репозитории
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── CourierRepository.java
│   │   │   │   └── OrderRepository.java
│   │   │   │
│   │   │   ├── security/                        # Безопасность
│   │   │   │   ├── JwtCore.java                 # Генерация и валидация JWT
│   │   │   │   └── TokenFilter.java             # Фильтр для проверки токенов
│   │   │   │
│   │   │   ├── service/                         # Бизнес-логика
│   │   │   │   ├── UserService.java
│   │   │   │   ├── CourierService.java
│   │   │   │   └── OrderService.java
│   │   │   │
│   │   │   └── DeliveryServiceApplication.java  # Главный класс приложения
│   │   │
│   │   └── resources/
│   │       └── application.properties           # Конфигурация приложения
│   │
│   └── test/                                    # Тесты
│
├── pom.xml                                      # Maven конфигурация
└── mvnw / mvnw.cmd                             # Maven Wrapper
```

---

## 🌐 Базовая информация

### Базовый URL
```
http://localhost:8080
```

### Формат данных
- Все запросы и ответы используют формат **JSON**
- Кодировка: **UTF-8**

### Аутентификация
- Используется **JWT (JSON Web Tokens)**
- Токен передается в заголовке: `Authorization: Bearer <token>`
- Срок действия токена: **24 часа**

---

## 🔐 Аутентификация

### Как работает:

1. **Регистрация/Вход** → Получение `accessToken`
2. **Все защищенные запросы** → Заголовок `Authorization: Bearer <token>`

---

## 📡 API Endpoints

### 🔹 Аутентификация (`/api/auth`)

#### 1. Регистрация пользователя

**POST** `/api/auth/register`

Регистрирует нового пользователя (USER или COURIER).

**Тип доступа**: Публичный

**Запрос для USER:**
```json
{
  "name": "Иван Иванов",
  "phoneNumber": "+79991234567",
  "password": "password123",
  "userType": "USER"
}
```

**Запрос для COURIER:**
```json
{
  "name": "Петр Петров",
  "phoneNumber": "+79997654321",
  "password": "password123",
  "userType": "COURIER",
  "transportType": "BIKE",
  "transportNumber": "AB1234"
}
```

**Параметры:**
- `name` (обязательно, String) - Имя пользователя
- `phoneNumber` (обязательно, String) - Номер телефона (уникальный)
- `password` (обязательно, String) - Пароль
- `userType` (обязательно, String) - `"USER"` или `"COURIER"`
- `transportType` (только для COURIER, TransportType) - `"BIKE"`, `"CAR"`, `"TRUCK"`
- `transportNumber` (только для COURIER, String) - Номер транспорта

**Ответ (успех, USER):**
```json
{
  "id": 1,
  "name": "Иван Иванов",
  "phoneNumber": "+79991234567",
  "usersBalance": 0.00
}
```

**Ответ (успех, COURIER):**
```json
{
  "id": 1,
  "name": "Петр Петров",
  "phoneNumber": "+79997654321",
  "transportType": "BIKE",
  "transportNumber": "AB1234",
  "courierStatus": "OFFLINE",
  "courierBalance": 0.00,
  "courierLatitude": null,
  "courierLongitude": null
}
```

**Коды ответов:**
- `201 CREATED` - Успешная регистрация
- `400 BAD REQUEST` - Ошибка валидации или пользователь с таким номером уже существует

---

#### 2. Вход в систему

**POST** `/api/auth/login`

Авторизует пользователя и возвращает токен доступа.

**Тип доступа**: Публичный

**Запрос:**
```json
{
  "phoneNumber": "+79991234567",
  "password": "password123",
  "userType": "USER"
}
```

**Параметры:**
- `phoneNumber` (обязательно, String) - Номер телефона
- `password` (обязательно, String) - Пароль
- `userType` (обязательно, String) - `"USER"` или `"COURIER"`

**Ответ для USER (успех):**
```json
{
  "id": 1,
  "name": "Иван Иванов",
  "phoneNumber": "+79991234567",
  "usersBalance": 0.00,
  "userType": "USER",
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

**Ответ для COURIER (успех):**
```json
{
  "id": 1,
  "name": "Петр Петров",
  "phoneNumber": "+79997654321",
  "userType": "COURIER",
  "courierStatus": "OFFLINE",
  "transportType": "BIKE",
  "transportNumber": "AB1234",
  "usersBalance": 0.00,
  "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

**Коды ответов:**
- `200 OK` - Успешный вход
- `400 BAD REQUEST` - Не все обязательные поля заполнены
- `401 UNAUTHORIZED` - Неверный номер телефона или пароль

---

### 🔹 Заказы (`/api/orders`)

> ⚠️ **Все endpoints требуют аутентификации** (заголовок `Authorization: Bearer <token>`)

#### 1. Создание заказа

**POST** `/api/orders`

Создает новый заказ для текущего пользователя.

**Запрос:**
```json
{
  "pointALatitude": 55.7558,
  "pointALongitude": 37.6173,
  "pointBLatitude": 55.7520,
  "pointBLongitude": 37.6156,
  "transportType": "BIKE",
  "paymentMethod": "CASH",
  "paymentAmount": 250.00
}
```

**Параметры:**
- `pointALatitude` (обязательно, Double) - Широта точки отправления
- `pointALongitude` (обязательно, Double) - Долгота точки отправления
- `pointBLatitude` (обязательно, Double) - Широта точки назначения
- `pointBLongitude` (обязательно, Double) - Долгота точки назначения
- `transportType` (обязательно, TransportType) - `"BIKE"`, `"CAR"`, `"TRUCK"`
- `paymentMethod` (обязательно, PaymentMethod) - `"CASH"` или `"CREDIT"`
- `paymentAmount` (обязательно, BigDecimal) - Сумма оплаты

**Ответ:**
```json
{
  "id": 1,
  "userId": 1,
  "courierId": null,
  "transportType": "BIKE",
  "pointALatitude": 55.7558,
  "pointALongitude": 37.6173,
  "pointBLatitude": 55.7520,
  "pointBLongitude": 37.6156,
  "orderStatus": "PENDING",
  "createdAt": "2024-01-15T10:30:00Z",
  "duration": null,
  "paymentMethod": "CASH",
  "paymentAmount": 250.00,
  "courierComment": null
}
```

**Коды ответов:**
- `201 CREATED` - Заказ создан
- `400 BAD REQUEST` - Ошибка валидации или недостаточно средств
- `401 UNAUTHORIZED` - Требуется аутентификация

**Особенности:**
- При оплате картой (`CREDIT`) средства списываются сразу
- Статус заказа устанавливается `PENDING`

---

#### 2. Получение всех заказов

**GET** `/api/orders`

Возвращает список всех заказов в системе.

**Ответ:**
```json
[
  {
    "id": 1,
    "userId": 1,
    "courierId": null,
    "transportType": "BIKE",
    "orderStatus": "PENDING",
    ...
  },
  ...
]
```

**Коды ответов:**
- `200 OK` - Успешно
- `401 UNAUTHORIZED` - Требуется аутентификация

---

#### 3. Получение заказа по ID

**GET** `/api/orders/{id}`

Возвращает информацию о конкретном заказе.

**Параметры пути:**
- `id` (Integer) - ID заказа

**Ответ:** Аналогичен ответу создания заказа

**Коды ответов:**
- `200 OK` - Успешно
- `404 NOT FOUND` - Заказ не найден
- `401 UNAUTHORIZED` - Требуется аутентификация

---

#### 4. Получение заказов пользователя по ID

**GET** `/api/orders/user/{userId}`

Возвращает все заказы конкретного пользователя.

**Параметры пути:**
- `userId` (Integer) - ID пользователя

**Ответ:** Массив заказов

**Коды ответов:**
- `200 OK` - Успешно
- `404 NOT FOUND` - Пользователь не найден

---

#### 5. Получение моих заказов

**GET** `/api/orders/my-orders`

Возвращает все заказы текущего авторизованного пользователя.

**Ответ:** Массив заказов

**Коды ответов:**
- `200 OK` - Успешно
- `401 UNAUTHORIZED` - Требуется аутентификация

---

#### 6. Получение заказов курьера

**GET** `/api/orders/courier/{courierId}`

Возвращает все заказы конкретного курьера.

**Параметры пути:**
- `courierId` (Integer) - ID курьера

**Ответ:** Массив заказов

**Коды ответов:**
- `200 OK` - Успешно
- `404 NOT FOUND` - Курьер не найден

---

#### 7. Получение моих доставок

**GET** `/api/orders/my-deliveries`

Возвращает все заказы текущего авторизованного курьера.

**Ответ:** Массив заказов

**Коды ответов:**
- `200 OK` - Успешно
- `403 FORBIDDEN` - Пользователь не является курьером
- `401 UNAUTHORIZED` - Требуется аутентификация

---

#### 8. Получение доступных заказов

**GET** `/api/orders/available`

Возвращает список заказов со статусом `PENDING` без назначенного курьера.

**Ответ:** Массив заказов

**Коды ответов:**
- `200 OK` - Успешно

---

#### 9. Обновление статуса заказа

**PUT** `/api/orders/{id}/status`

Обновляет статус заказа.

**Параметры пути:**
- `id` (Integer) - ID заказа

**Запрос:**
```json
{
  "orderStatus": "ON_THE_WAY",
  "courierComment": "Выехал на точку отправления"
}
```

**Параметры:**
- `orderStatus` (обязательно, OrderStatus) - Новый статус
- `courierComment` (опционально, String) - Комментарий курьера

**Возможные статусы:**
- `PENDING` - Ожидает обработки
- `WAITING` - Ожидает курьера
- `ON_THE_WAY` - В пути
- `DELIVERED` - Доставлен

**Особенности:**
- При статусе `DELIVERED` автоматически переводится 80% суммы на баланс курьера

**Ответ:** Обновленный заказ

**Коды ответов:**
- `200 OK` - Успешно
- `400 BAD REQUEST` - Некорректный статус
- `404 NOT FOUND` - Заказ не найден

---

#### 10. Назначение курьера на заказ

**PUT** `/api/orders/{id}/assign`

Назначает курьера на заказ.

**Параметры пути:**
- `id` (Integer) - ID заказа

**Запрос:**
```json
{
  "courierId": 1
}
```

**Параметры:**
- `courierId` (обязательно, Integer) - ID курьера

**Особенности:**
- Курьер должен быть со статусом `ONLINE`
- Статус заказа меняется на `WAITING`

**Ответ:** Обновленный заказ

**Коды ответов:**
- `200 OK` - Успешно
- `400 BAD REQUEST` - Заказ уже назначен или курьер офлайн
- `404 NOT FOUND` - Заказ или курьер не найден

---

#### 11. Удаление заказа

**DELETE** `/api/orders/{id}`

Удаляет заказ.

**Параметры пути:**
- `id` (Integer) - ID заказа

**Ответ:** Нет содержимого

**Коды ответов:**
- `204 NO CONTENT` - Успешно удалено
- `404 NOT FOUND` - Заказ не найден

---

### 🔹 Пользователи (`/api/users`)

> ⚠️ **Все endpoints требуют аутентификации**

#### 1. Получение профиля

**GET** `/api/users/profile`

Возвращает профиль текущего авторизованного пользователя.

**Ответ:**
```json
{
  "id": 1,
  "name": "Иван Иванов",
  "phoneNumber": "+79991234567",
  "usersBalance": 1000.50
}
```

**Коды ответов:**
- `200 OK` - Успешно
- `401 UNAUTHORIZED` - Требуется аутентификация

---

#### 2. Обновление профиля

**PUT** `/api/users/profile`

Обновляет профиль пользователя.

**Параметры запроса:**
- `name` (опционально, String) - Новое имя
- `phoneNumber` (опционально, String) - Новый номер телефона

**Пример:**
```
PUT /api/users/profile?name=Новое имя&phoneNumber=+79999999999
```

**Ответ:** Обновленный профиль

**Коды ответов:**
- `200 OK` - Успешно
- `400 BAD REQUEST` - Номер телефона уже используется

---

#### 3. Получение баланса

**GET** `/api/users/balance`

Возвращает баланс текущего пользователя.

**Ответ:**
```json
1000.50
```

**Коды ответов:**
- `200 OK` - Успешно

---

#### 4. Пополнение баланса

**POST** `/api/users/balance/topup`

Пополняет баланс пользователя.

**Запрос:**
```json
{
  "amount": 500.00
}
```

**Параметры:**
- `amount` (обязательно, BigDecimal) - Сумма пополнения (должна быть положительной)

**Ответ:** Обновленный профиль пользователя

**Коды ответов:**
- `200 OK` - Успешно
- `400 BAD REQUEST` - Некорректная сумма

---

### 🔹 Курьеры (`/api/couriers`)

> ⚠️ **Все endpoints требуют аутентификации** (кроме `/available`)

#### 1. Получение профиля курьера

**GET** `/api/couriers/profile`

Возвращает профиль текущего авторизованного курьера.

**Ответ:**
```json
{
  "id": 1,
  "name": "Петр Петров",
  "phoneNumber": "+79997654321",
  "transportType": "BIKE",
  "transportNumber": "AB1234",
  "courierStatus": "ONLINE",
  "courierBalance": 5000.00,
  "courierLatitude": 55.7558,
  "courierLongitude": 37.6173
}
```

**Коды ответов:**
- `200 OK` - Успешно
- `401 UNAUTHORIZED` - Требуется аутентификация

---

#### 2. Обновление статуса курьера

**PUT** `/api/couriers/status`

Изменяет статус курьера.

**Запрос:**
```json
{
  "courierStatus": "ONLINE"
}
```

**Параметры:**
- `courierStatus` (обязательно, CourierStatus) - Новый статус

**Возможные статусы:**
- `OFFLINE` - Не в сети
- `ONLINE` - В сети, доступен
- `WORK` - Выполняет заказ

**Ответ:** Обновленный профиль курьера

**Коды ответов:**
- `200 OK` - Успешно
- `400 BAD REQUEST` - Ошибка валидации

---

#### 3. Обновление местоположения курьера

**PUT** `/api/couriers/location`

Обновляет координаты местоположения курьера.

**Запрос:**
```json
{
  "latitude": 55.7558,
  "longitude": 37.6173
}
```

**Параметры:**
- `latitude` (обязательно, Double) - Широта (-90 до 90)
- `longitude` (обязательно, Double) - Долгота (-180 до 180)

**Ответ:** Обновленный профиль курьера

**Коды ответов:**
- `200 OK` - Успешно
- `400 BAD REQUEST` - Ошибка валидации

---

#### 4. Получение баланса курьера

**GET** `/api/couriers/balance`

Возвращает баланс текущего курьера.

**Ответ:**
```json
5000.00
```

**Коды ответов:**
- `200 OK` - Успешно

---

#### 5. Получение списка доступных курьеров

**GET** `/api/couriers/available`

Возвращает список курьеров со статусом `ONLINE`.

**Тип доступа**: Публичный (не требует аутентификации)

**Ответ:** Массив курьеров

**Коды ответов:**
- `200 OK` - Успешно

---

## 📊 Модели данных

### User (Пользователь)

```java
{
  "id": Integer,                    // ID пользователя (автоинкремент)
  "name": String,                   // Имя пользователя
  "phoneNumber": String,            // Номер телефона (уникальный)
  "usersBalance": BigDecimal,       // Баланс пользователя
  "password": String                // Пароль (скрыт в ответах через @JsonIgnore)
}
```

### Courier (Курьер)

```java
{
  "id": Integer,                    // ID курьера (автоинкремент)
  "name": String,                   // Имя курьера
  "phoneNumber": String,            // Номер телефона (уникальный)
  "transportType": TransportType,   // Тип транспорта
  "transportNumber": String,        // Номер транспорта
  "courierStatus": CourierStatus,   // Статус курьера
  "courierBalance": BigDecimal,     // Баланс курьера
  "courierLatitude": Double,        // Широта местоположения
  "courierLongitude": Double,       // Долгота местоположения
  "password": String                // Пароль (скрыт в ответах)
}
```

### Order (Заказ)

```java
{
  "id": Integer,                    // ID заказа (автоинкремент)
  "userId": Integer,                // ID пользователя (владелец заказа)
  "courierId": Integer,             // ID курьера (null если не назначен)
  "transportType": TransportType,   // Тип транспорта для доставки
  "pointALatitude": Double,         // Широта точки отправления
  "pointALongitude": Double,        // Долгота точки отправления
  "pointBLatitude": Double,         // Широта точки назначения
  "pointBLongitude": Double,        // Долгота точки назначения
  "orderStatus": OrderStatus,       // Статус заказа
  "createdAt": Instant,             // Время создания заказа
  "duration": LocalTime,            // Длительность доставки
  "paymentMethod": PaymentMethod,   // Способ оплаты
  "paymentAmount": BigDecimal,      // Сумма оплаты
  "courierComment": String          // Комментарий курьера
}
```

---

## 📦 DTO (Data Transfer Objects)

### RegistrationRequest

Используется для регистрации пользователя или курьера.

```java
{
  "name": String,                   // Обязательно
  "phoneNumber": String,            // Обязательно, уникальный
  "password": String,               // Обязательно
  "userType": String,               // Обязательно: "USER" или "COURIER"
  "transportType": TransportType,   // Для COURIER: обязательно
  "transportNumber": String         // Для COURIER: обязательно
}
```

### CreateOrderRequest

Используется для создания нового заказа.

```java
{
  "pointALatitude": Double,         // Обязательно
  "pointALongitude": Double,        // Обязательно
  "pointBLatitude": Double,         // Обязательно
  "pointBLongitude": Double,        // Обязательно
  "transportType": TransportType,   // Обязательно
  "paymentMethod": PaymentMethod,   // Обязательно
  "paymentAmount": BigDecimal       // Обязательно, положительное число
}
```

### OrderResponseDto

Ответ с информацией о заказе.

```java
{
  "id": Integer,
  "userId": Integer,
  "courierId": Integer,
  "transportType": TransportType,
  "pointALatitude": Double,
  "pointALongitude": Double,
  "pointBLatitude": Double,
  "pointBLongitude": Double,
  "orderStatus": OrderStatus,
  "createdAt": Instant,
  "duration": LocalTime,
  "paymentMethod": PaymentMethod,
  "paymentAmount": BigDecimal,
  "courierComment": String
}
```

### UpdateOrderStatusRequest

Используется для обновления статуса заказа.

```java
{
  "orderStatus": OrderStatus,       // Обязательно
  "courierComment": String          // Опционально
}
```

### AssignCourierRequest

Используется для назначения курьера на заказ.

```java
{
  "courierId": Integer              // Обязательно
}
```

### UpdateCourierStatusRequest

Используется для обновления статуса курьера.

```java
{
  "courierStatus": CourierStatus    // Обязательно
}
```

### UpdateCourierLocationRequest

Используется для обновления местоположения курьера.

```java
{
  "latitude": Double,               // Обязательно (-90 до 90)
  "longitude": Double               // Обязательно (-180 до 180)
}
```

### TopUpBalanceRequest

Используется для пополнения баланса.

```java
{
  "amount": BigDecimal              // Обязательно, положительное число
}
```

---

## 🔢 Enums (Перечисления)

### OrderStatus (Статус заказа)

```java
PENDING      // Ожидает обработки
WAITING      // Ожидает курьера
ON_THE_WAY   // В пути
DELIVERED    // Доставлен
```

### CourierStatus (Статус курьера)

```java
OFFLINE      // Не в сети
ONLINE       // В сети, доступен для заказов
WORK         // Выполняет заказ
```

### TransportType (Тип транспорта)

```java
BIKE         // Велосипед
CAR          // Автомобиль
TRUCK        // Грузовик
```

### PaymentMethod (Способ оплаты)

```java
CASH         // Наличные
CREDIT       // Банковская карта (списание с баланса)
```

---

## ⚠️ Обработка ошибок

### Стандартные HTTP коды ответов

- `200 OK` - Успешный запрос
- `201 CREATED` - Ресурс успешно создан
- `204 NO CONTENT` - Успешное удаление
- `400 BAD REQUEST` - Ошибка валидации или некорректные данные
- `401 UNAUTHORIZED` - Требуется аутентификация или неверный токен
- `403 FORBIDDEN` - Доступ запрещен
- `404 NOT FOUND` - Ресурс не найден
- `500 INTERNAL SERVER ERROR` - Внутренняя ошибка сервера

### Формат ответа об ошибке

```json
{
  "error": "Тип ошибки",
  "message": "Описание ошибки"
}
```

**Пример:**
```json
{
  "error": "Заказ не найден",
  "message": "Заказ с ID 999 не найден"
}
```

### Ошибки валидации

При ошибках валидации возвращается:

```json
{
  "error": "Ошибка валидации",
  "errors": {
    "fieldName1": "Сообщение об ошибке",
    "fieldName2": "Сообщение об ошибке"
  }
}
```

### Кастомные исключения

- `OrderNotFoundException` - Заказ не найден (404)
- `UserNotFoundException` - Пользователь не найден (404)
- `CourierNotFoundException` - Курьер не найден (404)
- `InsufficientBalanceException` - Недостаточно средств (400)
- `InvalidOrderStatusException` - Некорректный статус заказа (400)
- `OrderAlreadyAssignedException` - Заказ уже назначен (400)

---

## 💻 Примеры запросов

### cURL

#### Регистрация пользователя

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Иван Иванов",
    "phoneNumber": "+79991234567",
    "password": "password123",
    "userType": "USER"
  }'
```

#### Вход в систему

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "phoneNumber": "+79991234567",
    "password": "password123",
    "userType": "USER"
  }'
```

#### Создание заказа (с токеном)

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "pointALatitude": 55.7558,
    "pointALongitude": 37.6173,
    "pointBLatitude": 55.7520,
    "pointBLongitude": 37.6156,
    "transportType": "BIKE",
    "paymentMethod": "CASH",
    "paymentAmount": 250.00
  }'
```

#### Получение профиля (с токеном)

```bash
curl -X GET http://localhost:8080/api/users/profile \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

---

### IntelliJ IDEA HTTP Client

Создайте файл `api-test.http`:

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

### Вход
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "phoneNumber": "+79991234567",
  "password": "password123",
  "userType": "USER"
}

### Сохраняем токен
@token = {{login.response.body.accessToken}}

### Получение профиля
GET http://localhost:8080/api/users/profile
Authorization: Bearer {{token}}

### Создание заказа
POST http://localhost:8080/api/orders
Authorization: Bearer {{token}}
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

### Получение моих заказов
GET http://localhost:8080/api/orders/my-orders
Authorization: Bearer {{token}}
```

---

## 🔒 Безопасность

### Аутентификация JWT

1. **Получение токена**: При успешном входе (`/api/auth/login`) возвращается `accessToken`
2. **Использование токена**: Добавьте заголовок `Authorization: Bearer <token>` ко всем защищенным запросам
3. **Срок действия**: Токен действителен 24 часа
4. **Хранение**: Храните токен безопасно на клиенте

### Хеширование паролей

- Все пароли хешируются с помощью **BCrypt** перед сохранением в базу данных
- Пароли никогда не возвращаются в API ответах (используется `@JsonIgnore`)

### Валидация данных

- Все входные данные валидируются через `@Valid` и `@NotNull` аннотации
- Номера телефонов проверяются на уникальность
- Координаты проверяются на корректность диапазонов
- Суммы проверяются на положительность

---

## 📝 Примечания

1. **База данных**: PostgreSQL должна быть запущена и настроена в `application.properties`
2. **CORS**: Сейчас разрешены запросы с любых доменов (`origins = "*"`). Для production нужно ограничить конкретными доменами
3. **Пароли**: В ответах API пароли не возвращаются благодаря `@JsonIgnore`
4. **Баланс**: При оплате картой средства списываются сразу при создании заказа
5. **Курьерские выплаты**: При доставке заказа (статус `DELIVERED`) автоматически переводится 80% суммы на баланс курьера

---

**Версия документации**: 1.0  
**Дата обновления**: 2024-12-12  
**Базовый URL**: `http://localhost:8080`
