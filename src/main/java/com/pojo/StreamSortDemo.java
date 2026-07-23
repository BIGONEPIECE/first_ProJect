package com.pojo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Order {
    private String orderId;
    private BigDecimal amount;
    private LocalDateTime createTime;

    public Order(String orderId, BigDecimal amount, LocalDateTime createTime) {
        this.orderId = orderId;
        this.amount = amount;
        this.createTime = createTime;
    }

    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getCreateTime() { return createTime; }

    @Override
    public String toString() {
        return orderId + ":" + amount + "@" + createTime.toLocalTime();
    }
}

public class StreamSortDemo {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order("A001", new BigDecimal("100.00"), LocalDateTime.of(2026, 7, 21, 10, 0)),
                new Order("A002", new BigDecimal("200.00"), LocalDateTime.of(2026, 7, 21, 9, 0)),
                new Order("A003", new BigDecimal("200.00"), LocalDateTime.of(2026, 7, 21, 8, 0))
        );

        List<Order> sorted = orders.stream()
                .sorted(Comparator
                        .comparing(Order::getAmount).reversed() // 金额降序
                        .thenComparing(Order::getCreateTime))   // 时间升序
                .collect(Collectors.toList());

        System.out.println(sorted);
    }
}