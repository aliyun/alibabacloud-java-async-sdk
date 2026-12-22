// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeCertificatesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCertificatesResponseBody</p>
 */
public class DescribeCertificatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Certificates")
    private java.util.List<Certificates> certificates;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeCertificatesResponseBody(Builder builder) {
        this.certificates = builder.certificates;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCertificatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certificates
     */
    public java.util.List<Certificates> getCertificates() {
        return this.certificates;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Certificates> certificates; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeCertificatesResponseBody model) {
            this.certificates = model.certificates;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The information about the SSL certificates associated with the domain name.</p>
         */
        public Builder certificates(java.util.List<Certificates> certificates) {
            this.certificates = certificates;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>ECF65091-3704-55D5-BC88-EC208B0E238C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeCertificatesResponseBody build() {
            return new DescribeCertificatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCertificatesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCertificatesResponseBody</p>
     */
    public static class Certificates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CertificateId")
        private Long certificateId;

        @com.aliyun.core.annotation.NameInMap("CertificateName")
        private String certificateName;

        @com.aliyun.core.annotation.NameInMap("CommonName")
        private String commonName;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("IsUsing")
        private Boolean isUsing;

        @com.aliyun.core.annotation.NameInMap("Sans")
        private java.util.List<String> sans;

        private Certificates(Builder builder) {
            this.certificateId = builder.certificateId;
            this.certificateName = builder.certificateName;
            this.commonName = builder.commonName;
            this.endTime = builder.endTime;
            this.isUsing = builder.isUsing;
            this.sans = builder.sans;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Certificates create() {
            return builder().build();
        }

        /**
         * @return certificateId
         */
        public Long getCertificateId() {
            return this.certificateId;
        }

        /**
         * @return certificateName
         */
        public String getCertificateName() {
            return this.certificateName;
        }

        /**
         * @return commonName
         */
        public String getCommonName() {
            return this.commonName;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return isUsing
         */
        public Boolean getIsUsing() {
            return this.isUsing;
        }

        /**
         * @return sans
         */
        public java.util.List<String> getSans() {
            return this.sans;
        }

        public static final class Builder {
            private Long certificateId; 
            private String certificateName; 
            private String commonName; 
            private Long endTime; 
            private Boolean isUsing; 
            private java.util.List<String> sans; 

            private Builder() {
            } 

            private Builder(Certificates model) {
                this.certificateId = model.certificateId;
                this.certificateName = model.certificateName;
                this.commonName = model.commonName;
                this.endTime = model.endTime;
                this.isUsing = model.isUsing;
                this.sans = model.sans;
            } 

            /**
             * <p>The ID of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>2329260</p>
             */
            public Builder certificateId(Long certificateId) {
                this.certificateId = certificateId;
                return this;
            }

            /**
             * <p>The name of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>*.aliyundoc.com</p>
             */
            public Builder certificateName(String certificateName) {
                this.certificateName = certificateName;
                return this;
            }

            /**
             * <p>The domain name bound to the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>*.aliyundoc.com</p>
             */
            public Builder commonName(String commonName) {
                this.commonName = commonName;
                return this;
            }

            /**
             * <p>The expiration time of the certificate. The value is a UNIX timestamp in milliseconds. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>1971273600000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>Specifies whether the certificate is currently used by the domain name. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: yes.</li>
             * <li><strong>false</strong>: no.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isUsing(Boolean isUsing) {
                this.isUsing = isUsing;
                return this;
            }

            /**
             * <p>The list of SAN extension attributes of the certificate.</p>
             */
            public Builder sans(java.util.List<String> sans) {
                this.sans = sans;
                return this;
            }

            public Certificates build() {
                return new Certificates(this);
            } 

        } 

    }
}
