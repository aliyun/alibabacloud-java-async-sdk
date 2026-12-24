// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.fc20230330.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link CreateCustomDomainInput} extends {@link TeaModel}
 *
 * <p>CreateCustomDomainInput</p>
 */
public class CreateCustomDomainInput extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("authConfig")
    private AuthConfig authConfig;

    @com.aliyun.core.annotation.NameInMap("certConfig")
    private CertConfig certConfig;

    @com.aliyun.core.annotation.NameInMap("corsConfig")
    private CORSConfig corsConfig;

    @com.aliyun.core.annotation.NameInMap("domainName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 256, minLength = 1)
    private String domainName;

    @com.aliyun.core.annotation.NameInMap("isE2B")
    private Boolean isE2B;

    @com.aliyun.core.annotation.NameInMap("protocol")
    private String protocol;

    @com.aliyun.core.annotation.NameInMap("routeConfig")
    private RouteConfig routeConfig;

    @com.aliyun.core.annotation.NameInMap("tlsConfig")
    private TLSConfig tlsConfig;

    @com.aliyun.core.annotation.NameInMap("wafConfig")
    private WAFConfig wafConfig;

    private CreateCustomDomainInput(Builder builder) {
        this.authConfig = builder.authConfig;
        this.certConfig = builder.certConfig;
        this.corsConfig = builder.corsConfig;
        this.domainName = builder.domainName;
        this.isE2B = builder.isE2B;
        this.protocol = builder.protocol;
        this.routeConfig = builder.routeConfig;
        this.tlsConfig = builder.tlsConfig;
        this.wafConfig = builder.wafConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCustomDomainInput create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authConfig
     */
    public AuthConfig getAuthConfig() {
        return this.authConfig;
    }

    /**
     * @return certConfig
     */
    public CertConfig getCertConfig() {
        return this.certConfig;
    }

    /**
     * @return corsConfig
     */
    public CORSConfig getCorsConfig() {
        return this.corsConfig;
    }

    /**
     * @return domainName
     */
    public String getDomainName() {
        return this.domainName;
    }

    /**
     * @return isE2B
     */
    public Boolean getIsE2B() {
        return this.isE2B;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    /**
     * @return routeConfig
     */
    public RouteConfig getRouteConfig() {
        return this.routeConfig;
    }

    /**
     * @return tlsConfig
     */
    public TLSConfig getTlsConfig() {
        return this.tlsConfig;
    }

    /**
     * @return wafConfig
     */
    public WAFConfig getWafConfig() {
        return this.wafConfig;
    }

    public static final class Builder {
        private AuthConfig authConfig; 
        private CertConfig certConfig; 
        private CORSConfig corsConfig; 
        private String domainName; 
        private Boolean isE2B; 
        private String protocol; 
        private RouteConfig routeConfig; 
        private TLSConfig tlsConfig; 
        private WAFConfig wafConfig; 

        private Builder() {
        } 

        private Builder(CreateCustomDomainInput model) {
            this.authConfig = model.authConfig;
            this.certConfig = model.certConfig;
            this.corsConfig = model.corsConfig;
            this.domainName = model.domainName;
            this.isE2B = model.isE2B;
            this.protocol = model.protocol;
            this.routeConfig = model.routeConfig;
            this.tlsConfig = model.tlsConfig;
            this.wafConfig = model.wafConfig;
        } 

        /**
         * <p>The authentication configuration.</p>
         */
        public Builder authConfig(AuthConfig authConfig) {
            this.authConfig = authConfig;
            return this;
        }

        /**
         * <p>The HTTPS certificate information.</p>
         */
        public Builder certConfig(CertConfig certConfig) {
            this.certConfig = certConfig;
            return this;
        }

        /**
         * <p>The CORS configuration.</p>
         */
        public Builder corsConfig(CORSConfig corsConfig) {
            this.corsConfig = corsConfig;
            return this;
        }

        /**
         * <p>The domain name. Enter a custom domain name that has an ICP filing or has been transferred for ICP filing on Alibaba Cloud.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder domainName(String domainName) {
            this.domainName = domainName;
            return this;
        }

        /**
         * <p>Specifies whether the custom domain name is used for the E2B micro-sandbox.</p>
         */
        public Builder isE2B(Boolean isE2B) {
            this.isE2B = isE2B;
            return this;
        }

        /**
         * <p>The protocol types supported by the domain name. Valid values:</p>
         * <ul>
         * <li>HTTP: Supports only the HTTP protocol.</li>
         * <li>HTTPS: Supports only the HTTPS protocol.</li>
         * <li>HTTP,HTTPS: Supports both the HTTP and HTTPS protocols.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        public Builder protocol(String protocol) {
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>The route table that maps paths to functions when the custom domain name is accessed.</p>
         */
        public Builder routeConfig(RouteConfig routeConfig) {
            this.routeConfig = routeConfig;
            return this;
        }

        /**
         * <p>The TLS configuration information.</p>
         */
        public Builder tlsConfig(TLSConfig tlsConfig) {
            this.tlsConfig = tlsConfig;
            return this;
        }

        /**
         * <p>The Web Application Firewall (WAF) configuration information.</p>
         */
        public Builder wafConfig(WAFConfig wafConfig) {
            this.wafConfig = wafConfig;
            return this;
        }

        public CreateCustomDomainInput build() {
            return new CreateCustomDomainInput(this);
        } 

    } 

}
