package com.xenspire.reachout.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "reach_target")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReachTarget {

    // since target can be company and company can have ceo cto
    // so implement user approch
    // Target (1-many) -> user (1-many)-> contact

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;
    @Column(nullable = true, length = 100)
    private String age;
    @Column(nullable = true, length = 100)
    private String gender;

    @OneToMany
    @Column(nullable = false)
    private List<MapTargetEmail> emailId;

    @OneToMany
    @Column(nullable = false)
    private List<MapTargetPhNumber> phoneNumber;

    @OneToMany
    @Column(nullable = true)
    private List<Language> fkLanguage;

    @OneToMany
    @Column(nullable = false)
    private List<ReachNotes> fkNotes;
}
