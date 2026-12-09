// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mse20190531.models;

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
 * {@link AddGatewayDomainRequest} extends {@link RequestModel}
 *
 * <p>AddGatewayDomainRequest</p>
 */
public class AddGatewayDomainRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcceptLanguage")
    private String acceptLanguage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CaCertIdentifier")
    private String caCertIdentifier;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CertIdentifier")
    private String certIdentifier;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayUniqueId")
    private String gatewayUniqueId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Http2")
    private String http2;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MtlsEnabled")
    private Boolean mtlsEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MustHttps")
    private Boolean mustHttps;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Protocol")
    private String protocol;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsCipherSuitesConfigJSON")
    private TlsCipherSuitesConfigJSON tlsCipherSuitesConfigJSON;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsMax")
    private String tlsMax;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsMin")
    private String tlsMin;

    private AddGatewayDomainRequest(Builder builder) {
        super(builder);
        this.acceptLanguage = builder.acceptLanguage;
        this.caCertIdentifier = builder.caCertIdentifier;
        this.certIdentifier = builder.certIdentifier;
        this.gatewayUniqueId = builder.gatewayUniqueId;
        this.http2 = builder.http2;
        this.mtlsEnabled = builder.mtlsEnabled;
        this.mustHttps = builder.mustHttps;
        this.name = builder.name;
        this.protocol = builder.protocol;
        this.tlsCipherSuitesConfigJSON = builder.tlsCipherSuitesConfigJSON;
        this.tlsMax = builder.tlsMax;
        this.tlsMin = builder.tlsMin;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddGatewayDomainRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acceptLanguage
     */
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    /**
     * @return caCertIdentifier
     */
    public String getCaCertIdentifier() {
        return this.caCertIdentifier;
    }

    /**
     * @return certIdentifier
     */
    public String getCertIdentifier() {
        return this.certIdentifier;
    }

    /**
     * @return gatewayUniqueId
     */
    public String getGatewayUniqueId() {
        return this.gatewayUniqueId;
    }

    /**
     * @return http2
     */
    public String getHttp2() {
        return this.http2;
    }

    /**
     * @return mtlsEnabled
     */
    public Boolean getMtlsEnabled() {
        return this.mtlsEnabled;
    }

    /**
     * @return mustHttps
     */
    public Boolean getMustHttps() {
        return this.mustHttps;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    /**
     * @return tlsCipherSuitesConfigJSON
     */
    public TlsCipherSuitesConfigJSON getTlsCipherSuitesConfigJSON() {
        return this.tlsCipherSuitesConfigJSON;
    }

    /**
     * @return tlsMax
     */
    public String getTlsMax() {
        return this.tlsMax;
    }

    /**
     * @return tlsMin
     */
    public String getTlsMin() {
        return this.tlsMin;
    }

    public static final class Builder extends Request.Builder<AddGatewayDomainRequest, Builder> {
        private String acceptLanguage; 
        private String caCertIdentifier; 
        private String certIdentifier; 
        private String gatewayUniqueId; 
        private String http2; 
        private Boolean mtlsEnabled; 
        private Boolean mustHttps; 
        private String name; 
        private String protocol; 
        private TlsCipherSuitesConfigJSON tlsCipherSuitesConfigJSON; 
        private String tlsMax; 
        private String tlsMin; 

        private Builder() {
            super();
        } 

        private Builder(AddGatewayDomainRequest request) {
            super(request);
            this.acceptLanguage = request.acceptLanguage;
            this.caCertIdentifier = request.caCertIdentifier;
            this.certIdentifier = request.certIdentifier;
            this.gatewayUniqueId = request.gatewayUniqueId;
            this.http2 = request.http2;
            this.mtlsEnabled = request.mtlsEnabled;
            this.mustHttps = request.mustHttps;
            this.name = request.name;
            this.protocol = request.protocol;
            this.tlsCipherSuitesConfigJSON = request.tlsCipherSuitesConfigJSON;
            this.tlsMax = request.tlsMax;
            this.tlsMin = request.tlsMin;
        } 

        /**
         * <p>The language of the response. Valid values:</p>
         * <ul>
         * <li>zh: Chinese.</li>
         * <li>en: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder acceptLanguage(String acceptLanguage) {
            this.putQueryParameter("AcceptLanguage", acceptLanguage);
            this.acceptLanguage = acceptLanguage;
            return this;
        }

        /**
         * <p>The content of the CA certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>-----BEGIN CERTIFICATE-----
         * MIIDSzCCAjOgAwIBAgIUAngAo2mZE3uw2TFdzajHtkDaUqkwDQYJKoZIhvcNAQEL
         * BQAwNTEhMB8GA1UEAwwYRXhhbXBsZSBEb2N1bWVudGF0aW9uIENBMRAwDgYDVQQK
         * DAdFeGFtcGxlMB4XDTI2MTEwOTEwNDMwMFoXDTM2MTEwNjEwNDMwMFowNTEhMB8G
         * A1UEAwwYRXhhbXBsZSBEb2N1bWVudGF0aW9uIENBMRAwDgYDVQQKDAdFeGFtcGxl
         * MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA6QboIT4iLGkDjP2zqrQH
         * KlN05Xp3z/XN49XblFonqp3gnc25pPo+E/lwyNUcO3f8mqOd1lOQuPng+1ObmOsA
         * t1OhrpW/oW+OuFs0sWd154uV9Vuc+YaOX9Mho+Qr8Z2jH8Pycgz5reYQiDRCWtz3
         * L+f2MUM5kGfYQq3BVvvi1qggl5eP7wWSvyTEq46SJy8uCmCUsdVmXVlJnmS8sW5J
         * brQtzbQez8Of1xa9qZnjbeC7B8XRJkTcmnK0E/ldUMdxAEeq9wHgRuaQyIuFzGqP
         * md4BRfIrDhwbtI/vTFhIw1zfjo18nw8A4dAEHVbaRtI+ibSOxJSzZBjNy4qmjchI
         * JQIDAQABo1MwUTAdBgNVHQ4EFgQULK2QNZfuVGESi84fz1yr8g0kZEkwHwYDVR0j
         * BBgwFoAULK2QNZfuVGESi84fz1yr8g0kZEkwDwYDVR0TAQH/BAUwAwEB/zANBgkq
         * hkiG9w0BAQsFAAOCAQEAnht5RsasmZiOeknLWB+/T5uzLNOpy9n3E7Axj3dV/bp0
         * eG7tLeGgyFwIYZ17Hl9cpLOYuHBshG7TQUP2c+Ji3LWWY8IwGKgf8rNMWVMMNROm
         * 5IVfJc8wpAt2yY9brtZgxRX1xVVj+/GE9weXcswK4wJo0iXVQLqh6whq8g9NB2QO
         * sbJtEdXGdHnyZlhodox4ActdIKlQcfa3wagup/1uCU4Zrv1b2T7nep98nJGg2Tza
         * xGD1IVb97Zs9Z3yhzZBWYgsvk3BEf//MUPKd2gPSvETSIHBQH2kRKbIrBvCZxP1C
         * cPbbKj9sMRMi0u7g2eRkljl7Pqv2TqKU5UqVh4zWVQ==
         * -----END CERTIFICATE-----</p>
         */
        public Builder caCertIdentifier(String caCertIdentifier) {
            this.putQueryParameter("CaCertIdentifier", caCertIdentifier);
            this.caCertIdentifier = caCertIdentifier;
            return this;
        }

        /**
         * <p>The certificate ID.</p>
         * 
         * <strong>example:</strong>
         * <p>6828169-cn-hangzhou</p>
         */
        public Builder certIdentifier(String certIdentifier) {
            this.putQueryParameter("CertIdentifier", certIdentifier);
            this.certIdentifier = certIdentifier;
            return this;
        }

        /**
         * <p>The unique ID of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-86575c0bc9f04ecfbacb92b8e392****</p>
         */
        public Builder gatewayUniqueId(String gatewayUniqueId) {
            this.putQueryParameter("GatewayUniqueId", gatewayUniqueId);
            this.gatewayUniqueId = gatewayUniqueId;
            return this;
        }

        /**
         * <p>Specifies whether to enable <code>Http2</code>. Valid values:</p>
         * <ul>
         * <li><code>open</code>: enables <code>Http2</code>.</li>
         * <li><code>close</code>: disables <code>Http2</code>.</li>
         * <li><code>globalConfig</code>: uses the global configuration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>close</p>
         */
        public Builder http2(String http2) {
            this.putQueryParameter("Http2", http2);
            this.http2 = http2;
            return this;
        }

        /**
         * <p>Specifies whether to enable mTLS.</p>
         */
        public Builder mtlsEnabled(Boolean mtlsEnabled) {
            this.putQueryParameter("MtlsEnabled", mtlsEnabled);
            this.mtlsEnabled = mtlsEnabled;
            return this;
        }

        /**
         * <p>Specifies whether to enable HTTPS.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder mustHttps(Boolean mustHttps) {
            this.putQueryParameter("MustHttps", mustHttps);
            this.mustHttps = mustHttps;
            return this;
        }

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>test.com</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The protocol type. Valid values:</p>
         * <ul>
         * <li><code>HTTP</code></li>
         * <li><code>HTTPS</code></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        public Builder protocol(String protocol) {
            this.putQueryParameter("Protocol", protocol);
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>The TLS cipher suite configuration.</p>
         */
        public Builder tlsCipherSuitesConfigJSON(TlsCipherSuitesConfigJSON tlsCipherSuitesConfigJSON) {
            String tlsCipherSuitesConfigJSONShrink = shrink(tlsCipherSuitesConfigJSON, "TlsCipherSuitesConfigJSON", "json");
            this.putQueryParameter("TlsCipherSuitesConfigJSON", tlsCipherSuitesConfigJSONShrink);
            this.tlsCipherSuitesConfigJSON = tlsCipherSuitesConfigJSON;
            return this;
        }

        /**
         * <p>The maximum TLS version.</p>
         * 
         * <strong>example:</strong>
         * <p>TLS 1.3</p>
         */
        public Builder tlsMax(String tlsMax) {
            this.putQueryParameter("TlsMax", tlsMax);
            this.tlsMax = tlsMax;
            return this;
        }

        /**
         * <p>The minimum TLS version.</p>
         * 
         * <strong>example:</strong>
         * <p>TLS 1.0</p>
         */
        public Builder tlsMin(String tlsMin) {
            this.putQueryParameter("TlsMin", tlsMin);
            this.tlsMin = tlsMin;
            return this;
        }

        @Override
        public AddGatewayDomainRequest build() {
            return new AddGatewayDomainRequest(this);
        } 

    } 

    /**
     * 
     * {@link AddGatewayDomainRequest} extends {@link TeaModel}
     *
     * <p>AddGatewayDomainRequest</p>
     */
    public static class TlsCipherSuitesConfigJSON extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConfigType")
        private String configType;

        @com.aliyun.core.annotation.NameInMap("TlsCipherSuites")
        private java.util.List<String> tlsCipherSuites;

        private TlsCipherSuitesConfigJSON(Builder builder) {
            this.configType = builder.configType;
            this.tlsCipherSuites = builder.tlsCipherSuites;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsCipherSuitesConfigJSON create() {
            return builder().build();
        }

        /**
         * @return configType
         */
        public String getConfigType() {
            return this.configType;
        }

        /**
         * @return tlsCipherSuites
         */
        public java.util.List<String> getTlsCipherSuites() {
            return this.tlsCipherSuites;
        }

        public static final class Builder {
            private String configType; 
            private java.util.List<String> tlsCipherSuites; 

            private Builder() {
            } 

            private Builder(TlsCipherSuitesConfigJSON model) {
                this.configType = model.configType;
                this.tlsCipherSuites = model.tlsCipherSuites;
            } 

            /**
             * <p>The cipher suite configuration type.</p>
             * 
             * <strong>example:</strong>
             * <p>DEFAULT</p>
             */
            public Builder configType(String configType) {
                this.configType = configType;
                return this;
            }

            /**
             * <p>The list of cipher suite names.</p>
             */
            public Builder tlsCipherSuites(java.util.List<String> tlsCipherSuites) {
                this.tlsCipherSuites = tlsCipherSuites;
                return this;
            }

            public TlsCipherSuitesConfigJSON build() {
                return new TlsCipherSuitesConfigJSON(this);
            } 

        } 

    }
}
