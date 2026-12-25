package ma.ofppt.devmobile.portsafi.entity

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "capture")
data class Capture(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    var espece: String = "",

    @Column(nullable = false)
    var poidsKg: Double = 0.0,

    @Column(nullable = false)
    var dateCapture: LocalDate = LocalDate.now(),

    @Column(nullable = false)
    var prixParKg: Double = 0.0,

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "bateau_id", nullable = false)
    var bateau: Bateau? = null
)