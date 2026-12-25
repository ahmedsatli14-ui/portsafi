package ma.ofppt.devmobile.portsafi.service

import ma.ofppt.devmobile.portsafi.entity.Capture
import ma.ofppt.devmobile.portsafi.repository.BateauRepository
import ma.ofppt.devmobile.portsafi.repository.CaptureRepository
import org.springframework.stereotype.Service

@Service
class CaptureService(
    private val captureRepository: CaptureRepository,
    private val bateauRepository: BateauRepository
) {
    fun findAll(): List<Capture> = captureRepository.findAll()

    fun findByBateauId(bateauId: Long): List<Capture> = captureRepository.findByBateauId(bateauId)

    fun findById(id: Long): Capture =
        captureRepository.findById(id).orElseThrow {
            NoSuchElementException("Capture introuvable avec l'id : $id")
        }

    fun create(bateauId: Long, capture: Capture): Capture {
        val bateau = bateauRepository.findById(bateauId).orElseThrow {
            NoSuchElementException("Bateau introuvable avec l'id : $bateauId")
        }
        capture.bateau = bateau
        return captureRepository.save(capture)
    }

    fun update(id: Long, updated: Capture): Capture {
        val existing = findById(id)
        existing.espece = updated.espece
        existing.poidsKg = updated.poidsKg
        existing.dateCapture = updated.dateCapture
        existing.prixParKg = updated.prixParKg
        return captureRepository.save(existing)
    }

    fun delete(id: Long) {
        val existing = findById(id)
        captureRepository.delete(existing)
    }
}