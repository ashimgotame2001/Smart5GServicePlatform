package com.service.shared.client;

import com.service.shared.dto.NokiaNacMetadataDTO;
import reactor.core.publisher.Mono;


public interface NokiaNacMetadataClient {

    Mono<NokiaNacMetadataDTO> getOpenIdConfiguration();


    Mono<String> getSecurityTxt();


    Mono<NokiaNacMetadataDTO> getOAuthAuthorizationServer();
}
