// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eventbridge20200401.models;

import com.aliyun.sdk.gateway.eventbridge.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eventbridge.models.*;

/**
 * 
 * {@link SinkHttpsParameters} extends {@link TeaModel}
 *
 * <p>SinkHttpsParameters</p>
 */
public class SinkHttpsParameters extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Body")
    private SinkHttpsParametersBody body;

    @com.aliyun.core.annotation.NameInMap("Method")
    private String method;

    @com.aliyun.core.annotation.NameInMap("NetworkType")
    private String networkType;

    @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
    private String securityGroupId;

    @com.aliyun.core.annotation.NameInMap("TlsCaCertId")
    private TlsCaCertId tlsCaCertId;

    @com.aliyun.core.annotation.NameInMap("TlsClientCertId")
    private TlsClientCertId tlsClientCertId;

    @com.aliyun.core.annotation.NameInMap("TlsEnabled")
    private TlsEnabled tlsEnabled;

    @com.aliyun.core.annotation.NameInMap("TlsProtocols")
    private TlsProtocols tlsProtocols;

    @com.aliyun.core.annotation.NameInMap("TlsRoleName")
    private TlsRoleName tlsRoleName;

    @com.aliyun.core.annotation.NameInMap("TlsVerifyHostname")
    private TlsVerifyHostname tlsVerifyHostname;

    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    @com.aliyun.core.annotation.NameInMap("URL")
    private URL URL;

    @com.aliyun.core.annotation.NameInMap("VSwitchIds")
    private String vSwitchIds;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    private SinkHttpsParameters(Builder builder) {
        this.body = builder.body;
        this.method = builder.method;
        this.networkType = builder.networkType;
        this.securityGroupId = builder.securityGroupId;
        this.tlsCaCertId = builder.tlsCaCertId;
        this.tlsClientCertId = builder.tlsClientCertId;
        this.tlsEnabled = builder.tlsEnabled;
        this.tlsProtocols = builder.tlsProtocols;
        this.tlsRoleName = builder.tlsRoleName;
        this.tlsVerifyHostname = builder.tlsVerifyHostname;
        this.token = builder.token;
        this.URL = builder.URL;
        this.vSwitchIds = builder.vSwitchIds;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SinkHttpsParameters create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return body
     */
    public SinkHttpsParametersBody getBody() {
        return this.body;
    }

    /**
     * @return method
     */
    public String getMethod() {
        return this.method;
    }

    /**
     * @return networkType
     */
    public String getNetworkType() {
        return this.networkType;
    }

    /**
     * @return securityGroupId
     */
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    /**
     * @return tlsCaCertId
     */
    public TlsCaCertId getTlsCaCertId() {
        return this.tlsCaCertId;
    }

    /**
     * @return tlsClientCertId
     */
    public TlsClientCertId getTlsClientCertId() {
        return this.tlsClientCertId;
    }

    /**
     * @return tlsEnabled
     */
    public TlsEnabled getTlsEnabled() {
        return this.tlsEnabled;
    }

    /**
     * @return tlsProtocols
     */
    public TlsProtocols getTlsProtocols() {
        return this.tlsProtocols;
    }

    /**
     * @return tlsRoleName
     */
    public TlsRoleName getTlsRoleName() {
        return this.tlsRoleName;
    }

    /**
     * @return tlsVerifyHostname
     */
    public TlsVerifyHostname getTlsVerifyHostname() {
        return this.tlsVerifyHostname;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    /**
     * @return URL
     */
    public URL getURL() {
        return this.URL;
    }

    /**
     * @return vSwitchIds
     */
    public String getVSwitchIds() {
        return this.vSwitchIds;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    public static final class Builder {
        private SinkHttpsParametersBody body; 
        private String method; 
        private String networkType; 
        private String securityGroupId; 
        private TlsCaCertId tlsCaCertId; 
        private TlsClientCertId tlsClientCertId; 
        private TlsEnabled tlsEnabled; 
        private TlsProtocols tlsProtocols; 
        private TlsRoleName tlsRoleName; 
        private TlsVerifyHostname tlsVerifyHostname; 
        private String token; 
        private URL URL; 
        private String vSwitchIds; 
        private String vpcId; 

        private Builder() {
        } 

        private Builder(SinkHttpsParameters model) {
            this.body = model.body;
            this.method = model.method;
            this.networkType = model.networkType;
            this.securityGroupId = model.securityGroupId;
            this.tlsCaCertId = model.tlsCaCertId;
            this.tlsClientCertId = model.tlsClientCertId;
            this.tlsEnabled = model.tlsEnabled;
            this.tlsProtocols = model.tlsProtocols;
            this.tlsRoleName = model.tlsRoleName;
            this.tlsVerifyHostname = model.tlsVerifyHostname;
            this.token = model.token;
            this.URL = model.URL;
            this.vSwitchIds = model.vSwitchIds;
            this.vpcId = model.vpcId;
        } 

        /**
         * <p>HTTP Body</p>
         */
        public Builder body(SinkHttpsParametersBody body) {
            this.body = body;
            return this;
        }

        /**
         * <p>The HTTP method.</p>
         * 
         * <strong>example:</strong>
         * <p>POST</p>
         */
        public Builder method(String method) {
            this.method = method;
            return this;
        }

        /**
         * <p>The network type. Valid values: PrivateNetwork and PublicNetwork.</p>
         * 
         * <strong>example:</strong>
         * <p>PublicNetwork</p>
         */
        public Builder networkType(String networkType) {
            this.networkType = networkType;
            return this;
        }

        /**
         * <p>The security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-a1b2c3d4e5f6g7h8i9j0</p>
         */
        public Builder securityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * <p>The ID of the CA trust certificate. This parameter is required when TLS is enabled. The ID refers to the CA certificate uploaded in Certificate Management Service (CAS). It is used to verify the validity of the HTTPS server certificate and prevent man-in-the-middle attacks.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;1234567-cn-hangzhou&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        public Builder tlsCaCertId(TlsCaCertId tlsCaCertId) {
            this.tlsCaCertId = tlsCaCertId;
            return this;
        }

        /**
         * <p>The ID of the client certificate. This parameter is required for mutual TLS (mTLS) authentication. The ID refers to the client certificate uploaded in CAS. After this parameter is configured, mTLS authentication is enabled, and the HTTPS server verifies the identity of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;7654321-cn-hangzhou&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        public Builder tlsClientCertId(TlsClientCertId tlsClientCertId) {
            this.tlsClientCertId = tlsClientCertId;
            return this;
        }

        /**
         * <p>Specifies whether to enable custom TLS configuration. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.
         * If enabled, you can configure one-way or mutual TLS (mTLS) authentication by using TlsCaCertId and TlsClientCertId.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;true&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        public Builder tlsEnabled(TlsEnabled tlsEnabled) {
            this.tlsEnabled = tlsEnabled;
            return this;
        }

        /**
         * <p>The allowed TLS TLS versions. Separate multiple versions with commas (,). If this parameter is not specified, the default TLS versions of the server are used.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;TLSv1.2,TLSv1.3&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        public Builder tlsProtocols(TlsProtocols tlsProtocols) {
            this.tlsProtocols = tlsProtocols;
            return this;
        }

        /**
         * <p>The name of the RAM role. This role provides authorization for the event bus EventBridge to read the certificate content in CAS. You must create the role in the Resource Access Management (RAM) console and update the Settings to set the trusted service to the event bus.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;AliyunEventBridgeAccessingCASRole&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        public Builder tlsRoleName(TlsRoleName tlsRoleName) {
            this.tlsRoleName = tlsRoleName;
            return this;
        }

        /**
         * <p>Specifies whether to verify the hostname in the server certificate. Valid values:</p>
         * <ul>
         * <li>true: Verified.</li>
         * <li>false: Not verified.
         * Default value: true.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Value&quot;:&quot;true&quot;,&quot;Form&quot;:&quot;CONSTANT&quot;}</p>
         */
        public Builder tlsVerifyHostname(TlsVerifyHostname tlsVerifyHostname) {
            this.tlsVerifyHostname = tlsVerifyHostname;
            return this;
        }

        /**
         * <p>HTTP Token</p>
         * 
         * <strong>example:</strong>
         * <p>token-****</p>
         */
        public Builder token(String token) {
            this.token = token;
            return this;
        }

        /**
         * <p>The HTTP/HTTPS URL.</p>
         */
        public Builder URL(URL URL) {
            this.URL = URL;
            return this;
        }

        /**
         * <p>The vSwitch IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-a1b2c3d4e5f6g7h8i9j0k</p>
         */
        public Builder vSwitchIds(String vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }

        /**
         * <p>vpc ID</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-a1b2c3d4e5f6g7h8i9j0k</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        public SinkHttpsParameters build() {
            return new SinkHttpsParameters(this);
        } 

    } 

    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class SinkHttpsParametersBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private SinkHttpsParametersBody(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SinkHttpsParametersBody create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(SinkHttpsParametersBody model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>Form</p>
             * 
             * <strong>example:</strong>
             * <p>TEMPLATE</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>Template</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;message&quot;:&quot;${message}&quot;}</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>Value</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;message&quot;:&quot;$.data.message&quot;}</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public SinkHttpsParametersBody build() {
                return new SinkHttpsParametersBody(this);
            } 

        } 

    }
    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class TlsCaCertId extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TlsCaCertId(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsCaCertId create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(TlsCaCertId model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>The method used to generate the parameter value. Valid values:</p>
             * <ul>
             * <li>CONSTANT: Constant.</li>
             * <li>JSONPATH: Extracted from the event content.</li>
             * <li>TEMPLATE: Template.
             * Default value: CONSTANT.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
             * 
             * <strong>example:</strong>
             * <p>${tlsCaCertId}</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The parameter value. Specify the ID of the CA certificate in CAS.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567-cn-hangzhou</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TlsCaCertId build() {
                return new TlsCaCertId(this);
            } 

        } 

    }
    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class TlsClientCertId extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TlsClientCertId(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsClientCertId create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(TlsClientCertId model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>The method used to generate the parameter value. Valid values:</p>
             * <ul>
             * <li>CONSTANT: Constant.</li>
             * <li>JSONPATH: Extracted from the event content.</li>
             * <li>TEMPLATE: Template.
             * Default value: CONSTANT.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
             * 
             * <strong>example:</strong>
             * <p>${tlsClientCertId}</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The parameter value. Specify the ID of the client certificate in CAS.</p>
             * 
             * <strong>example:</strong>
             * <p>7654321-cn-hangzhou</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TlsClientCertId build() {
                return new TlsClientCertId(this);
            } 

        } 

    }
    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class TlsEnabled extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TlsEnabled(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsEnabled create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(TlsEnabled model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>The method used to generate the parameter value. Valid values:</p>
             * <ul>
             * <li>CONSTANT: Constant.</li>
             * <li>JSONPATH: Extracted from the event content.</li>
             * <li>TEMPLATE: Template.
             * Default value: CONSTANT.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
             * 
             * <strong>example:</strong>
             * <p>${tlsEnabled}</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The parameter value. Specify whether to enable TLS. Valid values: true and false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TlsEnabled build() {
                return new TlsEnabled(this);
            } 

        } 

    }
    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class TlsProtocols extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TlsProtocols(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsProtocols create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(TlsProtocols model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>The method used to generate the parameter value. Valid values:</p>
             * <ul>
             * <li>CONSTANT: Constant.</li>
             * <li>JSONPATH: Extracted from the event content.</li>
             * <li>TEMPLATE: Template.
             * Default value: CONSTANT.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
             * 
             * <strong>example:</strong>
             * <p>${tlsProtocols}</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The parameter value. Specify the allowed TLS protocol versions. Separate multiple versions with commas (,).</p>
             * 
             * <strong>example:</strong>
             * <p>TLSv1.2,TLSv1.3</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TlsProtocols build() {
                return new TlsProtocols(this);
            } 

        } 

    }
    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class TlsRoleName extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TlsRoleName(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsRoleName create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(TlsRoleName model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>The method used to generate the parameter value. Valid values:</p>
             * <ul>
             * <li>CONSTANT: Constant.</li>
             * <li>JSONPATH: Extracted from the event content.</li>
             * <li>TEMPLATE: Template.
             * Default value: CONSTANT.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
             * 
             * <strong>example:</strong>
             * <p>${tlsRoleName}</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The parameter value. Specify the name of the RAM role.</p>
             * 
             * <strong>example:</strong>
             * <p>AliyunEventBridgeAccessingCASRole</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TlsRoleName build() {
                return new TlsRoleName(this);
            } 

        } 

    }
    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class TlsVerifyHostname extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private TlsVerifyHostname(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TlsVerifyHostname create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(TlsVerifyHostname model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>The method used to generate the parameter value. Valid values:</p>
             * <ul>
             * <li>CONSTANT: Constant.</li>
             * <li>JSONPATH: Extracted from the event content.</li>
             * <li>TEMPLATE: Template.
             * Default value: CONSTANT.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>The template content. This parameter is required when Form is set to TEMPLATE.</p>
             * 
             * <strong>example:</strong>
             * <p>${tlsVerifyHostname}</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The parameter value. Specify whether to verify the hostname in the server certificate. Valid values: true and false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public TlsVerifyHostname build() {
                return new TlsVerifyHostname(this);
            } 

        } 

    }
    /**
     * 
     * {@link SinkHttpsParameters} extends {@link TeaModel}
     *
     * <p>SinkHttpsParameters</p>
     */
    public static class URL extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Form")
        private String form;

        @com.aliyun.core.annotation.NameInMap("Template")
        private String template;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private URL(Builder builder) {
            this.form = builder.form;
            this.template = builder.template;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static URL create() {
            return builder().build();
        }

        /**
         * @return form
         */
        public String getForm() {
            return this.form;
        }

        /**
         * @return template
         */
        public String getTemplate() {
            return this.template;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String form; 
            private String template; 
            private String value; 

            private Builder() {
            } 

            private Builder(URL model) {
                this.form = model.form;
                this.template = model.template;
                this.value = model.value;
            } 

            /**
             * <p>Form</p>
             * 
             * <strong>example:</strong>
             * <p>CONSTANT</p>
             */
            public Builder form(String form) {
                this.form = form;
                return this;
            }

            /**
             * <p>Template</p>
             * 
             * <strong>example:</strong>
             * <p>https://${host}/events</p>
             */
            public Builder template(String template) {
                this.template = template;
                return this;
            }

            /**
             * <p>Value</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/events">https://example.com/events</a></p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public URL build() {
                return new URL(this);
            } 

        } 

    }
}
