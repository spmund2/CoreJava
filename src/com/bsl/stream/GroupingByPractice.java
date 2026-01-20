package com.bsl.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByPractice {
    public static void main(String[] args) {
        List<Order> orders = OrderUtil.orderList();

        // Group orders by status
       Map<String,List<Order>> orderStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus));
        System.out.println(orderStatus);
        //{CANCELLED=[Order{id=3, customerName='Charlie', status='CANCELLED', amount=0.0, city='Delhi'}],
        // NEW=[Order{id=1, customerName='Alice', status='NEW', amount=199.99, city='Pune'}, Order{id=5, customerName='Eve', status='NEW', amount=250.0, city='Chennai'}, Order{id=9, customerName='Ivan', status='NEW', amount=5.99, city='Ahmedabad'}],
        // DELIVERED=[Order{id=6, customerName='Frank', status='DELIVERED', amount=75.25, city='Pune'}], RETURNED=[Order{id=7, customerName='Grace', status='RETURNED', amount=30.0, city='Hyderabad'}],
        // PROCESSING=[Order{id=4, customerName='David', status='PROCESSING', amount=150.0, city='Bangalore'}, Order{id=10, customerName='Judy', status='PROCESSING', amount=999.99, city='Surat'}],
        // SHIPPED=[Order{id=2, customerName='Bob', status='SHIPPED', amount=49.5, city='Mumbai'}, Order{id=8, customerName='Heidi', status='SHIPPED', amount=120.0, city='Kolkata'}]}
//What is the revinue by city
       Map<String,Double> revenueByCity = orders.stream()
               .collect(Collectors.groupingBy(Order::getCity,
                       Collectors.summingDouble(Order::getAmount)));
        System.out.println(revenueByCity);
        //{Pune=275.24, Mumbai=49.5, Delhi=0.0, Bangalore=150.0, Chennai=250.0, Hyderabad=30.0, Kolkata=120.0, Ahmedabad=5.99, Surat=999.99}
      //count order per status
        Map<String,Long> orderCountByStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::getStatus,
                        Collectors.counting()));
        System.out.println(orderCountByStatus);
        //{CANCELLED=1, NEW=3, DELIVERED=1, RETURNED=1, PROCESSING=2, SHIPPED=2}
        //get only customer names grouped by city
        Map<String,List<String>> customerNamesByCity = orders.stream()
                .collect(Collectors.groupingBy(Order::getCity,
                        Collectors.mapping(Order::getCustomerName, Collectors.toList())));
        System.out.println(customerNamesByCity);
        //{Pune=[Alice, Frank], Mumbai=[Bob], Delhi=[Charlie], Bangalore

        //grouping by city, then by status
        Map<String,Map<String,List<Order>>> ordersByCityAndStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::getCity,
                        Collectors.groupingBy(Order::getStatus)));
        System.out.println(ordersByCityAndStatus);
        //{Pune={NEW=[Order{id=1, customerName='Alice', status='NEW', amount=199.99, city='Pune'}], DELIVERED=[Order{id=6, customerName='Frank', status='DELIVERED', amount=75.25, city='Pune'}]},
        // Mumbai={SHIPPED=[Order{id=2,

    }
}
