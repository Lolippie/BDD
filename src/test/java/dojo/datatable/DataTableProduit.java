package dojo.datatable;

import java.util.Map;

import dojo.model.Produit;
import io.cucumber.java.DataTableType;

public class DataTableProduit {
@DataTableType
public Produit produitEntry(Map<String, String> row) {
        return new Produit(
                row.get("nom"),
                Double.parseDouble(row.get("prix")),
                Integer.parseInt(row.get("stock"))
        );
    }
}