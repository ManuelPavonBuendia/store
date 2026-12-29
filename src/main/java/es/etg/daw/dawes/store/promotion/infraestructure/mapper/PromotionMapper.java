package es.etg.daw.dawes.store.promotion.infraestructure.mapper;

import es.etg.daw.dawes.store.promotion.application.command.ApplyTypeDiscountCommand;
import es.etg.daw.dawes.store.promotion.application.result.ApplyTypeDiscountResult;
import es.etg.daw.dawes.store.promotion.infraestructure.web.rest.dto.PromotionResponse;
import es.etg.daw.dawes.store.promotion.infraestructure.web.rest.dto.TypeDiscountRequest;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class PromotionMapper {

    public ApplyTypeDiscountCommand toCommand(TypeDiscountRequest request) {
        return new ApplyTypeDiscountCommand(
                request.tipo(),
                request.descuento());
    }

    public PromotionResponse toResponse(ApplyTypeDiscountCommand comando,
            ApplyTypeDiscountResult resultado) {
        List<PromotionResponse.Fallo> fallos = resultado.fallidos().stream()
                .map(f -> new PromotionResponse.Fallo(f.id(), f.nombre(), f.motivo()))
                .toList();

        return new PromotionResponse(
                comando.tipo(),
                comando.descuento(),
                resultado.actualizados().size(),
                fallos.size(),
                resultado.actualizados(),
                fallos);
    }
}
