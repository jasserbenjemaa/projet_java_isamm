package view;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import model.Member;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;

public class PdfMembershipCard {
    public static void generate(Member member) throws Exception {
        // Create directory if not exists
        java.io.File dir = new java.io.File("data/cards");
        if (!dir.exists()) dir.mkdirs();

        String filePath = "data/cards/member_" + member.getId() + ".pdf";
        Document document = new Document(PageSize.A6);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        // Title
        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLUE);
        Paragraph title = new Paragraph("CARTE DE MEMBRE", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph(" "));

        // Member info
        Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12);
        document.add(new Paragraph("ID: " + member.getId(), normalFont));
        document.add(new Paragraph("Nom: " + member.getLastName().toUpperCase(), normalFont));
        document.add(new Paragraph("Prenom: " + member.getFirstName(), normalFont));
        document.add(new Paragraph("Date de naissance: " + member.getBirthDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), normalFont));
        document.add(new Paragraph("Email: " + member.getEmail(), normalFont));
        document.add(new Paragraph("Telephone: " + member.getPhone(), normalFont));
        document.add(new Paragraph("Poids: " + member.getWeight() + " kg", normalFont));
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Club Sportif - Annee 2025/2026", FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 10, BaseColor.GRAY)));

        document.close();
    }
}