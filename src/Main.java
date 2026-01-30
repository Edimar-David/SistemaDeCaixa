import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Boolean isRun = true;
        int choose;
        Scanner scan = new Scanner(System.in);

        CreateTab createTab = new CreateTab();
        int codigo;
        int quant;

        while (isRun){
            System.out.println("======escolha uma opção=======");
            System.out.println("[1] iniciar compra");
            System.out.println("[2] adicionar produtos");
            System.out.println("[3] abrir relatorio");
            System.out.println("[4] sair do sistema");
            System.out.println("=============================");
            choose = scan.nextInt();

            switch(choose){
                case 1:
                    createTab.createHeader();
                    System.out.println("==========compra=========");
                    for (int i = 0; i < 2; i++) {

                        System.out.println("codigo:");
                        codigo = scan.nextInt();
                        System.out.println("quant:");
                        quant = scan.nextInt();
                        createTab.addProduct(quant, codigo);
                        System.out.println(createTab.messageComfirm(quant, codigo));

                    }
                    createTab.createFinal();
                    createTab.createFile("comanda1.txt");
                    break;
                case 2:
                    System.out.println("==========produtos=========");

                    break;
                case 3:
                    System.out.println("==========relatorio=========");
                    break;
                default:
                    isRun = false;
            }
        }
    }


}
