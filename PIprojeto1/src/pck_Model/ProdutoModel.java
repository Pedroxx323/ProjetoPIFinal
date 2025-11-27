/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pck_Model;

/**
 *
 * @author ecarm
 */
public class ProdutoModel {

   
    private int id_Produto;
    private String nomeProduto;
    private String categoriaProduto;
    private double precoProduto;
    private int quantidadeEstoqueProduto;
    private FornecedorModel fornecedorProduto; // Associação com Fornecedor

    // Métodos de Negócio (Lógica do diagrama)
    public void adicionarEstoque(int qtd) {
        this.quantidadeEstoqueProduto += qtd;
    }

    public void removerEstoque(int qtd) {
        if (this.quantidadeEstoqueProduto >= qtd) {
            this.quantidadeEstoqueProduto -= qtd;
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }

    // Getters e Setters
    public int getId_Produto() {
        return id_Produto;
    }
    public void setId_Produto(int id_Produto) {
        this.id_Produto = id_Produto;
    }

    public String getNome() {
        return nomeProduto;
    }
    public void setNome(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getCategoria() {
        return categoriaProduto;
    }
    public void setCategoria(String categoriaProduto) {
        this.categoriaProduto = categoriaProduto;
    }

    public double getPreco() {
        return precoProduto;
    }
    public void setPreco(double precoProduto) {
        this.precoProduto = precoProduto;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoqueProduto;
    }
    public void setQuantidadeEstoque(int quantidadeEstoqueProduto) {
        this.quantidadeEstoqueProduto = quantidadeEstoqueProduto;
    }

    public FornecedorModel getFornecedor() {
        return fornecedorProduto;
    }
    public void setFornecedor(FornecedorModel fornecedorProduto) {
        this.fornecedorProduto = fornecedorProduto;
    }
}

