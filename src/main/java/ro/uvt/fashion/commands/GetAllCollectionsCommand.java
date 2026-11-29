package ro.uvt.fashion.commands;

import ro.uvt.fashion.models.FashionCollection;

import java.util.List;

public class GetAllCollectionsCommand implements Command<List<FashionCollection>> {

    private final CommandContext context;

    public GetAllCollectionsCommand(CommandContext context) {
        this.context = context;
    }

    @Override
    public List<FashionCollection> execute() {
        return context.getCollectionsRepository().findAll();
    }
}
