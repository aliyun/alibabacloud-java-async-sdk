// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cas20200407.models;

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
 * {@link ListUploadInstanceCertificatesResponseBody} extends {@link TeaModel}
 *
 * <p>ListUploadInstanceCertificatesResponseBody</p>
 */
public class ListUploadInstanceCertificatesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CertificateList")
    private java.util.List<CertificateList> certificateList;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListUploadInstanceCertificatesResponseBody(Builder builder) {
        this.certificateList = builder.certificateList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUploadInstanceCertificatesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return certificateList
     */
    public java.util.List<CertificateList> getCertificateList() {
        return this.certificateList;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<CertificateList> certificateList; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListUploadInstanceCertificatesResponseBody model) {
            this.certificateList = model.certificateList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The certificate information.</p>
         */
        public Builder certificateList(java.util.List<CertificateList> certificateList) {
            this.certificateList = certificateList;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next query. If NextToken is empty, no more results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>1d2db86sca4384811e0b5e8707e68181f</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>EECA10D5-BD0F-4EF1-B3EA-B4578E5C6F8E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of certificate instances.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListUploadInstanceCertificatesResponseBody build() {
            return new ListUploadInstanceCertificatesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListUploadInstanceCertificatesResponseBody} extends {@link TeaModel}
     *
     * <p>ListUploadInstanceCertificatesResponseBody</p>
     */
    public static class CertificateList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Algorithm")
        private String algorithm;

        @com.aliyun.core.annotation.NameInMap("CertIdentifier")
        private String certIdentifier;

        @com.aliyun.core.annotation.NameInMap("CertificateId")
        private String certificateId;

        @com.aliyun.core.annotation.NameInMap("CertificateName")
        private String certificateName;

        @com.aliyun.core.annotation.NameInMap("CertificateSha")
        private String certificateSha;

        @com.aliyun.core.annotation.NameInMap("CertificateStatus")
        private String certificateStatus;

        @com.aliyun.core.annotation.NameInMap("CommonName")
        private String commonName;

        @com.aliyun.core.annotation.NameInMap("Domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("ExistPrivateKey")
        private Boolean existPrivateKey;

        @com.aliyun.core.annotation.NameInMap("FingerPrint")
        private String fingerPrint;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Issuer")
        private String issuer;

        @com.aliyun.core.annotation.NameInMap("KeySize")
        private Integer keySize;

        @com.aliyun.core.annotation.NameInMap("NotAfter")
        private Long notAfter;

        @com.aliyun.core.annotation.NameInMap("NotBefore")
        private Long notBefore;

        @com.aliyun.core.annotation.NameInMap("SerialNo")
        private String serialNo;

        @com.aliyun.core.annotation.NameInMap("Sha")
        private String sha;

        @com.aliyun.core.annotation.NameInMap("SignAlgorithm")
        private String signAlgorithm;

        @com.aliyun.core.annotation.NameInMap("SubjectAlternativeNames")
        private java.util.List<String> subjectAlternativeNames;

        @com.aliyun.core.annotation.NameInMap("UsingProductList")
        private java.util.List<String> usingProductList;

        private CertificateList(Builder builder) {
            this.algorithm = builder.algorithm;
            this.certIdentifier = builder.certIdentifier;
            this.certificateId = builder.certificateId;
            this.certificateName = builder.certificateName;
            this.certificateSha = builder.certificateSha;
            this.certificateStatus = builder.certificateStatus;
            this.commonName = builder.commonName;
            this.domain = builder.domain;
            this.existPrivateKey = builder.existPrivateKey;
            this.fingerPrint = builder.fingerPrint;
            this.instanceId = builder.instanceId;
            this.issuer = builder.issuer;
            this.keySize = builder.keySize;
            this.notAfter = builder.notAfter;
            this.notBefore = builder.notBefore;
            this.serialNo = builder.serialNo;
            this.sha = builder.sha;
            this.signAlgorithm = builder.signAlgorithm;
            this.subjectAlternativeNames = builder.subjectAlternativeNames;
            this.usingProductList = builder.usingProductList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CertificateList create() {
            return builder().build();
        }

        /**
         * @return algorithm
         */
        public String getAlgorithm() {
            return this.algorithm;
        }

        /**
         * @return certIdentifier
         */
        public String getCertIdentifier() {
            return this.certIdentifier;
        }

        /**
         * @return certificateId
         */
        public String getCertificateId() {
            return this.certificateId;
        }

        /**
         * @return certificateName
         */
        public String getCertificateName() {
            return this.certificateName;
        }

        /**
         * @return certificateSha
         */
        public String getCertificateSha() {
            return this.certificateSha;
        }

        /**
         * @return certificateStatus
         */
        public String getCertificateStatus() {
            return this.certificateStatus;
        }

        /**
         * @return commonName
         */
        public String getCommonName() {
            return this.commonName;
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        /**
         * @return existPrivateKey
         */
        public Boolean getExistPrivateKey() {
            return this.existPrivateKey;
        }

        /**
         * @return fingerPrint
         */
        public String getFingerPrint() {
            return this.fingerPrint;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return issuer
         */
        public String getIssuer() {
            return this.issuer;
        }

        /**
         * @return keySize
         */
        public Integer getKeySize() {
            return this.keySize;
        }

        /**
         * @return notAfter
         */
        public Long getNotAfter() {
            return this.notAfter;
        }

        /**
         * @return notBefore
         */
        public Long getNotBefore() {
            return this.notBefore;
        }

        /**
         * @return serialNo
         */
        public String getSerialNo() {
            return this.serialNo;
        }

        /**
         * @return sha
         */
        public String getSha() {
            return this.sha;
        }

        /**
         * @return signAlgorithm
         */
        public String getSignAlgorithm() {
            return this.signAlgorithm;
        }

        /**
         * @return subjectAlternativeNames
         */
        public java.util.List<String> getSubjectAlternativeNames() {
            return this.subjectAlternativeNames;
        }

        /**
         * @return usingProductList
         */
        public java.util.List<String> getUsingProductList() {
            return this.usingProductList;
        }

        public static final class Builder {
            private String algorithm; 
            private String certIdentifier; 
            private String certificateId; 
            private String certificateName; 
            private String certificateSha; 
            private String certificateStatus; 
            private String commonName; 
            private String domain; 
            private Boolean existPrivateKey; 
            private String fingerPrint; 
            private String instanceId; 
            private String issuer; 
            private Integer keySize; 
            private Long notAfter; 
            private Long notBefore; 
            private String serialNo; 
            private String sha; 
            private String signAlgorithm; 
            private java.util.List<String> subjectAlternativeNames; 
            private java.util.List<String> usingProductList; 

            private Builder() {
            } 

            private Builder(CertificateList model) {
                this.algorithm = model.algorithm;
                this.certIdentifier = model.certIdentifier;
                this.certificateId = model.certificateId;
                this.certificateName = model.certificateName;
                this.certificateSha = model.certificateSha;
                this.certificateStatus = model.certificateStatus;
                this.commonName = model.commonName;
                this.domain = model.domain;
                this.existPrivateKey = model.existPrivateKey;
                this.fingerPrint = model.fingerPrint;
                this.instanceId = model.instanceId;
                this.issuer = model.issuer;
                this.keySize = model.keySize;
                this.notAfter = model.notAfter;
                this.notBefore = model.notBefore;
                this.serialNo = model.serialNo;
                this.sha = model.sha;
                this.signAlgorithm = model.signAlgorithm;
                this.subjectAlternativeNames = model.subjectAlternativeNames;
                this.usingProductList = model.usingProductList;
            } 

            /**
             * <p>The encryption algorithm type of the certificate. Valid values:</p>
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
             * <p>The global certificate ID. The format is Certificate ID + &quot;-&quot; + Site region ID. This ID is commonly used across various Alibaba Cloud services.</p>
             * <ul>
             * <li>For the China site, the format is Certificate ID + &quot;-cn-hangzhou&quot;.</li>
             * <li>For the International site, the format is Certificate ID + &quot;-ap-southeast-1&quot;.</li>
             * </ul>
             * <p>For example, if the certificate ID is 123, the CertIdentifier for the China site is &quot;123-cn-hangzhou&quot;, and the CertIdentifier for the International site is &quot;123-ap-southeast-1&quot;.</p>
             * 
             * <strong>example:</strong>
             * <p>21589515-cn-hangzhou</p>
             */
            public Builder certIdentifier(String certIdentifier) {
                this.certIdentifier = certIdentifier;
                return this;
            }

            /**
             * <p>The ID of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>17281539</p>
             */
            public Builder certificateId(String certificateId) {
                this.certificateId = certificateId;
                return this;
            }

            /**
             * <p>The name of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder certificateName(String certificateName) {
                this.certificateName = certificateName;
                return this;
            }

            /**
             * <p>The SHA value of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>1d2db86sca4384811e0b5e8707e68181f</p>
             */
            public Builder certificateSha(String certificateSha) {
                this.certificateSha = certificateSha;
                return this;
            }

            /**
             * <p>The status of the certificate. Valid values:</p>
             * <ul>
             * <li><strong>issued</strong>: Issued.</li>
             * <li><strong>revoked</strong>: Revoked.</li>
             * <li><strong>willExpire</strong>: Expiring soon.</li>
             * <li><strong>expired</strong>: Expired.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>issued</p>
             */
            public Builder certificateStatus(String certificateStatus) {
                this.certificateStatus = certificateStatus;
                return this;
            }

            /**
             * <p>The common name of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>aliyun.com</p>
             */
            public Builder commonName(String commonName) {
                this.commonName = commonName;
                return this;
            }

            /**
             * <p>The domain names bound to the certificate. Multiple domain names are separated by commas.</p>
             * 
             * <strong>example:</strong>
             * <p>test.com</p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>Indicates whether the certificate has a private key. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Yes.</li>
             * <li><strong>false</strong>: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder existPrivateKey(Boolean existPrivateKey) {
                this.existPrivateKey = existPrivateKey;
                return this;
            }

            /**
             * <p>The public key fingerprint.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder fingerPrint(String fingerPrint) {
                this.fingerPrint = fingerPrint;
                return this;
            }

            /**
             * <p>The certificate instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cas-cn-v***</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The certificate issuer.</p>
             * 
             * <strong>example:</strong>
             * <p>DigiCert</p>
             */
            public Builder issuer(String issuer) {
                this.issuer = issuer;
                return this;
            }

            /**
             * <p>The key length of the algorithm.</p>
             * <ul>
             * <li>The length of the RSA algorithm is typically 2048, 3072, or 4096 bits.</li>
             * <li>The length of the ECC and SM2 algorithms is typically 256 bits.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>2048</p>
             */
            public Builder keySize(Integer keySize) {
                this.keySize = keySize;
                return this;
            }

            /**
             * <p>The end time of the certificate validity period.</p>
             * 
             * <strong>example:</strong>
             * <p>1749580567000</p>
             */
            public Builder notAfter(Long notAfter) {
                this.notAfter = notAfter;
                return this;
            }

            /**
             * <p>The start time of the certificate validity period.</p>
             * 
             * <strong>example:</strong>
             * <p>1760745600000</p>
             */
            public Builder notBefore(Long notBefore) {
                this.notBefore = notBefore;
                return this;
            }

            /**
             * <p>The certificate sequence number. This parameter is returned when the input parameter OrderType is set to CERT or UPLOAD.</p>
             * 
             * <strong>example:</strong>
             * <p>5e0f82eb73aae74e4017d637994640ee</p>
             */
            public Builder serialNo(String serialNo) {
                this.serialNo = serialNo;
                return this;
            }

            /**
             * <p>The branch name, tag name, or commit version.</p>
             * 
             * <strong>example:</strong>
             * <p>g_master</p>
             */
            public Builder sha(String sha) {
                this.sha = sha;
                return this;
            }

            /**
             * <p>The signature algorithm of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>SHA256WITHRSA</p>
             */
            public Builder signAlgorithm(String signAlgorithm) {
                this.signAlgorithm = signAlgorithm;
                return this;
            }

            /**
             * <p>The subject alternative names of the certificate.</p>
             */
            public Builder subjectAlternativeNames(java.util.List<String> subjectAlternativeNames) {
                this.subjectAlternativeNames = subjectAlternativeNames;
                return this;
            }

            /**
             * <p>The cloud services.</p>
             */
            public Builder usingProductList(java.util.List<String> usingProductList) {
                this.usingProductList = usingProductList;
                return this;
            }

            public CertificateList build() {
                return new CertificateList(this);
            } 

        } 

    }
}
