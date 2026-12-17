package es.etg.daw.dawes.store.promotion.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import es.etg.daw.dawes.store.promotion.domain.model.DiscountPolicy;

import static org.assertj.core.api.Assertions.*;

class DiscountPolicyTest {

    @ParameterizedTest(name = "{index} Precio {0} con descuento {1}% debe resultar en {2}")
    @CsvSource({
        "100.0, 20.0, 80.0",
        "50.0,  0.0,  50.0",
        "40.0,  90.0, 4.0"
    })
    @DisplayName("Debe calcular correctamente el precio final al aplicar un descuento válido")
    void shouldApplyValidDiscount(double originalPrice, double percentage, double expectedPrice) {
        // Given
        DiscountPolicy policy = new DiscountPolicy(percentage);

        // When
        double finalPrice = policy.applyTo(originalPrice);

        // Then
        assertThat(finalPrice).isCloseTo(expectedPrice, within(0.001));
    }

    @ParameterizedTest (name = "{index} El porcentaje {0} es inválido y debe lanzar excepción")
    @ValueSource(doubles = {-10.0, -1.0, 91.0,101.0, 120.0})
    @DisplayName("Debe lanzar excepción si el porcentaje está fuera del rango permitido (0-90)")
    void shouldThrowExceptionWhenPercentageIsInvalid(double invalidPercentage) {
        // Arrange

        // Act & Assert
        assertThatThrownBy(() -> new DiscountPolicy(invalidPercentage).applyTo(100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("descuento");
    }
}
