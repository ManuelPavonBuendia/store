package es.etg.daw.dawes.store.pokemon.application.service;

import org.junit.jupiter.api.Test;

import es.etg.daw.dawes.store.promotion.domain.model.DiscountPolicy;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DiscountPolicyTest {

    @Test
    void applyTo_conDescuento10_devuelvePrecioRebajado() {
        DiscountPolicy policy = new DiscountPolicy(10.0);

        double resultado = policy.applyTo(100.00);

        assertThat(resultado).isCloseTo(90.00, within(0.01));
    }

    @Test
    void applyTo_conDescuento90_devuelveElDiezPorCientoDelOriginal() {
        DiscountPolicy policy = new DiscountPolicy(90.0);

        double resultado = policy.applyTo(50.00);

        assertThat(resultado).isCloseTo(5.00, within(0.01));
    }

    @Test
    void applyTo_conDescuentoNegativo_lanzaIllegalArgumentException() {
        DiscountPolicy policy = new DiscountPolicy(-1.0);

        assertThatThrownBy(() -> policy.applyTo(100.00))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0%")
                .hasMessageContaining("90%");
    }

    @Test
    void applyTo_conDescuentoMayorA90_lanzaIllegalArgumentException() {
        DiscountPolicy policy = new DiscountPolicy(91.0);

        assertThatThrownBy(() -> policy.applyTo(100.00))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("90");
    }
}
