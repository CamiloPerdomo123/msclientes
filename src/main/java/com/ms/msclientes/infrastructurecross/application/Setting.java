package com.ms.msclientes.infrastructurecross.application;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class Setting {

    @Value("${secretAccessKey}")
    private String secretAccessKey;

    @Value("${accessKeyId}")
    private String accessKeyId;

    @Value("${urlLocalSqs}")
    private String urlLocalSqs;

    @Value("${spring.cloud.aws.sqs.endpoint}")
    private String urlSqs;

}
