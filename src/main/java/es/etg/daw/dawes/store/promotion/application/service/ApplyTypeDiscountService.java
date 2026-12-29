package es.etg.daw.dawes.store.promotion.application.service;

import es.etg.daw.dawes.store.promotion.application.command.ApplyTypeDiscountCommand;
import es.etg.daw.dawes.store.promotion.application.result.ApplyTypeDiscountResult;
import es.etg.daw.dawes.store.promotion.application.usecase.ApplyTypeDiscountUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ApplyTypeDiscountService {

    private final ApplyTypeDiscountUseCase applyTypeDiscountUseCase;

    public ApplyTypeDiscountResult applyDiscount(ApplyTypeDiscountCommand comando) {
        return applyTypeDiscountUseCase.apply(comando);
    }
}