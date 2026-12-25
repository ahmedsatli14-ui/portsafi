package ma.ofppt.devmobile.portsafi.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "bateau")
data class Bateau(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var nom: String = "",

    @Column(nullable = false, unique = true)
    var immatriculation: String = "",

    @Column(nullable = false)
    var type: String = "",

    @Column(nullable = false)
    var capaciteTonnes: Double = 0.0,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "port_id", nullable = false)
    var port: Port? = null,

    @JsonIgnore
    @OneToMany(mappedBy = "bateau", cascade = [CascadeType.ALL], orphanRemoval = true)
    var captures: MutableList<Capture> = mutableListOf()
)