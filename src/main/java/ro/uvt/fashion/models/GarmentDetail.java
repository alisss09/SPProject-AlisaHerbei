package ro.uvt.fashion.models;

import jakarta.persistence.Entity;

/**
 * Base class for the leaves of the tree: the details of a garment
 * (note, sketch, fabric, cost, sewing time).
 */
@Entity
public abstract class GarmentDetail extends BaseElement {
}
