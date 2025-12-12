package com.deliveryapp.backend.service;

import com.deliveryapp.backend.dto.CreateOrderRequest;
import com.deliveryapp.backend.dto.OrderResponseDto;
import com.deliveryapp.backend.dto.UpdateOrderStatusRequest;
import com.deliveryapp.backend.enums.OrderStatus;
import com.deliveryapp.backend.enums.PaymentMethod;
import com.deliveryapp.backend.exception.*;
import com.deliveryapp.backend.model.Courier;
import com.deliveryapp.backend.model.Order;
import com.deliveryapp.backend.model.User;
import com.deliveryapp.backend.repository.CourierRepository;
import com.deliveryapp.backend.repository.OrderRepository;
import com.deliveryapp.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final CourierRepository courierRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository, CourierRepository courierRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.courierRepository = courierRepository;
    }

    @Transactional
    public OrderResponseDto createOrder(CreateOrderRequest request, Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        // Проверка баланса для оплаты картой
        if (request.getPaymentMethod() == PaymentMethod.CREDIT) {
            if (user.getUsersBalance().compareTo(request.getPaymentAmount()) < 0) {
                throw new InsufficientBalanceException("Недостаточно средств на балансе для оплаты заказа");
            }
            // Списываем средства
            user.setUsersBalance(user.getUsersBalance().subtract(request.getPaymentAmount()));
            userRepository.save(user);
        }

        Order order = new Order();
        order.setUser(user);
        order.setTransportType(request.getTransportType());
        order.setPointALatitude(request.getPointALatitude());
        order.setPointALongitude(request.getPointALongitude());
        order.setPointBLatitude(request.getPointBLatitude());
        order.setPointBLongitude(request.getPointBLongitude());
        order.setOrderStatus(OrderStatus.PENDING);
        order.setPaymentMethod(request.getPaymentMethod());
        order.setPaymentAmount(request.getPaymentAmount());
        order.setCreatedAt(Instant.now());

        Order savedOrder = orderRepository.save(order);
        return convertToDto(savedOrder);
    }

    public OrderResponseDto getOrderById(Integer id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
        return convertToDto(order);
    }

    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<OrderResponseDto> getOrdersByUserId(Integer userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }
        return orderRepository.findByUserId(userId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<OrderResponseDto> getOrdersByCourierId(Integer courierId) {
        if (!courierRepository.existsById(courierId)) {
            throw new CourierNotFoundException(courierId);
        }
        return orderRepository.findByCourierId(courierId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<OrderResponseDto> getAvailableOrders() {
        return orderRepository.findByOrderStatusAndCourierIdIsNull(OrderStatus.PENDING).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public OrderResponseDto updateOrderStatus(Integer orderId, UpdateOrderStatusRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        // Валидация перехода статусов
        validateStatusTransition(order.getOrderStatus(), request.getOrderStatus());

        order.setOrderStatus(request.getOrderStatus());
        
        if (request.getCourierComment() != null) {
            order.setCourierComment(request.getCourierComment());
        }

        // Если заказ доставлен, переводим деньги курьеру
        if (request.getOrderStatus() == OrderStatus.DELIVERED && order.getCourier() != null) {
            Courier courier = order.getCourier();
            BigDecimal courierFee = order.getPaymentAmount().multiply(new BigDecimal("0.8")); // 80% курьеру
            courier.setCourierBalance(courier.getCourierBalance().add(courierFee));
            courierRepository.save(courier);
        }

        Order savedOrder = orderRepository.save(order);
        return convertToDto(savedOrder);
    }

    @Transactional
    public OrderResponseDto assignCourierToOrder(Integer orderId, Integer courierId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (order.getCourier() != null) {
            throw new OrderAlreadyAssignedException();
        }

        Courier courier = courierRepository.findById(courierId)
                .orElseThrow(() -> new CourierNotFoundException(courierId));

        // Проверяем, что курьер онлайн и доступен
        if (courier.getCourierStatus() == null || 
            !courier.getCourierStatus().toString().equals("ONLINE")) {
            throw new InvalidOrderStatusException("Курьер должен быть онлайн для принятия заказа");
        }

        order.setCourier(courier);
        order.setOrderStatus(OrderStatus.WAITING);
        
        Order savedOrder = orderRepository.save(order);
        return convertToDto(savedOrder);
    }

    @Transactional
    public void deleteOrder(Integer id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException(id);
        }
        orderRepository.deleteById(id);
    }

    private void validateStatusTransition(OrderStatus currentStatus, OrderStatus newStatus) {
        // Простая валидация переходов статусов
        if (currentStatus == OrderStatus.DELIVERED) {
            throw new InvalidOrderStatusException("Нельзя изменить статус доставленного заказа");
        }
        
        // Можно добавить более сложную логику валидации переходов
    }

    private OrderResponseDto convertToDto(Order order) {
        OrderResponseDto dto = new OrderResponseDto();
        dto.setId(order.getId());
        dto.setUserId(order.getUser() != null ? order.getUser().getId() : null);
        dto.setCourierId(order.getCourier() != null ? order.getCourier().getId() : null);
        dto.setTransportType(order.getTransportType());
        dto.setPointALatitude(order.getPointALatitude());
        dto.setPointALongitude(order.getPointALongitude());
        dto.setPointBLatitude(order.getPointBLatitude());
        dto.setPointBLongitude(order.getPointBLongitude());
        dto.setOrderStatus(order.getOrderStatus());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setDuration(order.getDuration());
        dto.setPaymentMethod(order.getPaymentMethod());
        dto.setPaymentAmount(order.getPaymentAmount());
        dto.setCourierComment(order.getCourierComment());
        return dto;
    }

    // Утилита для расчета расстояния между двумя точками (формула Haversine)
    public static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Радиус Земли в километрах
        
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        
        return R * c; // Расстояние в километрах
    }
}
