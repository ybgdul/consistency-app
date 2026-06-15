package ybgdul.consistency_app_backend.project.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="entries",
    uniqueConstraints= {
        @UniqueConstraint(
            name="one_day_one_objective",
            columnNames= {"objective_id", "date"}
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
public class Entries {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    @Column(updatable=false)
    private LocalDate date;

    private boolean done;

    @ManyToOne
    @JoinColumn(name="objective_id", nullable=false)
    private Objective objective;
}
