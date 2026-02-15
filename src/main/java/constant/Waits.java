package constant;

public enum Waits {
    IMPLICIT_WAIT(30),
    EXPLICIT_WAIT(20);
    public int code;

    Waits(int data) {
        this.code = data;
    }

    public int setCode() {
        return code;
    }
}
