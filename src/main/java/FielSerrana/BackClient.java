package FielSerrana;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;


public class BackClient {
    private HttpClient client;
    private Gson json;
    private String baseUrl = "http://localhost:8080/";

    public BackClient() {
        this.client = HttpClient.newHttpClient();
        this.json =  new GsonBuilder().setPrettyPrinting().create();
    }
    
    public List<ProdutoDTO> listaProdutos() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "produtos"))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Type listType = new TypeToken<List<ProdutoDTO>>() {}.getType();
            List<ProdutoDTO> produtos = json.fromJson(response.body(), listType);
            System.out.println(produtos.toString());
            return produtos;

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    public ProdutoDTO addProduto(CriaProdutoDTO criaProduto) {
        String produtoJson = this.json.toJson(criaProduto);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"produtos"))
                .headers("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(produtoJson))
                .build();

        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return json.fromJson(response.body(), ProdutoDTO.class);
    }

    public void atualizarProduto(CriaProdutoDTO criaProduto) {
        String produtoJson = this.json.toJson(criaProduto);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"produtos"))
                .headers("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(produtoJson))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void removerProduto(ProdutoDTO produto) {
        String deleteJson = json.toJson(produto);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"produtos"))
                .headers("Content-Type", "application/json")
                .method("DELETE", HttpRequest.BodyPublishers.ofString(deleteJson))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<EstoqueDTO> listarEstoques() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "estoque"))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Type listType = new TypeToken<List<EstoqueDTO>>() {}.getType();
            List<EstoqueDTO> estoque = json.fromJson(response.body(), listType);
            System.out.println(estoque.toString());
            return estoque;

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public EstoqueDTO addEstoque(EstoqueDTO estoqueDTO) {
        String produtoJson = this.json.toJson(estoqueDTO);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"estoque"))
                .headers("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(produtoJson))
                .build();

        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return json.fromJson(response.body(), EstoqueDTO.class);
    }

    public void removerEstoque(EstoqueDTO estoqueDTO) {
        String deleteJson = json.toJson(estoqueDTO);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "estoque"))
                .headers("Content-Type", "application/json")
                .method("DELETE", HttpRequest.BodyPublishers.ofString(deleteJson))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizarEstoque(EstoqueDTO estoqueDTO) {
        String produtoJson = this.json.toJson(estoqueDTO);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"estoque"))
                .headers("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(produtoJson))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void removerCarrinho(ProdutoCarrinhoDTO produtoCarrinhoDTO) {
        String deleteJson = json.toJson(produtoCarrinhoDTO);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "carrinho"))
                .headers("Content-Type", "application/json")
                .method("DELETE", HttpRequest.BodyPublishers.ofString(deleteJson))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public List<ProdutoCarrinhoDTO> listaCarrinho() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "carrinho"))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            Type listType = new TypeToken<List<ProdutoCarrinhoDTO>>() {}.getType();
            List<ProdutoCarrinhoDTO> produtos = json.fromJson(response.body(), listType);
            System.out.println(produtos.toString());
            return produtos;

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    public ProdutoDTO addProduto(ProdutoCarrinhoDTO produtoCarrinhoDTO) {
        String produtoJson = this.json.toJson(produtoCarrinhoDTO);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"carrinho"))
                .headers("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(produtoJson))
                .build();

        HttpResponse<String> response = null;
        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return json.fromJson(response.body(), ProdutoDTO.class);
    }

    public void atualizarCarrinho(ProdutoCarrinhoDTO produtoCarrinhoDTO) {
        String produtoJson = this.json.toJson(produtoCarrinhoDTO);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"carrinho"))
                .headers("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(produtoJson))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void comprar() {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl+"carrinho/compra"))
                .headers("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);}
    }

}


