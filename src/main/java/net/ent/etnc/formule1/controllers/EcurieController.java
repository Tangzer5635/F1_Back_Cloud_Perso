package net.ent.etnc.formule1.controllers;

import jakarta.validation.Valid;
import net.ent.etnc.formule1.dto.EcurieRequest;
import net.ent.etnc.formule1.dto.EcurieResponse;
import net.ent.etnc.formule1.dto.PiloteResponse;
import net.ent.etnc.formule1.services.EcurieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/api/ecuries")
public class EcurieController {

    private final EcurieService ecurieService;

    public EcurieController(EcurieService ecurieService) {
        this.ecurieService = ecurieService;
    }

    @GetMapping
    public List<EcurieResponse> findAll() {
        return ecurieService.findAll();
    }

    @GetMapping("/{id}")
    public EcurieResponse findById(@PathVariable Long id) {
        return ecurieService.findById(id);
    }

    @GetMapping("/{id}/pilotes")
    public List<PiloteResponse> findPilotes(@PathVariable Long id) {
        return ecurieService.findPilotes(id);
    }

    @PostMapping
    public ResponseEntity<EcurieResponse> creer(@Valid @RequestBody EcurieRequest request) {

        EcurieResponse creee = ecurieService.creer(request);

        return ResponseEntity
                .created(UriComponentsBuilder
                        .fromPath("/api/ecuries/{id}")
                        .buildAndExpand(creee.id())
                        .toUri())
                .body(creee);
    }

    @PutMapping("/{id}")
    public EcurieResponse modifier(
            @PathVariable Long id,
            @Valid @RequestBody EcurieRequest request
    ) {
        return ecurieService.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        ecurieService.supprimer(id);
    }
}
