package visitor;

import elements.Paragraph;
import elements.Image;

public class TextExportVisitor implements DocumentVisitor {

    @Override
    public void visit(Paragraph paragraph) {
        System.out.println(paragraph.getText());
    }

    @Override
    public void visit(Image image) {
        System.out.println("[Image: " + image.getFileName() + "]");
    }
}

