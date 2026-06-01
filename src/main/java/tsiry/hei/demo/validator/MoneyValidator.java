package tsiry.hei.demo.validator;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class MoneyValidator {

    public void validate(BigDecimal a, BigDecimal b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Parameters a and b must not be null.");
        }
        if (a.compareTo(BigDecimal.ZERO) < 0 || b.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Parameters a and b must be positive.");
        }
    }
}