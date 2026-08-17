/*
 * Nano Projeto de Fundamentos de Programação em Java
 * Tema: Conversões de Medidas
 *
 * Requisitos atendidos:
 * - Apenas tipos wrapper (Integer, Double, Boolean, String)
 * - Sem uso de arrays
 * - Estruturas: if/else, switch/case (com switch expressions ->), for, while, do/while
 * - Entrada/saída via IO.print, IO.println, IO.readln
 * - Código dividido em métodos com parâmetros
 */

public class ConversorMedidas {

    public static void main(String[] args) {
        Boolean sairPrograma = false;

        do {
            imprimirTitulo("MENU PRINCIPAL");
            IO.println("1 - Comprimento");
            IO.println("2 - Área");
            IO.println("3 - Volume");
            IO.println("4 - Velocidade");
            IO.println("5 - Massa");
            IO.println("0 - Sair");

            Integer opcao = lerOpcaoComLimite("Escolha uma opção: ", 0, 5);

            switch (opcao) {
                case 1 -> sairPrograma = menuComprimento();
                case 2 -> sairPrograma = menuArea();
                case 3 -> sairPrograma = menuVolume();
                case 4 -> sairPrograma = menuVelocidade();
                case 5 -> sairPrograma = menuMassa();
                case 0 -> sairPrograma = true;
                default -> IO.println("Opção inválida! Tente novamente.");
            }
        } while (!sairPrograma);

        IO.println("");
        IO.println("Programa encerrado. Até logo!");
    }

    // ==========================================================
    // UTILITÁRIOS GERAIS
    // ==========================================================

    private static void imprimirTitulo(String titulo) {
        Integer tamanho = titulo.length() + 4;
        String linha = "";
        for (int i = 0; i < tamanho; i++) {
            linha += "=";
        }
        IO.println("");
        IO.println(linha);
        IO.println("  " + titulo);
        IO.println(linha);
    }

    // Lê um número inteiro validado dentro de um intervalo [min, max]
    private static Integer lerOpcaoComLimite(String mensagem, Integer min, Integer max) {
        Integer opcao = null;
        Boolean valido = false;

        while (!valido) {
            String entrada = IO.readln(mensagem);
            try {
                opcao = Integer.parseInt(entrada.trim());
                if (opcao < min || opcao > max) {
                    IO.println("Opção fora do intervalo! Digite um valor entre " + min + " e " + max + ".");
                } else {
                    valido = true;
                }
            } catch (NumberFormatException e) {
                IO.println("Entrada inválida! Digite um número inteiro.");
            }
        }
        return opcao;
    }

    // Lê um valor double validado (aceita vírgula ou ponto decimal)
    private static Double lerValor(String mensagem) {
        Double valor = null;
        Boolean valido = false;

        while (!valido) {
            String entrada = IO.readln(mensagem);
            try {
                valor = Double.parseDouble(entrada.trim().replace(",", "."));
                if (valor < 0) {
                    IO.println("Digite um valor maior ou igual a zero.");
                } else {
                    valido = true;
                }
            } catch (NumberFormatException e) {
                IO.println("Valor inválido! Digite um número (ex: 10 ou 10.5).");
            }
        }
        return valor;
    }

    // Exibe o resultado formatado de uma conversão
    private static void exibirResultado(Double valorOriginal, String unidadeOrigem,
                                        Double resultado, String unidadeDestino) {
        String texto = String.format("Resultado: %.4f %s = %.4f %s",
                valorOriginal, unidadeOrigem, resultado, unidadeDestino);
        IO.println(texto);
    }

    // Pergunta o que o usuário deseja fazer após uma conversão.
    // Retorna: 1 = nova conversão | 2 = voltar ao menu principal | 3 = sair do programa
    private static Integer perguntarProximaAcao() {
        IO.println("");
        IO.println("1 - Realizar outra conversão");
        IO.println("2 - Voltar ao menu principal");
        IO.println("3 - Sair do programa");
        return lerOpcaoComLimite("Escolha uma opção: ", 1, 3);
    }

    // ==========================================================
    // COMPRIMENTO
    // ==========================================================

