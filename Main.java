import javax.swing.*;
import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

/*



        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();

        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();


        double distancia1 = Math.sqrt(Math.pow(x1 - 0, 2)) + (Math.pow(y1 - 0, 2));
        double distancia2 = Math.sqrt(Math.pow(x1 - x2, 2)) + (Math.pow(y1 - y2, 2));
        double distancia3 = Math.sqrt(Math.pow(x2 - x3, 2)) + (Math.pow(y2 - y3, 2));
        double distancia4 = Math.sqrt(Math.pow(x3 - x4, 2)) + (Math.pow(y3 - y4, 2));
        double distancia5 = Math.sqrt(Math.pow(x4 - 0, 2)) + (Math.pow(y4 - 0, 2));


        double distanciatotal = distancia1 + distancia2 + distancia3 + distancia4 + distancia5;
        long distanciatotalrecorregudapeldron = Math.round(distanciatotal);

        System.out.println(distanciatotalrecorregudapeldron);
    }}

 */

        /*
        int edat = sc.nextInt();
        int viatges = sc.nextInt();

        if (edat >= 4 && edat <= 16) {
            System.out.println("T-16");
        } else if (edat < 25) {
            System.out.println("T-jove");
        } else if (edat >= 60) {
            System.out.println("Targeta Rosa");
        } else {

            if (viatges <= 4) {
                System.out.println("Bitllet senzill");
            } else if (viatges <= 40) {
                System.out.println("T-casual");
            } else {
                System.out.println("T-usual");
            }
        }

        */

        /*
        int n1=sc.nextInt();
        int n2=sc.nextInt();

        while (n1 <= n2){
            System.out.println(n1);
            n1++;
        }

        /*exercici2
        int n1=sc.nextInt();
        int n2=sc.nextInt();

        while(n1 >= n2){

            System.out.println(n1);
            n1--;
        }


        /* exercici3

        int n1 = 2;
        int n2 = 10;

        for (int i = 2; i < 10; i++) {
            double impreso = Math.sqrt(i);
            System.out.println((float)impreso);
        }

         */

        /* exercici 6
        int base =sc.nextInt();
        int exponente =sc.nextInt();
        int n1 = 0;
        int resultado = 1;

        while (n1 <= exponente) {
            resultado = resultado * base;
            n1++;
        }
        System.out.println(resultado);

         */

        /* exercici 7
        int n =  1;
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }
        System.out.println(factorial);

        */
        /*
        int n1 =sc.nextInt();
        int n2=sc.nextInt();
        int i= 0;
        int resultado=0;

        while (i < n2) {
             resultado = resultado + n1;
             i++;
            System.out.println(resultado);
        }

         */
        /*

        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int i = n1;
        while (i <= n2) {

            if (i % 2 == 0) {
                i++;

        }

        */
/*
        int N = sc.nextInt();
        int i= 0;
        int resultado = 0;

        while (i < N) {
            int NM = sc.nextInt();
            if (NM % 11 == 0){
                resultado = resultado + NM;
            }
                i++;
        }
        System.out.println(resultado);
    }
    /*


 */
/*
    int A = sc.nextInt();
    int B = sc.nextInt();
    int resultado = 0;

        for (int i = 0; i < B; i++) {
            resultado = resultado + A;

    }
        System.out.println(resultado);
}

 */
        /*
    int N = sc.nextInt();
    int max= Integer.MIN_VALUE;
    int min= Integer.MAX_VALUE;

        for (int i = 0; i < N ; i++) {
            int temp =  sc.nextInt();
            if (temp > max) {
                max = temp;
            }
            if (temp < min) {
                min = temp;
            }

        }
        System.out.println(max);
        System.out.println(min);
    {

         */
