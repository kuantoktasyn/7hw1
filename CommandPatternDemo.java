import java.util.Stack;

// 1. Интерфейс ICommand
interface Command {
    void execute();
    void undo();
}

// 2. Приемники (устройства)
class Light {
    private String location;
    private boolean isOn = false;

    public Light(String location) {
        this.location = location;
    }

    public void on() {
        isOn = true;
        System.out.println("[Light] " + location + ": Включен");
    }

    public void off() {
        isOn = false;
        System.out.println("[Light] " + location + ": Выключен");
    }
}

class Door {
    private String name;
    private boolean open = false;

    public Door(String name) {
        this.name = name;
    }

    public void open() {
        open = true;
        System.out.println("[Door] " + name + ": Открыта");
    }

    public void close() {
        open = false;
        System.out.println("[Door] " + name + ": Закрыта");
    }
}

class Thermostat {
    private double temperature;

    public Thermostat(double initialTemp) {
        this.temperature = initialTemp;
    }

    public void setTemperature(double temp) {
        System.out.println("[Thermostat] Температура: " + temp + "°C");
        this.temperature = temp;
    }

    public double getTemperature() {
        return temperature;
    }
}

// 3. Конкретные команды
class LightOnCommand implements Command {
    private Light light;
    public LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo() { light.off(); }
}

class LightOffCommand implements Command {
    private Light light;
    public LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo() { light.on(); }
}

class DoorOpenCommand implements Command {
    private Door door;
    public DoorOpenCommand(Door door) { this.door = door; }
    public void execute() { door.open(); }
    public void undo() { door.close(); }
}

class DoorCloseCommand implements Command {
    private Door door;
    public DoorCloseCommand(Door door) { this.door = door; }
    public void execute() { door.close(); }
    public void undo() { door.open(); }
}

class SetTemperatureCommand implements Command {
    private Thermostat thermostat;
    private double newTemp;
    private double prevTemp;

    public SetTemperatureCommand(Thermostat thermostat, double newTemp) {
        this.thermostat = thermostat;
        this.newTemp = newTemp;
    }

    public void execute() {
        prevTemp = thermostat.getTemperature();
        thermostat.setTemperature(newTemp);
    }

    public void undo() {
        thermostat.setTemperature(prevTemp);
        System.out.println("[Thermostat] Отмена: температура восстановлена " + prevTemp + "°C");
    }
}

// 4. Invoker
class RemoteControl {
    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command command) {
        command.execute();
        history.push(command);
    }

    public void undoLastCommand() {
        if (!history.isEmpty()) {
            Command last = history.pop();
            last.undo();
        } else {
            System.out.println("Нет команд для отмены!");
        }
    }
}

// 5. Демонстрация
public class CommandPatternDemo {
    public static void main(String[] args) {
        Light light = new Light("Гостиная");
        Door door = new Door("Входная");
        Thermostat thermostat = new Thermostat(22.0);

        RemoteControl remote = new RemoteControl();

        remote.executeCommand(new LightOnCommand(light));
        remote.executeCommand(new DoorOpenCommand(door));
        remote.executeCommand(new SetTemperatureCommand(thermostat, 26.0));

        System.out.println("\n-- Отмена последней команды --");
        remote.undoLastCommand();
    }
}
