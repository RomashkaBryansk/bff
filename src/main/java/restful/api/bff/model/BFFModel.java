package restful.api.bff.model;

import java.util.Objects;

public class BFFModel {

    private Integer orderId;
    private Integer userId;
    private String userName;
    private String userAddress;
    private String userPhoneNumber;
    private String userEmail;
    private Integer orderAmount;//сумма
    private String orderCurrency;//валюта
    private String orderItems;//список позиций

    public BFFModel() {
    }

    public BFFModel(Integer orderId, Integer userId, String userName, String userAddress, String userPhoneNumber,
                    String userEmail, Integer orderAmount, String orderCurrency, String orderItems) {
        this.orderId = orderId;
        this.userId = userId;
        this.userName = userName;
        this.userAddress = userAddress;
        this.userPhoneNumber = userPhoneNumber;
        this.userEmail = userEmail;
        this.orderAmount = orderAmount;
        this.orderCurrency = orderCurrency;
        this.orderItems = orderItems;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserAddress() {
        return userAddress;
    }

    public void setUserAddress(String userAddress) {
        this.userAddress = userAddress;
    }

    public String getUserPhoneNumber() {
        return userPhoneNumber;
    }

    public void setUserPhoneNumber(String userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Integer getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(Integer orderAmount) {
        this.orderAmount = orderAmount;
    }

    public String getOrderCurrency() {
        return orderCurrency;
    }

    public void setOrderCurrency(String orderCurrency) {
        this.orderCurrency = orderCurrency;
    }

    public String getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(String orderItems) {
        this.orderItems = orderItems;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BFFModel bffModel = (BFFModel) o;
        return Objects.equals(orderId, bffModel.orderId) && Objects.equals(userId, bffModel.userId) && Objects.equals(userName, bffModel.userName) && Objects.equals(userAddress, bffModel.userAddress) && Objects.equals(userPhoneNumber, bffModel.userPhoneNumber) && Objects.equals(userEmail, bffModel.userEmail) && Objects.equals(orderAmount, bffModel.orderAmount) && Objects.equals(orderCurrency, bffModel.orderCurrency) && Objects.equals(orderItems, bffModel.orderItems);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, userId, userName, userAddress, userPhoneNumber, userEmail, orderAmount, orderCurrency, orderItems);
    }

    @Override
    public String toString() {
        return "BFFModel{" +
                "orderId=" + orderId +
                ", userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userAddress='" + userAddress + '\'' +
                ", userPhoneNumber='" + userPhoneNumber + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", orderAmount=" + orderAmount +
                ", orderCurrency='" + orderCurrency + '\'' +
                ", orderItems='" + orderItems + '\'' +
                '}';
    }
}
