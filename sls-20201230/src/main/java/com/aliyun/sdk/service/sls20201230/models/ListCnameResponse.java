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
 * {@link ListCnameResponse} extends {@link TeaModel}
 *
 * <p>ListCnameResponse</p>
 */
public class ListCnameResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private java.util.List<ListCnameResponseBody> body;

    private ListCnameResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static ListCnameResponse create() {
        return new BuilderImpl().build();
    }

@Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }

    /**
     * @return headers
     */
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    /**
     * @return statusCode
     */
    public Integer getStatusCode() {
        return this.statusCode;
    }

    /**
     * @return body
     */
    public java.util.List<ListCnameResponseBody> getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<ListCnameResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(java.util.List<ListCnameResponseBody> body);

        @Override
        ListCnameResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<ListCnameResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private java.util.List<ListCnameResponseBody> body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(ListCnameResponse response) {
            super(response);
            this.headers = response.headers;
            this.statusCode = response.statusCode;
            this.body = response.body;
        } 

        /**
         * headers.
         */
        @Override
        public Builder headers(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        /**
         * statusCode.
         */
        @Override
        public Builder statusCode(Integer statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        /**
         * body.
         */
        @Override
        public Builder body(java.util.List<ListCnameResponseBody> body) {
            this.body = body;
            return this;
        }

        @Override
        public ListCnameResponse build() {
            return new ListCnameResponse(this);
        } 

    } 

    /**
     * 
     * {@link ListCnameResponse} extends {@link TeaModel}
     *
     * <p>ListCnameResponse</p>
     */
    public static class Certificate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("certIdentifier")
        private String certIdentifier;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("creationDate")
        private String creationDate;

        @com.aliyun.core.annotation.NameInMap("fingerprint")
        private String fingerprint;

        @com.aliyun.core.annotation.NameInMap("validStartDate")
        private String validStartDate;

        @com.aliyun.core.annotation.NameInMap("validEndDate")
        private String validEndDate;

        private Certificate(Builder builder) {
            this.type = builder.type;
            this.certIdentifier = builder.certIdentifier;
            this.status = builder.status;
            this.creationDate = builder.creationDate;
            this.fingerprint = builder.fingerprint;
            this.validStartDate = builder.validStartDate;
            this.validEndDate = builder.validEndDate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Certificate create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return certIdentifier
         */
        public String getCertIdentifier() {
            return this.certIdentifier;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return creationDate
         */
        public String getCreationDate() {
            return this.creationDate;
        }

        /**
         * @return fingerprint
         */
        public String getFingerprint() {
            return this.fingerprint;
        }

        /**
         * @return validStartDate
         */
        public String getValidStartDate() {
            return this.validStartDate;
        }

        /**
         * @return validEndDate
         */
        public String getValidEndDate() {
            return this.validEndDate;
        }

        public static final class Builder {
            private String type; 
            private String certIdentifier; 
            private String status; 
            private String creationDate; 
            private String fingerprint; 
            private String validStartDate; 
            private String validEndDate; 

            private Builder() {
            } 

            private Builder(Certificate model) {
                this.type = model.type;
                this.certIdentifier = model.certIdentifier;
                this.status = model.status;
                this.creationDate = model.creationDate;
                this.fingerprint = model.fingerprint;
                this.validStartDate = model.validStartDate;
                this.validEndDate = model.validEndDate;
            } 

            /**
             * <p>The certificate source type. Valid values:</p>
             * <ul>
             * <li><code>CAS</code>: Alibaba Cloud Certificate Management Service.</li>
             * <li><code>Upload</code>: Manually uploaded by using OpenAPI.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CAS</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The unique identifier of the certificate in Alibaba Cloud Certificate Management Service. This field is returned only when certificate.type is set to CAS.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678-cn-hangzhou</p>
             */
            public Builder certIdentifier(String certIdentifier) {
                this.certIdentifier = certIdentifier;
                return this;
            }

            /**
             * <p>The status of the hosted certificate. Valid values:</p>
             * <ul>
             * <li><code>Enabled</code>: Enabled.</li>
             * <li><code>Disabled</code>: Disabled.</li>
             * <li><code>Review</code>: Under review.</li>
             * <li><code>Unknown</code>: Unknown.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the certificate was hosted for the current custom domain name. The value is a string in GMT format.</p>
             * 
             * <strong>example:</strong>
             * <p>Tue, 08 Dec 2026 04:10:00 GMT</p>
             */
            public Builder creationDate(String creationDate) {
                this.creationDate = creationDate;
                return this;
            }

            /**
             * <p>The certificate fingerprint. The value is a colon-separated uppercase hexadecimal string.</p>
             * 
             * <strong>example:</strong>
             * <p>8C:CD:27:71:22:62:CF:0A:22:3A:2B:14:22:19:9C:19:AF:6A:5F:FE</p>
             */
            public Builder fingerprint(String fingerprint) {
                this.fingerprint = fingerprint;
                return this;
            }

            /**
             * <p>The start time of the certificate validity period. The value is a string in GMT format.</p>
             * 
             * <strong>example:</strong>
             * <p>Mar 7 00:00:00 2026 GMT</p>
             */
            public Builder validStartDate(String validStartDate) {
                this.validStartDate = validStartDate;
                return this;
            }

            /**
             * <p>The end time of the certificate validity period. The value is a string in GMT format.</p>
             * 
             * <strong>example:</strong>
             * <p>Mar 7 23:59:59 2027 GMT</p>
             */
            public Builder validEndDate(String validEndDate) {
                this.validEndDate = validEndDate;
                return this;
            }

            public Certificate build() {
                return new Certificate(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCnameResponse} extends {@link TeaModel}
     *
     * <p>ListCnameResponse</p>
     */
    public static class ListCnameResponseBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("lastModified")
        private Long lastModified;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("certificate")
        private Certificate certificate;

        private ListCnameResponseBody(Builder builder) {
            this.domain = builder.domain;
            this.lastModified = builder.lastModified;
            this.status = builder.status;
            this.certificate = builder.certificate;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ListCnameResponseBody create() {
            return builder().build();
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        /**
         * @return lastModified
         */
        public Long getLastModified() {
            return this.lastModified;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return certificate
         */
        public Certificate getCertificate() {
            return this.certificate;
        }

        public static final class Builder {
            private String domain; 
            private Long lastModified; 
            private String status; 
            private Certificate certificate; 

            private Builder() {
            } 

            private Builder(ListCnameResponseBody model) {
                this.domain = model.domain;
                this.lastModified = model.lastModified;
                this.status = model.status;
                this.certificate = model.certificate;
            } 

            /**
             * <p>The bound custom domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>logs.example.com</p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>The last modification time of the custom domain name configuration. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1796702400</p>
             */
            public Builder lastModified(Long lastModified) {
                this.lastModified = lastModified;
                return this;
            }

            /**
             * <p>The domain name binding status. Valid values:</p>
             * <ul>
             * <li><code>Enabled</code>: Enabled.</li>
             * <li><code>Disabled</code>: Disabled.</li>
             * <li><code>Blocked</code>: Blocked.</li>
             * <li><code>Forbidden</code>: Forbidden.</li>
             * <li><code>Unknown</code>: Unknown.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The metadata object of the hosted HTTPS certificate. This field is not returned if no HTTPS certificate is hosted for the domain name.</p>
             */
            public Builder certificate(Certificate certificate) {
                this.certificate = certificate;
                return this;
            }

            public ListCnameResponseBody build() {
                return new ListCnameResponseBody(this);
            } 

        } 

    }
}
