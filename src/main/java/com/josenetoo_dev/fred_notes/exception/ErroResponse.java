package com.josenetoo_dev.fred_notes.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ErroResponse {
    private String mensagem;
    private int status;
}
