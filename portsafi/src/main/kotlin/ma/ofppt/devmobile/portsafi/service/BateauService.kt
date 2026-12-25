package ma.ofppt.devmobile.portsafi.service

import ma.ofppt.devmobile.portsafi.entity.Bateau
import ma.ofppt.devmobile.portsafi.repository.BateauRepository
import ma.ofppt.devmobile.portsafi.repository.PortRepository
import org.springframework.stereotype.Service

@Service
class BateauService(
    private val bateauRepository: BateauRepository,
    private val portRepository: PortRepository
) {
    fun findAll(): List<Bateau> = bateauRepository.findAll()

    fun findByPortId(portId: Long): List<Bateau> = bateauRepository.findByPortId(portId)

    fun findById(id: Long): Bateau =
        bateauRepository.findById(id).orElseThrow {
            NoSuchElementException("Bateau introuvable avec l'id : $id")
        }

    fun create(portId: Long, bateau: Bateau): Bateau {
        val port = portRepository.findById(portId).orElseThrow {
            NoSuchElementException("Port introuvable avec l'id : $portId")
        }
        bateau.port = port
        return bateauRepository.save(bateau)
    }

    fun update(id: Long, updated: Bateau): Bateau {
        val existing = findById(id)
        existing.nom = updated.nom
        existing.immatriculation = updated.immatriculation
        existing.type = updated.type
        existing.capaciteTonnes = updated.capaciteTonnes
        return bateauRepository.save(existing)
    }

    fun delete(id: Long) {
        val existing = findById(id)
        bateauRepository.delete(existing)
    }
}