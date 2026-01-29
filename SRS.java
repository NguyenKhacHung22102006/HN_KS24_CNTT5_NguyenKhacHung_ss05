package ss05;
import java.util.Scanner;
public class SRS {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MENU THUẬT TOÁN JAVA =====");
            System.out.println("1. Two Sum (Tìm cặp số có tổng bằng K)");
            System.out.println("2. Move Zeroes (Dồn số 0 về cuối)");
            System.out.println("3. Valid Palindrome (Chuỗi đối xứng)");
            System.out.println("4. Reverse Words (Đảo ngược từ)");
            System.out.println("5. Happy Number (Số hạnh phúc)");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    twoSum();
                    break;
                case 2:
                    moveZeroes();
                    break;
                case 3:
                    validPalindrome();
                    break;
                case 4:
                    reverseWords();
                    break;
                case 5:
                    happyNumber();
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình!");
                    break;
                default:
                    System.out.println(" Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    static void twoSum() {
        System.out.print("Nhập số phần tử mảng: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Mảng rỗng!");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("Nhập target: ");
        int target = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Tìm thấy tại chỉ số: " + i + " và " + j);
                    return;
                }
            }
        }
        System.out.println("Không tìm thấy cặp số phù hợp!");
    }

    static void moveZeroes() {
        System.out.print("Nhập số phần tử mảng: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Mảng rỗng!");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Nhập các phần tử:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int index = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[index++] = arr[i];
            }
        }

        while (index < n) {
            arr[index++] = 0;
        }

        System.out.print("Mảng sau khi dồn 0: ");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
    static void validPalindrome() {
        System.out.print("Nhập chuỗi: ");
        String input = scanner.nextLine();

        // Làm sạch chuỗi bằng Regex
        String clean = input.replaceAll("[^a-zA-Z]", "").toLowerCase();

        int left = 0, right = clean.length() - 1;
        while (left < right) {
            if (clean.charAt(left) != clean.charAt(right)) {
                System.out.println("False (Không phải chuỗi đối xứng)");
                return;
            }
            left++;
            right--;
        }
        System.out.println("True (Chuỗi đối xứng)");
    }
    static void reverseWords() {
        System.out.print("Nhập chuỗi: ");
        String input = scanner.nextLine();

        // Loại bỏ khoảng trắng thừa
        String[] words = input.trim().split("\\s+");

        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i != 0) result.append(" ");
        }

        System.out.println("Chuỗi sau xử lý: " + result);
    }
    static void happyNumber() {
        System.out.print("Nhập số n: ");
        int n = scanner.nextInt();

        int slow = n, fast = n;

        do {
            slow = sumSquareDigits(slow);
            fast = sumSquareDigits(sumSquareDigits(fast));
        } while (slow != fast);

        if (slow == 1) {
            System.out.println("Đây là số hạnh phúc!");
        } else {
            System.out.println("Đây KHÔNG phải số hạnh phúc!");
        }
    }

    static int sumSquareDigits(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }
        return sum;
    }
}