package sn.edu.ept.milia.VenteVeloApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.VenteVeloApi.dto.EmployeSimple;
import sn.edu.ept.milia.VenteVeloApi.entities.Employe;
import sn.edu.ept.milia.VenteVeloApi.repositories.EmployeRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EmployeService {

    private final EmployeRepository employeRepository;

    public List<Employe> getAllEmployes() {
        return employeRepository.findAll();
    }

    public List<EmployeSimple> search(String txt) {
        List<Employe> employes = txt == null || txt.isBlank()
                ? getAllEmployes()
                : employeRepository.search(txt);

        return employes.stream()
                .map(EmployeSimple::from)
                .toList();
    }

    public Optional<EmployeSimple> findById(Integer id) {
        return employeRepository.findById(id)
                .map(EmployeSimple::from);
    }
}
