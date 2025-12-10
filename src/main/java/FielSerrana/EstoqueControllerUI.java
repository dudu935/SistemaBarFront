package FielSerrana;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.util.List;
import java.util.UUID;

public class EstoqueControllerUI extends AnchorPane {

        private BackClient client = new BackClient();
        @FXML
        private TextField campoNomeEstoque;
        @FXML
        private TextField campoQuantidade;
        @FXML
        private TableView<EstoqueDTO> tabelaEstoque;
        @FXML
        private TableColumn<EstoqueDTO, String> nome;
        @FXML
        private TableColumn<EstoqueDTO, Integer> quantidade;
        @FXML
        private TableView<ProdutoDTO> tabelaProduto;
        @FXML
        private TableColumn<ProdutoDTO, UUID> id;
        @FXML
        private TableColumn<ProdutoDTO, String> nomeProduto;
        @FXML
        private TableColumn<ProdutoDTO, Double> preco;
        @FXML
        private TextField campoNomeEstoque1;

        @FXML
        public void initialize() {}


        @FXML
        public void listarEstoque() {
            nome.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().produto().nome()));
            quantidade.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().quantidade()).asObject());

            try {
                List<EstoqueDTO> produtos = client.listarEstoques();
                tabelaEstoque.getItems().setAll(produtos);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        @FXML
        public void adicionarEstoque() {
            String nome = campoNomeEstoque.getText();
            ProdutoDTO produtoEncontrado = null;
            Integer quantidade = Integer.parseInt(campoQuantidade.getText());
            for (ProdutoDTO produto : tabelaProduto.getItems()) {
                produto.nome().equals(nome);
                produtoEncontrado = produto;
                break;
            }
            EstoqueDTO estoque = new EstoqueDTO(produtoEncontrado, quantidade);
            client.addEstoque(estoque);
        }

        @FXML
        public void removerEstoque() {
            String nome = campoNomeEstoque.getText();
            EstoqueDTO produtoEncontrado = null;
            Integer quantidade = Integer.parseInt(campoQuantidade.getText());
            for (EstoqueDTO carrin : tabelaEstoque.getItems()) {
                carrin.produto().nome().equals(nome);
                produtoEncontrado = carrin;
                break;
            }
            EstoqueDTO estoqueDTO = new EstoqueDTO(produtoEncontrado.produto(), quantidade);
            client.removerEstoque(estoqueDTO);
        }

        @FXML
        public void AtualizarEstoque() {
            String nome = campoNomeEstoque.getText();
            EstoqueDTO produtoEncontrado = null;
            Integer quantidade = Integer.parseInt(campoQuantidade.getText());
            for (EstoqueDTO carrin : tabelaEstoque.getItems()) {
                carrin.produto().nome().equals(nome);
                produtoEncontrado = carrin;
                break;
            }
            EstoqueDTO estoqueDTO = new EstoqueDTO(produtoEncontrado.produto(), quantidade);
            client.atualizarEstoque(estoqueDTO);
        }

        @FXML
        public void limparFormulario() {
            campoNomeEstoque.clear();
            campoQuantidade.clear();
        }

        @FXML
        public void editarEstoque() {
            EstoqueDTO produto = tabelaEstoque.getSelectionModel().getSelectedItem();
            campoNomeEstoque.setText(produto.produto().nome());
            campoQuantidade.setText(Double.toString(produto.quantidade()));
        }

    @FXML
    public void listarProdutos() {
        id.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().id()));
        nomeProduto.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().nome()));
        preco.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().preco()));

        try {
            List<ProdutoDTO> produtos = client.listaProdutos();
            tabelaProduto.getItems().setAll(produtos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

        @FXML
        public void adicionarEstoqueFormulario() {
        ProdutoDTO produto = tabelaProduto.getSelectionModel().getSelectedItem();
        campoNomeEstoque.setText(produto.nome());
        }



}

