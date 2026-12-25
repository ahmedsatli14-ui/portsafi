package ma.ofppt.devmobile.portsafi.repository

import ma.ofppt.devmobile.portsafi.entity.Bateau
import org.springframework.data.jpa.repository.JpaRepository

interface BateauRepository : JpaRepository<Bateau, Long> {
    fun findByPortId(portId: Long): List<Bateau>
}