package ro.uvt.fashion.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.fashion.commands.AddLookCommand;
import ro.uvt.fashion.commands.CommandContext;
import ro.uvt.fashion.commands.CreateCollectionCommand;
import ro.uvt.fashion.commands.GetAllCollectionsCommand;
import ro.uvt.fashion.commands.GetCollectionSummaryCommand;
import ro.uvt.fashion.commands.GetCollectionByIdCommand;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.requests.NewCollectionRequest;
import ro.uvt.fashion.requests.NewLookRequest;
import ro.uvt.fashion.visitors.Summary;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/collections")
public class CollectionsController {

    private final CommandContext context;

    public CollectionsController(CommandContext context) {
        this.context = context;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<FashionCollection> getAllCollections() {
        return new GetAllCollectionsCommand(context).execute();
    }

    @GetMapping("/{collectionId}")
    @Transactional(readOnly = true)
    public FashionCollection getCollection(@PathVariable Integer collectionId) {
        return new GetCollectionByIdCommand(context, collectionId).execute();
    }

    @GetMapping("/{collectionId}/summary")
    @Transactional(readOnly = true)
    public Summary getCollectionSummary(@PathVariable Integer collectionId) {
        return new GetCollectionSummaryCommand(context, collectionId).execute();
    }

    @PostMapping
    @Transactional
    public ResponseEntity<FashionCollection> createCollection(@RequestBody NewCollectionRequest request) {
        FashionCollection collection = new CreateCollectionCommand(context, request).execute();
        return ResponseEntity.created(URI.create("/collections/" + collection.getId())).body(collection);
    }

    @PostMapping("/{collectionId}/looks")
    @Transactional
    public ResponseEntity<Look> addLook(@PathVariable Integer collectionId,
                                        @RequestBody NewLookRequest request) {
        Look look = new AddLookCommand(context, collectionId, request).execute();
        return ResponseEntity.status(HttpStatus.CREATED).body(look);
    }
}
