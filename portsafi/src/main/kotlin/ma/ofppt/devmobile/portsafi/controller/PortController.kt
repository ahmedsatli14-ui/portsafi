package ma.ofppt.devmobile.portsafi.controller

import ma.ofppt.devmobile.portsafi.entity.Port
import ma.ofppt.devmobile.portsafi.service.PortService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/ports")
class PortController(
    private val portService: PortService
) {
    @GetMapping
    fun getAll(): List<Port> = portService.findAll()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): Port = portService.findById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody port: Port): Port = portService.create(port)

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody port: Port): Port =
        portService.update(id, port)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: Long) = portService.delete(id)
}