/*
        int N = sc.nextInt();

        if (N < 0 || N % 2 == 0 ) {
            System.out.println("N ha de ser NO negatiu");
        }
        else {
            for (int i = 0; i < N; i++) {

                for (int j = 0; j < N; j++) {

                    if (i == j || j == N -(i +1)) {
                        System.out.print("* ");

                    } else {
                        System.out.print("  ");

                    }

                }
                System.out.println();
            }
        }}}





                    int alturaactual =  sc.nextInt();
                    int alturaanterior = alturaactual;
                    int resultado= 0;

                    while (alturaactual != - 1) {
                    if (alturaanterior > alturaanterior) {
                    resultado = resultado + (alturaactual - alturaanterior);
                    alturaanterior = alturaanterior;
                    alturaanterior = sc.nextInt();

                }
                   if (resultado > 400){

                  System.out.println(ETAPA MUNTANYA);

    }

}
*/

        /*
        int N = sc.nextInt();

        if (N < 0){

        System.out.println("");
    } else  {
            for (int i = 1; i <= N; i++) {
        if (N % i == 0)
            System.out.println(i);}
        }

         */
        /*
        int N = sc.nextInt();
        boolean p = true;

        if (N  < 0) {
            System.out.println("");
        }
        else  {
            for (int i = 2; i < N; i++) {
                if (N % i == 0){
                    p = false;
                    break;
                }
            }
        }
        if (p) {

            System.out.println("TRUE");
        }
        else  {
            System.out.println("FALSE");
        }

         */
        /*

        int index = 0;
        int n = sc.nextInt();
        int o = n;
        int nr = 0;

        if (n < 0) {
            System.out.println("");

        } else {
            while (n != 0) {
            index = n % 10;
            nr = nr * 10 + index;
            n = n / 10;
            }
            System.out.println(o == nr ? "TRUE" : "FALSE");

         */
        /*

                int N = sc.nextInt();
                int o = N;
                int s = 0;
                int n = N;

        while (n > 0) {

            int xifra = n % 10;
            int cub = xifra * xifra * xifra;
            SUMA = SUMA + cub;
            ntemp = / 10;
        }

        if (o == s) {
            System.out.println("TRUE");
        } else {
            System.out.println("FALSE");

         */
        /*

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int sumaDivisores;
        int suma = 0;

        for (int i = 1; i <= sumaDivisores / 2; i++) {
            if (sumaDivisores % i == 0) {
                suma += i;
            }
        }
        return suma;


               if (num1 == num2 && num2 == num1) {
                    System.out.println("TRUE");
                } else {
                    System.out.println("FALSE");
                }

         */
        /*

        int N = sc.nextInt();
        int X = sc.nextInt();

        int contador = 0;
        int resto;


        while (N > 0) {
            resto = N % 10;
            if (resto == X) {
                contador++;
            }
            N = N / 10;
        }

        System.out.println(contador);

         */
        /*

        int num = sc.nextInt();
        int positius = 0;
        int negatius = 0;


        while (num != 0) {

            if (num > 0) {
                positius++;
            } else {
                negatius++;

            }

            num = sc.nextInt();
        }
        if (positius > negatius) {
            System.out.println("POSITIUS");
        } else if (negatius > positius) {
            System.out.println("NEGATIUS");
        } else {
            System.out.println("IGUALS");


         */
        /*

        int ex = 0;
        int n = 0;
        int b = 0;
        int s = 0;
        int i = 0;
        int md = 0;
        int nota = sc.nextInt();
        while (nota!=-1){
            if(nota >= 9)ex++;
            else if(nota >= 7)n++;
            else if(nota >= 6)b++;
            else if(nota >= 5)s++;
            else if(nota >= 3)i++;
            else md++;

            nota = sc.nextInt();
        }
        System.out.println("Excelent:" + ex);
        System.out.println("Notable:" + n);
        System.out.println("Be:" + b);
        System.out.println("Suficient:" + s);
        System.out.println("Insuficient:" + i);
        System.out.println("Molt deficient:" + md);

         */
   /*
        int Ntemp = sc.nextInt();
        int minuts = Ntemp*60;

        while(minuts > 0){
            if (minuts <= 20){
                System.out.println("Participan x tiene un rendimiento exelente");
            }
            if (minuts <= 30) {
                System.out.println("Participan x tiene un rendimiento bueno");
            }
            if (minuts <= 45) {
                System.out.println("Participan x tiene un rendimiento normal");
            }
             else if (minuts <= 45){
                System.out.println("Participan x tiene un rendimiento bajo");
            }
            minuts=sc.nextInt();

    */

    /*
        int N = sc.nextInt();
        int p = 2;


        while (N > 1 && p <= 11) {
            if (N % p == 0) {
                System.out.print(p + " ");
                N = N / p;
            }

            if (p == 2) p = 3;
            else if (p == 3) p = 5;
            else if (p == 5) p = 7;
            else if (p == 7) p = 11;
            else p++;

}
        System.out.println();
}}
     */
        /*
                int a = sc.nextInt();
                int b = sc.nextInt();
                int sumaA = 0;
                int sumaB = 0;

                for (int i = 1; i < a; i++) {
                    if (a % i == 0) {
                        sumaA = sumaA + i;
                    }}
                for (int j = 1; j < b; j++) {
                    if (b % j == 0) {
                        sumaB = sumaB + j;
                    }
                if (sumaA == b && sumaB == a) {
                    System.out.println("TRUE");
                } else {
                    System.out.println("FALSE");
                }
                    System.out.println();              }}


         */
