package com.kasir_zoom_sport.manajemen_api_zoom_sport.config;

import com.midtrans.Config;
import com.midtrans.service.MidtransCoreApi;
import com.midtrans.service.MidtransSnapApi;
import com.midtrans.service.impl.MidtransCoreApiImpl;
import com.midtrans.service.impl.MidtransSnapApiImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MidtransConfig {

    @Value("${midtrans.server.key}")
    private String serverKey;

    @Value("${midtrans.client.key}")
    private String clientKey;

    @Value("${midtrans.is.production}")
    private boolean isProduction;

    @Bean
    public Config midtransConfigObject() {
        return new Config(serverKey, clientKey, isProduction);
    }

    @Bean
    public MidtransCoreApi midtransCoreApi(Config config) {
        return new MidtransCoreApiImpl(config);
    }

    @Bean
    public MidtransSnapApi midtransSnapApi(Config config) {
        return new MidtransSnapApiImpl(config);
    }
    
}