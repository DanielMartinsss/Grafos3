import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Main {

    private static RandomAccessFile arquivo;

    private static void lista_adjacencia(){

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira o nome do arquivo a ser aberto:");
        String nomearquivo = input.nextLine();
        try {
            arquivo = new RandomAccessFile(nomearquivo, "r");
            String grafo;
            do{
                System.out.print("Qual a representação do grafo: (MA/MI/LA)");
                grafo = input.nextLine();
                if(grafo.equalsIgnoreCase("MA")){

                }else if(grafo.equalsIgnoreCase("MI")){

                }else if(grafo.equalsIgnoreCase("LA")){
                    lista_adjacencia();
                }else {
                    System.out.println("Representação invalida");
                }
            }while (!grafo.equalsIgnoreCase("MA") || !grafo.equalsIgnoreCase("MI") || !grafo.equalsIgnoreCase("LA"));
        }catch (Exception e){
            System.out.println("Erro ao tentar abrir o arquivo");
        }

    }
}


