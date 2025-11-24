package br.com.fiap.globalsolution.controllers;

import br.com.fiap.globalsolution.DTO.JobDTO;
import br.com.fiap.globalsolution.entity.Job;
import br.com.fiap.globalsolution.service.JobService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@RestController
@RequestMapping("/api/job")
public class JobController
{
    @Autowired
    private JobService jobService;

    @PostMapping
    public ResponseEntity<Job> createJob (@RequestBody @Valid JobDTO requestDTO)
    {
        Job response = this.jobService.createJob(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById (@PathVariable Long id) throws Exception {
        Job response = this.jobService.getJobByID(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<Page<JobDTO>> getAllJobs(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "1") Integer size,
            @RequestParam(defaultValue = "jobTitle") String sort,
            @RequestParam(required = false) String jobTitle
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, sort));
        Page<JobDTO> response = jobService.getAllJobs(pageable, jobTitle);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Job> editJob (@RequestBody @Valid JobDTO requestDTO, @PathVariable Long id) throws Exception {
        Job response = this.jobService.updateJob(id,requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteJob (@PathVariable Long id)  {
        this.jobService.deleteJobById(id);
        return ResponseEntity.ok().build();
    }
}
