package ro.uvt.fashion.commands;

import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.visitors.Summary;
import ro.uvt.fashion.visitors.SummaryVisitor;

public class GetLookSummaryCommand implements Command<Summary> {

    private final CommandContext context;
    private final Integer lookId;

    public GetLookSummaryCommand(CommandContext context, Integer lookId) {
        this.context = context;
        this.lookId = lookId;
    }

    @Override
    public Summary execute() {
        Look look = context.findElement(lookId, Look.class);
        SummaryVisitor visitor = new SummaryVisitor();
        look.accept(visitor);
        return visitor.getSummary(look.getName());
    }
}
