package Enum;

public enum Type {
    IMP("IMPORT"),
    EXP("EXPORT");

    public String getDisplay() {
        return display;
    }

    private final String display;

    Type(String display) {
        this.display = display;
    }
}