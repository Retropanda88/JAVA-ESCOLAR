/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author PANDA
 */
public class AsciiCanvas {
    String[][] buffer;
    int width, height;

    public AsciiCanvas(int width, int height) {
        this.width = width;
        this.height = height;
        buffer = new String[height][width];

        clear();
    }

    public void setPixel(int x, int y, String value) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            buffer[y][x] = value;
        }
    }

    public void print(int x, int y, String text, String color) {
        for (int i = 0; i < text.length(); i++) {
            setPixel(x + i, y, color + text.charAt(i) + Colors.RESET);
        }
    }


    public void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls")
                        .inheritIO()
                        .start()
                        .waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("Error clearing screen");
        }
    }

    public void delay(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void goHome() {
        System.out.print("\u001B[H");
    }

    public void clear() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                buffer[y][x] = " ";
            }
        }
    }

    public void print() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                System.out.print(buffer[y][x] + " ");
            }
            System.out.println();
        }
    }
}