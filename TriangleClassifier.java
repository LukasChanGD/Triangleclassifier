 import java.util.Scanner;
import java.util.Arrays;

public class TriangleClassifier {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        in.close();

        // 先把三条边排序，让 a ≤ b ≤ c
        int[] sides = {a, b, c};
        Arrays.sort(sides);
        a = sides[0];
        b = sides[1];
        c = sides[2];

        // 检查是否能构成三角形
        if (a + b <= c) {
            System.out.println("not a triangle");
            return;
        }

        // 判断三角形类型（按边）
        String sideType;
        if (a == b && b == c) {
            System.out.println("equilateral triangle");
            return; // 等边直接结束（总是锐角）
        } else if (a == b || b == c || a == c) {
            sideType = "isosceles";
        } else {
            sideType = "scalene";
        }

        // 判断三角形类型（按角）
        String angleType;
        int a2 = a * a, b2 = b * b, c2 = c * c;

        if (a2 + b2 == c2) {
            angleType = "right";
        } else if (a2 + b2 > c2) {
            angleType = "acute";
        } else {
            angleType = "obtuse";
        }

        // 输出结果
        System.out.println(angleType + " " + sideType + " triangle");
    }
}
