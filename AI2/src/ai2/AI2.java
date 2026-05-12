/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ai2;

import java.util.Scanner;
import gui.AsciiCanvas;
import gui.Colors;
import gui.Draw;

public class AI2 {

    //tamaño del framebuffer
    static int ancho = 65; 
    static int alto = 17;

    // Datos de la tabla, solo los valores numericos en arreglo bidimencional
    static String[] deptos = {"Direccion", "Archivo", "RH", "Almacen", "Oficinas", "Coord."};
    static String[] meses = {"Sept", "Oct", "Nov", "Dic"};
    static int[][] gastos = {
        {1000, 800, 950, 800},
        {2500, 1700, 2000, 2200},
        {2000, 1500, 1900, 2100},
        {3000, 2800, 3200, 3500},
        {4000, 3800, 3500, 3900},
        {3800, 3100, 3000, 3500}
    };

    public static void main(String[] args) {
        
        AsciiCanvas pantalla = new AsciiCanvas(ancho, alto);
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        
        //el programa no termina hasta que el usuario lo decida =! 7
        while (opcion != 7) {
            //manejo de exepciones
            try {
                //pintamos el menu 
                pantalla.clear();
                drawMenu(pantalla);
                pantalla.clearScreen();
                pantalla.print();
                //pedimos al usaurio que digite su opcion
                System.out.print(Colors.CYAN + "\n[>] Selecciona una opcion: " + Colors.RESET);
                //validamos el dato 
                if (!teclado.hasNextInt()) {
                    teclado.nextLine();
                    //si el valor no es numerico lanza mensaje pero no crashea
                    throw new Exception("Entrada no valida. Usa numeros.");
                }
                //ahora si el valor es numerico
                opcion = teclado.nextInt();
                //esperamos que el usuario confirme
                teclado.nextLine();
                
                //el switch cubre los caso del menu esto me gusta ya que es mas ordenado 
                switch (opcion) {
                    case 1 -> mostrarTablaGastos(pantalla, "VISUALIZACION DE MATRIZ", 0);
                    case 2 -> mostrarTablaGastos(pantalla, "TOTAL POR CUATRIMESTRE", 1);
                    case 3 -> mostrarTablaGastos(pantalla, "GASTO TOTAL POR MES", 2);
                    case 4 -> mostrarTablaGastos(pantalla, "MESES ORDENADOS (DESC)", 3);
                    case 5 -> mostrarTablaGastos(pantalla, "AREA GASTO MAYOR", 4);
                    case 6 -> mostrarTablaGastos(pantalla, "AREA GASTO MENOR", 5);
                    case 7 -> System.out.println(Colors.YELLOW + "Saliendo..." + Colors.RESET);
                    default -> mostrarMensajeError(pantalla, "OPCION NO VALIDA (1-7)");
                }
                
                if (opcion != 7) {
                    System.out.println(Colors.BLUE + "\nPresiona ENTER para volver..." + Colors.RESET);
                    teclado.nextLine();
                }
            } catch (Exception e) {
                mostrarMensajeError(pantalla, e.getMessage());
            }
        }
    }

