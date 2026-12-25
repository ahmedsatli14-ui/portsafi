package ma.ofppt.devmobile.portsafi.controller

import ma.ofppt.devmobile.portsafi.entity.Capture
import ma.ofppt.devmobile.portsafi.service.CaptureService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/captures")
class CaptureController(
    private val captureService: CaptureService
) {
    @GetMapping
    fun getAll(): List<Capture> = captureService.findAll()

    @GetMapping("/bateau/{bateauId}")
    fun getByBateauId(@PathVariable bateauId: Long): List<Capture> =
        captureService.findByBateauId(bateauId)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Capture = captureService.findById(id)

    @PostMapping("/bateau/{bateauId}")
    @ResponseStatus(HttpStatus.CREATED)
    fun create(
        @PathVariable bateauId: Long,
        @RequestBody capture: Capture
    ): Capture = captureService.create(bateauId, capture)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody capture: Capture
    ): Capture = captureService.update(id, capture)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) = captureService.delete(id)
}