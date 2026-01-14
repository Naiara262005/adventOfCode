package software.aoc.day02;

import java.util.function.Predicate;

// FunctionalInterface permite usar lambdas. Es un contrato simple.
@FunctionalInterface
public interface Day02Validator extends Predicate<String> {
    // Hereda test(T t) de Predicate
}