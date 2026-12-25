package ma.ofppt.devmobile.portsafi.controller

import ma.ofppt.devmobile.portsafi.entity.Bateau
import ma.ofppt.devmobile.portsafi.service.BateauService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/bateaux")
class BateauController(
    private val bateauService: BateauService
) {
    @GetMapping
    fun getAll(): List<Bateau> = bateauService.findAll()

    @GetMapping("/port/{portId}")
    fun getByPortId(@PathVariable portId: Long): List<Bateau> =
        bateauService.findByPortId(portId)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Bateau = bateauService.findById(id)

    @PostMapping("/port/{portId}")
    @ResponseStatus(HttpStatus.CREATED)
    fun create(
        @PathVariable portId: Long,
        @RequestBody bateau: Bateau
    ): Bateau = bateauService.create(portId, bateau)

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody bateau: Bateau
    ): Bateau = bateauService.update(id, bateau)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) = bateauService.delete(id)
}