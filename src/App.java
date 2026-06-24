import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("tu so dau tien(a) : ");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();

        System.out.print("tu so thu hai(b) : ");
        int b = scanner.nextInt();

        System.out.print("mau so dau tien(c) : ");
        int c = scanner.nextInt();

        System.out.print("mau so thu hai(d) : ");
        int d = scanner.nextInt();

        int tongTuSo = (a * d) + (b * c);
        int tongMauSo = b * d;

        System.out.printf("phan so moi la : %d/%d", tongTuSo, tongMauSo);

    }
}