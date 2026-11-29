package ro.uvt.fashion.visitors;

import ro.uvt.fashion.models.DesignNote;
import ro.uvt.fashion.models.Fabric;
import ro.uvt.fashion.models.FashionCollection;
import ro.uvt.fashion.models.Garment;
import ro.uvt.fashion.models.Look;
import ro.uvt.fashion.models.ProductionCost;
import ro.uvt.fashion.models.SewingTime;
import ro.uvt.fashion.models.SketchImageProxy;

/**
 * Visitor pattern: an operation that is done on every node of the tree,
 * without putting the code for it inside the model classes.
 */
public interface Visitor {

    void visit(FashionCollection collection);

    void visit(Look look);

    void visit(Garment garment);

    void visit(DesignNote note);

    void visit(SketchImageProxy sketch);

    void visit(Fabric fabric);

    void visit(ProductionCost cost);

    void visit(SewingTime time);
}