    /**
     *  dependiendo el modo pintamos la tabla 
     *  modo 0Normal, 1Suma Fila, 2Suma Columna, 3Orden Meses, 4Max Area, 5Min Area
     */
    public static void mostrarTablaGastos(AsciiCanvas p, String titulo, int modo) {
        p.clear();
        p.print(12, 1, titulo, Colors.YELLOW); 

        // Definimos el límite derecho el if ternario funciona igual que en c y c++
        // limita el tamaño de la tabla
        int limiteX = (modo == 1) ? 58 : 49;

        // lineas horizontales 
        Draw.drawLine(p, 1, 2, limiteX, 2, Colors.BLUE + "-"); 
        Draw.drawLine(p, 1, 4, limiteX, 4, Colors.BLUE + "-"); 
        Draw.drawLine(p, 1, 11, limiteX, 11, Colors.BLUE + "-");

        // lineas verticales
        Draw.drawLine(p, 1, 2, 1, 11, Colors.BLUE + "|"); 
        Draw.drawLine(p, 13, 2, 13, 11, Colors.BLUE + "|"); 
        Draw.drawLine(p, 22, 2, 22, 11, Colors.BLUE + "|"); 
        Draw.drawLine(p, 31, 2, 31, 11, Colors.BLUE + "|"); 
        Draw.drawLine(p, 40, 2, 40, 11, Colors.BLUE + "|"); 
        Draw.drawLine(p, 49, 2, 49, 11, Colors.BLUE + "|"); 
        if (modo == 1) Draw.drawLine(p, 58, 2, 58, 11, Colors.BLUE + "|"); // Pared final si hay Total

        // cabeceras 
        p.print(3, 3, "DEPTO", Colors.CYAN);
        p.print(15, 3, "Sept", Colors.CYAN);
        p.print(24, 3, "Oct", Colors.CYAN);
        p.print(33, 3, "Nov", Colors.CYAN);
        p.print(42, 3, "Dic", Colors.CYAN);
        if (modo == 1) p.print(51, 3, "TOTAL", Colors.YELLOW);

        // datos
        int maxG = -1, minG = Integer.MAX_VALUE, idxMax = -1, idxMin = -1;

        for (int i = 0; i < deptos.length; i++) {
            int sumaFila = 0;
            for (int j = 0; j < 4; j++) sumaFila += gastos[i][j];

            // Logica de busqueda de Max/Min
            if (sumaFila > maxG) { maxG = sumaFila; idxMax = i; }
            if (sumaFila < minG) { minG = sumaFila; idxMin = i; }

            // Pintar fila (Resaltar en rojo si es modo 4 o 5)
            String colF = ( (modo == 4 && i == idxMax) || (modo == 5 && i == idxMin) ) ? Colors.RED : Colors.GREEN;

            p.print(2, 5 + i, deptos[i], colF);
            p.print(15, 5 + i, String.valueOf(gastos[i][0]), Colors.BLUE);
            p.print(24, 5 + i, String.valueOf(gastos[i][1]), Colors.BLUE);
            p.print(33, 5 + i, String.valueOf(gastos[i][2]), Colors.BLUE);
            p.print(42, 5 + i, String.valueOf(gastos[i][3]), Colors.BLUE);
            if (modo == 1) p.print(51, 5 + i, String.valueOf(sumaFila), Colors.YELLOW);
        }

        // total de meses modo 2
        if (modo == 2) {
            Draw.drawLine(p, 1, 13, 49, 13, Colors.BLUE + "-");
            p.print(2, 14, "TOTAL MES:", Colors.YELLOW);
            for (int j = 0; j < 4; j++) {
                int colSum = 0;
                for (int i = 0; i < 6; i++) colSum += gastos[i][j];
                p.print(15 + (j * 9), 14, String.valueOf(colSum), Colors.YELLOW);
            }
        }

        p.clearScreen();
        p.print();
        //solo si es ordenamiento
        if (modo == 3) mostrarOrdenamientoMeses();
    }


    //ordenamiento con shell sort
    public static void mostrarOrdenamientoMeses() {
        System.out.println(Colors.YELLOW + "\nMESES DE MAYOR A MENOR GASTO:" + Colors.RESET);
        int[] totales = new int[4];
        String[] mCopia = meses.clone();
        for (int j = 0; j < 4; j++) 
            for (int i = 0; i < 6; i++) totales[j] += gastos[i][j];

        // Shell Sort
        for (int gap = 2; gap > 0; gap /= 2) {
            for (int i = gap; i < 4; i++) {
                int temp = totales[i]; String tempM = mCopia[i];
                int j = i;
                while (j >= gap && totales[j - gap] < temp) {
                    totales[j] = totales[j - gap]; mCopia[j] = mCopia[j - gap];
                    j -= gap;
                }
                totales[j] = temp; mCopia[j] = tempM;
            }
        }
        for (int i = 0; i < 4; i++) System.out.println((i+1) + ". " + mCopia[i] + ": $" + totales[i]);
    }

    //pinta el menu recibe pantalla
    public static void drawMenu(AsciiCanvas a) {
        int w = ancho - 10; 
        int h = 16;

        // dibuja el marco del menu
        Draw.drawLine(a, 1, 1, w, 1, Colors.BLUE + "*"); 
        Draw.drawLine(a, 1, h, w, h, Colors.BLUE + "*"); 
        Draw.drawLine(a, 1, 1, 1, h, Colors.BLUE + "*"); 
        Draw.drawLine(a, w, 1, w, h, Colors.BLUE + "*"); 

        // Línea doble debajo del titulo
        Draw.drawLine(a, 1, 3, w, 3, Colors.BLUE + "*"); 

        // Titulo y datos de identificacion
        a.print(20, 2, "GASTOS PAPELERIA", Colors.CYAN);
        a.print(3, h - 1, "Andres Ruiz", Colors.YELLOW);
        a.print(w - 10, h - 1, "UNIDEH", Colors.YELLOW);

        // Opciones del menu en array
        String[] opts = {
            "1.- Visualizar Matriz.",
            "2.- Suma Total por Cuatrimestre.",
            "3.- Gasto Total por Mes.",
            "4.- Ordenar Meses (Descendente).",
            "5.- Area de Gasto Mayor.",
            "6.- Area de Gasto Menor.",
            "7.- Salir."
        };
        
        //dibujamos las opciones
        for (int i = 0; i < opts.length; i++) {
            a.print(4, 5 + i, opts[i], Colors.GREEN);
        }
    }

    //metodo para pintar mensaje de error: sentrado en x,y
    private static void mostrarMensajeError(AsciiCanvas p, String msg) {
        p.clear();
        p.print(ancho / 2 - msg.length() / 2, alto / 2, msg, Colors.RED);
        p.clearScreen(); p.print(); p.delay(1500);
    }
}
