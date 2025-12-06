package com.instituto.insti.controller;

import com.instituto.insti.model.Aula;
import com.instituto.insti.repository.AulaRepository;
import com.instituto.insti.repository.InstitutoRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/aula")
public class AulaController {

    @Autowired
    private AulaRepository aulaRepository;

    @Autowired
    private InstitutoRepository institutoRepository;

    @GetMapping("")
    public String listarAulas(Model model) {
        model.addAttribute("aulas", aulaRepository.findAll());
        return "aula/lista";
    }

    @GetMapping("/nuevo")
    public String nuevaAula(Model model) {
        model.addAttribute("aula", new Aula());
        model.addAttribute("institutos", institutoRepository.findAll());
        return "aula/nuevo";
    }

    @PostMapping("/guardar")
    public String guardarAula(@ModelAttribute Aula aula) {
        aulaRepository.save(aula);
        return "redirect:/aula";
    }

    @GetMapping("/detalle/{id}")
    public String detalleAula(@PathVariable Integer id, Model model) {
        Aula aula = aulaRepository.findById(id).orElse(null);
        model.addAttribute("aula", aula);
        return "aula/detalle";
    }

    @GetMapping("/editar/{id}")
    public String editarAula(@PathVariable Integer id, Model model) {
        Aula aula = aulaRepository.findById(id).orElse(null);
        model.addAttribute("aula", aula);
        model.addAttribute("institutos", institutoRepository.findAll());
        return "aula/editar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAula(@PathVariable Integer id) {
        aulaRepository.deleteById(id);
        return "redirect:/aula";
    }

    @GetMapping("/exportar-csv")
    public void exportarCSV(HttpServletResponse response) throws IOException {

    response.setContentType("text/csv");
    response.setHeader("Content-Disposition", "attachment; filename=aulas.csv");

    PrintWriter writer = response.getWriter();
    writer.println("ID,Número,Instituto");

    for (Aula a : aulaRepository.findAll()) {
        writer.println(
            a.getIdAula() + "," +
            a.getNumAula() + "," +
            (a.getInstituto() != null ? a.getInstituto().getNombreInstituto() : "")
        );
    }

    writer.flush();
    writer.close();
}

@GetMapping("/exportar-pdf")
public void exportarPDF(HttpServletResponse response) throws Exception {

    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=aulas.pdf");

    Document document = new Document();
    PdfWriter.getInstance(document, response.getOutputStream());
    document.open();

    document.add(new Paragraph("Listado de Aulas\n\n"));

    for (Aula a : aulaRepository.findAll()) {
        document.add(new Paragraph(
                "ID: " + a.getIdAula() +
                " | Número: " + a.getNumAula() +
                " | Instituto: " + 
                (a.getInstituto() != null ? a.getInstituto().getNombreInstituto() : "Sin asignar")
        ));
    }

    document.close();
}


}
