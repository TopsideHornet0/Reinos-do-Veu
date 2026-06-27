package com.reinosdoveu.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IniciarMissaoRequest {

    @NotNull
    private Long heroiId;
}
