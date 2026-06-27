package com.reinosdoveu.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IniciarCombateRequest {

    @NotNull
    private Long heroiId;

    @NotNull
    private Long criaturaId;

    private Long cidadeId;

    private Long missaoId;
}