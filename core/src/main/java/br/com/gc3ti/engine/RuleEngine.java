package br.com.gc3ti.engine;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class RuleEngine {

    public interface IStart<T, R> {
        IThen<T, R> when(Predicate<T> condition);

        IWhen<T, R> when(Predicate<T> condition, Function<T, R> action);
    }

    public interface IWhen<T, R> {
        IThen<T, R> when(Predicate<T> condition);

        IWhen<T, R> when(Predicate<T> condition, Function<T, R> action);

        IOr<T, R> or(Function<T, R> action);

        IOr<T, R> orThrow(Supplier<? extends RuntimeException> exSupplier);
    }

    public interface IThen<T, R> {
        IThen<T, R> orWhen(Predicate<T> condition);

        IWhen<T, R> then(Function<T, R> action);
    }

    public interface IOr<T, R> {
        R execute(T value);
    }

    public static <T, R> IStart<T, R> start() {
        return new Impl<>();
    }

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    private static class Rule<T, R> {
        private Predicate<T> condition;
        private Function<T, R> action;
    }

    private static class Impl<T, R> implements IStart<T, R>, IWhen<T, R>, IThen<T, R>, IOr<T, R> {
        private final List<Rule<T, R>> rules = new ArrayList<>();
        private Function<T, R> defaultAction;
        private Supplier<? extends RuntimeException> exSupplier;
        private List<Predicate<T>> conditions = new ArrayList<>();

        @Override
        public IWhen<T, R> when(Predicate<T> condition, Function<T, R> action) {
            rules.add(new Rule<>(condition, action));
            return this;
        }

        @Override
        public IThen<T, R> when(Predicate<T> condition) {
            conditions.add(condition);
            return this;
        }

        @Override
        public IThen<T, R> orWhen(Predicate<T> condition) {
            conditions.add(condition);
            return this;
        }

        @Override
        public IWhen<T, R> then(Function<T, R> action) {
            for (Predicate<T> condition : conditions) {
                rules.add(new Rule<>(condition, action));
            }
            conditions.clear();
            return this;
        }

        @Override
        public IOr<T, R> or(Function<T, R> action) {
            this.defaultAction = action;
            return this;
        }

        @Override
        public IOr<T, R> orThrow(Supplier<? extends RuntimeException> exSupplier) {
            this.exSupplier = exSupplier;
            this.defaultAction = v -> {
                throw exSupplier.get();
            };
            return this;
        }

        @SuppressWarnings({"java:S112"})
        private void validate() {
            if (rules.isEmpty()) {
                throw new RuntimeException("List of rules cannot be empty!");
            }
            if (defaultAction == null) {
                throw new RuntimeException("Default action can't be null!");
            }
            if (exSupplier == null) {
                throw new RuntimeException("Exception supplier can't be null!");
            }
            if (exSupplier.get() == null) {
                throw new RuntimeException("Exception inside supplier can't be null!");
            }
        }

        @Override
        public R execute(T value) {
            validate();
            for (Rule<T, R> rule : rules) {
                if (rule.getCondition().test(value)) {
                    return rule.getAction().apply(value);
                }
            }
            if (defaultAction != null) {
                return defaultAction.apply(value);
            }
            return null;
        }
    }
}


