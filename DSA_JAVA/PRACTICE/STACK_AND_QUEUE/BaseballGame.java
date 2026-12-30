import java.util.Deque;
import java.util.ArrayDeque;

public class BaseballGame {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();
        int curSum = 0;
        for (int i = 0; i<operations.length; i++) {
            var cur = operations[i];
            
            if (cur.equals("+")) {
                int a = stack.pop();
                int b = stack.pop();
                int sum = a + b;
                stack.push(b);
                stack.push(a);
                stack.push(sum);
                curSum += sum;
            }

            else if (cur.equals("C")) {
                int removeValue = stack.pop();
                curSum -= removeValue;
            }

            else if (cur.equals("D")) {
                int a = stack.pop();
                int product = a*2;
                stack.push(a);
                stack.push(product);
                curSum += product;
            }

            else {
                int num = Integer.parseInt(cur);
                curSum += num;
                stack.push(num);
            }
        }
        return curSum;
    }
}
