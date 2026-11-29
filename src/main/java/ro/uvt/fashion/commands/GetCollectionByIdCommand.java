package ro.uvt.fashion.commands;

import ro.uvt.fashion.exceptions.ElementNotFoundException;
import ro.uvt.fashion.models.FashionCollection;

public class GetCollectionByIdCommand implements Command<FashionCollection> {

    private final CommandContext context;
    private final Integer id;

    public GetCollectionByIdCommand(CommandContext context, Integer id) {
        this.context = context;
        this.id = id;
    }

    @Override
    public FashionCollection execute() {
        return context.getCollectionsRepository().findById(id)
                .orElseThrow(() -> new ElementNotFoundException("FashionCollection with id " + id + " not found"));
    }
}
