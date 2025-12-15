import java.util.Scanner;
public class Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*
      int N =  sc.nextInt();
      int [] array = new int[N];

      for(int i = 0; i < N; i++){
          array[i] = sc.nextInt();
      }

      for (int i = N -1 ; i >= 0; i--){
          System.out.print(array[i] + " ");

  *
        /*

    int N = sc.nextInt();
    int [] array = new int[N];

    for(int i=0; i < N; i++){
        array[i] = sc.nextInt();
    }
     int Nultimo = array[N -1];
     for (int i = 0; i < N; i++) {
         array[i] = array[i] + Nultimo;
     System.out.print(array[i] + " ");

    }
   sc.close();

         */
          /*

        int N = sc.nextInt();
        int[] array = new int[N];


        for (int i = 0; i < N; i++) {
            array[i] = sc.nextInt();
        }
        int min = array[0];
        for (int i = 1; i < N; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }

        for (int j = 0; j < N; j++) {
            System.out.print(array[j] - min);
            if (j < N - min) {
                System.out.print(" ");

            }
        }

         */

 /*
        int N = sc.nextInt();
        int[] primerarray = new int[N];


        int i;
        for (i = 0; i < N; i++) {
            primerarray[i] = sc.nextInt();
        }

        int M = sc.nextInt();
        int[] segundaarray = new int[M];
        int j;
        for (j = 0; j < M; j++) {
            segundaarray[j] = sc.nextInt();
        }

        int[] tecerarry = new int[N + M];
        int k = 0;

        i = 0;
        j = 0;

        while (i < N && j < M) {
            if (primerarray[i] <= segundaarray[j]) {
                tecerarry[k] = primerarray[i];
                i++;
            } else {
                tecerarry[k] = segundaarray[j];
                j++;
            }
            k++;
        }
        while (i < N) {
            tecerarry[k] = primerarray[i];
            i++;
            k++;
        }
        while (j < M) {
                tecerarry[k] = segundaarray[j];
                j++;
                k++;
        }

            for (int g = 0; g < k; g++) {
                System.out.print(tecerarry[g] + " ");
            }
            sc.close();

  */
        /*
        int Posicion = sc.nextInt();
        String Direccion = sc.next();

        int Tamaño = sc.nextInt();
        int [] Vector1 = new int [Tamaño];

        for (int i = 0; i < Tamaño; i++) {
            Vector1[i] = sc.nextInt();
        }
        Posicion = Posicion%Tamaño;

        int [] Vector2 = new int [Posicion];{
            int j;
        }

        int [] Vector3 =  new int [Posicion];
        for (int i = 0; i < Posicion; i++) {
            Vector3[i] = sc.nextInt();
        }
         if ()

            }

        }

    /*
        int N = sc.nextInt();

        String[] Alumnes = new String[N];
        double[] Notes = new double[N];
        double umaNotes = 0.0;

        for (int i = 0; i < N; i++) {
            alumnes[i] = sc.next();
            notes[i] = sc.nextDouble();
            sumaNotes += notes[i];
        }


        double mitjana = 0.0;
        if (N > 0) {
            mitjana = sumaNotes / N;
        }


        for (int i = 0; i < N; i++) {


            if (notes[i] >= mitjana) {

                System.out.println(alumnes[i]);


        }

     */
        /*
        int N = sc.nextInt();

        int[] comptadordvots = new int[21];

        for (int i = 0; i < N; i++) {
            int vot = sc.nextInt();
            comptadordvots[vot]++;
        }

        int partitmesvotat = 0;
        int Maximsdvots = -1;

        for (int i = 1; i <= 20; i++) {

            if (comptadordvots[i] > Maximsdvots) {
                Maximsdvots = comptadordvots[i];
                partitmesvotat = i;
            }
        }
        System.out.println(partitmesvotat);

         */
        /*

        String texto = sc.nextLine();

         int ALFABET_SIZE = ('z' - 'a') + ('a' / 'a');

        boolean[] lletresVistes = new boolean[ALFABET_SIZE];


        String textoMinus = texto.toLowerCase();

        int comptadorUniques = 0;


        for (int i = 0; i < textoMinus.length(); i++) {
            char caracter = textoMinus.charAt(i);


            if (caracter >= 'a' && caracter <= 'z') {

                int index = caracter - 'a';

                if (!lletresVistes[index]) {
                    lletresVistes[index] = true;
                    comptadorUniques++;
                }
            }
        }
        if (comptadorUniques == ALFABET_SIZE) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");
        }

         */
        /*

         /*
        int N = sc.nextInt();
        String[] equips = new String[N];
        int[] puntuacions = new int[N];

        for (int i = 0; i < N; i++) {
            equips[i] = sc.next();
            puntuacions[i] = sc.nextInt();
        }
        for (int i = 0; i < N - 1; i++) {

            for (int j = 0; j < N - 1 - i; j++) {
                if (puntuacions[j] < puntuacions[j + 1]) {
                    int tempPuntuacions = puntuacions[j];
                    puntuacions[j] = puntuacions[j + 1];
                    puntuacions[j + 1] = tempPuntuacions;

                    String tempEquips = equips[j];
                    equips[j] = equips[j + 1];
                    equips[j + 1] = tempEquips;
                }
            }
        }

        for (int i = 0; i < N; i++) {
            System.out.println(equips[i] + " " + puntuacions[i]);

         */
/*
        int N = sc.nextInt();
        int M = sc.nextInt();


        int[][] MatriuA = new int[N][M];
        int[][] MatriuB = new int[N][M];
        int[][] MatriuC = new int[N][M];


        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                MatriuA[i][j] = sc.nextInt();
            }
        }


        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {

                MatriuB[i][j] = sc.nextInt();


                MatriuC[i][j] = MatriuA[i][j] + MatriuB[i][j];
            }
        }

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {

                System.out.print(MatriuC[i][j]);


                if (j < M - 1) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
     }}
 */
     /*   int Numerodepersonas = sc.nextInt();
        int[] pesos = new int[Numerodepersonas];

        for (int i = 0; i < Numerodepersonas; i++) {
            pesos[i] = sc.nextInt();
        }
        sc.close();

        for (int i = 0; i < Numerodepersonas; i++) {
            int pesActual = pesos[i];
            int contador = 0;

            int j = i;
            for ( j = 0; j < Numerodepersonas && pesos[j] == pesActual; j++){
                contador++;
                j++;
            }

            System.out.print(pesActual + " " );

            }
              for (int k = 0; k < contador; k++) {
               System.out.print("-");
                  System.out.println();

      */


        }
    }