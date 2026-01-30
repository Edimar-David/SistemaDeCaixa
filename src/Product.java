import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Product {

    private List<String> nome = new ArrayList<>();
    private List<Double> preco = new ArrayList<>();

    public Product() {

    nome.add("Coca-cola lata 310ml");
    preco.add(5.10);

    nome.add("Salgadinho Doritos 55g");
    preco.add(6.50);

    nome.add("agua-sem-gás 250ml");
    preco.add(2.0);
    }

    public String getProduct(int quantidade, int codigo){
        return  String.format("%n %-23s %-5s %-8s %-5s", this.nome.get(codigo) , quantidade , "R$ " + this.preco.get(codigo) , "R$ " +this.preco.get(codigo)*quantidade);
    }

    public double getValor(int quantidade, int codigo) {
      return this.preco.get(codigo)*quantidade;
    }
}
