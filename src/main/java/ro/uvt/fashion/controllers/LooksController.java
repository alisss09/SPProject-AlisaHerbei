package ro.uvt.fashion.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.fashion.commands.AddGarmentCommand;
import ro.uvt.fashion.commands.CommandContext;
import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.requests.NewGarmentRequest;

@RestController
@RequestMapping("/looks")
public class LooksController {

    private final CommandContext context;

    public LooksController(CommandContext context) {
        this.context = context;
    }

    @PostMapping("/{lookId}/garments")
    @Transactional
    public ResponseEntity<Garment> addGarment(@PathVariable Integer lookId,
                                              @RequestBody NewGarmentRequest request) {
        Garment garment = new AddGarmentCommand(context, lookId, request).execute();
        return ResponseEntity.status(HttpStatus.CREATED).body(garment);
    }
}
