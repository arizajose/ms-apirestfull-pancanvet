package com.pancanvet.atencion_cliente_ms.utils;

import com.pancanvet.atencion_cliente_ms.model.Usuario;
import lombok.Data;

@Data
public class RegistroUsuarioDto {

    private Usuario usuario;

    private Object dataEspecifica;
}
