package tsiry.hei.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import tsiry.hei.demo.service.MoneyService;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/money")
@AllArgsConstructor
public class MoneyController {

    private final MoneyService moneyService;

    @GetMapping("/sum")
    public ResponseEntity<?> getSum(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        try {
            return ResponseEntity.ok(moneyService.sum(a, b));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping("/subtract")
    public ResponseEntity<?> getSubtract(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        try {

            return ResponseEntity.ok(moneyService.subtract(a, b));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping("/multiply")
    public ResponseEntity<?> getMultiply(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        try {

            return ResponseEntity.ok(moneyService.multiply(a, b));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping("/divide")
    public ResponseEntity<?> getDivide(@RequestParam BigDecimal a, @RequestParam BigDecimal b) {
        try {
            return ResponseEntity.ok(moneyService.divide(a, b));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}