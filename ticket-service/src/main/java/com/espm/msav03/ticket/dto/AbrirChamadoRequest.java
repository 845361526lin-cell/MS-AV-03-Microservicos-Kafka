package com.espm.msav03.ticket.dto;
import com.espm.msav03.ticket.model.Categoria;
import jakarta.validation.constraints.*;
public class AbrirChamadoRequest {
 @NotBlank private String nomeCliente;
 @NotBlank @Email private String email;
 @NotBlank private String telefone;
 @NotNull private Categoria categoria;
 @NotBlank @Size(max=1000) private String descricao;
 public String getNomeCliente(){return nomeCliente;} public void setNomeCliente(String v){nomeCliente=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getTelefone(){return telefone;} public void setTelefone(String v){telefone=v;}
 public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria v){categoria=v;}
 public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
}
