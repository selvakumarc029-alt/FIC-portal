package com.mcqportal.service;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfGState;
import com.lowagie.text.pdf.PdfWriter;
import com.mcqportal.entity.Certificate;
import com.mcqportal.entity.Result;
import com.mcqportal.entity.ResultStatus;
import com.mcqportal.repository.CertificateRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class CertificateService {
    private final CertificateRepository certificateRepository;

    public CertificateService(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    @Transactional
    public Certificate generateForResult(Result result) {
        if (result.getStatus() != ResultStatus.PASS) {
            throw new IllegalArgumentException("You are not eligible for certificate generation.");
        }
        Optional<Certificate> existingCertificate = certificateRepository.findByResult(result);
        if (existingCertificate.isPresent()) {
            return existingCertificate.get();
        }
        Certificate certificate = new Certificate();
        certificate.setCertificateId(nextCertificateId());
        certificate.setUser(result.getUser());
        certificate.setResult(result);
        certificate.setStudentName(result.getUser().getFullname());
        certificate.setPercentage(result.getPercentage());
        certificate.setIssueDate(LocalDate.now());
        certificate.setStatus(ResultStatus.PASS);
        return certificateRepository.save(certificate);
    }

    private String nextCertificateId() {
        long next = certificateRepository.count() + 1;
        return "FIC-" + LocalDate.now().getYear() + "-" + String.format("%04d", next);
    }

    public byte[] createPdf(Certificate certificate) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            Document document = new Document(PageSize.A4.rotate(), 70, 70, 48, 48);
            PdfWriter writer = PdfWriter.getInstance(document, outputStream);
            document.open();

            PdfContentByte under = writer.getDirectContentUnder();
            under.setColorStroke(Color.BLACK);
            under.setLineWidth(3f);
            under.rectangle(28, 28, PageSize.A4.rotate().getWidth() - 56, PageSize.A4.rotate().getHeight() - 56);
            under.stroke();
            under.setColorStroke(new Color(255, 193, 7));
            under.setLineWidth(2f);
            under.rectangle(33, 33, PageSize.A4.rotate().getWidth() - 66, PageSize.A4.rotate().getHeight() - 66);
            under.stroke();

            ClassPathResource logoResource = new ClassPathResource("static/image/logo.jpeg");
            if (logoResource.exists()) {
                Image watermark = Image.getInstance(logoResource.getInputStream().readAllBytes());
                watermark.scaleToFit(380, 380);
                watermark.setAbsolutePosition(
                        (PageSize.A4.rotate().getWidth() - watermark.getScaledWidth()) / 2,
                        (PageSize.A4.rotate().getHeight() - watermark.getScaledHeight()) / 2 - 15
                );
                PdfGState opacity = new PdfGState();
                opacity.setFillOpacity(0.08f);
                opacity.setStrokeOpacity(0.08f);
                under.saveState();
                under.setGState(opacity);
                under.addImage(watermark);
                under.restoreState();
            }

            Font brand = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 27, new Color(23, 70, 162));
            Font heading = FontFactory.getFont(FontFactory.HELVETICA, 25, new Color(31, 41, 55));
            Font body = FontFactory.getFont(FontFactory.HELVETICA, 14, new Color(31, 41, 55));
            Font student = FontFactory.getFont(FontFactory.HELVETICA, 25, new Color(31, 41, 55));
            Font score = FontFactory.getFont(FontFactory.HELVETICA, 21, new Color(31, 41, 55));
            Font pass = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, new Color(12, 125, 80));
            Font details = FontFactory.getFont(FontFactory.HELVETICA, 12, new Color(31, 41, 55));

            addCentered(document, "FIC TALENT EXAM -SUMMER", brand, 10, 0);
            addCentered(document, "INTERN 2026", brand, 2, 4);
            addCentered(document, "CERTIFICATE OF ACHIEVEMENT", heading, 2, 13);
            addCentered(document, "This is to certify that", body, 0, 14);
            addCentered(document, certificate.getStudentName(), student, 0, 11);
            addCentered(document, "has successfully completed the MCQ Examination", body, 0, 10);
            addCentered(document, "with a score of", body, 0, 3);
            addCentered(document, certificate.getPercentage() + " %", score, 0, 7);
            addCentered(document, "Status: PASS", pass, 0, 15);
            addCentered(document, "Date: " + certificate.getIssueDate() + "    Certificate ID: " + certificate.getCertificateId(), details, 0, 7);
            addCentered(document, "Admin Signature                 Official Seal", details, 0, 0);

            document.close();
            return outputStream.toByteArray();
        } catch (Exception ex) {
            throw new IllegalStateException("Unable to generate certificate PDF", ex);
        }
    }

    private void addCentered(Document document, String text, Font font, float before, float after) throws Exception {
        Paragraph paragraph = new Paragraph(text, font);
        paragraph.setAlignment(Element.ALIGN_CENTER);
        paragraph.setSpacingBefore(before);
        paragraph.setSpacingAfter(after);
        document.add(paragraph);
    }
}
