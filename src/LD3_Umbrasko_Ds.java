import java.util.*;
import java.io.*;

public class LD3_Umbrasko_Ds {

	static int[] readArray(String fileName) {
		try {
			Scanner file = new Scanner(new File(fileName));
			int[] array = new int[100000];
			int i = 0;
			while (file.hasNextInt()) {
				array[i++] = file.nextInt();
			}
			file.close();
			return Arrays.copyOf(array, i);
		} catch (FileNotFoundException e) {
			return null;
		}
	}

	static boolean writeArray(int[] array, String fileName) {
		try {
			PrintWriter file = new PrintWriter(new FileWriter(fileName));
			for (int i = 0; i < array.length; i++) {
				file.println(array[i]);
			}
			file.close();
			return true;

		} catch (IOException e) {
			return false;
		}
	}

	static int[] randomArray(int size, int min, int max) {
		Random rand = new Random();
		int[] array = new int[size];
		for (int i = 0; i < size; i++) {
			array[i] = rand.nextInt(max - min + 1) + min;
		}
		return array;
	}

	static void showArray(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + "\t");

			if (i % 10 == 9) {
				System.out.println();
			}

		}
		if (array.length % 10 != 0) {
			System.out.println();
		}
	}

	static boolean isAscending(int[] array) {
		for (int i = 0; i < array.length - 1; i++) {
			if (array[i] > array[i + 1]) {
				return false;
			}
		}
		return true;
	}

	static void swap(int[] array, int pos1, int pos2) {
		int temp;
		temp = array[pos1];
		array[pos1] = array[pos2];
		array[pos2] = temp;
	}

	static void sortBubble(int[] array) {
		boolean swaped = false;
		for (int i = 0; i < array.length - 1; i++) {
			for (int j = 0; j < array.length - 1; j++) {
				if (array[j] > array[j + 1]) {
					swap(array, j, j + 1);
					swaped = true;
				}
			}
			if (!swaped) {
				break;
			}
		}
	}

	static void sortInsertion(int[] array) {
		for (int i = 1; i < array.length; i++) {
			int temp = array[i];
			int j;
			for (j = i - 1; j >= 0; j--) {
				if (array[j] > temp) {
					array[j + 1] = array[j];
				} else {
					break;
				}
			}
			array[j + 1] = temp;
		}
	}

	static void sortSelection(int[] array) {
		for (int i = 0; i < array.length - 1; i++) {
			int min = i;
			for (int j = i + 1; j < array.length; j++) {
				if (array[j] < array[min]) {
					min = j;
				}
			}
			swap(array, i, min);
		}
	}

	static void sortShell(int[] array) {
		int n = array.length;
		int h = 1;
		while (h < n / 3) {
			h = h * 3 + 1;
		}
		for (; h > 0; h = (h - 1) / 3) {
			for (int i = h; i <= n - 1; i++) {
				int temp = array[i];
				int j;
				for (j = i - h; j >= 0; j -= h) {
					if (array[j] > temp) {
						array[j + h] = array[j];
					} else {
						break;
					}
				}
				array[j + h] = temp;
			}
		}
	}

	static void sortQuick(int[] array, int L, int R) {
		if (L < R) {
			int p = array[(L + R) / 2];
			int li = L, ri = R;
			while (li <= ri) {
				while (array[li] < p) {
					li++;
				}
				while (array[ri] > p) {
					ri--;
				}
				if (li <= ri) {
					swap(array, li, ri);
					li++;
					ri--;
				} else {
					break;
				}

			}
			sortQuick(array, L, ri);
			sortQuick(array, li, R);
		}
	}

	static void arrayInterface(int[] arrayA) {
		System.out.println("Please select sort option - ");
		System.out.println("Press 1 to choose bubble sort");
		System.out.println("Press 2 to choose insertion sort");
		System.out.println("Press 3 to choose selection sort");
		System.out.println("Press 4 to choose shell sort");
		System.out.println("Press 5 to choose quick sort");

		try (Scanner sc = new Scanner(System.in)) {
			int choose = sc.nextInt();
			System.out.println("Unsorted Array");
			showArray(arrayA);
			System.out.println("Ascending: " + isAscending(arrayA));

			System.out.println("your choise is Bubble sort");
			long startTime = System.currentTimeMillis();
			
			switch (choose) {
			case 1:
				sortBubble(arrayA);
				break;
			case 2:
//				System.out.println("your choise is Insertion sort");
//				startTime = System.currentTimeMillis();
				sortInsertion(arrayA);
//				endTime = System.currentTimeMillis();
//				showArray(arrayA);
//				System.out.println("Sort miliseconds: " + (endTime - startTime));
//				System.out.println("Ascending: " + isAscending(arrayA));
				break;
			case 3:
//				System.out.println("your choise is Selection sort");
//				startTime = System.currentTimeMillis();
				sortSelection(arrayA);
//				endTime = System.currentTimeMillis();
//				showArray(arrayA);
//				System.out.println("Sort miliseconds: " + (endTime - startTime));
//				System.out.println("Ascending: " + isAscending(arrayA));
				break;
			case 4:
//				System.out.println("your choise is Shell sort");
//				startTime = System.currentTimeMillis();
				sortShell(arrayA);
//				endTime = System.currentTimeMillis();
//				showArray(arrayA);
//				System.out.println("Sort miliseconds: " + (endTime - startTime));
//				System.out.println("Ascending: " + isAscending(arrayA));
				break;
			case 5:
//				System.out.println("your choise is Quick sort");
//				startTime = System.currentTimeMillis();
				sortQuick(arrayA, 0, arrayA.length - 1);
//				endTime = System.currentTimeMillis();
//				showArray(arrayA);
//				System.out.println("Sort miliseconds: " + (endTime - startTime));
//				System.out.println("Ascending: " + isAscending(arrayA));
				break;
			}
			long endTime = System.currentTimeMillis();
			showArray(arrayA);
			System.out.println("Sort miliseconds: " + (endTime - startTime));
			System.out.println("Ascending: " + isAscending(arrayA));
		}
		writeArray(arrayA, "../LD3_Umbrasko_Ds/bin/result.txt");
	}

	public static void main(String[] args) {

		int[] arrayA = readArray("../LD3_Umbrasko_Ds/bin/source.txt");

		if (arrayA == null) {
			System.out.println("Fault to read file source.txt");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter array size");
			int size = sc.nextInt();
			do {
				if (size > 100000) {
					System.out.println("Please enter value less than 10000");
					size = sc.nextInt();
				}
			} while (size > 100000);
			arrayA = randomArray(size, -10000, 10000);
			arrayInterface(arrayA);
			sc.close();

		} else {
			arrayInterface(arrayA);
		}
	}
}
