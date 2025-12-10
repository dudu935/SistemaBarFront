package FielSerrana;


import FielSerrana.BackClient;
import FielSerrana.EstoqueDTO;
import FielSerrana.ProdutoCarrinhoDTO;
import javafx.beans.property.*;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;


import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.util.List;
import java.util.UUID;

public class CarrinhoControll extends AnchorPane {
    private BackClient client = new BackClient();
    @FXML
    private TextField campoNomeEstoque1;
    @FXML
    private TextField campoQuantidadeCarrinho;
    @FXML
    private TableView<ProdutoCarrinhoDTO> tabelaCarrinho;
    @FXML
    private TableColumn<ProdutoCarrinhoDTO, String> nome;
    @FXML
    private TableColumn<ProdutoCarrinhoDTO, Integer> quantidade;
    @FXML
    private TableColumn<ProdutoCarrinhoDTO, Double> preco;
    @FXML
    private TableColumn<ProdutoCarrinhoDTO, UUID> id;
    @FXML
    private TableView<EstoqueDTO> tabelaEstoque;
    @FXML
    private TableColumn<EstoqueDTO, String> nomeEstoque;
    @FXML
    private TableColumn<EstoqueDTO, Integer> quantidadeEstoque;

    @FXML
    public void listarCarrinho() {
        id.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().produto().id()));
        nome.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().produto().nome()));
        preco.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().produto().preco()).asObject());
        quantidade.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().quantidade()).asObject());


        try {
            List<ProdutoCarrinhoDTO> produtos = client.listaCarrinho();
            tabelaCarrinho.getItems().setAll(produtos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void adicionarCarriinho() {
        String nome = campoNomeEstoque1.getText();
        EstoqueDTO produtoEncontrado = null;
        Integer quantidade = Integer.parseInt(campoQuantidadeCarrinho.getText());
        for (EstoqueDTO carrin : tabelaEstoque.getItems()) {
            carrin.produto().nome().equals(nome);
            produtoEncontrado = carrin;
            break;
        }
        ProdutoCarrinhoDTO produtoCarrinhoDTO = new ProdutoCarrinhoDTO(produtoEncontrado.produto(), quantidade);
        client.addProduto(produtoCarrinhoDTO);
    }

    @FXML
    public void removerCarrinho() {
        String nome = campoNomeEstoque1.getText();
        EstoqueDTO produtoEncontrado = null;
        Integer quantidade = Integer.parseInt(campoQuantidadeCarrinho.getText());
        for (EstoqueDTO carrin : tabelaEstoque.getItems()) {
            carrin.produto().nome().equals(nome);
            produtoEncontrado = carrin;
            break;
        }
        ProdutoCarrinhoDTO produtoCarrinhoDTO = new ProdutoCarrinhoDTO(produtoEncontrado.produto(), quantidade);
        client.removerCarrinho(produtoCarrinhoDTO);
    }

    @FXML
    public void editarCarrinho() {
        ProdutoCarrinhoDTO produto = tabelaCarrinho.getSelectionModel().getSelectedItem();
        campoNomeEstoque1.setText(produto.produto().nome());
        campoQuantidadeCarrinho.setText(Integer.toString(produto.quantidade()));
    }

    @FXML
    public void AtualizarCarrinho() {
        String nome = campoNomeEstoque1.getText();
        ProdutoCarrinhoDTO produtoEncontrado = null;
        Integer quantidade = Integer.parseInt(campoQuantidadeCarrinho.getText());
        for (ProdutoCarrinhoDTO carrin : tabelaCarrinho.getItems()) {
            carrin.produto().nome().equals(nome);
            produtoEncontrado = carrin;
            break;
        }
        ProdutoCarrinhoDTO produtoCarrinhoDTO = new ProdutoCarrinhoDTO(produtoEncontrado.produto(), quantidade);
        client.atualizarCarrinho(produtoCarrinhoDTO);
    }

    @FXML
    public void limparFormulario() {
        campoNomeEstoque1.clear();
        campoQuantidadeCarrinho.clear();
    }

    @FXML
    public void adicionarCarrinhoFormulario() {
        String nome = tabelaEstoque.getSelectionModel().getSelectedItem().produto().nome();
        campoNomeEstoque1.setText(nome);

    }

    @FXML
    public void listarEstoque() {
        nomeEstoque.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().produto().nome()));
        quantidadeEstoque.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().quantidade()));

        try {
            List<EstoqueDTO> produtos = client.listarEstoques();
            tabelaEstoque.getItems().setAll(produtos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void comprar() {
        client.comprar();
    }

    public void inicializarCarrinho() {
    }
}

