import java.util.Arrays;

public class FootballTeamHeights {

    public static int[] generateRandomHeights(int size) {
        int[] heights = new int[size];
        for (int i = 0; i < size; i++) {
            heights[i] = (int) (Math.random() * 101) + 150; // 150 to 250 cm
        }
        return heights;
    }

    public static int sum(int[] heights) {
        int total = 0;
        for (int h : heights) total += h;
        return total;
    }

    public static double meanHeight(int[] heights) {
        return sum(heights) / (double) heights.length;
    }

    public static int shortestHeight(int[] heights) {
        int min = heights[0];
        for (int h : heights) min = Math.min(min, h);
        return min;
    }

    public static int tallestHeight(int[] heights) {
        int max = heights[0];
        for (int h : heights) max = Math.max(max, h);
        return max;
    }

    public static void main(String[] args) {
        int[] heights = generateRandomHeights(11);
        System.out.println("Player heights: " + Arrays.toString(heights));
        System.out.println("Shortest height: " + shortestHeight(heights) + " cm");
        System.out.println("Tallest height: " + tallestHeight(heights) + " cm");
        System.out.println("Mean height: " + meanHeight(heights) + " cm");
    }
}
