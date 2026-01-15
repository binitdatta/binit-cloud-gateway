package com.manh.gateway.config.tenant;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "manh.security.admin")
@Getter
@Setter
public class ManhSecurityAdminProperties {
    private Map<String, String> username;
    private Map<String, String> password;
}

