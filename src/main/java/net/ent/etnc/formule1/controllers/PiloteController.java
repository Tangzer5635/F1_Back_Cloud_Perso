package net.ent.etnc.formule1.controllers;

import jakarta.validation.Valid;
import net.ent.etnc.formule1.dto.PiloteRequest;
import net.ent.etnc.formule1.dto.PiloteResponse;
import net.ent.etnc.formule1.models.enumeration.Pays;
import net.ent.etnc.formule1.services.PiloteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/api/pilotes")
public class PiloteController {

    private final PiloteService piloteService;

    public PiloteController(PiloteService piloteService) {
        this.piloteService = piloteService;
    }

    /**
     * Une liste vide reste un 200 avec un tableau vide : c'est un résultat valide.
     * Le 204 de la v1 obligeait le front à gérer un corps absent.
     */
    @GetMapping
    public List<PiloteResponse> rechercher(
            @RequestParam(required = false) String recherche,
            @RequestParam(required = false) Long ecurieId,
            @RequestParam(required = false) Pays nationalite
    ) {
        return piloteService.rechercher(recherche, ecurieId, nationalite);
    }

    @GetMapping("/{id}")
    public PiloteResponse findById(@PathVariable Long id) {
        return piloteService.findById(id);
    }

    @PostMapping
    public ResponseEntity<PiloteResponse> creer(@Valid @RequestBody PiloteRequest request) {

        PiloteResponse cree = piloteService.creer(request);

        return ResponseEntity
                .created(UriComponentsBuilder
                        .fromPath("/api/pilotes/{id}")
                        .buildAndExpand(cree.id())
                        .toUri())
                .body(cree);
    }

    @PutMapping("/{id}")
    public PiloteResponse modifier(
            @PathVariable Long id,
            @Valid @RequestBody PiloteRequest request
    ) {
        return piloteService.modifier(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        piloteService.supprimer(id);
    }
}
