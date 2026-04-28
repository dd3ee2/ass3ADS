import java.util.Arrays;

public class Experiment {

    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();

    // measure sorting time
    public long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone();

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        return System.nanoTime() - start;
    }

    // measure searching time
    public long measureSearchTime(int[] arr, int target) {
        int[] copy = arr.clone();

        sorter.advancedSort(copy); // need sorted array

        long start = System.nanoTime();

        searcher.search(copy, target);

        return System.nanoTime() - start;
    }

    // run all experiments
    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {
            System.out.println("Array size: " + size);

            int[] randomArray = sorter.generateRandomArray(size);
            int[] sortedArray = randomArray.clone();
            Arrays.sort(sortedArray);

            long bubbleRandom = measureSortTime(randomArray, "basic");
            long quickRandom = measureSortTime(randomArray, "advanced");
            long searchRandom = measureSearchTime(randomArray, randomArray[size / 2]);

            System.out.println("Random Array:");
            System.out.println("Bubble Sort Time: " + bubbleRandom + " ns");
            System.out.println("Quick Sort Time: " + quickRandom + " ns");
            System.out.println("Binary Search Time: " + searchRandom + " ns");

            long bubbleSorted = measureSortTime(sortedArray, "basic");
            long quickSorted = measureSortTime(sortedArray, "advanced");
            long searchSorted = measureSearchTime(sortedArray, sortedArray[size / 2]);

            System.out.println("\nSorted Array:");
            System.out.println("Bubble Sort Time: " + bubbleSorted + " ns");
            System.out.println("Quick Sort Time: " + quickSorted + " ns");
            System.out.println("Binary Search Time: " + searchSorted + " ns");

            System.out.println("\n----------------------------\n");
        }
    }
}