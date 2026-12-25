package ma.ofppt.devmobile.portsafi.repository

import ma.ofppt.devmobile.portsafi.entity.Port
import org.springframework.data.jpa.repository.JpaRepository

interface PortRepository : JpaRepository<Port, Long>