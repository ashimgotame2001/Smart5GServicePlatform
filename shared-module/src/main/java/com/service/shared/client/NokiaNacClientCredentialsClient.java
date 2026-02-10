package com.service.shared.client;

import com.service.shared.dto.NokiaNacClientCredentialsDTO;
import reactor.core.publisher.Mono;


public interface NokiaNacClientCredentialsClient {


    Mono<NokiaNacClientCredentialsDTO> getClientCredentials();
}
