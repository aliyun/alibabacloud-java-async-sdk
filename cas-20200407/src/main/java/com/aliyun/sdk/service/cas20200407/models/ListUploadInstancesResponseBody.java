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
 * {@link ListUploadInstancesResponseBody} extends {@link TeaModel}
 *
 * <p>ListUploadInstancesResponseBody</p>
 */
public class ListUploadInstancesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InstanceList")
    private java.util.List<InstanceList> instanceList;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListUploadInstancesResponseBody(Builder builder) {
        this.instanceList = builder.instanceList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUploadInstancesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceList
     */
    public java.util.List<InstanceList> getInstanceList() {
        return this.instanceList;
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
        private java.util.List<InstanceList> instanceList; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListUploadInstancesResponseBody model) {
            this.instanceList = model.instanceList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The instances.</p>
         */
        public Builder instanceList(java.util.List<InstanceList> instanceList) {
            this.instanceList = instanceList;
            return this;
        }

        /**
         * <p>The maximum number of entries to return for a single request. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next query. If this parameter is empty, no more results are available.</p>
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
         * <p>5D97F21E-2B95-4EA9-8A9B-2759E04A5B4C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of results.</p>
         * 
         * <strong>example:</strong>
         * <p>23</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListUploadInstancesResponseBody build() {
            return new ListUploadInstancesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListUploadInstancesResponseBody} extends {@link TeaModel}
     *
     * <p>ListUploadInstancesResponseBody</p>
     */
    public static class InstanceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Algorithm")
        private String algorithm;

        @com.aliyun.core.annotation.NameInMap("AllDomain")
        private String allDomain;

        @com.aliyun.core.annotation.NameInMap("Brand")
        private String brand;

        @com.aliyun.core.annotation.NameInMap("CertificateId")
        private Long certificateId;

        @com.aliyun.core.annotation.NameInMap("CertificateName")
        private String certificateName;

        @com.aliyun.core.annotation.NameInMap("CertificateStatus")
        private String certificateStatus;

        @com.aliyun.core.annotation.NameInMap("Domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Issuer")
        private String issuer;

        @com.aliyun.core.annotation.NameInMap("KeySize")
        private Integer keySize;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NotAfter")
        private Long notAfter;

        @com.aliyun.core.annotation.NameInMap("NotBefore")
        private Long notBefore;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Sans")
        private String sans;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TrusteeFlag")
        private Integer trusteeFlag;

        @com.aliyun.core.annotation.NameInMap("UpdatedCount")
        private Integer updatedCount;

        @com.aliyun.core.annotation.NameInMap("UploadInstanceId")
        private Long uploadInstanceId;

        private InstanceList(Builder builder) {
            this.algorithm = builder.algorithm;
            this.allDomain = builder.allDomain;
            this.brand = builder.brand;
            this.certificateId = builder.certificateId;
            this.certificateName = builder.certificateName;
            this.certificateStatus = builder.certificateStatus;
            this.domain = builder.domain;
            this.instanceId = builder.instanceId;
            this.issuer = builder.issuer;
            this.keySize = builder.keySize;
            this.name = builder.name;
            this.notAfter = builder.notAfter;
            this.notBefore = builder.notBefore;
            this.resourceGroupId = builder.resourceGroupId;
            this.sans = builder.sans;
            this.status = builder.status;
            this.trusteeFlag = builder.trusteeFlag;
            this.updatedCount = builder.updatedCount;
            this.uploadInstanceId = builder.uploadInstanceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceList create() {
            return builder().build();
        }

        /**
         * @return algorithm
         */
        public String getAlgorithm() {
            return this.algorithm;
        }

        /**
         * @return allDomain
         */
        public String getAllDomain() {
            return this.allDomain;
        }

        /**
         * @return brand
         */
        public String getBrand() {
            return this.brand;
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
         * @return certificateStatus
         */
        public String getCertificateStatus() {
            return this.certificateStatus;
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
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
         * @return name
         */
        public String getName() {
            return this.name;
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
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return trusteeFlag
         */
        public Integer getTrusteeFlag() {
            return this.trusteeFlag;
        }

        /**
         * @return updatedCount
         */
        public Integer getUpdatedCount() {
            return this.updatedCount;
        }

        /**
         * @return uploadInstanceId
         */
        public Long getUploadInstanceId() {
            return this.uploadInstanceId;
        }

        public static final class Builder {
            private String algorithm; 
            private String allDomain; 
            private String brand; 
            private Long certificateId; 
            private String certificateName; 
            private String certificateStatus; 
            private String domain; 
            private String instanceId; 
            private String issuer; 
            private Integer keySize; 
            private String name; 
            private Long notAfter; 
            private Long notBefore; 
            private String resourceGroupId; 
            private String sans; 
            private String status; 
            private Integer trusteeFlag; 
            private Integer updatedCount; 
            private Long uploadInstanceId; 

            private Builder() {
            } 

            private Builder(InstanceList model) {
                this.algorithm = model.algorithm;
                this.allDomain = model.allDomain;
                this.brand = model.brand;
                this.certificateId = model.certificateId;
                this.certificateName = model.certificateName;
                this.certificateStatus = model.certificateStatus;
                this.domain = model.domain;
                this.instanceId = model.instanceId;
                this.issuer = model.issuer;
                this.keySize = model.keySize;
                this.name = model.name;
                this.notAfter = model.notAfter;
                this.notBefore = model.notBefore;
                this.resourceGroupId = model.resourceGroupId;
                this.sans = model.sans;
                this.status = model.status;
                this.trusteeFlag = model.trusteeFlag;
                this.updatedCount = model.updatedCount;
                this.uploadInstanceId = model.uploadInstanceId;
            } 

            /**
             * <p>The key algorithm used by the CSR. Valid values: RSA, ECC, and SM2.</p>
             * 
             * <strong>example:</strong>
             * <p>RSA_2048</p>
             */
            public Builder algorithm(String algorithm) {
                this.algorithm = algorithm;
                return this;
            }

            /**
             * <p>All domain names.</p>
             * 
             * <strong>example:</strong>
             * <p>*.zlketang.com,zlketang.com</p>
             */
            public Builder allDomain(String allDomain) {
                this.allDomain = allDomain;
                return this;
            }

            /**
             * <p>The CA brand. Valid values: WoSign, CFCA, DigiCert, GeoTrust, GlobalSign, vTrus, and Alibaba.</p>
             * 
             * <strong>example:</strong>
             * <p>DigiCert</p>
             */
            public Builder brand(String brand) {
                this.brand = brand;
                return this;
            }

            /**
             * <p>The ID of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>18541349</p>
             */
            public Builder certificateId(Long certificateId) {
                this.certificateId = certificateId;
                return this;
            }

            /**
             * <p>The name of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>cert-13216408</p>
             */
            public Builder certificateName(String certificateName) {
                this.certificateName = certificateName;
                return this;
            }

            /**
             * <p>The status of the certificate. Valid values:</p>
             * <ul>
             * <li><strong>issued</strong>: issued</li>
             * <li><strong>revoked</strong>: revoked</li>
             * <li><strong>willExpire</strong>: about to expire</li>
             * <li><strong>expired</strong>: expired</li>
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
             * <p>The domain name associated with the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>test.com</p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>The ID of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cas_dv-cn-123</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The issuer.</p>
             * 
             * <strong>example:</strong>
             * <p>Sectigo Limited</p>
             */
            public Builder issuer(String issuer) {
                this.issuer = issuer;
                return this;
            }

            /**
             * <p>The length of the key algorithm.</p>
             * <ul>
             * <li>The length of the RSA algorithm is generally 2048, 3072, or 4096.</li>
             * <li>The length of the ECC and SM2 algorithms is generally 256.</li>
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
             * <p>The name of the contact.</p>
             * 
             * <strong>example:</strong>
             * <p>Wang Ao</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The end time of the certificate validity period.</p>
             * 
             * <strong>example:</strong>
             * <p>1800143999000</p>
             */
            public Builder notAfter(Long notAfter) {
                this.notAfter = notAfter;
                return this;
            }

            /**
             * <p>The start time of the certificate validity period.</p>
             * 
             * <strong>example:</strong>
             * <p>1774848538000</p>
             */
            public Builder notBefore(Long notBefore) {
                this.notBefore = notBefore;
                return this;
            }

            /**
             * <p>The ID of the resource group.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The subject alternative names (SANs) of the certificate.</p>
             * 
             * <strong>example:</strong>
             * <p>2019052465390263.ao.yrt-tech.com,<a href="http://www.2019052465390263.ao.yrt-tech.com">www.2019052465390263.ao.yrt-tech.com</a></p>
             */
            public Builder sans(String sans) {
                this.sans = sans;
                return this;
            }

            /**
             * <p>The instance status. Valid values:</p>
             * <ul>
             * <li><strong>inactive</strong>: not in use</li>
             * <li><strong>pending</strong>: under review, and the latest certificate is committed for review</li>
             * <li><strong>willExpire</strong>: the instance is about to expire</li>
             * <li><strong>expired</strong>: the instance has expired</li>
             * <li><strong>refund</strong>: refunded</li>
             * <li><strong>normal</strong>: normal</li>
             * <li><strong>closed</strong>: shutdown and unavailable</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>inactive</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>Specifies whether hosting is enabled.</p>
             * <p>Valid values:</p>
             * <ul>
             * <li>1: yes.</li>
             * <li>0: no.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder trusteeFlag(Integer trusteeFlag) {
                this.trusteeFlag = trusteeFlag;
                return this;
            }

            /**
             * <p>The number of cloud services where the certificate is deployed.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder updatedCount(Integer updatedCount) {
                this.updatedCount = updatedCount;
                return this;
            }

            /**
             * <p>The primary key of the uploaded instance.</p>
             * 
             * <strong>example:</strong>
             * <p>17893</p>
             */
            public Builder uploadInstanceId(Long uploadInstanceId) {
                this.uploadInstanceId = uploadInstanceId;
                return this;
            }

            public InstanceList build() {
                return new InstanceList(this);
            } 

        } 

    }
}
