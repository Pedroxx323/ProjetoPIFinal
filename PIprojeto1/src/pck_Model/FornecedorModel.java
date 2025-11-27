/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pck_Model;

/**
 *
 * @author ecarm
 */
public class FornecedorModel {
    
    private int id_Fornecedor;
    private String nomeFornecedor;
    private String cnpjFornecedor;
    private String telefoneFornecedor;

    // Getters e Setters no seu padrão
    public int getId_Fornecedor() {
        return id_Fornecedor;
    }
    public void setId_Fornecedor(int id_Fornecedor) {
        this.id_Fornecedor = id_Fornecedor;
    }

    public String getNome() {
        return nomeFornecedor;
    }
    public void setNome(String nomeForn) {
        this.nomeFornecedor = nomeFornecedor;
    }

    public String getCnpj() {
        return cnpjFornecedor;
    }
    public void setCnpj(String cnpjFornecedor) {
        this.cnpjFornecedor = cnpjFornecedor;
    }

    public String getTelefone() {
        return telefoneFornecedor;
    }
    public void setTelefone(String telefoneFornecedor) {
        this.telefoneFornecedor = telefoneFornecedor;
    }
}

