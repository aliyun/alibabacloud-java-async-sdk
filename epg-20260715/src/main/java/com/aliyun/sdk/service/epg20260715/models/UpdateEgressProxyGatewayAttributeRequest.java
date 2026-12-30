// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.epg20260715.models;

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
 * {@link UpdateEgressProxyGatewayAttributeRequest} extends {@link RequestModel}
 *
 * <p>UpdateEgressProxyGatewayAttributeRequest</p>
 */
public class UpdateEgressProxyGatewayAttributeRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AddListenerProperties")
    private java.util.List<AddListenerProperties> addListenerProperties;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DefaultEgressProxyIpPoolId")
    private String defaultEgressProxyIpPoolId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyGatewayId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String egressProxyGatewayId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyGatewayName")
    private String egressProxyGatewayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RemoveListenerProperties")
    private java.util.List<RemoveListenerProperties> removeListenerProperties;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TlsInterceptProperties")
    private TlsInterceptProperties tlsInterceptProperties;

    private UpdateEgressProxyGatewayAttributeRequest(Builder builder) {
        super(builder);
        this.addListenerProperties = builder.addListenerProperties;
        this.clientToken = builder.clientToken;
        this.defaultEgressProxyIpPoolId = builder.defaultEgressProxyIpPoolId;
        this.description = builder.description;
        this.dryRun = builder.dryRun;
        this.egressProxyGatewayId = builder.egressProxyGatewayId;
        this.egressProxyGatewayName = builder.egressProxyGatewayName;
        this.removeListenerProperties = builder.removeListenerProperties;
        this.tlsInterceptProperties = builder.tlsInterceptProperties;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateEgressProxyGatewayAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addListenerProperties
     */
    public java.util.List<AddListenerProperties> getAddListenerProperties() {
        return this.addListenerProperties;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return defaultEgressProxyIpPoolId
     */
    public String getDefaultEgressProxyIpPoolId() {
        return this.defaultEgressProxyIpPoolId;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return egressProxyGatewayId
     */
    public String getEgressProxyGatewayId() {
        return this.egressProxyGatewayId;
    }

    /**
     * @return egressProxyGatewayName
     */
    public String getEgressProxyGatewayName() {
        return this.egressProxyGatewayName;
    }

    /**
     * @return removeListenerProperties
     */
    public java.util.List<RemoveListenerProperties> getRemoveListenerProperties() {
        return this.removeListenerProperties;
    }

    /**
     * @return tlsInterceptProperties
     */
    public TlsInterceptProperties getTlsInterceptProperties() {
        return this.tlsInterceptProperties;
    }

    public static final class Builder extends Request.Builder<UpdateEgressProxyGatewayAttributeRequest, Builder> {
        private java.util.List<AddListenerProperties> addListenerProperties; 
        private String clientToken; 
        private String defaultEgressProxyIpPoolId; 
        private String description; 
        private Boolean dryRun; 
        private String egressProxyGatewayId; 
        private String egressProxyGatewayName; 
        private java.util.List<RemoveListenerProperties> removeListenerProperties; 
        private TlsInterceptProperties tlsInterceptProperties; 

        private Builder() {
            super();
        } 

        private Builder(UpdateEgressProxyGatewayAttributeRequest request) {
            super(request);
            this.addListenerProperties = request.addListenerProperties;
            this.clientToken = request.clientToken;
            this.defaultEgressProxyIpPoolId = request.defaultEgressProxyIpPoolId;
            this.description = request.description;
            this.dryRun = request.dryRun;
            this.egressProxyGatewayId = request.egressProxyGatewayId;
            this.egressProxyGatewayName = request.egressProxyGatewayName;
            this.removeListenerProperties = request.removeListenerProperties;
            this.tlsInterceptProperties = request.tlsInterceptProperties;
        } 

        /**
         * <p>The listeners to add.</p>
         * <p>Listeners in the same gateway instance cannot use the same port.</p>
         */
        public Builder addListenerProperties(java.util.List<AddListenerProperties> addListenerProperties) {
            this.putBodyParameter("AddListenerProperties", addListenerProperties);
            this.addListenerProperties = addListenerProperties;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The client token can contain only ASCII characters.</p>
         * <blockquote>
         * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the client token. The RequestId of each API request is unique.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The ID of the default egress IP pool.</p>
         * 
         * <strong>example:</strong>
         * <p>eppool-gw80d96a96ca0b00****</p>
         */
        public Builder defaultEgressProxyIpPoolId(String defaultEgressProxyIpPoolId) {
            this.putBodyParameter("DefaultEgressProxyIpPoolId", defaultEgressProxyIpPoolId);
            this.defaultEgressProxyIpPoolId = defaultEgressProxyIpPoolId;
            return this;
        }

        /**
         * <p>The description of the egress proxy gateway instance.</p>
         * <p>The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: performs a dry run without updating the gateway information. The system checks whether required parameters are specified, the request format is valid, and service limits are met. If the request fails the dry run, an error message is returned. If the request passes the dry run, the DryRunOperation error code is returned.</p>
         * </li>
         * <li><p><strong>false</strong> (default): performs a dry run and sends the actual request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putBodyParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The ID of the egress proxy gateway instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>epg-gw80bb6a94f835db****</p>
         */
        public Builder egressProxyGatewayId(String egressProxyGatewayId) {
            this.putBodyParameter("EgressProxyGatewayId", egressProxyGatewayId);
            this.egressProxyGatewayId = egressProxyGatewayId;
            return this;
        }

        /**
         * <p>The name of the egress proxy gateway instance.</p>
         * <p>The name must be 2 to 128 characters in length. It must start with a letter or a Chinese character and can contain Chinese characters, letters, digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder egressProxyGatewayName(String egressProxyGatewayName) {
            this.putBodyParameter("EgressProxyGatewayName", egressProxyGatewayName);
            this.egressProxyGatewayName = egressProxyGatewayName;
            return this;
        }

        /**
         * <p>The listeners to remove.</p>
         */
        public Builder removeListenerProperties(java.util.List<RemoveListenerProperties> removeListenerProperties) {
            this.putBodyParameter("RemoveListenerProperties", removeListenerProperties);
            this.removeListenerProperties = removeListenerProperties;
            return this;
        }

        /**
         * <p>The TLS interception configuration of the egress proxy gateway instance.</p>
         */
        public Builder tlsInterceptProperties(TlsInterceptProperties tlsInterceptProperties) {
            this.putBodyParameter("TlsInterceptProperties", tlsInterceptProperties);
            this.tlsInterceptProperties = tlsInterceptProperties;
            return this;
        }

        @Override
        public UpdateEgressProxyGatewayAttributeRequest build() {
            return new UpdateEgressProxyGatewayAttributeRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateEgressProxyGatewayAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyGatewayAttributeRequest</p>
     */
    public static class AddListenerProperties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Port")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        @com.aliyun.core.annotation.Validation(required = true)
        private String protocol;

        private AddListenerProperties(Builder builder) {
            this.port = builder.port;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AddListenerProperties create() {
            return builder().build();
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private Integer port; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(AddListenerProperties model) {
                this.port = model.port;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The listener port number.</p>
             * <p>Valid values: <strong>1</strong> to <strong>65535</strong>.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The protocol type of the listener. Valid values:</p>
             * <ul>
             * <li><p><strong>HTTP</strong>: HTTP.</p>
             * </li>
             * <li><p><strong>HTTPS</strong>: HTTPS.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public AddListenerProperties build() {
                return new AddListenerProperties(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEgressProxyGatewayAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyGatewayAttributeRequest</p>
     */
    public static class RemoveListenerProperties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Port")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("Protocol")
        @com.aliyun.core.annotation.Validation(required = true)
        private String protocol;

        private RemoveListenerProperties(Builder builder) {
            this.port = builder.port;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RemoveListenerProperties create() {
            return builder().build();
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private Integer port; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(RemoveListenerProperties model) {
                this.port = model.port;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The listener port number.</p>
             * <p>Valid values: <strong>1</strong> to <strong>65535</strong>.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>8080</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The protocol type of the listener. Valid values:</p>
             * <ul>
             * <li><p><strong>HTTP</strong>: HTTP.</p>
             * </li>
             * <li><p><strong>HTTPS</strong>: HTTPS.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTPS</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public RemoveListenerProperties build() {
                return new RemoveListenerProperties(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEgressProxyGatewayAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyGatewayAttributeRequest</p>
     */
    public static class TlsInterceptProperties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PrivateCaCertificateId")
        private String privateCaCertificateId;

        @com.aliyun.core.annotation.NameInMap("TlsInterceptMode")
        @com.aliyun.core.annotation.Validation(required = true)
        private String tlsInterceptMode;

        private TlsInterceptProperties(Builder builder) {
            this.privateCaCertificateId = builder.privateCaCertificateId;
            this.tlsInterceptMode = builder.tlsInterceptMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsInterceptProperties create() {
            return builder().build();
        }

        /**
         * @return privateCaCertificateId
         */
        public String getPrivateCaCertificateId() {
            return this.privateCaCertificateId;
        }

        /**
         * @return tlsInterceptMode
         */
        public String getTlsInterceptMode() {
            return this.tlsInterceptMode;
        }

        public static final class Builder {
            private String privateCaCertificateId; 
            private String tlsInterceptMode; 

            private Builder() {
            } 

            private Builder(TlsInterceptProperties model) {
                this.privateCaCertificateId = model.privateCaCertificateId;
                this.tlsInterceptMode = model.tlsInterceptMode;
            } 

            /**
             * <p>The ID of the private CA certificate.</p>
             * <ul>
             * <li>This parameter is required when <strong>TlsInterceptMode</strong> is set to <strong>enable</strong>.</li>
             * <li>Do not specify this parameter when <strong>TlsInterceptMode</strong> is set to <strong>disable</strong>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1f01a6f9-a0e7-64e5-9d3c-29c056****</p>
             */
            public Builder privateCaCertificateId(String privateCaCertificateId) {
                this.privateCaCertificateId = privateCaCertificateId;
                return this;
            }

            /**
             * <p>Specifies whether to enable TLS interception. Valid values:</p>
             * <ul>
             * <li><p><strong>enable</strong>: enables TLS interception.</p>
             * </li>
             * <li><p><strong>disable</strong>: disables TLS interception.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder tlsInterceptMode(String tlsInterceptMode) {
                this.tlsInterceptMode = tlsInterceptMode;
                return this;
            }

            public TlsInterceptProperties build() {
                return new TlsInterceptProperties(this);
            } 

        } 

    }
}
