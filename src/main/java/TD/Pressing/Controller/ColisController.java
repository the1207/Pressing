package TD.Pressing.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import TD.Pressing.Dto.DtoRequests.ColisDtoResquests;
import TD.Pressing.Dto.DtoResponses.ColisDtoResponses;
import TD.Pressing.service.ColisService;

@RestController
@RequestMapping("colis")
public class ColisController {
    private final ColisService colisService;

    public ColisController(ColisService colisService) {
        this.colisService = colisService;
    }

    @PostMapping("/create")
    public ColisDtoResponses create(@RequestBody ColisDtoResquests colisDtoResquests) {
        return colisService.create(colisDtoResquests);
    }

    @GetMapping("/get/{id}")
    public ColisDtoResponses get(@PathVariable Long id) {
        return colisService.GetColis(id);
    }

    @PutMapping("/update/{id}")
    public ColisDtoResponses update(@PathVariable Long id, @RequestBody ColisDtoResquests colisDtoResquests) {
        return colisService.Update(id, colisDtoResquests);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        colisService.delete(id);
    }
}
