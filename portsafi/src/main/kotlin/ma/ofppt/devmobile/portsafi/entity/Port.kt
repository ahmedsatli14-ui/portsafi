package ma.ofppt.devmobile.portsafi.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "port")
data class Port(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var nom: String = "",

    @Column(nullable = false)
    var ville: String = "",

    @Column(nullable = false)
    var capaciteMax: Int = 0,

    @JsonIgnore
    @OneToMany(mappedBy = "port", cascade = [CascadeType.ALL], orphanRemoval = true)
    var bateaux: MutableList<Bateau> = mutableListOf()
)