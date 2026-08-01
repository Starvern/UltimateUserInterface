package self.starvern.ultimateuserinterface.context;

public enum ContextPriority
{
    LOWEST(0),
    LOW(1),
    NORMAL(2),
    HIGH(3),
    HIGHEST(4);

    private final int value;

    ContextPriority(int value) { this.value = value; }

    public int getValue() { return value; }
}
