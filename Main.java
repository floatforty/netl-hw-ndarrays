import java.util.Random;

public class Main {
    static final int SIZE = 8;

    static int[][] rotateArr2d(int[][] arr, int angle) {
        int [][] result = new int[arr.length][arr.length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                switch (angle) {
                    case   90:
                    case -270:
                        result[i][j] = arr[arr.length-1-j][i];
                        break;
                    case  180:
                    case -180:
                        result[i][j] = arr[arr.length-1-i][arr.length-1-j];
                        break;
                    case 270:
                    case -90:
                        result[arr.length-1-j][i] = arr[i][j];
                        break;
                    default:
                        result[i][j] = arr[i][j];
                        break;
                }
            }
        }
        return result;
    }

    static void printArr2d(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.format("%4d", arr[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Random random = new Random();
        int[][] image = new int[SIZE][SIZE]; 

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                image[i][j] = random.nextInt(256);
            }
        }

        printArr2d(image);
        System.out.println();

        int[][] newImage = rotateArr2d(image, 90);
        printArr2d(newImage);
    }
}
