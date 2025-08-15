package com.arxtech.kickflip.controller.v1;

import com.arxtech.kickflip.dto.request.OrderRequest;
import com.arxtech.kickflip.dto.response.OrderResponse;
import com.arxtech.kickflip.service.v1.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public ResponseEntity<?> getOrders() {

        List<OrderResponse> response = new ArrayList<>();

        return ResponseEntity.ok(response);

    }

    @GetMapping("/orderId")
    public ResponseEntity<?> getOrderById(@PathVariable Long orderId) {

        OrderResponse response = new OrderResponse();

        return ResponseEntity.ok(response);

    }

    @PostMapping
    public ResponseEntity<?> addOrder(@RequestBody OrderRequest request) {

        OrderResponse response = new OrderResponse();

        return ResponseEntity.ok(response);

    }

    @PostMapping("/{orderId}")
    public ResponseEntity<?> changeOrder(@PathVariable Long orderId, @RequestBody Map<String, Object> updates) {

        OrderResponse response = new OrderResponse();

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<?> deleteOrderById(@PathVariable Long orderId) {

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}
