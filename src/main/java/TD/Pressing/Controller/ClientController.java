package TD.Pressing.Controller;

import TD.Pressing.Dto.DtoRequests.ClientDtoResquests;
import TD.Pressing.Dto.DtoResponses.ClientDtoResponses;
import TD.Pressing.Entities.Client;
import TD.Pressing.service.ClientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

import javax.swing.text.html.parser.Entity;

@RestController
@RequestMapping("client")
public class ClientController {
    private final ClientService clientService;

    public ClientController(ClientService clientService){

        this.clientService = clientService;
    }

    @PostMapping("/create")
    public ResponseEntity<ClientDtoResponses> create(@RequestBody ClientDtoResquests clientDtoResquests){
        ClientDtoResponses client = clientService.Create(clientDtoResquests);
        return ResponseEntity.status(HttpStatus.CREATED).body(client);
    }
    @GetMapping("/get/{id}")
    public ClientDtoResponses get(@PathVariable Long id){
        return clientService.GetClient(id);
    }
    @PutMapping("/update/{id}")
    public ClientDtoResponses put(@PathVariable Long id,@RequestBody ClientDtoResquests clientDtoResquests){
        return clientService.Update(id,clientDtoResquests);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        clientService.Delete(id);
    }
}
