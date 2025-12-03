package src.utilities;

public interface InputProvider {
    String readString(String prompt);
    int readInt(String prompt);
}