package com.vinicius.pedidos.infrastructure.enums;

public enum OrderStatus {

    CREATED,  // Criado não pago
    PAID,    // Pagamento aprovado
    CONFIRMED,  // Pedido confirmado (email enviado)
    READY      //  Pronto para retirada

}
