package ma.ofppt.devmobile.portsafi.repository

import ma.ofppt.devmobile.portsafi.entity.Capture
import org.springframework.data.jpa.repository.JpaRepository

interface CaptureRepository : JpaRepository<Capture, Long> {
    fun findByBateauId(bateauId: Long): List<Capture>
}