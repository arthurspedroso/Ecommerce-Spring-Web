package poo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@RestController
public class SistemaPedidos {

    public static void main(String[] args) {
        SpringApplication.run(SistemaPedidos.class, args);
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Olá %s!", name);
    }

    @GetMapping("/produto")
    public Produto produto(){
        Produto produto = new Produto("043","Fone de Ouvido", 69.00,"Fone de Ouvidos para ouvir", 7);
        return produto;
    }

    @GetMapping("/produtos")
    public List<Produto> produtos() {
        List<Produto> produtos = new ArrayList<>();
        BufferedReader leitor = null;
        try {
            FileReader fileReader = new FileReader("produtos.csv");
            leitor = new BufferedReader(fileReader);

            String linha = leitor.readLine();

            while ((linha = leitor.readLine()) != null) {
                String[] dados = linha.split(",");
                String id = dados[0];
                String nome = dados[1];
                double preco = Double.valueOf(dados[2]);
                String descricao = dados[3];
                int estoque = Integer.valueOf(dados[4]);
                Produto p = new Produto(id, nome, preco, descricao, estoque);
                produtos.add(p);
            }

        } catch (IOException e) {
            System.out.println("Arquivo não encontrado");
        } finally {
            try {
                if (leitor != null) {
                    leitor.close();
                }

            } catch (IOException e) {
                System.out.println("Erro ao fechar o arquivo");

            }
        }
        return produtos;
    }

}
