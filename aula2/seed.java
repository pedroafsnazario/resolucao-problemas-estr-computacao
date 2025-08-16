import java.util.Random;
public class seed {
    public static void main(String[] args) {
        int seed = 123;
        System.out.println("Random ");
        Random num = new Random(seed);
        System.out.println("\nNumero" + num);
        for(int i = 0; i < 10; i++) {
                System.out.println(num.nextInt(101));
        }

    }
}
