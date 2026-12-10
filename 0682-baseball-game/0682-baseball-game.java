class Solution {
    public int calPoints(String[] operations)
    {
        int res = 0;
        Stack<String> stack = new Stack<>();
        for(int i = 0;i < operations.length;i++)
        {
            if(operations[i].equals("C"))
            {
                stack.pop();
            }
            else if(operations[i].equals("D"))
            {
                int num = Integer.parseInt(stack.peek());
                num = 2 * num;
                stack.push(String.valueOf(num));
            }
            else if(operations[i].equals("+"))
            {
                int num1 = Integer.parseInt(stack.get(stack.size() - 1));
                int num2 = Integer.parseInt(stack.get(stack.size() - 2));
                int sum = num1 + num2;
                stack.push(String.valueOf(sum));
            }
            else
            {
                stack.push(operations[i]);
            }
        }
        if(stack.isEmpty())
        {
            return 0;
        }
        else
        {
            for(int i = stack.size() - 1;i >= 0;i--)
            {
                res = res + Integer.parseInt(stack.peek());
                stack.pop();
            }
        }
        return res;
    }
}