public class DoOp {
    public static String operate(String[] args) {
        if (args.length != 3) {
            return "Error";
        }
        int num1;
        int num2;
        try {
            num1 = Integer.parseInt(args[0]);
            num2 = Integer.parseInt(args[2]);
        } catch (Exception e) {
            return "Error";
        }
        int result = 0;
        switch (args[1]) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/": {if (num2 == 0) {
                return "Error";
            }
            result = num1 / num2; break;}
            case "%": {if (num2 == 0) {
                return "Error";
            }
            result = num1 % num2; break;}
            default: return "Error";
        }
        
        return String.valueOf(result);
    }
}