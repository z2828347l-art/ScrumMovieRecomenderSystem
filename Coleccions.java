import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class Coleccions {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

         //   ArrayList<Integer> Enteros  = new ArrayList();
         //   int  quantitatsdinero = sc.nextInt();

         //   while(quantitatsdinero > -1){

        //    }
          //  for (int i=0; i< Enteros.size(); i++){

        HashMap<String, String> matricula = new HashMap<>();
        ArrayList<String> SMIX = new ArrayList<>();
        ArrayList<String> DAM = new ArrayList<>();
        ArrayList<String> ASIX = new ArrayList<>();

        String DNI;
        String Nombre;
        String Ciclo;
        boolean Programa = true;

        while (Programa){
            String Ordenesdelprograma=sc.nextLine();
            if(Ordenesdelprograma.equals("1")){

                Nombre = sc.nextLine();
                DNI = sc.nextLine();
                Ciclo = sc.nextLine();

                if (Ciclo == "SMIX"){
                    matricula.put(Nombre, DNI);
                    SMIX.add(DNI);
                } else if  (Ciclo == "DAM") {
                    matricula.put(Nombre, DNI);
                    DAM.add(DNI);
                }else if  (Ciclo == "ASIX") {
                    matricula.put(Nombre, DNI);
                    ASIX.add(DNI);
                }else {
                    System.out.println("No existe el DNI");
                }

            }else if(Ordenesdelprograma.equals("2")){


            }else if(Ordenesdelprograma.equals("3")){

            }else if(Ordenesdelprograma.equals("4")){

            }else if(Ordenesdelprograma.equals("5")){

            }
        }






        }
}
