package com.produtos.atividadeProdutos.controller;

import com.produtos.atividadeProdutos.model.Produto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutosController {

    private final List<Produto> produtos = new ArrayList<>();
    private Long proximoId = 1L;

    @GetMapping("/listar")
    public List<Produto> listarProdutos(){
        for(Produto p : produtos){
            System.out.println("Id: " + p.getId());
            System.out.println("Nome: " + p.getNome());
            System.out.println("Categoria: " + p.getCategoria());
            System.out.println("Valor: " + p.getValor());
        }
        return produtos;
    }

    @GetMapping("/{id}")
    public Produto procurarPorId(@PathVariable long id){
        for(Produto p : produtos) {
            if(id == p.getId()){
                return p;
            }
        }return null;
    }


    @PostMapping("/cadastrar")
    public void cadastrarProdutos(){
        produtos.add(new Produto(
                proximoId++,
                "Notebook",
                "Tecnologia",
                4500
        ));
        produtos.add(new Produto(
                proximoId++,
                "Mouse",
                "Tecnologia",
                1500
        ));
        produtos.add(new Produto(
                proximoId++,
                "Monitor",
                "Tecnologia",
                8000
        ));
    }

    @PutMapping("/modificar/{id}")
    public Produto modificarProduto(@PathVariable long id){

        for(Produto p : produtos) {
            if(id == p.getId()) {
                p.setNome("Novo nome");
                p.setCategoria("Nova categoria");
                p.setValor(1500);
                return p;
            }
        }return null;
    }

    @PatchMapping("/modificarParcialmente/{id}")
    public Produto modificarParcialmente(@PathVariable long id){

        for(Produto p : produtos) {
            if(id == p.getId()) {
                p.setNome("Objeto modificado parcialmente");
                return p;
            }
        }return null;
    }

    @DeleteMapping("/deletar/{id}")
    public Produto deletar(@PathVariable long id){
        for(Produto p : produtos) {
            if(id == p.getId()) {
                produtos.remove(p);
                return p;
            }
        }return null;
    }



}
