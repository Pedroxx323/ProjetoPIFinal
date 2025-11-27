
package pck_Model;

/**
 *
 * @author ecarm
 */
   public class ItemModel { 
    
    private int id_Item;
    private int id_VendaItem;
    
    // Associação com Produto (use o nome exato da sua classe de produto)
    private ProdutoModel produtoItem; 
    
    private int quantidadeItem;
    private double ValorItem;

    // --- Método de Negócio ---
    public double calcularSubtotal() {

        if (produtoItem != null) {
            this.ValorItem = produtoItem.getPreco() * this.quantidadeItem;
            return this.ValorItem;
        }
        return 0.0;
    }

    // --- Getters e Setters ---

    public int getId_Item() {
        return id_Item;
    }
    public void setId_Item(int id_Item) {
        this.id_Item = id_Item;
    }

    public int getId_VendaItem() {
        return id_VendaItem;
    }
    public void setId_VendaItem(int id_VendaItem) {
        this.id_VendaItem = id_VendaItem;
    }

    public ProdutoModel getProdutoItem() {
        return produtoItem;
    }
    public void setProdutoItem(ProdutoModel produtoItem) {
        this.produtoItem = produtoItem;
    }

    public int getQuantidadeItem() {
        return quantidadeItem;
    }
    public void setQuantidadeItem(int quantidadeItem) {
        this.quantidadeItem = quantidadeItem;
    }

    public double getValorItem() {
        return ValorItem;
    }
    public void setValorItem(double valorItem) {
        this.ValorItem = valorItem;
    }
}