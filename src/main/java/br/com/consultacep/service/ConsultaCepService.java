package br.com.consultacep.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import br.com.consultacep.model.EnderecoModel;
import reactor.core.publisher.Mono;

@Service
public class ConsultaCepService {
	
	private final WebClient webClientCep;
	
	public ConsultaCepService(WebClient.Builder builder) {
        this.webClientCep = builder.baseUrl("https://viacep.com.br/ws/").build();
    }
	
	public EnderecoModel ConsultarCep(String cep) {
		
		String url = "https://viacep.com.br/ws/";
		Mono<EnderecoModel> monoEndereco = this.webClientCep
				.get()
				.uri(url + cep +"/json")
				.retrieve()
				.onStatus(status -> status.is4xxClientError(),
			            response -> Mono.error(new RuntimeException("CEP inválido ou não encontrado")))
			    .onStatus(status -> status.is5xxServerError(),
			            response -> Mono.error(new RuntimeException("Erro no servidor ViaCEP")))
				.bodyToMono(EnderecoModel.class);
		EnderecoModel enderecoModel = new EnderecoModel();
		
		enderecoModel = monoEndereco.block();
		
		return enderecoModel;
	}
}
