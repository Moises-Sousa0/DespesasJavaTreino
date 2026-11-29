package org.example;

import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        List<Despesa> despesas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);



        while (true) {
            System.out.println("0- sair  / 1- cadastrar  / 2- listar despesas / 3 - calcular o total mensal / 4 - filtrar por categoria / 5 - ordenar por data");
            String opcaoDigitada = sc.nextLine();

            try {
                int opcao = Integer.parseInt(opcaoDigitada);

                if (opcao == 1) {
                //menu cadastro
                System.out.println(despesas.size());

                System.out.println("\n\nDigite o nome do despesa: ");
                String descricao = sc.nextLine();

                System.out.println("Digite o valor da despesa: ");
                String valorDigitado = sc.nextLine();
                BigDecimal valorDespesa = new BigDecimal(valorDigitado);
                System.out.println(valorDespesa);

                System.out.println("Digite a data (formato AAAA-MM-DD): ");
                String dataDigitada = sc.nextLine();
                LocalDate dataDespesa = LocalDate.parse(dataDigitada);
                System.out.println(dataDespesa);

                System.out.println("Digite a categoria: ");
                String categoriaDigitada = sc.nextLine();
                Categoria categoriaDespesa = Categoria.valueOf(categoriaDigitada);


                despesas.add(new Despesa(categoriaDespesa, descricao, valorDespesa, dataDespesa));
                System.out.println("Despesa cadastrada com sucesso!\n\n");
            } else if (opcao == 2) {
                for (Despesa despesa : despesas) {
                    System.out.println(despesa.getDescricao() + " - " + despesa.getData() + " - " + despesa.getValor() +  " - " + despesa.getCategoria() );
                }
            } else if (opcao == 3) {
                System.out.println("Digite o número mês: ");
                int mes = Integer.parseInt(sc.nextLine());
                System.out.println("Digite o número ano: ");
                int ano = Integer.parseInt(sc.nextLine());

                if (mes < 1 || mes > 12) {
                    throw new IllegalArgumentException("O mês deve estar entre 1 e 12.");
                }

                if (ano < 1) {
                    throw new IllegalArgumentException("O ano deve ser maior que zero.");
                }

                System.out.println(calcularTotalMensal(despesas, mes, ano));

            } else if (opcao == 4) {
                System.out.println("Digite o nome da categoria escolhida: ");
                String categoria = sc.nextLine();
                Categoria categoriaDespesa = Categoria.valueOf(categoria);
                List<Despesa> despesasFiltradas = filtrarPorCategoria(despesas, categoriaDespesa);
                for (Despesa despesasFiltrada : despesasFiltradas) {
                    System.out.println(despesasFiltrada.getDescricao());
                }

            } else if (opcao == 5) {
                List<Despesa> despesasOrdenadas = ordenarPorData(despesas);

                for (Despesa despesaOrdenada : despesasOrdenadas) {
                    System.out.println(despesaOrdenada.getData() + " | " +
                            despesaOrdenada.getDescricao() + " | " +
                            despesaOrdenada.getValor() + " | " +
                            despesaOrdenada.getCategoria());
                }


            }

            else if(opcao == 0){
                System.out.println("Saindo...");
                System.out.println(despesas.size());
                break;
            }else{
                System.out.println("Opção invalida");
            }
            } catch (IllegalArgumentException | DateTimeException exception) {
                System.out.println("Entrada inválida: " + exception.getMessage());
            }
        }

    }





    //metodo da classe
    static BigDecimal calcularTotalMensal(List<Despesa> despesas, int mes, int ano) {
        BigDecimal total = BigDecimal.ZERO;

        for (Despesa despesaAtual : despesas) {

            if (despesaAtual.getData().getMonthValue() == mes && despesaAtual.getData().getYear() == ano) {
                total = total.add(despesaAtual.getValor());
            }
        }
        return total;
    }


    //
    static Map<Categoria, List<Despesa>> agruparPorCategoria(List<Despesa> despesas) {
        Map<Categoria, List<Despesa>> grupos = new HashMap<>();

        for (Despesa despesaAtual : despesas) {
            Categoria categoriaAtual = despesaAtual.getCategoria();
            List<Despesa> listaDaCategoria = grupos.get(categoriaAtual);
            if (listaDaCategoria == null) {
                listaDaCategoria = new ArrayList<>();
                grupos.put(categoriaAtual, listaDaCategoria);
            }
            listaDaCategoria.add(despesaAtual);
        }

        return grupos;
    }

    static List<Despesa> filtrarPorCategoria(List<Despesa> despesas, Categoria categoriaEscolhida) {
        List<Despesa> resultado = new ArrayList<>();

        for (Despesa despesaAtual: despesas) {
            Categoria categoriaAtual = despesaAtual.getCategoria();
            if (categoriaEscolhida.equals(categoriaAtual)) {
                resultado.add(despesaAtual);
            }

        }
        return resultado;
    }

    static List<Despesa> filtrarPorPeriodo(List<Despesa> depesas, LocalDate periodoInicial, LocalDate periodoFinal) {
        List<Despesa> resultado = new ArrayList<>();

        for (Despesa despesaAtual : depesas) {
            LocalDate dataDaDespesa = despesaAtual.getData();
            if (!dataDaDespesa.isBefore(periodoInicial) && !dataDaDespesa.isAfter(periodoFinal)) {
                resultado.add(despesaAtual);
            }
        }
        return resultado;

    }

    static List<Despesa> ordenarPorData(List<Despesa> despesas) {
        ArrayList<Despesa> copia = new ArrayList<>(despesas);
        copia.sort(new Comparator<Despesa>() {
            @Override
            public int compare(Despesa primeira, Despesa segunda) {
                return primeira.getData().compareTo(segunda.getData());
            }

        });
        return  copia;
    }


}
