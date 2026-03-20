package Enum;

public enum PersonInCharge {
    PIC_DOCUMENT("PIC - Documentation"),
    PIC_SERVICE("PIC - Service"),
    PIC_TRANSPORT("PIC - Transport"),
    PIC_CS_MAIN("PIC - CS Main");

    PersonInCharge(String display) {
        this.display = display;
    }

    public String getDisplay() {
        return display;
    }

    private final String display;

}
