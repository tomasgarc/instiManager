package com.instituto.insti.controller;

import com.instituto.insti.model.Instituto;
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
@RequestMapping("/instituto")
public class InstitutoController {

    @Autowired
    private InstitutoRepository institutoRepository;

    @Autowired
    private AulaRepository aulaRepository;

    // LISTAR
    @GetMapping("")
    public String listarInstitutos(Model model) {
        model.addAttribute("institutos", institutoRepository.findAll());
        return "instituto/lista";
    }

    // FORMULARIO NUEVO
    @GetMapping("/nuevo")
    public String nuevoInstituto(Model model) {
        model.addAttribute("instituto", new Instituto());
        return "instituto/nuevo";
    }

    // GUARDAR (crear o editar)
    @PostMapping("/guardar")
    public String guardarInstituto(@ModelAttribute Instituto instituto) {
        institutoRepository.save(instituto);
        return "redirect:/instituto";
    }

    // DETALLE
    @GetMapping("/detalle/{id}")
    public String detalleInstituto(@PathVariable Integer id, Model model) {
        Instituto instituto = institutoRepository.findById(id).orElse(null);
        model.addAttribute("instituto", instituto);
        model.addAttribute("aulas", aulaRepository.buscarAulasPorInstituto(id));
        return "instituto/detalle";
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editarInstituto(@PathVariable Integer id, Model model) {
        Instituto instituto = institutoRepository.findById(id).orElse(null);
        model.addAttribute("instituto", instituto);
        return "instituto/editar";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminarInstituto(@PathVariable Integer id) {
        institutoRepository.deleteById(id);
        return "redirect:/instituto";
    }

    @GetMapping("/exportar-csv")
    public void exportarCSV(HttpServletResponse response) throws IOException {

    response.setContentType("text/csv");
    response.setHeader("Content-Disposition", "attachment; filename=institutos.csv");

    PrintWriter writer = response.getWriter();
    writer.println("ID,Nombre,Dirección");

    for (Instituto i : institutoRepository.findAll()) {
        writer.println(i.getIdInstituto() + "," + i.getNombreInstituto() + "," + i.getDireccion());
    }

    writer.flush();
    writer.close();
}

@GetMapping("/exportar-pdf")
public void exportarPDF(HttpServletResponse response) throws Exception {

    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=institutos.pdf");

    Document document = new Document();
    PdfWriter.getInstance(document, response.getOutputStream());
    document.open();

    document.add(new Paragraph("Listado de Institutos\n\n"));

    for (Instituto i : institutoRepository.findAll()) {
        document.add(new Paragraph(
                "ID: " + i.getIdInstituto() +
                " | Nombre: " + i.getNombreInstituto() +
                " | Dirección: " + i.getDireccion()
        ));
    }

    document.close();
}


}
