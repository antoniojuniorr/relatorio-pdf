package io.github.antoniojuniorr.generatepdf.rest.service;

import org.openpdf.text.*;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] gerarPdfExemplo() {
        try {
            // Saída em memória
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            // Criação do documento
            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, baos);

            // Abrir o documento
            document.open();

            // Conteúdo do PDF
            Font fontTitulo = new Font(Font.HELVETICA, 18, Font.BOLD);
            Paragraph titulo = new Paragraph("Exemplo de PDF com OpenPDF", fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Este PDF foi gerado através de um endpoint REST usando Spring Boot e OpenPDF."));
            document.add(new Paragraph("Data de geração: " + java.time.LocalDate.now()));

            // Fechando o documento
            document.close();

            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar PDF", e);
        }
    }
}
