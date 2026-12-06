public class Calculator {
    public static int evaluate(String expression){
        if (expression == null || expression.isBlank())
            throw new IllegalArgumentException("Нет выражения!");

        String newExperssion = expression.replace(" ", "");

        String[] numbers = new String[newExperssion.length()];
        char[] operators = new char[newExperssion.length()];

        int Index = 0;
        int result = 0;

        for (int i = 0; i < newExperssion.length(); i++){
            char c = newExperssion.charAt(i);

            if (Character.isDigit(c)) {
                int start = i;

                while (i < newExperssion.length() && Character.isDigit(newExperssion.charAt(i)))
                    i++;

                numbers[Index] = newExperssion.substring(start, i);
                operators[Index] = 'x';

                i--;
            } else if (c == '-' && (Index == 0 || operators[Index - 1] == '(' || operators[Index - 1] == '+' || operators[Index - 1] == '-' || operators[Index - 1] == '*' || operators[Index - 1] == '/')) {
                int start = i;
                i++;

                while (i < newExperssion.length() && Character.isDigit(newExperssion.charAt(i))) {
                    i++;
                }

                if (start + 1 == i)
                    throw new IllegalArgumentException("После унарного минуса отсутствует число!");

                numbers[Index] = newExperssion.substring(start, i);
                operators[Index] = 'x';

                i--;
            } else if (c == '+' || c == '-' || c == '*' || c == '/' || c == '(' || c == ')'){
                operators[Index] = c;
                numbers[Index] = "x";
            } else throw new IllegalArgumentException("Некорректный символ!");

            Index++;
        }

        for (int i = 0; i < Index; i++){
            if (operators[i] == '('){
                int depth = 0;
                int close = -1;

                for (int j = i; j < Index; j++){
                    if (operators[j] == '(') depth++;
                    else if (operators[j] == ')') {
                        depth--;

                        if (depth == 0){
                            close = j;
                        } else if (depth <0) throw new IllegalArgumentException("Лишняя закрывающая скобки!");
                    }
                }

                if (close == -1) throw new IllegalArgumentException("Нет закрывающей скобки!");

                StringBuilder innerExpression = new StringBuilder();

                for (int j = i + 1; j < close; j++) {
                    if (!numbers[j].equals("x")) innerExpression.append(numbers[j]);
                    else innerExpression.append(operators[j]);
                }

                int value = evaluate(innerExpression.toString());

                numbers[i] = String.valueOf(value);
                operators[i] = 'x';

                for (int j = close + 1; j < Index; j++) {
                    numbers[j - (close - i)] = numbers[j];
                    operators[j - (close - i)] = operators[j];
                }

                Index -= close - i;
            }
        }

        for (int i = 0; i < Index; i++) {
            if (operators[i] == '+' || operators[i] == '-' || operators[i] == '*' || operators[i] == '/') {
                if (i + 1 >= Index || numbers[i + 1].equals("x")) throw new IllegalArgumentException("После оператора отсутствует число!");
                if (i == 0 || numbers[i - 1].equals("x")) throw new IllegalArgumentException("Перед оператором отсутствует число!");
            }
        }

        for (int i = 0; i < Index; i++) {
            if (operators[i] == '*' || operators[i] == '/') {
                int a = Integer.parseInt(numbers[i - 1]);
                int b = Integer.parseInt(numbers[i + 1]);
                int value;

                if (operators[i] == '*')
                    value = a * b;
                else {
                    if (b == 0)
                        throw new IllegalArgumentException("Деление на ноль!");
                    value = a / b;
                }

                numbers[i - 1] = String.valueOf(value);

                for (int j = i + 2; j < Index; j++) {
                    numbers[j - 2] = numbers[j];
                    operators[j - 2] = operators[j];
                }

                Index -= 2;
                i--;
            }
        }

        result = Integer.parseInt(numbers[0]);

        for (int i = 1; i < Index; i += 2) {
            int number = Integer.parseInt(numbers[i + 1]);

            if (operators[i] == '+')
                result += number;
            else if (operators[i] == '-')
                result -= number;
        }

        return result;
    }
}