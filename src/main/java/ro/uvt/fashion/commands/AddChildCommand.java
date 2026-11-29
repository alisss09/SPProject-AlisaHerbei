package ro.uvt.fashion.commands;

import ro.uvt.fashion.models.BaseElement;
import ro.uvt.fashion.models.CompositeElement;

/**
 * Common steps for adding a child to a node of the tree:
 * find the parent, create the child, add it, save it.
 * Subclasses only say what the parent type is and how the child is created.
 *
 * @param <P> type of the parent (Collection, Look, Garment)
 * @param <C> type of the new child
 */
public abstract class AddChildCommand<P extends CompositeElement, C extends BaseElement> implements Command<C> {

    protected final CommandContext context;
    private final Integer parentId;
    private final Class<P> parentType;

    protected AddChildCommand(CommandContext context, Integer parentId, Class<P> parentType) {
        this.context = context;
        this.parentId = parentId;
        this.parentType = parentType;
    }

    protected abstract C createChild();

    @Override
    @SuppressWarnings("unchecked")
    public C execute() {
        P parent = context.findElement(parentId, parentType);
        C child = createChild();
        parent.add(child);                                        // checks the Composite rules
        return (C) context.getElementsRepository().save(child);   // saved now, so it gets an id
    }
}
