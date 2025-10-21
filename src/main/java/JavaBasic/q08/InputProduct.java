package JavaBasic.q08;

import java.util.Scanner;

public class InputProduct {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        System.out.print("商品名を入力してください：");
        String name = scanner.nextLine();

        System.out.print("価格を入力してください：");
        int price = scanner.nextInt();

        System.out.println("入力された商品名：" + name);
        System.out.println("入力された価格：" + price + "円");

        scanner.close();
    }
}
