package com.reinosdoveu.dto.request;

import com.reinosdoveu.enums.AcaoCombate;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AcaoCombateRequest {

    @NotNull
    private AcaoCombate acao;
}