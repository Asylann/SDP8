package elements;

import visitor.DocumentVisitor;

public class Image implements DocumentElement {
    private String file_name;

    public Image(String file_name) {
        this.file_name = file_name;
    }

    public String getFileName() {
        return file_name;
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }
}
