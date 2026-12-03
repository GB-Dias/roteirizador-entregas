package io.github.gbdias.roteirizador;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * "Teste fumaca" (smoke test): nao testa regra de negocio, so garante que
 * compilar + rodar testes funciona. Se este teste quebrar, o problema e de
 * ambiente, nao de codigo.
 */
class AplicacaoTest {

    @Test
    void saudacaoIdentificaOCentroDeDistribuicao() {
        assertTrue(Aplicacao.saudacao().contains("Barueri"));
    }
}
