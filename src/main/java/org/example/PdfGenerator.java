package org.example;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import com.itextpdf.io.image.ImageDataFactory;

import java.io.IOException;
import java.util.List;

public class PdfGenerator {

    public static void generarReporte(String pdfPath, List<String> screenshots) throws IOException {
        PdfWriter writer = new PdfWriter(pdfPath);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        for (String path : screenshots) {
            Image img = new Image(ImageDataFactory.create(path));
            img.setAutoScale(true); // Escala automáticamente al ancho de la página
            document.add(img);

            // Salto de página después de cada imagen
            document.add(new com.itextpdf.layout.element.AreaBreak());
        }

        document.close();
    }
}