    private static Boolean menuComprimento() {
        Boolean voltarAoMenuPrincipal = false;
        Boolean sairPrograma = false;

        do {
            imprimirTitulo("COMPRIMENTO");
            IO.println("1 - Milímetro para Centímetro");
            IO.println("2 - Centímetro para Metro");
            IO.println("3 - Metro para Quilômetro");
            IO.println("4 - Metro para Polegada");
            IO.println("5 - Metro para Pé");
            IO.println("0 - Voltar");

            Integer opcao = lerOpcaoComLimite("Escolha uma opção: ", 0, 5);
            Integer acao;

            switch (opcao) {
                case 1 -> {
                    Double valor = lerValor("Informe o valor em milímetros: ");
                    Double resultado = milimetroParaCentimetro(valor);
                    exibirResultado(valor, "milímetros", resultado, "centímetros");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 2 -> {
                    Double valor = lerValor("Informe o valor em centímetros: ");
                    Double resultado = centimetroParaMetro(valor);
                    exibirResultado(valor, "centímetros", resultado, "metros");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 3 -> {
                    Double valor = lerValor("Informe o valor em metros: ");
                    Double resultado = metroParaQuilometro(valor);
                    exibirResultado(valor, "metros", resultado, "quilômetros");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 4 -> {
                    Double valor = lerValor("Informe o valor em metros: ");
                    Double resultado = metroParaPolegada(valor);
                    exibirResultado(valor, "metros", resultado, "polegadas");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 5 -> {
                    Double valor = lerValor("Informe o valor em metros: ");
                    Double resultado = metroParaPe(valor);
                    exibirResultado(valor, "metros", resultado, "pés");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 0 -> voltarAoMenuPrincipal = true;
            }
        } while (!voltarAoMenuPrincipal);

        return sairPrograma;
    }

    private static Double milimetroParaCentimetro(Double valor) {
        return valor / 10.0;
    }

    private static Double centimetroParaMetro(Double valor) {
        return valor / 100.0;
    }

    private static Double metroParaQuilometro(Double valor) {
        return valor / 1000.0;
    }

    private static Double metroParaPolegada(Double valor) {
        return valor / 0.0254;
    }

    private static Double metroParaPe(Double valor) {
        return valor / 0.3048;
    }

    // ==========================================================
    // ÁREA
    // ==========================================================

    private static Boolean menuArea() {
        Boolean voltarAoMenuPrincipal = false;
        Boolean sairPrograma = false;

        do {
            imprimirTitulo("ÁREA");
            IO.println("1 - Centímetro quadrado para Metro quadrado");
            IO.println("2 - Metro quadrado para Quilômetro quadrado");
            IO.println("3 - Metro quadrado para Hectare");
            IO.println("4 - Metro quadrado para Acre");
            IO.println("0 - Voltar");

            Integer opcao = lerOpcaoComLimite("Escolha uma opção: ", 0, 4);
            Integer acao;

            switch (opcao) {
                case 1 -> {
                    Double valor = lerValor("Informe o valor em centímetros quadrados: ");
                    Double resultado = cm2ParaM2(valor);
                    exibirResultado(valor, "cm²", resultado, "m²");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 2 -> {
                    Double valor = lerValor("Informe o valor em metros quadrados: ");
                    Double resultado = m2ParaKm2(valor);
                    exibirResultado(valor, "m²", resultado, "km²");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 3 -> {
                    Double valor = lerValor("Informe o valor em metros quadrados: ");
                    Double resultado = m2ParaHectare(valor);
                    exibirResultado(valor, "m²", resultado, "hectares");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 4 -> {
                    Double valor = lerValor("Informe o valor em metros quadrados: ");
                    Double resultado = m2ParaAcre(valor);
                    exibirResultado(valor, "m²", resultado, "acres");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 0 -> voltarAoMenuPrincipal = true;
            }
        } while (!voltarAoMenuPrincipal);

        return sairPrograma;
    }

    private static Double cm2ParaM2(Double valor) {
        return valor / 10000.0;
    }
    private static Double m2ParaKm2(Double valor) {
        return valor / 1000000.0;
    }
    private static Double m2ParaHectare(Double valor) {
        return valor / 10000.0;
    }
    private static Double m2ParaAcre(Double valor) {
        return valor / 4046.8564224;
    }

    // ==========================================================
    // VOLUME
    // ==========================================================

    private static Boolean menuVolume() {
        Boolean voltarAoMenuPrincipal = false;
        Boolean sairPrograma = false;

        do {
            imprimirTitulo("VOLUME");
            IO.println("1 - Mililitro para Litro");
            IO.println("2 - Litro para Metro cúbico");
            IO.println("3 - Centímetro cúbico para Mililitro");
            IO.println("4 - Metro cúbico para Decímetro cúbico");
            IO.println("0 - Voltar");

            Integer opcao = lerOpcaoComLimite("Escolha uma opção: ", 0, 4);
            Integer acao;

            switch (opcao) {
                case 1 -> {
                    Double valor = lerValor("Informe o valor em mililitros: ");
                    Double resultado = mlParaLitro(valor);
                    exibirResultado(valor, "ml", resultado, "litros");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 2 -> {
                    Double valor = lerValor("Informe o valor em litros: ");
                    Double resultado = litroParaM3(valor);
                    exibirResultado(valor, "litros", resultado, "m³");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 3 -> {
                    Double valor = lerValor("Informe o valor em centímetros cúbicos: ");
                    Double resultado = cm3ParaMl(valor);
                    exibirResultado(valor, "cm³", resultado, "ml");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 4 -> {
                    Double valor = lerValor("Informe o valor em metros cúbicos: ");
                    Double resultado = m3ParaDm3(valor);
                    exibirResultado(valor, "m³", resultado, "dm³");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 0 -> voltarAoMenuPrincipal = true;
            }
        } while (!voltarAoMenuPrincipal);

        return sairPrograma;
    }

    private static Double mlParaLitro(Double valor) {
        return valor / 1000.0;
    }
    private static Double litroParaM3(Double valor) {
        return valor / 1000.0;
    }
    private static Double cm3ParaMl(Double valor) {
        return valor * 1.0;
    }
    private static Double m3ParaDm3(Double valor) {
        return valor * 1000.0;
    }

    // ==========================================================
    // VELOCIDADE
    // ==========================================================

    private static Boolean menuVelocidade() {
        Boolean voltarAoMenuPrincipal = false;
        Boolean sairPrograma = false;

        do {
            imprimirTitulo("VELOCIDADE");
            IO.println("1 - Metro por segundo para Quilômetro por hora");
            IO.println("2 - Quilômetro por hora para Metro por segundo");
            IO.println("3 - Quilômetro por hora para Milha por hora");
            IO.println("4 - Milha por hora para Quilômetro por hora");
            IO.println("0 - Voltar");

            Integer opcao = lerOpcaoComLimite("Escolha uma opção: ", 0, 4);
            Integer acao;

            switch (opcao) {
                case 1 -> {
                    Double valor = lerValor("Informe o valor em m/s: ");
                    Double resultado = msParaKmh(valor);
                    exibirResultado(valor, "m/s", resultado, "km/h");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 2 -> {
                    Double valor = lerValor("Informe o valor em km/h: ");
                    Double resultado = kmhParaMs(valor);
                    exibirResultado(valor, "km/h", resultado, "m/s");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 3 -> {
                    Double valor = lerValor("Informe o valor em km/h: ");
                    Double resultado = kmhParaMph(valor);
                    exibirResultado(valor, "km/h", resultado, "mph");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 4 -> {
                    Double valor = lerValor("Informe o valor em mph: ");
                    Double resultado = mphParaKmh(valor);
                    exibirResultado(valor, "mph", resultado, "km/h");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 0 -> voltarAoMenuPrincipal = true;
            }
        } while (!voltarAoMenuPrincipal);

        return sairPrograma;
    }

    private static Double msParaKmh(Double valor) {
        return valor * 3.6;
    }
    private static Double kmhParaMs(Double valor) {
        return valor / 3.6;
    }
    private static Double kmhParaMph(Double valor) {
        return valor / 1.609344;
    }
    private static Double mphParaKmh(Double valor) {
        return valor * 1.609344;
    }

    // ==========================================================
    // MASSA
    // ==========================================================

    private static Boolean menuMassa() {
        Boolean voltarAoMenuPrincipal = false;
        Boolean sairPrograma = false;

        do {
            imprimirTitulo("MASSA");
            IO.println("1 - Miligrama para Grama");
            IO.println("2 - Grama para Quilograma");
            IO.println("3 - Quilograma para Tonelada");
            IO.println("4 - Libra para Quilograma");
            IO.println("5 - Onça para Grama");
            IO.println("0 - Voltar");

            Integer opcao = lerOpcaoComLimite("Escolha uma opção: ", 0, 5);
            Integer acao;

            switch (opcao) {
                case 1 -> {
                    Double valor = lerValor("Informe o valor em miligramas: ");
                    Double resultado = mgParaGrama(valor);
                    exibirResultado(valor, "mg", resultado, "gramas");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 2 -> {
                    Double valor = lerValor("Informe o valor em gramas: ");
                    Double resultado = gramaParaKg(valor);
                    exibirResultado(valor, "gramas", resultado, "kg");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 3 -> {
                    Double valor = lerValor("Informe o valor em quilogramas: ");
                    Double resultado = kgParaTonelada(valor);
                    exibirResultado(valor, "kg", resultado, "toneladas");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 4 -> {
                    Double valor = lerValor("Informe o valor em libras: ");
                    Double resultado = libraParaKg(valor);
                    exibirResultado(valor, "libras", resultado, "kg");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 5 -> {
                    Double valor = lerValor("Informe o valor em onças: ");
                    Double resultado = oncaParaGrama(valor);
                    exibirResultado(valor, "onças", resultado, "gramas");
                    acao = perguntarProximaAcao();
                    if (acao == 2) { voltarAoMenuPrincipal = true; }
                    else if (acao == 3) { voltarAoMenuPrincipal = true; sairPrograma = true; }
                }
                case 0 -> voltarAoMenuPrincipal = true;
            }
        } while (!voltarAoMenuPrincipal);

        return sairPrograma;
    }

    private static Double mgParaGrama(Double valor) {
        return valor / 1000.0;
    }
    private static Double gramaParaKg(Double valor) {
        return valor / 1000.0;
    }
    private static Double kgParaTonelada(Double valor) {
        return valor / 1000.0;
    }
    private static Double libraParaKg(Double valor) {
        return valor * 0.45359237;
    }
    private static Double oncaParaGrama(Double valor) {
        return valor * 28.349523125;
    }
}