package com.mjoys.workshop.core.config;

import com.alibaba.druid.filter.config.ConfigTools;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.util.Strings;
import org.redisson.Redisson;
import org.redisson.client.codec.StringCodec;
import org.redisson.codec.JsonJacksonCodec;
import org.redisson.config.ClusterServersConfig;
import org.redisson.config.Config;
import org.redisson.config.SentinelServersConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties;
import org.springframework.context.annotation.Bean;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@SpringBootConfiguration
public class RedissonConfig {
    @Autowired
    private RedisProperties redisProperties;

    @Value("${spring.redis.mode:}")
    private String redis_mode;

    @Value("${spring.redis.decrypt.key:}")
    private String redisDecryptkey;

    @Autowired
    private ObjectMapper mapper;

    @Bean
    public Redisson redisson() throws Exception {
        String redisPassword1 = redisProperties.getPassword();
        if(Strings.isNotBlank(redisDecryptkey)){
            redisPassword1 = ConfigTools.decrypt(redisDecryptkey, redisProperties.getPassword());
        }


        Config config = new Config();
        if("sentinel".equals(redis_mode)){
            String sentinelPassword1 = null;
            if(Strings.isNotBlank(redisProperties.getSentinel().getPassword())){
                if(Strings.isNotBlank(redisDecryptkey)){
                    sentinelPassword1 = ConfigTools.decrypt(redisDecryptkey, redisProperties.getSentinel().getPassword());
                }else {
                    sentinelPassword1 = redisProperties.getSentinel().getPassword();;
                }
            }

            List<String> sentinelNodeList = new ArrayList<>();
            for (String s : redisProperties.getSentinel().getNodes()) {
                sentinelNodeList.add("redis://" + s);
            }
            SentinelServersConfig sentinelServersConfig = config.useSentinelServers().setMasterName(redisProperties.getSentinel().getMaster())
                    .addSentinelAddress(sentinelNodeList.toArray(new String[0]));
            sentinelServersConfig.setPassword(redisPassword1);
            sentinelServersConfig.setSentinelPassword(sentinelPassword1);
        }else if("cluster".equals(redis_mode)){
            //redisson版本是3.5，集群的ip前面要加上“redis://”，不然会报错，3.2版本可不加
            List<String> clusterNodes = new ArrayList<>();
            for (String s : redisProperties.getCluster().getNodes()) {
                clusterNodes.add("redis://" + s);
            }
            ClusterServersConfig clusterServersConfig = config.useClusterServers()
                    .addNodeAddress(clusterNodes.toArray(new String[0]));
            clusterServersConfig.setPassword(redisPassword1);
        }else {
            //默认单节点
            config.useSingleServer().setAddress("redis://" + redisProperties.getHost() + ":" + redisProperties.getPort()).setPassword(redisPassword1);
        }

        //指定序列化方式防止升级导致日期格式不匹配的错误
//        config.setCodec(new StringCodec(StandardCharsets.UTF_8));
        // 使用自定义的Jackson配置
        config.setCodec(new JsonJacksonCodec(mapper));
        return (Redisson) Redisson.create(config);
    }

}
