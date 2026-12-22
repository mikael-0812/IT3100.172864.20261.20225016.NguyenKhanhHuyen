package hust.soict.computerscience.lab02;

public class MediaCost {
    public static void main(String[] args) {

        String[] title = {
                "Lion King",
                "Star Wars",
                "Aladin",
                "Frozen",
                "Coco"
        };

        double[] cost = {
                19.95,
                24.95,
                18.99,
                27.50,
                15.00
        };

        int maxIdx = 0;
        int minIdx = 0;

        double total = 0;

        for (int i = 0; i < cost.length; i++) {

            if (cost[i] > cost[maxIdx]) {
                maxIdx = i;
            }

            if (cost[i] < cost[minIdx]) {
                minIdx = i;
            }

            double finalCost;

            if (cost[i] > 20) {
                finalCost = cost[i] * 0.9;
            } else {
                finalCost = cost[i];
            }

            total += finalCost;
        }

        System.out.println(
                "Max: " + title[maxIdx] + " - " + cost[maxIdx]
        );

        System.out.println(
                "Min: " + title[minIdx] + " - " + cost[minIdx]
        );

        System.out.println(
                "Total after discount: " + total
        );
    }
}
