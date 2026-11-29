package ro.uvt.fashion.commands;

import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.requests.NewCollectionRequest;

public class CreateCollectionCommand implements Command<FashionCollection> {

    private final CommandContext context;
    private final NewCollectionRequest request;

    public CreateCollectionCommand(CommandContext context, NewCollectionRequest request) {
        this.context = context;
        this.request = request;
    }

    @Override
    public FashionCollection execute() {
        request.validate();
        FashionCollection collection = new FashionCollection(request.name, request.season, request.designer);
        return context.getCollectionsRepository().save(collection);
    }
}
