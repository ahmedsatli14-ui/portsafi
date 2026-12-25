package ma.ofppt.devmobile.portsafi.service

import ma.ofppt.devmobile.portsafi.entity.Port
import ma.ofppt.devmobile.portsafi.repository.PortRepository
import org.springframework.stereotype.Service

@Service

class PortService(
    private val portRepository: PortRepository
) {
    fun findAll(): List<Port> = portRepository.findAll()

    fun findById(id: Long): Port =
        portRepository.findById(id).orElseThrow {
            NoSuchElementException("Port introuvable avec l'id : $id")
        }

    fun create(port: Port): Port = portRepository.save(port)

    fun update(id: Long, updated: Port): Port {
        val existing = findById(id)
        existing.nom = updated.nom
        existing.ville = updated.ville
        existing.capaciteMax = updated.capaciteMax
        return portRepository.save(existing)
    }

    fun delete(id: Long) {
        val existing = findById(id)
        portRepository.delete(existing)
    }
}