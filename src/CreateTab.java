import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class CreateTab {
    private Product product = new Product();
    private StringBuilder sb = new StringBuilder();
    private double valorFinal = 0;


    public String messageComfirm(int quant, int codigo){
        return ("produto:"+this.product.getProduct(quant, codigo) +
                " valor atual:" + this.valorFinal);
    }

    public void createHeader(){

        LocalTime time = LocalTime.now();
        LocalDate date = LocalDate.now();

        this.sb.append("=================SUPERMARKET NAME=======================");
        this.sb.append("\n            CNPJ: 12.345.678/0001-90  " +
                "\n       ADDRESS NAME, 123 - DISTRICT\n" +
                "       CITY NAME - STATE - ZIP: 38500-000\n" +
                "            TEL: (34) 3333-1234" +
                "\n -------------------------------------------------------- \n" +
                "             CUPOM NÃO FISCAL" +
                "\n -------------------------------------------------------- \n");



        DateTimeFormatter hora = DateTimeFormatter.ofPattern("HH:mm");
        DateTimeFormatter data = DateTimeFormatter.ofPattern("dd/MM/yyyy");


        this.sb.append("      DATA: " + date.format(data) + "          HORA: " + time.format(hora));

        this.sb.append("\n --------------------------------------------------------\n" +
                "DESCRIÇÃO               QTD     VL.UN    VL.TOT\n" +
                "--------------------------------------------------------");
    }
    public void addProduct(int quant, int codigo){
        this.valorFinal += this.product.getValor(quant, codigo);
        this.sb.append(this.product.getProduct(quant, codigo));
    }
    public void createFinal(){
        this.sb.append("\n--------------------------------------------------------\n" +
                "TOTAL:"+ this.valorFinal +"\n" +
                "========================================================\n" +
                "         OBRIGADO PELA PREFERÊNCIA!");
    }
    public void createFile(String pathname){
        File file = new File(pathname);
        try(FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.append(this.sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}


