package br.edu.fatecpg.AtividadeStream.view;

import br.edu.fatecpg.AtividadeStream.model.Funcionario;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Davi", "Tecnologia", 3000.00, 3));
        funcionarios.add(new Funcionario("Sabrina", "Tecnologia", 2900.00, 3));
        funcionarios.add(new Funcionario("Leandro", "Tecnologia", 5000.00, 6));
        funcionarios.add(new Funcionario("Lucas", "Marketing", 2550.00, 2));
        funcionarios.add(new Funcionario("Bruna", "Marketing", 2530.00, 3));
        funcionarios.add(new Funcionario("Evandro", "Finanças", 4500.00, 10));
        funcionarios.add(new Funcionario("Suelen", "Finanças", 5500.00, 12));
        funcionarios.add(new Funcionario("Marlene", "Finanças", 4000.00, 5));

        List<Funcionario> fLista = funcionarios.stream()
                .filter(f -> f.getSalario() > 3000.00)
                .toList();
        fLista.forEach(System.out::println);

        List<Double> fAumento = funcionarios.stream()
                .filter(f -> f.getAnosDeServico() >= 10)
                .map(f -> f.getSalario() * 1.05)
                .toList();
        fAumento.forEach(System.out::println);

        List<Funcionario> fAlfabetico = funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .toList();
        fAlfabetico.forEach(System.out::println);

        double somaSalario = funcionarios.stream()
                .map(Funcionario::getSalario)
                .filter(salario -> salario >0)
                .reduce(0.0, Double::sum);

        System.out.println("Soma de todos os salários:" + somaSalario);

        Map<String, Double> fDepartamentos = funcionarios.stream()
                .collect(Collectors.groupingBy(
                        Funcionario::getDepartamento,
                        Collectors.averagingDouble(Funcionario::getSalario)
                ));

        System.out.println("\nMédia de salários por departamento:");
        fDepartamentos.forEach((departamento, media) -> {
            System.out.println(departamento + ": R$ " + media);
        });
    }
}