/*
 /*

        int desnivelacumulat = 0;
        int actual = sc.nextInt();

        while (true) {
            int seguent = sc.nextInt();
            if (seguent == -1) break;


            int diferencia = seguent - actual;


            if (diferencia > 0) {
                desnivelacumulat += diferencia;
            }

            actual = seguent;
        }


        if (desnivelacumulat<= 400) {
            System.out.println("ETAPA PLANA");
        } else {
            System.out.println("ETAPA MUNTANYA");
        }}}
 */
    /*
        int MG = 0;
        int GR = 0;
        int NO = 0;
        int LL = 0;
        int ML = 0;
        int N = sc.nextInt();

        while (N != -1) {
            if (N >= 200)  MG++;
            else if (N >= 150) GR++;
            else if (N >= 100) NO++;
            else if (N >= 50) LL++;
            else ML++;

            N = sc.nextInt();
        }


        System.out.println("MG: " + MG + " casos " + "#");
        System.out.println("GR: " + GR + " casos " + "#");
        System.out.println("NO: " + NO + " casos " + "#");
        System.out.println("LL: " + LL + " casos " + "#");
        System.out.println("ML: " + ML + " casos " + "#");

     */
/*      int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        boolean iguals = false;

        while (n2 != 0) {
            if (n1 == n2) {
                iguals = true;
            }
            n1 = n2;
            n2 = sc.nextInt();
        }

        if (iguals) System.out.println("TRUE");
        else System.out.println("FALSE");
        System.out.println();
 */  /*   int N = sc.nextInt();
        int M = sc.nextInt();

        while (M != 0) {
            int temp = M;
            M = N % M;
            N = temp;
        }

        System.out.println(N);
    }}
*/
/*
        int N = sc.nextInt();
        int M = sc.nextInt();

        int N1 = N;
        int N2 = M;


        while (M != 0) {
            int temp = M;
            M = N % M;
            N = temp;
        }

        int MCD= N;

        int MCM = (N1 * N2) / MCD;

        System.out.println(MCM);
 */
/*      int N = sc.nextInt();
       int centre = N / 2;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (i == centre) {
                    System.out.print("- ");
                } else if (j == centre) {
                    System.out.print("| ");
                } else {
                    System.out.print("% ");
                }
            }
            System.out.println();
        }
 */
 /*     int N = sc.nextInt();
        int Altura = (N + 1) / 2;

        for (int i = 1; i <= Altura; i++) {
            int espais = Altura - i;
            int asteriscs  = 2 * i - 1;


            for (int j = 0; j < espais; j++) {
                System.out.print(" ");
            }


            for (int j = 0; j < asteriscs ; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
  */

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
        int startins = sc.nextInt();
        int startm = sc.nextInt();
        int starth = sc.nextInt();

        int ends = sc.nextInt();
        int endm = sc.nextInt();
        int endh = sc.nextInt();

        int startinseconds = starth * 3600 + startm * 60 + startins;
        int endseconds = endh * 3600 + endm * 60 + ends;

        int finishinsegonds = startinseconds - endseconds;

        System.out.println(finishinsegonds);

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
        int M = sc.nextInt();
        int[] segundaarray = new int[M];

        int i;
        for (i = 0; i < N; i++) {
            primerarray[i] = sc.nextInt();
        }

        int j;
        for (j = 0; j < M; j++) {
            segundaarray[j] = sc.nextInt();
        }

        int[] tecerarry = new int[N + M];

        while (N <= M) {
            System.out.println();
        }
        while (M <= N) {

            System.out.println();
        }
            }
            tecerarry[i] = primerarray[i];
        }
        for (j = 0; j < M; j++) {
            tecerarry[i] = segundaarray[j];
            i++;
        }
        Arrays.sort(tecerarry);

        int min = tecerarry[0];
         if (tecerarry[i] < min) {
             min = tecerarry[i];
         };
        System.out.println(min + " ");
    }

}

 */


        /*

        int n_votants = sc.nextInt();


        int[] partidos = new int[n_votants];

        int partidoGanador = 0;

        for (int i = 0; i < n_votants; i++) {

            int voto = sc.nextInt();


            partidos[i] = voto;
        }


        int votosMaximo = 0;


        int votosActual;


        for (int i = 0; i < n_votants; i++) {


            int partidoActual = partidos[i];


            if (partidoActual >= 1 && partidoActual <= 20) {


                votosActual = 1;


                for (int j = i + 1; j < n_votants; j++) {


                    if (partidoActual == partidos[j]) {
                        votosActual++;

                        partidos[j] = 0;
                    }
                }
                if (votosActual > votosMaximo) {


                    votosMaximo = votosActual;


                    partidoGanador = partidoActual;
                }
            }

        }

        System.out.println(partidoGanador);

         */
        /*
        int vector = new int[10];
        int matrix[][] = new int[10][8];
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix.length; j++)
                matrix[i][j] = 4;



        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix.length; j++)
                vector [i]= vector [i] + matrix;
                System.out.println(matrix[i][j]);


         */


    }}