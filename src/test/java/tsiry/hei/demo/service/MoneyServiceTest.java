package tsiry.hei.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tsiry.hei.demo.validator.MoneyValidator;

@ExtendWith(MockitoExtension.class)
public class MoneyServiceTest {

    @Mock
    private MoneyValidator moneyValidator;

    @InjectMocks
    private MoneyService moneyService;

    @Test
    void sum_should_return_correct_result() {
        assertEquals(BigDecimal.valueOf(10), moneyService.sum(BigDecimal.valueOf(4), BigDecimal.valueOf(6)));
    }

    @Test
    void sum_should_throw_when_negative() {
        doThrow(new IllegalArgumentException("Parameters a and b must be positive."))
                .when(moneyValidator).validate(BigDecimal.valueOf(-1), BigDecimal.valueOf(2));
        assertThrows(IllegalArgumentException.class,
                () -> moneyService.sum(BigDecimal.valueOf(-1), BigDecimal.valueOf(2)));
    }

    @Test
    void subtract_should_ok() {
        assertEquals(BigDecimal.valueOf(5), moneyService.subtract(BigDecimal.valueOf(15), BigDecimal.valueOf(10)));
    }

    @Test
    void subtract_should_ko() {
        doThrow(new IllegalArgumentException("Parameters a and b must be positive."))
                .when(moneyValidator).validate(BigDecimal.valueOf(-1), BigDecimal.valueOf(2));
        assertThrows(IllegalArgumentException.class,
                () -> moneyService.subtract(BigDecimal.valueOf(-1), BigDecimal.valueOf(2)));
    }

    @Test
    void multiply_should_ok() {
        assertEquals(BigDecimal.valueOf(15), moneyService.multiply(BigDecimal.valueOf(3), BigDecimal.valueOf(5)));
    }

    @Test
    void multiply_should_ko() {
        doThrow(new IllegalArgumentException("Parameters a and b must be positive."))
                .when(moneyValidator).validate(BigDecimal.valueOf(-1), BigDecimal.valueOf(2));
        assertThrows(IllegalArgumentException.class,
                () -> moneyService.multiply(BigDecimal.valueOf(-1), BigDecimal.valueOf(2)));
    }

    @Test
    void divide_should_ko_when_negative() {
        doThrow(new IllegalArgumentException("Parameters a and b must be positive."))
                .when(moneyValidator).validate(BigDecimal.valueOf(-1), BigDecimal.valueOf(2));
        assertThrows(IllegalArgumentException.class,
                () -> moneyService.divide(BigDecimal.valueOf(-1), BigDecimal.valueOf(2)));
    }

    @Test
    void divide_should_ko_when_divisor_is_zero() {
        assertThrows(IllegalArgumentException.class,
                () -> moneyService.divide(BigDecimal.valueOf(10), BigDecimal.ZERO));
    }

    @Test
    void divide_should_ok() {
        assertEquals(BigDecimal.valueOf(10), moneyService.divide(BigDecimal.valueOf(100), BigDecimal.valueOf(10)));
    }
}