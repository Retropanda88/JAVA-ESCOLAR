package ai1;

import java.util.Scanner;
import gui.AsciiCanvas;
import gui.Colors;
import gui.Draw;

/**
 * Actividad AI1
 * @author PANDA
 * utiliza un framebuffer
 * pinta lineas y textos en coordenadas con color 
 */
public class AI1 {

    // Ajustamos a 50x20 como pediste
    static int ancho = 50; 
    static int alto = 20;
    
    //4 rarreglo con almenos 10 elementos cada uno 
    static String[] nombres = {"Ana", "Juan", "Pedro", "Maria", "Luis", "Elena", "Diego", "Rosa", "Carlos", "Sofia"};
    static String[] apPaterno = {"Gomez", "Perez", "Rodriguez", "Lopez", "Soto", "Mendez", "Ruiz", "Arias", "Zarate", "Luna"};
    static String[] apMaterno = {"Diaz", "Leon", "Cano", "Vega", "Rios", "Blanco", "Mora", "Pinto", "Solar", "Cruz"};
    static double[] estaturas = {1.65, 1.80, 1.75, 1.60, 1.70, 1.68, 1.85, 1.55, 1.72, 1.63};

    public static void main(String[] args) {
        //mi gui con ascii
        AsciiCanvas pantalla = new AsciiCanvas(ancho, alto);
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        
        //el programa no termina hasta que el usauario lo indique
        //no lo pide asi la actividada pero es mejor asi.
        while (opcion != 6) {
            //manejo de exepciones 
            try {
                
                //pintamos el menu 
                pantalla.clear();
                drawTableMenu(pantalla);
                pantalla.clearScreen();
                pantalla.print(); 
                
                //vaildamos lo que el usuario digita
                if (!teclado.hasNextInt()) {
                    teclado.nextLine(); 
                    throw new Exception("Entrada no valida. Por favor, usa numeros.");
                }
                
                opcion = teclado.nextInt();
                teclado.nextLine(); 
                
                //aqui gestiono la opcion que digiro el usiario 
                //aqui solo numero validos 
                switch (opcion) {
                    //no lo pidio la actividad pero debemos imprimir la informacion tal cual
                    case 1 -> mostrarTabla(pantalla, "INFORMACION GENERAL", 0);
                    case 2 -> {
                        //ordenamiento
                        shellSort(1); 
                        mostrarTabla(pantalla, "ORDENADO POR APELLIDO (DESC)", 2);
                    }
                    case 3 -> {
                        //ordenamiento
                        shellSort(2); 
                        mostrarTabla(pantalla, "ORDENADO POR NOMBRE (ASC)", 1);
                    }
                    case 4 -> mostrarTabla(pantalla, "RESALTANDO ESTATURAS MAXIMAS", 4);
                    case 5 -> mostrarTabla(pantalla, "PROMEDIO DE ESTATURAS", 5);
                    case 6 -> System.out.println(Colors.YELLOW + "Saliendo del programa..." + Colors.RESET);
                    default -> mostrarMensajeError(pantalla, "OPCION NO VALIDA INTENTA (1-6)");
                }
                //por si el uauario digita numeros que no estan en el menu por eso != 6 
                if (opcion != 6) {
                    System.out.println(Colors.BLUE + "\nPresiona ENTER para volver al menu..." + Colors.RESET);
                    teclado.nextLine();
                }
            } catch (Exception e) {
                mostrarMensajeError(pantalla, e.getMessage());
            }
        }
    }
//el algorito que ordena, es rapido...
    public static void shellSort(int criterio) {
        int n = nombres.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int j = i;
                while (j >= gap && debeIntercambiar(j - gap, j, criterio)) {
                    intercambiar(j, j - gap);
                    j -= gap;
                }
            }
        }
    }
    //dependiendo el criterio 
    private static boolean debeIntercambiar(int a, int b, int criterio) {
        if (criterio == 1) return apPaterno[a].compareToIgnoreCase(apPaterno[b]) < 0;
        else return nombres[a].compareToIgnoreCase(nombres[b]) > 0;
    }

    //swap
    private static void intercambiar(int a, int b) {
        String tN = nombres[a]; nombres[a] = nombres[b]; nombres[b] = tN;
        String tP = apPaterno[a]; apPaterno[a] = apPaterno[b]; apPaterno[b] = tP;
        String tM = apMaterno[a]; apMaterno[a] = apMaterno[b]; apMaterno[b] = tM;
        double tE = estaturas[a]; estaturas[a] = estaturas[b]; estaturas[b] = tE;
    }

    //dubuja la tabla como en sistemas msdos de los 90s 
    public static void mostrarTabla(AsciiCanvas p, String titulo, int columnaActiva) {
        p.clear();
        // Titulo centrado es mejor precalcularlo 
        p.print(ancho / 2 - titulo.length() / 2, 1, titulo, Colors.YELLOW);

        // Bordes horizontales
        Draw.drawLine(p, 1, 2, 48, 2, Colors.BLUE + "-"); 
        Draw.drawLine(p, 1, 4, 48, 4, Colors.BLUE + "-"); 
        Draw.drawLine(p, 1, 15, 48, 15, Colors.BLUE + "-"); 

        // Bordes verticales
        Draw.drawLine(p, 1, 2, 1, 15, Colors.BLUE + "|");  
        Draw.drawLine(p, 11, 2, 11, 15, Colors.BLUE + "|"); 
        Draw.drawLine(p, 25, 2, 25, 15, Colors.BLUE + "|"); 
        Draw.drawLine(p, 39, 2, 39, 15, Colors.BLUE + "|"); 
        Draw.drawLine(p, 48, 2, 48, 15, Colors.BLUE + "|");

        // Cabeceras con color 
        p.print(3, 3, "NOMBRE", (columnaActiva == 1) ? Colors.GREEN : Colors.CYAN);
        p.print(13, 3, "PATERNO", (columnaActiva == 2) ? Colors.GREEN : Colors.CYAN);
        p.print(27, 3, "MATERNO", Colors.CYAN);
        p.print(41, 3, "EST.", (columnaActiva == 4) ? Colors.RED : Colors.CYAN);

        double max = 0, suma = 0;
        for (double e : estaturas) {
            if (e > max) max = e;
            suma += e;
        }

        // Dibujar los 10 registros
        for (int i = 0; i < nombres.length; i++) {
            String cNom = (columnaActiva == 1) ? Colors.GREEN : Colors.BLUE;
            String cPat = (columnaActiva == 2) ? Colors.GREEN : Colors.BLUE;
            String cMat = Colors.BLUE;
            String cEst = Colors.YELLOW;

            if (columnaActiva == 4 && Math.abs(estaturas[i] - max) < 0.001) {
                cNom = cPat = cMat = cEst = Colors.RED;
            }

            // Imprimimos los datos dentro de las celdas
            p.print(2, 5 + i, nombres[i], cNom);
            p.print(12, 5 + i, apPaterno[i], cPat);
            p.print(26, 5 + i, apMaterno[i], cMat);
            p.print(40, 5 + i, String.format("%.2f m", estaturas[i]), cEst);
        }

        // Seccion de promedio si esa activa
        if (columnaActiva == 5) {
            Draw.drawLine(p, 1, 17, 48, 17, Colors.BLUE + "-");
            Draw.drawLine(p, 1, 19, 48, 19, Colors.BLUE + "-");
            Draw.drawLine(p, 1, 17, 1, 19, Colors.BLUE + "|");
            Draw.drawLine(p, 48, 17, 48, 19, Colors.BLUE + "|");
            p.print(4, 18, "PROMEDIO TOTAL: " + String.format("%.2f m", (suma / 10)), Colors.GREEN);
        }

        p.clearScreen();
        p.print();
    }


    private static void mostrarMensajeError(AsciiCanvas p, String msg) {
        p.clear();
        //centrado en el framebuffer
        p.print(ancho/2 - msg.length()/2, alto/2, msg, Colors.RED);
        p.clearScreen();
        p.print();
        p.delay(2000);
    }

    public static void drawTableMenu(AsciiCanvas a) {
        
        int w = ancho - 1;
        int h = 15;
        
        //podria pasar por referencia el caracter con el cual dibujar la tabla
        Draw.drawLine(a, 1, 1, w, 1, Colors.BLUE + "*");
        Draw.drawLine(a, 1, 1, 1, h, Colors.BLUE + "*");
        Draw.drawLine(a, w, 1, w, h, Colors.BLUE + "*");
        Draw.drawLine(a, 1, h, w, h, Colors.BLUE + "*");
        Draw.drawLine(a, 1, 3, w, 3, Colors.BLUE + "*");
        
        //titulo centrado precalculado
        a.print(ancho/2 - 7, 2, "ACTIVIDAD AI1", Colors.CYAN);
        
        //aqui uso otro arreglo es mejor que imprimir uno por uno
        String[] opciones = {
            "1.- Mostrar Informacion General.",
            "2.- Ordenar por Apellido (Z-A).",
            "3.- Ordenar por Nombre (A-Z).",
            "4.- Ver Estaturas mas altas.",
            "5.- Calcular Promedio.",
            "6.- Salir del Sistema."
        };
        
        //dibujo todo el texto (opciones) tambien calcula las posicines en y 
        for (int i = 0; i < opciones.length; i++) {
            a.print(4, 5 + i, opciones[i], Colors.GREEN);
        }
        //mas informacion 
        a.print(1, h+1, "[>] Digita una opcion: ", Colors.CYAN);
        a.print(3, h-1, "Andres Ruiz", Colors.YELLOW);
        a.print(w-10, h-1, "UNIDEH", Colors.YELLOW);
    }
}
