package agh.ics.oop;

public class UnsupportedParameterException extends Exception {
    public UnsupportedParameterException(String parameter) {
        super("Unsupported parameter: " + parameter);
    }
}
