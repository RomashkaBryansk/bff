package restful.api.bff.service;

import org.springframework.stereotype.Service;
import restful.api.bff.model.BFFModel;
import restful.api.orders.repository.OrdersRepository;
import restful.api.orders.sevice.OrderService;
import restful.api.users.repository.UserRepository;
import restful.api.users.service.UserService;

@Service
public class BFFService {

//    private final UserService userService;
//    private final OrderService orderService;
//
//    public BFFService(UserService userService, OrderService orderService) {
//        this.userService = userService;
//        this.orderService = orderService;
//    }
//
//    public BFFModel buildBffModel(Integer userId) {
//
//        return new BFFModel(orderService.getOrderByIdUser(userId)Integer orderId, Integer userId, String userName, String userAddress, String userPhoneNumber,
//                String userEmail, Integer orderAmount, String orderCurrency, String orderItems)
//    }
}
