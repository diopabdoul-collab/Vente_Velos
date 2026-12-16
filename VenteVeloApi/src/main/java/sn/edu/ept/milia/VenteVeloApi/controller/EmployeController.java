package sn.edu.ept.milia.VenteVeloApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.VenteVeloApi.dto.EmployeSimple;
import sn.edu.ept.milia.VenteVeloApi.services.EmployeService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeService employeService;

    @Operation(
            summary = "Liste les employés",
            description = "Retourne la liste de tous les employés de l'entreprise"
    )
    @GetMapping
    public List<EmployeSimple> getAll(
            @RequestParam(required = false) String search) {
        return employeService.search(search);
    }

    @Operation(
            summary = "Détail d'un employé",
            description = "Retourne un employé à partir de son identifiant"
    )
    @GetMapping("/{id}")
    public EmployeSimple getById(@PathVariable Integer id) {
        return employeService.findById(id).orElse(null);
    }
}
