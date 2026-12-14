package lab06;

interface Readable {
    String read();
}

interface Writable {
    void write(String text);
}

class FileDocument implements Readable, Writable {
    private String content = "";

    @Override
    public void write(String text) {
        this.content = text;
    }

    @Override
    public String read() {
        return content;
    }
}

class ReadOnlyDocument implements Readable {
    private final String content;

    public ReadOnlyDocument(String content) {
        this.content = content;
    }

    @Override
    public String read() {
        return content;
    }
}

public class Exercise02Demo {
    public static void main(String[] args) {
        FileDocument fileDoc = new FileDocument();
        fileDoc.write("hello");

        ReadOnlyDocument readOnlyDoc = new ReadOnlyDocument("syllabus week 6");

        System.out.println("file: " + fileDoc.read());
        System.out.println("readonly: " + readOnlyDoc.read());
    }
}