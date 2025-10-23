abstract class Beverage {
    // Шаблонный метод
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    void boilWater() {
        System.out.println("Кипятим воду");
    }

    abstract void brew();
    abstract void addCondiments();

    void pourInCup() {
        System.out.println("Наливаем в чашку");
    }

    // Hook — переопределяется при необходимости
    boolean customerWantsCondiments() {
        return true;
    }
}

class Tea extends Beverage {
    void brew() {
        System.out.println("Завариваем чай");
    }

    void addCondiments() {
        System.out.println("Добавляем лимон");
    }
}

class Coffee extends Beverage {
    void brew() {
        System.out.println("Завариваем кофе");
    }

    void addCondiments() {
        System.out.println("Добавляем сахар и молоко");
    }

    @Override
    boolean customerWantsCondiments() {
        System.out.print("Хотите добавки к кофе (y/n)? ");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        String answer = sc.nextLine().toLowerCase();
        return answer.startsWith("y");
    }
}

public class TemplateMethodDemo {
    public static void main(String[] args) {
        System.out.println("--- Приготовление чая ---");
        Beverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("\n--- Приготовление кофе ---");
        Beverage coffee = new Coffee();
        coffee.prepareRecipe();
    }
}
