package tsiry.hei.demo.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import tsiry.hei.demo.validator.MoneyValidator;

@AllArgsConstructor
@Service
public class MoneyService {
    private final MoneyValidator moneyValidator;

    public BigDecimal sum(BigDecimal a, BigDecimal b) {
        moneyValidator.validate(a, b);
        return a.add(b);
    }

    public BigDecimal subtract(BigDecimal a, BigDecimal b) {

        moneyValidator.validate(a, b);
        return a.subtract(b);
    }

    public BigDecimal multiply(BigDecimal a, BigDecimal b) {
        moneyValidator.validate(a, b);
        return a.multiply(b);
    }

    public BigDecimal divide(BigDecimal a, BigDecimal b) {
        moneyValidator.validate(a, b);
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a.divide(b);
    }
}