package FielSerrana;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.util.List;
import java.util.UUID;

public class ProdutoControllerUI extends AnchorPane {
    EstoqueControllerUI estoqueControllerUI = new EstoqueControllerUI();
    CarrinhoControll carrinhoControll = new CarrinhoControll();
    private BackClient client = new BackClient();
    @FXML
    private TextField campoNome;
    @FXML
    private TextField campoPreco;
    @FXML
    private TableView<ProdutoDTO> tabelaProdutos;
    @FXML
    private TableColumn<ProdutoDTO, UUID> id;
    @FXML
    private TableColumn<ProdutoDTO, String> nome;
    @FXML
    private TableColumn<ProdutoDTO, Double> preco;
    @FXML
    private TextField campoNomeEstoque;


    @FXML
    private void initialize() {
        // você pode chamar métodos dos outros controllers aqui
        carrinhoControll.inicializarCarrinho();
        estoqueControllerUI.initialize();
    }

    @FXML
    public void listarProdutos() {
        id.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().id()));
        nome.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().nome()));
        preco.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().preco()));

        try {
            List<ProdutoDTO> produtos = client.listaProdutos();
            tabelaProdutos.getItems().setAll(produtos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void adicionarProduto() {
        String nome = campoNome.getText();
        Double preco = Double.parseDouble(campoPreco.getText());
        CriaProdutoDTO criaProdutoDTO = new CriaProdutoDTO(nome, preco);
        client.addProduto(criaProdutoDTO);
    }

    @FXML
    public void removerProdutos() {
        ProdutoDTO produto = tabelaProdutos.getSelectionModel().getSelectedItem();
        deletaProduto delete = new deletaProduto(produto.nome());
        client.removerProduto(produto);
    }

    @FXML
    public void AtualizarProduto() {
        String nome = campoNome.getText();
        Double preco = Double.parseDouble(campoPreco.getText());
        CriaProdutoDTO criaProdutoDTO = new CriaProdutoDTO(nome, preco);
        client.atualizarProduto(criaProdutoDTO);
    }

    @FXML
    public void limparFormulario() {
        campoNome.clear();
        campoPreco.clear();
    }

    @FXML
    public void editarProdutos() {
        ProdutoDTO produto = tabelaProdutos.getSelectionModel().getSelectedItem();
        campoNome.setText(produto.nome());
        campoPreco.setText(Double.toString(produto.preco()));
    }



}

