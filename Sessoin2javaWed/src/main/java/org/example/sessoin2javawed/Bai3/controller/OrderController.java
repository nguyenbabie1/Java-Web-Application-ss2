package org.example.sessoin2javawed.Bai3.controller;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class OrderController {

    @GetMapping("/orders")
    public String orders(HttpSession session,
                         Model model,
                         ServletContext application) {

        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }

        List<Map<String, Object>> orders = new ArrayList<>();

        orders.add(createOrder("ORD001", "Laptop", 15000000));
        orders.add(createOrder("ORD002", "Mouse", 200000));
        orders.add(createOrder("ORD003", "Keyboard", 500000));

        model.addAttribute("orders", orders);

        // Fix race condition
        synchronized (application) {
            Integer count = (Integer) application.getAttribute("totalViewCount");
            if (count == null) count = 0;
            application.setAttribute("totalViewCount", count + 1);
        }

        return "Bai3/order";
    }

    private Map<String, Object> createOrder(String id, String product, double price) {
        Map<String, Object> order = new HashMap<>();
        order.put("id", id);
        order.put("product", product);
        order.put("price", price);
        order.put("date", new Date());
        return order;
    }
}
