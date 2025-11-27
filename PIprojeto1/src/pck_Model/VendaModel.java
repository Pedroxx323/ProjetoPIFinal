
package pck_Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class VendaModel {



    private int id_Venda;
    private Date dataItem;
    private UsuarioModel usuarioItem;  
    private List<ItemModel> itens = new ArrayList<>(); 
    
    private double valorTotal;

    public void calcularTotal() {
        double soma = 0.0;
        for (ItemModel item : itens) {
            soma = soma + item.calcularSubtotal();
        }
        
        this.valorTotal = soma;
    }

    public void adicionarItem(ItemModel novoItem) {
        this.itens.add(novoItem);
    }

    // --- GETTERS E SETTERS ---

    public int getId_Venda() {
        return id_Venda;
    }
    public void setId_Venda(int id_Venda) {
        this.id_Venda = id_Venda;
    }

    public Date getData() {
        return dataItem;
    }
    public void setData(Date dataItem) {
        this.dataItem = dataItem;
    }

    public UsuarioModel getUsuario() {
        return usuarioItem;
    }
    public void setUsuario(UsuarioModel usuarioItem) {
        this.usuarioItem = usuarioItem;
    }

    public List<ItemModel> getItens() {
        return itens;
    }
    public void setItens(List<ItemModel> itens) {
        this.itens = itens;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}

