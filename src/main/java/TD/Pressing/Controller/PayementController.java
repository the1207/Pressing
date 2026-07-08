package TD.Pressing.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import TD.Pressing.Dto.DtoRequests.PayementDtoRequests;
import TD.Pressing.Dto.DtoResponses.PayementDtoResponses;
import TD.Pressing.service.PayementService;

@RestController
@RequestMapping("payement")
public class PayementController {
    private final PayementService payementService;

    public PayementController(PayementService payementService) {
        this.payementService = payementService;
    }

    @PostMapping("/create")
    public PayementDtoResponses create(@RequestBody PayementDtoRequests payementDtoRequests) {
        return payementService.Create(payementDtoRequests);
    }

    @GetMapping("/get/{id}")
    public PayementDtoResponses get(@PathVariable Long id) {
        return payementService.GetPayement(id);
    }

    @PutMapping("/update/{id}")
    public PayementDtoResponses update(@PathVariable Long id, @RequestBody PayementDtoRequests payementDtoRequests) {
        return payementService.Update(id, payementDtoRequests);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        payementService.Delete(id);
    }
}
