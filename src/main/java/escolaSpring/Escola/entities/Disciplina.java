package escolaSpring.Escola.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Disciplina {


    @Entity
    @Table(name = "tb_disciplina")
    public class Disciplina implements Serializable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String nome;


}
