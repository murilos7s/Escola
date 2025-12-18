package escolaSpring.Escola.services;

import escolaSpring.Escola.entities.Professor;
import escolaSpring.Escola.repositories.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

public class ProfessorService {



        @Autowired
        private ProfessorRepository ProfessorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        ProfessorRepository = professorRepository;
    }

    public List<Professor> findAll(){
            return ProfessorRepository.findAll();
        }

        public Professor findById(Long id){
            Optional<Professor> obj = escolaSpring.Escola.repositories.ProfessorRepository.findById(id);
            return obj.get();
        }

        public Professor insert(Professor obj){
            return ProfessorRepository.save(obj);
        }

        public Professor update(Long id, Professor obj){
            Professor entity = ProfessorRepository.getReferenceById(id);
            updateData(entity, obj);
            return ProfessorRepository.save(entity);
        }

    private void updateData(Professor entity, Professor obj) {
    }
    }


