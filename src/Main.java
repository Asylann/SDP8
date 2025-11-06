import elements.*;
import visitor.*;

public class Main {
    public static void main(String[] args) {
        Paragraph paragraph = new Paragraph("Hello, From Kazakhstan!!!");
        Image image = new Image("Flag.png");
        Paragraph paragraph1 = new Paragraph("AlGAAA KZ.");

        DocumentElement[] elements = {paragraph,image,paragraph1};

        DocumentVisitor htmlExporter = new HTMLExportVisitor();
        DocumentVisitor textExporter = new TextExportVisitor();

        System.out.println("Exporting as HTML:");
        for (DocumentElement el : elements)
            el.accept(htmlExporter);

        System.out.println("Exporting as Text:");
        for (DocumentElement el : elements)
            el.accept(textExporter);
    }
}
