
package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Order {
    public static final double DELIVERY_FEE = 80.0;
    public static final double RUSH_FEE = 120.0;
    public static final double GIFT_WRAP_FEE = 50.0;

    // Fields
    private String orderId;
    private String customerName;
    private String phone;
    private DeliveryType deliveryType;
    private String deliveryAddress = "";
    private PaymentMethod paymentMethod;
    private LocalDateTime scheduledTime;
    private String couponCode = "";
    private boolean giftWrap;
    private boolean cutleryRequired;
    private int loyaltyPointsToRedeem;
    private boolean rushOrder;
    private List<OrderItem> items = new ArrayList<>();
    private String specialInstructions = "";

    // POS & Catering specific fields
    private String cashierId;
    private String tableNumber;
    private String corporateDiscountCode;

    // Setters (আপনার সাইকেল ক্লাসের সেটারের মতোই)
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setDeliveryType(DeliveryType deliveryType) { this.deliveryType = deliveryType; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setScheduledTime(LocalDateTime scheduledTime) { this.scheduledTime = scheduledTime; }
    public void setCouponCode(String couponCode) { this.couponCode = couponCode; }
    public void setGiftWrap(boolean giftWrap) { this.giftWrap = giftWrap; }
    public void setCutleryRequired(boolean cutleryRequired) { this.cutleryRequired = cutleryRequired; }
    public void setLoyaltyPointsToRedeem(int loyaltyPointsToRedeem) { this.loyaltyPointsToRedeem = loyaltyPointsToRedeem; }
    public void setRushOrder(boolean rushOrder) { this.rushOrder = rushOrder; }
    public void setItems(List<OrderItem> items) { this.items = items; }
    public void setSpecialInstructions(String specialInstructions) { this.specialInstructions = specialInstructions; }
    public void setCashierId(String cashierId) { this.cashierId = cashierId; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }
    public void setCorporateDiscountCode(String corporateDiscountCode) { this.corporateDiscountCode = corporateDiscountCode; }

    // --- Business & Pricing Logic ---
    public double getSubtotal() {
        return items.stream().mapToDouble(OrderItem::getSubtotal).sum();
    }

    public double getDiscount() {
        double couponDiscount = 0.0;
        double subtotal = getSubtotal();
        if ("WELCOME10".equals(couponCode)) {
            couponDiscount = subtotal * 0.10;
        } else if ("FAMILY15".equals(couponCode) && subtotal >= 1000.0) {
            couponDiscount = subtotal * 0.15;
        }
        if (corporateDiscountCode != null && !corporateDiscountCode.isEmpty()) {
            couponDiscount += subtotal * 0.20;
        }
        double loyaltyDiscount = Math.min(loyaltyPointsToRedeem, 100);
        return couponDiscount + loyaltyDiscount;
    }

    public double getServiceCharges() {
        double charges = 0.0;
        if (deliveryType == DeliveryType.DELIVERY) charges += DELIVERY_FEE;
        if (rushOrder) charges += RUSH_FEE;
        if (giftWrap) charges += GIFT_WRAP_FEE;
        return charges;
    }

    public double getTotal() {
        return Math.max(0.0, getSubtotal() + getServiceCharges() - getDiscount());
    }

    // --- Getters ---
    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public DeliveryType getDeliveryType() { return deliveryType; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public String getCouponCode() { return couponCode; }
    public boolean isGiftWrap() { return giftWrap; }
    public boolean isCutleryRequired() { return cutleryRequired; }
    public int getLoyaltyPointsToRedeem() { return loyaltyPointsToRedeem; }
    public boolean isRushOrder() { return rushOrder; }
    public List<OrderItem> getItems() { return items; }
    public String getSpecialInstructions() { return specialInstructions; }
    public String getCashierId() { return cashierId; }
    public String getTableNumber() { return tableNumber; }
    public String getCorporateDiscountCode() { return corporateDiscountCode; }
}



interface OrderBuilder {
    void buildCoreDetails(String orderId, String customerName, String phone);
    void buildItems(List<OrderItem> items);
    void buildTypeSpecificDetails(); // প্রতিটি বিল্ডার তার নিজস্ব টাইপ অনুযায়ী ডিল করবে
    void buildOptionalDetails(String coupon, int loyaltyPoints, String notes);

    Order getResult();
}


 class OnlineDeliveryOrderBuilder implements OrderBuilder {
    private Order order = new Order();
    private final String deliveryAddress;
    private final boolean rushOrder;

    public OnlineDeliveryOrderBuilder(String deliveryAddress, boolean rushOrder) {
        if (deliveryAddress == null || deliveryAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Delivery address cannot be blank");
        }
        this.deliveryAddress = deliveryAddress;
        this.rushOrder = rushOrder;
    }

    @Override
    public void buildCoreDetails(String orderId, String customerName, String phone) {
        order.setOrderId(orderId);
        order.setCustomerName(customerName);
        order.setPhone(phone);
    }

    @Override
    public void buildItems(List<OrderItem> items) {
        order.setItems(items);
    }

    @Override
    public void buildTypeSpecificDetails() {
        order.setDeliveryType(DeliveryType.DELIVERY);
        order.setDeliveryAddress(this.deliveryAddress);
        order.setRushOrder(this.rushOrder);
        order.setCutleryRequired(true);
    }

    @Override
    public void buildOptionalDetails(String coupon, int loyaltyPoints, String notes) {
        order.setCouponCode(coupon);
        order.setLoyaltyPointsToRedeem(loyaltyPoints);
        order.setSpecialInstructions(notes);
    }

    @Override
    public Order getResult() {
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalStateException("Delivery order must have items");
        }
        return this.order;
    }
}


 class PosOrderBuilder implements OrderBuilder {
    private Order order = new Order();
    private final String cashierId;
    private final String tableNumber;

    public PosOrderBuilder(String cashierId, String tableNumber) {
        if (cashierId == null || cashierId.trim().isEmpty()) {
            throw new IllegalArgumentException("Cashier ID is required");
        }
        this.cashierId = cashierId;
        this.tableNumber = tableNumber;
    }

    @Override
    public void buildCoreDetails(String orderId, String customerName, String phone) {
        order.setOrderId(orderId);
        order.setCustomerName(customerName);
        order.setPhone(phone);
    }

    @Override
    public void buildItems(List<OrderItem> items) {
        order.setItems(items);
    }

    @Override
    public void buildTypeSpecificDetails() {
        order.setDeliveryType(DeliveryType.PICKUP);
        order.setCashierId(this.cashierId);
        order.setTableNumber(this.tableNumber);
        order.setCutleryRequired(true); // কাউন্টার অর্ডারে সবসময় চামচ-কাঁটা দেওয়া হয়
    }

    @Override
    public void buildOptionalDetails(String coupon, int loyaltyPoints, String notes) {
        order.setCouponCode(coupon);
        order.setLoyaltyPointsToRedeem(loyaltyPoints);
        order.setSpecialInstructions(notes);
    }

    @Override
    public Order getResult() {
        return this.order;
    }
}


class CateringOrderBuilder implements OrderBuilder {
    private Order order = new Order();
    private final LocalDateTime eventDate;
    private final String corporateCode;

    public CateringOrderBuilder(LocalDateTime eventDate, String corporateCode) {
        if (eventDate == null) {
            throw new IllegalArgumentException("Catering event date cannot be null");
        }
        this.eventDate = eventDate;
        this.corporateCode = corporateCode;
    }

    @Override
    public void buildCoreDetails(String orderId, String customerName, String phone) {
        order.setOrderId(orderId);
        order.setCustomerName(customerName);
        order.setPhone(phone);
    }

    @Override
    public void buildItems(List<OrderItem> items) {
        order.setItems(items);
    }

    @Override
    public void buildTypeSpecificDetails() {
        order.setDeliveryType(DeliveryType.PICKUP);
        order.setScheduledTime(this.eventDate);
        order.setCorporateDiscountCode(this.corporateCode);
    }

    @Override
    public void buildOptionalDetails(String coupon, int loyaltyPoints, String notes) {
        order.setCouponCode(coupon);
        order.setLoyaltyPointsToRedeem(loyaltyPoints);
        order.setSpecialInstructions(notes);
    }

    @Override
    public Order getResult() {
        // কেটারিংয়ের জন্য মিনিমাম ভ্যালু ভ্যালিডেশন
        if (order.getSubtotal() < 2000.0) {
            throw new IllegalStateException("Catering orders must meet a minimum subtotal of 2000.0");
        }
        return this.order;
    }
}

class OrderDirector {
    private final OrderBuilder builder;

    public OrderDirector(OrderBuilder builder) {
        this.builder = builder;
    }

    public void constructOrder(String orderId, String customerName, String phone, List<OrderItem> items) {
        builder.buildCoreDetails(orderId, customerName, phone);
        builder.buildItems(items);
        builder.buildTypeSpecificDetails();
    }

    public void constructOrderWithPromo(String orderId, String customerName, String phone,
                                        List<OrderItem> items, String coupon, int points, String notes) {
        builder.buildCoreDetails(orderId, customerName, phone);
        builder.buildItems(items);
        builder.buildTypeSpecificDetails();
        builder.buildOptionalDetails(coupon, points, notes);
    }
}


public class OrderMain {
    public static void main(String[] args) {
        // আইটেম লিস্ট তৈরি
        List<OrderItem> items = new ArrayList<>();
        items.add(new OrderItem("Platter Deluxe", 10, 250.0)); // Subtotal = 2500.0

        // ১. একটি অনলাইন ডেলিভারি অর্ডার কনস্ট্রাক্ট করা
        OrderBuilder onlineBuilder = new OnlineDeliveryOrderBuilder("Mirpur 10, Dhaka", true);
        OrderDirector director1 = new OrderDirector(onlineBuilder);

        director1.constructOrderWithPromo(
                "ORD-001", "Rahat", "017XXXXXXXX", items, "WELCOME10", 20, "Call before reaching"
        );
        Order onlineOrder = onlineBuilder.getResult();
        System.out.println("Online Order Total: " + onlineOrder.getTotal());


        // ২. একটি কেটারিং (ইভেন্ট) অর্ডার কনস্ট্রাক্ট করা
        OrderBuilder cateringBuilder = new CateringOrderBuilder(LocalDateTime.now().plusDays(5), "CORP20");
        OrderDirector director2 = new OrderDirector(cateringBuilder);

        director2.constructOrder("ORD-002", "Google BD", "019XXXXXXXX", items);
        Order cateringOrder = cateringBuilder.getResult();
        System.out.println("Catering Order Total (with Corporate discount): " + cateringOrder.getTotal());
    }
}