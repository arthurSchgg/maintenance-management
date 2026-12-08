package br.com.gestao_manutencao.exceptions;

public class EquipamentoNumeroPatrimonioJaExiste extends RuntimeException {
    public EquipamentoNumeroPatrimonioJaExiste(String message) {
        super(message);
    }
}
