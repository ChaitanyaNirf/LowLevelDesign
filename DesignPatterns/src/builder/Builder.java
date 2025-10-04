package builder;

import java.util.List;

public class Builder {

    private String bun;
    private String patty;

    private boolean hasCheese;
    private boolean hasMayo;
    private List<String> toppings;

    private Builder(BurgerBuilder burger) {
        this.bun = burger.bun;
        this.patty = burger.patty;
        this.hasCheese = burger.hasCheese;
        this.hasMayo = burger.hasMayo;
        this.toppings = burger.toppings;
    }

    public static class BurgerBuilder {

        private String bun;
        private String patty;

        private boolean hasCheese;
        private boolean hasMayo;
        private List<String> toppings;

        public BurgerBuilder(String bun, String patty) {
            this.bun = bun;
            this.patty = patty;
        }

        public BurgerBuilder hasCheese(boolean hasCheese) {
            this.hasCheese = hasCheese;
            return this;
        }

        public BurgerBuilder hasMayo(boolean hasMayo) {
            this.hasMayo = hasMayo;
            return this;
        }

        public BurgerBuilder toppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        public Builder build() {
            return new Builder(this);
        }

    }
}
