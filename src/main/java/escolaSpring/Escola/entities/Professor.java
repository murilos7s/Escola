package escolaSpring.Escola.entities;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Professor {


    public Professor(Object o, String murilo) {
    }

    @Entity
    @Table(name = "tb_professor")
    public class professor implements Serializable {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String nome;

        public professor(String nome) {
            this.nome = nome;
        }
    }
}
