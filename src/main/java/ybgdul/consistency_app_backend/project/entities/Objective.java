package ybgdul.consistency_app_backend.project.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="objective")
@Getter
@Setter
@NoArgsConstructor
public class Objective {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String text;

    @Column(nullable=false)
    private String frequency;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false)
    private AppUser user;

    @OneToMany(mappedBy="objective", cascade= CascadeType.PERSIST)
    private List<Entries> entries;
}
