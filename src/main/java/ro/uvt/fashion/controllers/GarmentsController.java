package ro.uvt.fashion.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.fashion.commands.AddDetailCommand;
import ro.uvt.fashion.commands.CommandContext;
import ro.uvt.fashion.models.GarmentDetail;
import ro.uvt.fashion.requests.NewDetailRequest;

@RestController
@RequestMapping("/garments")
public class GarmentsController {

    private final CommandContext context;

    public GarmentsController(CommandContext context) {
        this.context = context;
    }

    @PostMapping("/{garmentId}/details")
    @Transactional
    public ResponseEntity<GarmentDetail> addDetail(@PathVariable Integer garmentId,
                                                   @RequestBody NewDetailRequest request) {
        GarmentDetail detail = new AddDetailCommand(context, garmentId, request).execute();
        return ResponseEntity.status(HttpStatus.CREATED).body(detail);
    }
}
