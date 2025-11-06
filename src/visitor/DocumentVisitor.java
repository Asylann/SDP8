package visitor;

import elements.Paragraph;
import elements.Image;

public interface DocumentVisitor {
    void visit(Paragraph paragraph);
    void visit(Image image);
}
