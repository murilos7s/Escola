package escolaSpring.Escola.controllers;

import escolaSpring.Escola.entities.Professor;
import escolaSpring.Escola.services.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ProfessorController {


    @RestController
    @RequestMapping(value = "/professores")
    public class CargoController {

        @Autowired
        private ProfessorService cargoService;

        @GetMapping
        public ResponseEntity<List<Professor>> findAll(){
            List<Professor> list = cargoService.findAll();
            return ResponseEntity.ok().body(list);
        }

        @GetMapping(value = "/{id}")
        public ResponseEntity<Professor> findById(@PathVariable Long id){
            Professor obj = cargoService.findById(id);
            return ResponseEntity.ok().body(obj);
        }

        @PostMapping
        public ResponseEntity<Professor> insert(@RequestBody Professor obj){
            obj = cargoService.insert(obj);
            return ResponseEntity.ok().body(obj);
        }

        @PutMapping(value = "/{id}")
        public ResponseEntity<Professor> update(@PathVariable Long id, @RequestBody Professor obj){
            Professor ProfessorService;
            return ResponseEntity.ok().body(obj);
        }
        }
}
