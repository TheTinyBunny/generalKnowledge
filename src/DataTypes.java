public class DataTypes {
    static boolean defaultBoolean; //true or falls, 1 bit, by default - false
    static byte defaultByte; // 8 bits, by default - 0
    static char defaultChar; // 16 bits, by default - \u0000
    static short defaultShort; // 16 bits, by default - 0
    static int defaultInt; // 32 bits, by default - 0
    static long defaultLong; // 64 bits, by default - 0
    static float defaultFloat; // 32 bits, by default - 0.0
    static double defaultDouble; // 64 bits, by default - 0.0
    public static void main(String[] args) {
        System.out.println("Default values:");
        System.out.println("boolean: " + defaultBoolean);
        System.out.println("byte: " + defaultByte);
        System.out.println("char: [" + defaultChar + "]");
        System.out.println("short: " + defaultShort);
        System.out.println("int: " + defaultInt);
        System.out.println("long: " + defaultLong);
        System.out.println("float: " + defaultFloat);
        System.out.println("double: " + defaultDouble);
        int exmp;
        int exam2 = 1;
        int c = 1,d = 5; // also we can
        // b + d - dType?
        int answer = c + d;
        System.out.println(answer);
        System.out.println(c + d);
        // получается компилятор автоматически переводит все в String при выводе, тип не указан?
        // объявить != инициализировать, это приведет к ошибке компляции - int a, b = 5; a + b
        double exampleDouble = 5;
        System.out.println(exampleDouble);
        // автоматически конвертировали в дробное число, так же с суммой.
        exampleDouble = 5 + 9.0;
        System.out.println(exampleDouble);
        // значение переменной перешло.
        String s = "abc";
        System.out.println(s.toUpperCase());
        // тк класс это некая совокупность методов и переменных, абс это обьект класса стринг,
        // нам определены и его методы, с примитивными типами такого не бывает.
        Integer i = 5;
        System.out.println(i.getClass());

    }
}


//почему строку можно записать, а переменной нет для строки? Потому что это объект класса?
