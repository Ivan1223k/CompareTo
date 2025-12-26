package org.example;

public class Main {

    public static <T extends Comparable<T>> T findMax(T[][] matrix){
        if (matrix == null || matrix.length == 0) { return null; }
        T max = matrix[0][0];
        for (T[] row : matrix){
            for (T element : row){
                if (element.compareTo(max) > 0){
                    max = element;
                }
            }
        }
        return max;
    }

    static void main() {
        Integer[][] intMatrix = {{1,2,3},{11,23,2},{6,53,4}};
        Integer maxInt = findMax(intMatrix);
        System.out.println("Максимальный элемент среди целых чисел: " + maxInt);

        Character[][] charMatrix = {{'s','a'},{'e','d'},{'n','j'}};
        Character maxChar = findMax(charMatrix);
        System.out.println("Максимальный элемент среди char: " + maxChar);

        String[][] strMatrix = {{"Слово","Песня"},{"Обед","Экзамен"},{"Вот","Утро"}};
        String maxStr = findMax(strMatrix);
        System.out.println("Максимальный элемент среди строк: " + maxStr);
    }
}
