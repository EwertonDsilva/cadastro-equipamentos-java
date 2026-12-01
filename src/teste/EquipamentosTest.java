package teste;

import dominio.Equipamentos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EquipamentosTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Equipamentos equipamentosTec = new Equipamentos();
        Equipamentos equipamentosInfo = new Equipamentos();
        Equipamentos equipamentosInfra = new Equipamentos();

        List<Equipamentos> listaEquipamentos = new ArrayList<>();
        listaEquipamentos.add(equipamentosInfo);
        listaEquipamentos.add(equipamentosTec);
        listaEquipamentos.add(equipamentosInfra);

        System.out.println("Lista de Equipamento:");
        equipamentosTec.nome = sc.nextLine();
        equipamentosTec.ano = sc.nextInt();
        equipamentosTec.tombamento = sc.nextInt();
        sc.nextLine();

        equipamentosInfo.nome = sc.nextLine();
        equipamentosInfo.ano = sc.nextInt();
        equipamentosInfo.tombamento = sc.nextInt();
        sc.nextLine();

        equipamentosInfra.nome = sc.nextLine();
        equipamentosInfra.ano = sc.nextInt();
        equipamentosInfra.tombamento = sc.nextInt();
        sc.nextLine();

        for (Equipamentos equipamentos : listaEquipamentos) {
            System.out.println("_________________________________");
            System.out.println("Nome: " + equipamentos.nome);
            System.out.println("Tombamento: " + equipamentos.tombamento);
            System.out.println("Ano: " + equipamentos.ano);
        }
    }
}