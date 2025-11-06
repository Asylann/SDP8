package visitor;

import elements.Paragraph;
import elements.Image;

public class HTMLExportVisitor implements DocumentVisitor {

    @Override
    public void visit(Paragraph paragraph) {
        System.out.println("<p>" + paragraph.getText() + "</p>");
    }

    @Override
    public void visit(Image image) {
        System.out.println("<img src='" + image.getFileName() + "'/>");
    }
}

