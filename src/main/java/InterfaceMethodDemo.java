public class InterfaceMethodDemo {

    public static void main(String[] args) {
        Calculator calculator = new AdvancedCalculator();
        System.out.println(calculator.add(3, 4));
        System.out.println(calculator.multiply(3, 4));
        System.out.println(Calculator.square(5));
    }

    interface Calculator {

        int add(int a, int b);

        // 默认方法:提供默认实现,实现类可以不重写
        default int multiply(int a, int b) {
            return repeatAdd(a, b);
        }

        default int subtract(int a, int b) {
            return a - b;
        }

        // 私有方法:只能在接口内部使用,供默认方法或静态方法复用逻辑
        private int repeatAdd(int a, int times) {
            int result = 0;
            for (int i = 0; i < times; i++) {
                result = add(a, result);
            }
            return result;
        }

        // 静态方法(也可以调用私有静态方法)
        static int square(int a) {
            return a * a;
        }
    }

    static class AdvancedCalculator implements Calculator {
        @Override
        public int add(int a, int b) {
            return a + b;
        }

        // multiply 不重写,使用接口的默认实现(内部复用私有方法 repeatAdd)
    }
}
