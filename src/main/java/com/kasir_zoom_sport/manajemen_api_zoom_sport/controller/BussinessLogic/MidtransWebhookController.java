package com.kasir_zoom_sport.manajemen_api_zoom_sport.controller.BussinessLogic;

import com.kasir_zoom_sport.manajemen_api_zoom_sport.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/midtrans-webhook")
public class MidtransWebhookController {

    @Autowired
    private TransaksiService transaksiService;

    @PostMapping
    public ResponseEntity<String> handleMidtransWebhook(@RequestBody Map<String, String> payload) {
        
        // Langsung kirim ke service
        transaksiService.handleMidtransNotification(payload);

        // Log sederhana
        String orderId = payload.get("order_id");
        String status = payload.get("transaction_status");
        System.out.println("MIDTRANS WEBHOOK DITERIMA: Order ID " + orderId + ", Status: " + status);

        // Selalu balas 200 OK
        return ResponseEntity.ok("Webhook received");
    }
}