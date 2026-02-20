package com.ms.msclientes.infrastructurecross.metricas;

import com.ms.msclientes.infrastructurecross.application.Setting;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

import java.net.URI;

@Configuration
public class SqsAwsConfig {

    private final Setting setting;

    public SqsAwsConfig(Setting setting) {
        this.setting = setting;
    }

    @Bean
    public SqsAsyncClient sqsAsyncClient() {
        return SqsAsyncClient.builder()
                .endpointOverride(URI.create(setting.getUrlSqs()))
                .region(Region.US_EAST_1)
                .credentialsProvider(
                        StaticCredentialsProvider.create(
                                AwsBasicCredentials.create(setting.getSecretAccessKey(), setting.getAccessKeyId())
                        )
                )
                .build();
    }
}
