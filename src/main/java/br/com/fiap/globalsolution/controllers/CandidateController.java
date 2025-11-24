package br.com.fiap.globalsolution.controllers;

import br.com.fiap.globalsolution.DTO.CandidateProfileDTO;
import br.com.fiap.globalsolution.entity.CandidateProfile;
import br.com.fiap.globalsolution.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {
    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public ResponseEntity<CandidateProfile> createCandidate(@RequestBody @Valid CandidateProfileDTO requestDTO) {
        CandidateProfile response = candidateService.createCandidateProfile(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CandidateProfile> getCandidateById(@PathVariable Long id) throws Exception {
        CandidateProfile response = candidateService.getCandidateProfileById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<Page<CandidateProfileDTO>> getAllCandidates(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "1") Integer size,
            @RequestParam(defaultValue = "uidUsuario") String sort,
            @RequestParam(required = false) String uidUsuario
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, sort));
        Page<CandidateProfileDTO> response = candidateService.getAllCandidateProfiles(pageable, uidUsuario);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CandidateProfile> editCandidate(@RequestBody @Valid CandidateProfileDTO requestDTO, @PathVariable Long id) throws Exception {
        CandidateProfile response = candidateService.updateCandidateProfile(id, requestDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/{id}")
    public ResponseEntity<Void> applyJobs(@RequestBody @Valid CandidateProfileDTO requestDTO, @PathVariable Long id) throws Exception {
        candidateService.applyJobs(id,requestDTO);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidateProfile(id);
        return ResponseEntity.ok().build();
    }
}
