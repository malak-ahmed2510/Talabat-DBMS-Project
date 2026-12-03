package com.talabat.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "\"ORDER\"")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Order_ID")
    private Integer orderId;

    @ManyToOne
    @JoinColumn(name = "Rider_ID")
    private Rider rider;

    @ManyToOne
    @JoinColumn(name = "User_ID", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "Branch_ID", nullable = false)
    private Branch branch;

    @Column(name = "Service_Fee", nullable = false, precision = 8, scale = 2)
    private BigDecimal serviceFee = BigDecimal.ZERO;

    @Column(name = "Ordered_At", nullable = false)
    private LocalDateTime orderedAt = LocalDateTime.now();

    @Column(name = "Status", length = 50)
    private String status = "preparing";

    @Column(name = "Payment_Method", nullable = false, length = 50)
    private String paymentMethod = "cash on delivery";

    @Column(name = "Number_Of_Items")
    private Integer numberOfItems = 0;

    @Column(name = "Total_Amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount = BigDecimal.ZERO;

    @Column(name = "Sub_Total", nullable = false, precision = 10, scale = 2)
    private BigDecimal subTotal = BigDecimal.ZERO;

    @Column(name = "Instructions", columnDefinition = "TEXT")
    private String instructions = "No instructions";

    @Column(name = "Time_Delivered")
    private LocalTime timeDelivered;

    @Column(name = "Date_Delivered")
    private LocalDate dateDelivered;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Contains> containsList = new ArrayList<>();

    public Order() {
    }

    public Order(User user, Branch branch, Rider rider, String status, String paymentMethod, String instructions) {
        this.user = user;
        this.branch = branch;
        this.rider = rider;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.instructions = instructions;
    }

    public Integer getOrderId() { 
        return orderId;
    }
    
    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Rider getRider() {
        return rider;
    }
    
    public void setRider(Rider rider) {
        this.rider = rider; 
    }

    public User getUser() {
        return user; 
    }
    
    public void setUser(User user) { 
        this.user = user; 
    }

    public Branch getBranch() {
        return branch; 
    }
    
    public void setBranch(Branch branch) {
        this.branch = branch; 
    }

    public BigDecimal getServiceFee() {
        return serviceFee; 
    }
    
    public void setServiceFee(BigDecimal serviceFee) {
        this.serviceFee = serviceFee;
    }

    public LocalDateTime getOrderedAt() {
        return orderedAt;
    }
    
    public void setOrderedAt(LocalDateTime orderedAt) {
        this.orderedAt = orderedAt;
    }

    public String getStatus() {
        return status; 
    }
    
    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Integer getNumberOfItems() {
        return numberOfItems; 
    }
    
    public void setNumberOfItems(Integer numberOfItems) {
        this.numberOfItems = numberOfItems; 
    }

    public BigDecimal getTotalAmount() {
        return totalAmount; 
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getSubTotal() {
        return subTotal;
    }
    
    public void setSubTotal(BigDecimal subTotal) { 
        this.subTotal = subTotal;
    }

    public String getInstructions() {
        return instructions; 
    }
    
    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public LocalTime getTimeDelivered() { 
        return timeDelivered; 
    }
    
    public void setTimeDelivered(LocalTime timeDelivered) {
        this.timeDelivered = timeDelivered;
    }

    public LocalDate getDateDelivered() { 
        return dateDelivered; 
    }
    
    public void setDateDelivered(LocalDate dateDelivered) {
        this.dateDelivered = dateDelivered;
    }

    public List<Contains> getContainsList() {
        return containsList;
    }
    
    public void setContainsList(List<Contains> containsList) {
        this.containsList = containsList;
    }
    
}
