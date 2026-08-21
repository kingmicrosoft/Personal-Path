import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Java Lambda 接口与 Collection 的结合使用示例
 *
 * 核心概念：
 * 1. Lambda 表达式是"函数式接口"（只有一个抽象方法的接口）的简洁实现
 * 2. JDK 内置常用函数式接口：
 *    - Function<T,R>     : 入参 T，返回 R     (apply)
 *    - Predicate<T>      : 入参 T，返回 boolean (test)
 *    - Consumer<T>       : 入参 T，无返回值   (accept)
 *    - Supplier<T>       : 无参，返回 T       (get)
 *    - Comparator<T>     : 排序比较           (compare)
 * 3. Collection 大量 API 接收这些接口作为参数，lambda 让代码更简洁
 */
public class LambdaAndCollection {

    static void main() {
        List<String> names = new ArrayList<>(List.of("Tom", "Alice", "Bob", "Charlie", "Eve"));

        // ---------- 1. Predicate: removeIf / Collection.removeIf ----------
        // 删除长度 > 4 的名字（用之前先复制一份）
        List<String> copy = new ArrayList<>(names);
        copy.removeIf(name -> name.length() > 4);
        System.out.println("1. removeIf(长度>4): " + copy);

        // ---------- 2. Comparator: sort / List.sort ----------
        // 按名字长度升序排序
        copy.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println("2. sort(按长度): " + copy);

        // ---------- 3. Consumer: forEach / Collection.forEach ----------
        names.forEach(name -> System.out.println("3. 遍历: " + name));

        // ---------- 4. Stream + Function 链式操作 ----------
        // filter(Predicate) -> map(Function) -> sorted(Comparator) -> collect
        List<String> result = names.stream()
                .filter(name -> name.length() <= 5)        // 保留长度 <= 5
                .map(name -> name.toUpperCase())           // 转大写
                .sorted(Comparator.reverseOrder())         // 倒序
                .collect(Collectors.toList());             // 收集回 List
        System.out.println("4. stream 链式: " + result);

        // ---------- 5. Supplier: 配合 Optional.orElseGet ----------
        Supplier<String> fallback = () -> "默认值(由 Supplier 提供)";
        String value = names.stream()
                .filter(name -> name.startsWith("Z"))
                .findFirst()
                .orElseGet(fallback);
        System.out.println("5. orElseGet: " + value);

        // ---------- 6. 自定义函数式接口 ----------
        // 与内置接口效果相同，演示"接口 + lambda"的本质
        Joiner uppercaseFirst = (a, b) -> a.substring(0, 1).toUpperCase() + b;
        System.out.println("6. 自定义接口: " + uppercaseFirst.join("hao", "kane"));

        // ---------- 7. 方法引用（lambda 的简写形式）----------
        int total = names.stream()
                .mapToInt(String::length)   // 等价于 name -> name.length()
                .sum();
        System.out.println("7. 方法引用求和: 总长度 = " + total);

        // ---------- 8. Stream 统计：max / count ----------
        long count = names.stream().filter(name -> name.contains("a")).count();
        System.out.println("8. 包含'a'的名字数: " + count);
        String longest = names.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("无");
        System.out.println("   最长的名字: " + longest);
    }

    /** 自定义函数式接口：只有一个抽象方法，才能用 lambda 实现 */
    interface Joiner {
        String join(String a, String b);
    }
}