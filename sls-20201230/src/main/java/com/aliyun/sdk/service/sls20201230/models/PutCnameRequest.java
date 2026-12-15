// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link PutCnameRequest} extends {@link RequestModel}
 *
 * <p>PutCnameRequest</p>
 */
public class PutCnameRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("certificateConfiguration")
    private CertificateConfiguration certificateConfiguration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    private PutCnameRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.certificateConfiguration = builder.certificateConfiguration;
        this.domain = builder.domain;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PutCnameRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return certificateConfiguration
     */
    public CertificateConfiguration getCertificateConfiguration() {
        return this.certificateConfiguration;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    public static final class Builder extends Request.Builder<PutCnameRequest, Builder> {
        private String project; 
        private CertificateConfiguration certificateConfiguration; 
        private String domain; 

        private Builder() {
            super();
        } 

        private Builder(PutCnameRequest request) {
            super(request);
            this.project = request.project;
            this.certificateConfiguration = request.certificateConfiguration;
            this.domain = request.domain;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The HTTPS certificate configuration object. If this parameter is not passed, no certificate is managed for new bindings, and the original certificate configuration is retained for existing domain names.</p>
         */
        public Builder certificateConfiguration(CertificateConfiguration certificateConfiguration) {
            this.putBodyParameter("certificateConfiguration", certificateConfiguration);
            this.certificateConfiguration = certificateConfiguration;
            return this;
        }

        /**
         * <p>The custom domain name to be bound or whose certificate configuration is to be updated. Only standard lowercase ASCII domain names are supported. Uppercase letters and trailing dots (<code>.</code>) are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>logs.example.com</p>
         */
        public Builder domain(String domain) {
            this.putBodyParameter("domain", domain);
            this.domain = domain;
            return this;
        }

        @Override
        public PutCnameRequest build() {
            return new PutCnameRequest(this);
        } 

    } 

    /**
     * 
     * {@link PutCnameRequest} extends {@link TeaModel}
     *
     * <p>PutCnameRequest</p>
     */
    public static class CertificateConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("certIdentifier")
        private String certIdentifier;

        @com.aliyun.core.annotation.NameInMap("deleteCertificate")
        private Boolean deleteCertificate;

        @com.aliyun.core.annotation.NameInMap("privateKey")
        private String privateKey;

        @com.aliyun.core.annotation.NameInMap("publicKey")
        private String publicKey;

        private CertificateConfiguration(Builder builder) {
            this.certIdentifier = builder.certIdentifier;
            this.deleteCertificate = builder.deleteCertificate;
            this.privateKey = builder.privateKey;
            this.publicKey = builder.publicKey;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CertificateConfiguration create() {
            return builder().build();
        }

        /**
         * @return certIdentifier
         */
        public String getCertIdentifier() {
            return this.certIdentifier;
        }

        /**
         * @return deleteCertificate
         */
        public Boolean getDeleteCertificate() {
            return this.deleteCertificate;
        }

        /**
         * @return privateKey
         */
        public String getPrivateKey() {
            return this.privateKey;
        }

        /**
         * @return publicKey
         */
        public String getPublicKey() {
            return this.publicKey;
        }

        public static final class Builder {
            private String certIdentifier; 
            private Boolean deleteCertificate; 
            private String privateKey; 
            private String publicKey; 

            private Builder() {
            } 

            private Builder(CertificateConfiguration model) {
                this.certIdentifier = model.certIdentifier;
                this.deleteCertificate = model.deleteCertificate;
                this.privateKey = model.privateKey;
                this.publicKey = model.publicKey;
            } 

            /**
             * <p>The unique identifier of the certificate in Alibaba Cloud Certificate Management Service. The certificate must belong to the Alibaba Cloud account where the target project resides. This parameter is mutually exclusive with <code>publicKey</code> and <code>privateKey</code>, and cannot be passed together with <code>deleteCertificate: true</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678-cn-hangzhou</p>
             */
            public Builder certIdentifier(String certIdentifier) {
                this.certIdentifier = certIdentifier;
                return this;
            }

            /**
             * <p>Specifies whether to clear the managed certificate for the current domain name and disable HTTPS. Default value: <code>false</code>. If this parameter is set to <code>true</code>, you cannot pass <code>certIdentifier</code>, <code>publicKey</code>, or <code>privateKey</code> at the same time. Valid values:</p>
             * <ul>
             * <li><code>true</code>: Clears the managed certificate.</li>
             * <li><code>false</code>: Does not clear the managed certificate.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder deleteCertificate(Boolean deleteCertificate) {
                this.deleteCertificate = deleteCertificate;
                return this;
            }

            /**
             * <p>The PEM-encoded, password-free private key. The size must not exceed 20 KB. This parameter must be passed in pairs with <code>publicKey</code> and is mutually exclusive with <code>certIdentifier</code> and <code>deleteCertificate: true</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>-----BEGIN PRIVATE KEY-----\nMIIE...\n-----END PRIVATE KEY-----</p>
             */
            public Builder privateKey(String privateKey) {
                this.privateKey = privateKey;
                return this;
            }

            /**
             * <p>The PEM-encoded public key certificate, which supports certificate chains. The size must not exceed 20 KB. This parameter must be passed in pairs with <code>privateKey</code> and is mutually exclusive with <code>certIdentifier</code> and <code>deleteCertificate: true</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>-----BEGIN CERTIFICATE-----\nMIIE...\n-----END CERTIFICATE-----</p>
             */
            public Builder publicKey(String publicKey) {
                this.publicKey = publicKey;
                return this;
            }

            public CertificateConfiguration build() {
                return new CertificateConfiguration(this);
            } 

        } 

    }
}
