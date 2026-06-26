package com.securelife.premium.config;

import com.hazelcast.config.Config;
import com.hazelcast.config.MapConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HazelcastConfig {
    @Bean
    public Config hazelcastConfig() {
        Config config = new Config();
        config.setClusterName("securelife-insurance-cluster");
        config.addMapConfig(new MapConfig("premium-rules-cache").setTimeToLiveSeconds(3600));
        return config;
    }
}
