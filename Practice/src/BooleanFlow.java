import java.util.concurrent.Callable;

public class BooleanFlow {
    public static void main(String[] args) throws Exception {

        Callable<String> task = () -> "Result is from callable";
        String result = task.call();
        System.out.println(result);

    }
}
