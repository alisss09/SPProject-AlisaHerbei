package ro.uvt.fashion.commands;

import ro.uvt.fashion.models.Element;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.visitors.Summary;
import ro.uvt.fashion.visitors.SummaryVisitor;

import java.util.ArrayList;
import java.util.List;

public class GetCollectionSummaryCommand implements Command<Summary> {

    private final CommandContext context;
    private final Integer collectionId;

    public GetCollectionSummaryCommand(CommandContext context, Integer collectionId) {
        this.context = context;
        this.collectionId = collectionId;
    }

    @Override
    public Summary execute() {
        FashionCollection collection = new GetCollectionByIdCommand(context, collectionId).execute();

        SummaryVisitor visitor = new SummaryVisitor();
        collection.accept(visitor);
        Summary summary = visitor.getSummary(collection.getName());

        // one smaller summary for every look
        List<Summary> perLook = new ArrayList<>();
        for (Element child : collection.getChildren()) {
            Look look = (Look) child;
            SummaryVisitor lookVisitor = new SummaryVisitor();
            look.accept(lookVisitor);
            perLook.add(lookVisitor.getSummary(look.getName()));
        }
        summary.setPerLook(perLook);

        return summary;
    }
}
