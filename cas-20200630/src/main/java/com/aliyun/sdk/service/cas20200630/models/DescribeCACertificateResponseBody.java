// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cas20200630.models;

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
 * {@link DescribeCACertificateResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCACertificateResponseBody</p>
 */
public class DescribeCACertificateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Certificate")
    private Certificate certificate;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Years")
    private Integer years;

    private DescribeCACertificateResponseBody(Builder builder) {
        this.certificate = builder.certificate;
        this.requestId = builder.requestId;
        this.years = builder.years;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCACertificateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certificate
     */
    public Certificate getCertificate() {
        return this.certificate;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return years
     */
    public Integer getYears() {
        return this.years;
    }

    public static final class Builder {
        private Certificate certificate; 
        private String requestId; 
        private Integer years; 

        private Builder() {
        } 

        private Builder(DescribeCACertificateResponseBody model) {
            this.certificate = model.certificate;
            this.requestId = model.requestId;
            this.years = model.years;
        } 

        /**
         * <p>The details of the CA certificate.</p>
         */
        public Builder certificate(Certificate certificate) {
            this.certificate = certificate;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>15C66C7B-671A-4297-9187-2C4477247A74</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The validity period of the CA certificate. Unit: years.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder years(Integer years) {
            this.years = years;
            return this;
        }

        public DescribeCACertificateResponseBody build() {
            return new DescribeCACertificateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCACertificateResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCACertificateResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("TagValue")
        private String tagValue;

        private Tags(Builder builder) {
            this.tagKey = builder.tagKey;
            this.tagValue = builder.tagValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValue
         */
        public String getTagValue() {
            return this.tagValue;
        }

        public static final class Builder {
            private String tagKey; 
            private String tagValue; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tagKey = model.tagKey;
                this.tagValue = model.tagValue;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>Usage status</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The tag.</p>
             * 
             * <strong>example:</strong>
             * <p>BMS</p>
             */
            public Builder tagValue(String tagValue) {
                this.tagValue = tagValue;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCACertificateResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCACertificateResponseBody</p>
     */
    public static class Certificate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AfterDate")
        private Long afterDate;

        @com.aliyun.core.annotation.NameInMap("Algorithm")
        private String algorithm;

        @com.aliyun.core.annotation.NameInMap("BeforeDate")
        private Long beforeDate;

        @com.aliyun.core.annotation.NameInMap("CaCertChain")
        private String caCertChain;

        @com.aliyun.core.annotation.NameInMap("CertIssuedCount")
        private Long certIssuedCount;

        @com.aliyun.core.annotation.NameInMap("CertMaxTime")
        private Integer certMaxTime;

        @com.aliyun.core.annotation.NameInMap("CertRemainingCount")
        private Long certRemainingCount;

        @com.aliyun.core.annotation.NameInMap("CertTotalCount")
        private Long certTotalCount;

        @com.aliyun.core.annotation.NameInMap("CertificateType")
        private String certificateType;

        @com.aliyun.core.annotation.NameInMap("ClusterId")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("CommonName")
        private String commonName;

        @com.aliyun.core.annotation.NameInMap("CountryCode")
        private String countryCode;

        @com.aliyun.core.annotation.NameInMap("CrlDay")
        private Integer crlDay;

        @com.aliyun.core.annotation.NameInMap("CrlStatus")
        private String crlStatus;

        @com.aliyun.core.annotation.NameInMap("CrlUrl")
        private String crlUrl;

        @com.aliyun.core.annotation.NameInMap("FullAlgorithm")
        private String fullAlgorithm;

        @com.aliyun.core.annotation.NameInMap("Identifier")
        private String identifier;

        @com.aliyun.core.annotation.NameInMap("IssuerType")
        private String issuerType;

        @com.aliyun.core.annotation.NameInMap("KeyIndex")
        private Integer keyIndex;

        @com.aliyun.core.annotation.NameInMap("KeySize")
        private Integer keySize;

        @com.aliyun.core.annotation.NameInMap("Locality")
        private String locality;

        @com.aliyun.core.annotation.NameInMap("Md5")
        private String md5;

        @com.aliyun.core.annotation.NameInMap("Organization")
        private String organization;

        @com.aliyun.core.annotation.NameInMap("OrganizationUnit")
        private String organizationUnit;

        @com.aliyun.core.annotation.NameInMap("OwnerUserId")
        private Long ownerUserId;

        @com.aliyun.core.annotation.NameInMap("ParentIdentifier")
        private String parentIdentifier;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Sans")
        private String sans;

        @com.aliyun.core.annotation.NameInMap("SerialNumber")
        private String serialNumber;

        @com.aliyun.core.annotation.NameInMap("Sha2")
        private String sha2;

        @com.aliyun.core.annotation.NameInMap("SignAlgorithm")
        private String signAlgorithm;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SubjectDN")
        private String subjectDN;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("X509Certificate")
        private String x509Certificate;

        @com.aliyun.core.annotation.NameInMap("Years")
        private Integer years;

        private Certificate(Builder builder) {
            this.afterDate = builder.afterDate;
            this.algorithm = builder.algorithm;
            this.beforeDate = builder.beforeDate;
            this.caCertChain = builder.caCertChain;
            this.certIssuedCount = builder.certIssuedCount;
            this.certMaxTime = builder.certMaxTime;
            this.certRemainingCount = builder.certRemainingCount;
            this.certTotalCount = builder.certTotalCount;
            this.certificateType = builder.certificateType;
            this.clusterId = builder.clusterId;
            this.commonName = builder.commonName;
            this.countryCode = builder.countryCode;
            this.crlDay = builder.crlDay;
            this.crlStatus = builder.crlStatus;
            this.crlUrl = builder.crlUrl;
            this.fullAlgorithm = builder.fullAlgorithm;
            this.identifier = builder.identifier;
            this.issuerType = builder.issuerType;
            this.keyIndex = builder.keyIndex;
            this.keySize = builder.keySize;
            this.locality = builder.locality;
            this.md5 = builder.md5;
            this.organization = builder.organization;
            this.organizationUnit = builder.organizationUnit;
            this.ownerUserId = builder.ownerUserId;
            this.parentIdentifier = builder.parentIdentifier;
            this.resourceGroupId = builder.resourceGroupId;
            this.sans = builder.sans;
            this.serialNumber = builder.serialNumber;
            this.sha2 = builder.sha2;
            this.signAlgorithm = builder.signAlgorithm;
            this.state = builder.state;
            this.status = builder.status;
            this.subjectDN = builder.subjectDN;
            this.tags = builder.tags;
            this.x509Certificate = builder.x509Certificate;
            this.years = builder.years;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Certificate create() {
            return builder().build();
        }

        /**
         * @return afterDate
         */
        public Long getAfterDate() {
            return this.afterDate;
        }

        /**
         * @return algorithm
         */
        public String getAlgorithm() {
            return this.algorithm;
        }

        /**
         * @return beforeDate
         */
        public Long getBeforeDate() {
            return this.beforeDate;
        }

        /**
         * @return caCertChain
         */
        public String getCaCertChain() {
            return this.caCertChain;
        }

        /**
         * @return certIssuedCount
         */
        public Long getCertIssuedCount() {
            return this.certIssuedCount;
        }

        /**
         * @return certMaxTime
         */
        public Integer getCertMaxTime() {
            return this.certMaxTime;
        }

        /**
         * @return certRemainingCount
         */
        public Long getCertRemainingCount() {
            return this.certRemainingCount;
        }

        /**
         * @return certTotalCount
         */
        public Long getCertTotalCount() {
            return this.certTotalCount;
        }

        /**
         * @return certificateType
         */
        public String getCertificateType() {
            return this.certificateType;
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return commonName
         */
        public String getCommonName() {
            return this.commonName;
        }

        /**
         * @return countryCode
         */
        public String getCountryCode() {
            return this.countryCode;
        }

        /**
         * @return crlDay
         */
        public Integer getCrlDay() {
            return this.crlDay;
        }

        /**
         * @return crlStatus
         */
        public String getCrlStatus() {
            return this.crlStatus;
        }

        /**
         * @return crlUrl
         */
        public String getCrlUrl() {
            return this.crlUrl;
        }

        /**
         * @return fullAlgorithm
         */
        public String getFullAlgorithm() {
            return this.fullAlgorithm;
        }

        /**
         * @return identifier
         */
        public String getIdentifier() {
            return this.identifier;
        }

        /**
         * @return issuerType
         */
        public String getIssuerType() {
            return this.issuerType;
        }

        /**
         * @return keyIndex
         */
        public Integer getKeyIndex() {
            return this.keyIndex;
        }

        /**
         * @return keySize
         */
        public Integer getKeySize() {
            return this.keySize;
        }

        /**
         * @return locality
         */
        public String getLocality() {
            return this.locality;
        }

        /**
         * @return md5
         */
        public String getMd5() {
            return this.md5;
        }

        /**
         * @return organization
         */
        public String getOrganization() {
            return this.organization;
        }

        /**
         * @return organizationUnit
         */
        public String getOrganizationUnit() {
            return this.organizationUnit;
        }

        /**
         * @return ownerUserId
         */
        public Long getOwnerUserId() {
            return this.ownerUserId;
        }

        /**
         * @return parentIdentifier
         */
        public String getParentIdentifier() {
            return this.parentIdentifier;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return sans
         */
        public String getSans() {
            return this.sans;
        }

        /**
         * @return serialNumber
         */
        public String getSerialNumber() {
            return this.serialNumber;
        }

        /**
         * @return sha2
         */
        public String getSha2() {
            return this.sha2;
        }

        /**
         * @return signAlgorithm
         */
        public String getSignAlgorithm() {
            return this.signAlgorithm;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subjectDN
         */
        public String getSubjectDN() {
            return this.subjectDN;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return x509Certificate
         */
        public String getX509Certificate() {
            return this.x509Certificate;
        }

        /**
         * @return years
         */
        public Integer getYears() {
            return this.years;
        }

        public static final class Builder {
            private Long afterDate; 
            private String algorithm; 
            private Long beforeDate; 
            private String caCertChain; 
            private Long certIssuedCount; 
            private Integer certMaxTime; 
            private Long certRemainingCount; 
            private Long certTotalCount; 
            private String certificateType; 
            private String clusterId; 
            private String commonName; 
            private String countryCode; 
            private Integer crlDay; 
            private String crlStatus; 
            private String crlUrl; 
            private String fullAlgorithm; 
            private String identifier; 
            private String issuerType; 
            private Integer keyIndex; 
            private Integer keySize; 
            private String locality; 
            private String md5; 
            private String organization; 
            private String organizationUnit; 
            private Long ownerUserId; 
            private String parentIdentifier; 
            private String resourceGroupId; 
            private String sans; 
            private String serialNumber; 
            private String sha2; 
            private String signAlgorithm; 
            private String state; 
            private String status; 
            private String subjectDN; 
            private java.util.List<Tags> tags; 
            private String x509Certificate; 
            private Integer years; 

            private Builder() {
            } 

            private Builder(Certificate model) {
                this.afterDate = model.afterDate;
                this.algorithm = model.algorithm;
                this.beforeDate = model.beforeDate;
                this.caCertChain = model.caCertChain;
                this.certIssuedCount = model.certIssuedCount;
                this.certMaxTime = model.certMaxTime;
                this.certRemainingCount = model.certRemainingCount;
                this.certTotalCount = model.certTotalCount;
                this.certificateType = model.certificateType;
                this.clusterId = model.clusterId;
                this.commonName = model.commonName;
                this.countryCode = model.countryCode;
                this.crlDay = model.crlDay;
                this.crlStatus = model.crlStatus;
                this.crlUrl = model.crlUrl;
                this.fullAlgorithm = model.fullAlgorithm;
                this.identifier = model.identifier;
                this.issuerType = model.issuerType;
                this.keyIndex = model.keyIndex;
                this.keySize = model.keySize;
                this.locality = model.locality;
                this.md5 = model.md5;
                this.organization = model.organization;
                this.organizationUnit = model.organizationUnit;
                this.ownerUserId = model.ownerUserId;
                this.parentIdentifier = model.parentIdentifier;
                this.resourceGroupId = model.resourceGroupId;
                this.sans = model.sans;
                this.serialNumber = model.serialNumber;
                this.sha2 = model.sha2;
                this.signAlgorithm = model.signAlgorithm;
                this.state = model.state;
                this.status = model.status;
                this.subjectDN = model.subjectDN;
                this.tags = model.tags;
                this.x509Certificate = model.x509Certificate;
                this.years = model.years;
            } 

            /**
             * <p>The expiration date of the CA certificate. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1665819958000</p>
             */
            public Builder afterDate(Long afterDate) {
                this.afterDate = afterDate;
                return this;
            }

            /**
             * <p>The encryption algorithm type of the CA certificate. Valid values:</p>
             * <ul>
             * <li><strong>RSA</strong>: RSA algorithm.</li>
             * <li><strong>ECC</strong>: ECC algorithm.</li>
             * <li><strong>SM2</strong>: SM2 algorithm.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>RSA</p>
             */
            public Builder algorithm(String algorithm) {
                this.algorithm = algorithm;
                return this;
            }

            /**
             * <p>The issuance date of the CA certificate. The value is a timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1634283958000</p>
             */
            public Builder beforeDate(Long beforeDate) {
                this.beforeDate = beforeDate;
                return this;
            }

            /**
             * <p>The complete certificate chain.</p>
             * 
             * <strong>example:</strong>
             * <p>-----BEGIN CERTIFICATE-----
             * -----END CERTIFICATE-----</p>
             * <p>-----BEGIN CERTIFICATE-----
             * -----END CERTIFICATE-----</p>
             * <p>-----BEGIN CERTIFICATE-----
             * -----END CERTIFICATE-----</p>
             */
            public Builder caCertChain(String caCertChain) {
                this.caCertChain = caCertChain;
                return this;
            }

            /**
             * <p>The number of certificates that have been issued by the private CA instance.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder certIssuedCount(Long certIssuedCount) {
                this.certIssuedCount = certIssuedCount;
                return this;
            }

            /**
             * <p>The maximum validity period of an issued certificate, which is specified by the certMaxTime parameter of the CA. Unit: days.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder certMaxTime(Integer certMaxTime) {
                this.certMaxTime = certMaxTime;
                return this;
            }

            /**
             * <p>The number of remaining certificate quotas that can be allocated.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder certRemainingCount(Long certRemainingCount) {
                this.certRemainingCount = certRemainingCount;
                return this;
            }

            /**
             * <p>The total number of purchased certificate quotas.</p>
             * 
             * <strong>example:</strong>
             * <p>40</p>
             */
            public Builder certTotalCount(Long certTotalCount) {
                this.certTotalCount = certTotalCount;
                return this;
            }

            /**
             * <p>The type of the CA certificate. Valid values:</p>
             * <ul>
             * <li><strong>ROOT</strong>: root CA certificate.</li>
             * <li><strong>SUB_ROOT</strong>: subordinate CA certificate.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SUB_ROOT</p>
             */
            public Builder certificateType(String certificateType) {
                this.certificateType = certificateType;
                return this;
            }

            /**
             * <p>The identifier of the hardware security module (HSM) cluster. This parameter is returned when the CA is enabled by using an HSM.</p>
             * 
             * <strong>example:</strong>
             * <p>XXX-id</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The common name or abbreviation of the organization associated with the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>Aliyun</p>
             */
            public Builder commonName(String commonName) {
                this.commonName = commonName;
                return this;
            }

            /**
             * <p>The country code of the organization associated with the CA certificate.</p>
             * <p>For more information about country codes, see the <strong>Country codes</strong> section in <a href="https://help.aliyun.com/document_detail/198289.html">Manage company information</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>CN</p>
             */
            public Builder countryCode(String countryCode) {
                this.countryCode = countryCode;
                return this;
            }

            /**
             * <p>The validity period of the CRL. Valid values: 1 to 365. Unit: days.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder crlDay(Integer crlDay) {
                this.crlDay = crlDay;
                return this;
            }

            /**
             * <p>The status of the certificate revocation list (CRL).</p>
             * 
             * <strong>example:</strong>
             * <p>ACTIVE</p>
             */
            public Builder crlStatus(String crlStatus) {
                this.crlStatus = crlStatus;
                return this;
            }

            /**
             * <p>The URL of the CRL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://crl-cn-publish.oss-cn-hangzhou.aliyuncs.com/pca/crl/1925647866611395/1ed40789-483f-6023-b6b8-29ddd3bb0a9a.crl">https://crl-cn-publish.oss-cn-hangzhou.aliyuncs.com/pca/crl/1925647866611395/1ed40789-483f-6023-b6b8-29ddd3bb0a9a.crl</a></p>
             */
            public Builder crlUrl(String crlUrl) {
                this.crlUrl = crlUrl;
                return this;
            }

            /**
             * <p>The algorithm that includes the key length.</p>
             * 
             * <strong>example:</strong>
             * <p>RSA_2048</p>
             */
            public Builder fullAlgorithm(String fullAlgorithm) {
                this.fullAlgorithm = fullAlgorithm;
                return this;
            }

            /**
             * <p>The unique identifier of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>160ae6bb538d538c70c01f81dcf2****</p>
             */
            public Builder identifier(String identifier) {
                this.identifier = identifier;
                return this;
            }

            /**
             * <p>The authority that issued the CA. Valid values:</p>
             * <ul>
             * <li>local: private certificate.</li>
             * <li>iTrusChina: compliant CA.</li>
             * <li>external: externally imported.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>local</p>
             */
            public Builder issuerType(String issuerType) {
                this.issuerType = issuerType;
                return this;
            }

            /**
             * <p>The index of the HSM key. This parameter is returned when the CA is enabled by using an HSM.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder keyIndex(Integer keyIndex) {
                this.keyIndex = keyIndex;
                return this;
            }

            /**
             * <p>The key length of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>2048</p>
             */
            public Builder keySize(Integer keySize) {
                this.keySize = keySize;
                return this;
            }

            /**
             * <p>The name of the city where the organization associated with the CA certificate is located.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou</p>
             */
            public Builder locality(String locality) {
                this.locality = locality;
                return this;
            }

            /**
             * <p>The MD5 fingerprint of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>160ae6bb538d538c70c01f81dcf2****</p>
             */
            public Builder md5(String md5) {
                this.md5 = md5;
                return this;
            }

            /**
             * <p>The name of the organization associated with the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun</p>
             */
            public Builder organization(String organization) {
                this.organization = organization;
                return this;
            }

            /**
             * <p>The name of the department in the organization associated with the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>Security</p>
             */
            public Builder organizationUnit(String organizationUnit) {
                this.organizationUnit = organizationUnit;
                return this;
            }

            /**
             * <p>The Alibaba Cloud account ID of the CA owner. This parameter is returned only when the CA is shared by another account to the current account.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder ownerUserId(Long ownerUserId) {
                this.ownerUserId = ownerUserId;
                return this;
            }

            /**
             * <p>The unique identifier of the root CA certificate that issued the CA certificate.</p>
             * <blockquote>
             * <p>This parameter is returned only when <strong>CertificateType</strong> is set to <strong>SUB_ROOT</strong>, which indicates a subordinate CA certificate.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1a83bcbb89e562885e40aa0108f5****</p>
             */
            public Builder parentIdentifier(String parentIdentifier) {
                this.parentIdentifier = parentIdentifier;
                return this;
            }

            /**
             * <p>The ID of the resource group to which the certificate belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-aek2pxd7ekpoo2y</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The subject alternative names (SANs) of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>test.com</p>
             */
            public Builder sans(String sans) {
                this.sans = sans;
                return this;
            }

            /**
             * <p>The serial number of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>70e3b2566d92805173767869727fb92e****</p>
             */
            public Builder serialNumber(String serialNumber) {
                this.serialNumber = serialNumber;
                return this;
            }

            /**
             * <p>The SHA-256 fingerprint of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>14dcc8afc7578e1fcec36d658f7e20de18f6957bbac42b373a66bc9de4e9****</p>
             */
            public Builder sha2(String sha2) {
                this.sha2 = sha2;
                return this;
            }

            /**
             * <p>The signature algorithm of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>SHA256WITHRSA</p>
             */
            public Builder signAlgorithm(String signAlgorithm) {
                this.signAlgorithm = signAlgorithm;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;The name of the province, municipality, or autonomous region where the organization associated with the CA certificate is located.
             * &lt;props=&quot;intl&quot;&gt;The name of the province or state where the organization associated with the CA certificate is located.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhejiang</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The status of the CA certificate. Valid values:</p>
             * <ul>
             * <li><strong>ISSUE</strong>: The certificate is issued.</li>
             * <li><strong>REVOKE</strong>: The certificate is revoked.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ISSUE</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The subject attributes of the CA certificate. The attributes include the following information:</p>
             * <ul>
             * <li><strong>C</strong>: the country code of the organization.</li>
             * <li><strong>O</strong>: the name of the organization.</li>
             * <li><strong>OU</strong>: the department in the organization.</li>
             * <li><strong>L</strong>: the city where the organization is located.
             * &lt;props=&quot;china&quot;&gt;- <strong>ST</strong>: the province, municipality, or autonomous region where the organization is located.
             * &lt;props=&quot;intl&quot;&gt;- <strong>ST</strong>: the province or state where the organization is located.</li>
             * <li><strong>CN</strong>: the common name or abbreviation of the organization.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>C=CN,O=aliyun,OU=Security,L=Hangzhou,ST=Zhejiang,CN=Aliyun</p>
             */
            public Builder subjectDN(String subjectDN) {
                this.subjectDN = subjectDN;
                return this;
            }

            /**
             * <p>The list of tags.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The content of the CA certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>-----BEGIN CERTIFICATE----- …… -----END CERTIFICATE-----</p>
             */
            public Builder x509Certificate(String x509Certificate) {
                this.x509Certificate = x509Certificate;
                return this;
            }

            /**
             * <p>The validity period of the CA certificate. Unit: years.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder years(Integer years) {
                this.years = years;
                return this;
            }

            public Certificate build() {
                return new Certificate(this);
            } 

        } 

    }
}
