package restful.api.bff.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import restful.api.bff.model.BFFModel;
import restful.api.orders.model.Order;
import restful.api.users.model.User;

@RestController
@RequestMapping("/api/site-bff/user")
public class BFFController {

    private final RestTemplate restTemplate;

    @Value("${services.users.url}")
    private String usersServiceUrl;

    @Value("${services.orders.url}")
    private String ordersServiceUrl;

    public BFFController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<BFFModel> getUserWithOrder(@PathVariable Integer userId) {
        try {
            // 1. Получаем пользователя из Users Service
            String userUrl = usersServiceUrl + "/api/users/" + userId;
            User user = restTemplate.getForObject(userUrl, User.class);

            if (user == null) {
                return ResponseEntity.notFound().build();
            }

            // 2. Получаем заказ пользователя из Orders Service
            String ordersUrl = ordersServiceUrl + "/api/orders/by-user/" + userId;
            Order order = restTemplate.getForObject(ordersUrl, Order.class);

            if (order == null) {
                return ResponseEntity.notFound().build();
            }

            // 3. Создаем BFFModel с агрегированными данными
            BFFModel bffModel = new BFFModel(
                    order.getId(),        // orderId
                    user.getId(),              // userId
                    user.getName(),            // userName
                    user.getAddress(),         // userAddress
                    user.getPhoneNumber(),     // userPhoneNumber
                    user.getEmail(),           // userEmail
                    order.getAmount(),    // orderAmount
                    order.getCurrency(),  // orderCurrency
                    order.getItems());      // orderItems

            return ResponseEntity.ok(bffModel);

        } catch (Exception e) {
            // Логирование ошибки
            System.err.println("BFF Error: " + e.getMessage());
            return ResponseEntity.status(503).build();
        }
    }
}