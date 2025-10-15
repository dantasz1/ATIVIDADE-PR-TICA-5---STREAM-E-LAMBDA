package br.edu.fatecpg.tecprog.produto.view;
import br.edu.fatecpg.tecprog.produto.model.Produto;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Air Jordan 1", "tenis", 1600.00));
        produtos.add(new Produto("Mouse", "Eletronicos", 300.00));
        produtos.add(new Produto("Teclado", "Eletronicos", 500.00));
        produtos.add(new Produto("regata", "roupa", 600.00));
        produtos.add(new Produto("camiseta", "roupa", 400.00));


        List<Produto> eletronicos = produtos.stream().filter(c -> c.getCategoria().equalsIgnoreCase("Eletronicos")).toList();


         var descontos = produtos.stream().map(d -> d.getPreco() - (d.getPreco() * 0.10)).sorted();
         var totalGastos = produtos.stream().filter(c -> c.getCategoria().equals("roupa")).map(t -> t.getPreco()).reduce(0.0, Double::sum);
         var mediaEletronico = produtos.stream().filter(e -> e.getCategoria().equals("Eletronicos")).mapToDouble(p -> p.getPreco()).average();
         var mediaRoupa = produtos.stream().filter(e -> e.getCategoria().equals("roupa")).mapToDouble(p -> p.getPreco()).average();

         System.out.println("1 - Eletronicos");
         eletronicos.forEach(System.out::println);

        System.out.println("2 - desconto");
         descontos.forEach(System.out::println);

        System.out.println("3 - total gastos");
         System.out.println(totalGastos);

         System.out.println("Media dos eletronicos: ");
         System.out.println((mediaEletronico));

        System.out.println("Media das roupas: ");
        System.out.println((mediaRoupa));


    }
}
