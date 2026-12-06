void main() {
    test("2+3*4");
    test("10/0");
    test("(2+3)*4");
    test("10/2-3");
    test("2*(3+4)-5");
    test("2*(3+4/(4*2-7))-5");
    test(" 2 + 2 ");
    test(" -4 ");
    test(" -+3 ");
    test("-2-3");
    test("-");
    test("2+");
    test("(2+3");
    test("2+a");

    test("()");
    test("(2+3))");
    test("((2+3)");
    test("2+()");
}

void test(String expression) {
    try {
        System.out.println(Calculator.evaluate(expression));
    }
    catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    }
}