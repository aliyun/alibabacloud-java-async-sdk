// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam20211201.models;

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
 * {@link GetInstanceLicenseResponseBody} extends {@link TeaModel}
 *
 * <p>GetInstanceLicenseResponseBody</p>
 */
public class GetInstanceLicenseResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("License")
    private License license;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetInstanceLicenseResponseBody(Builder builder) {
        this.license = builder.license;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetInstanceLicenseResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return license
     */
    public License getLicense() {
        return this.license;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private License license; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetInstanceLicenseResponseBody model) {
            this.license = model.license;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The license information.</p>
         */
        public Builder license(License license) {
            this.license = license;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0441BD79-92F3-53AA-8657-F8CE4A2B912A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetInstanceLicenseResponseBody build() {
            return new GetInstanceLicenseResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetInstanceLicenseResponseBody} extends {@link TeaModel}
     *
     * <p>GetInstanceLicenseResponseBody</p>
     */
    public static class InstanceLicenseDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionalAccessPolicyLicenseStatus")
        private String conditionalAccessPolicyLicenseStatus;

        @com.aliyun.core.annotation.NameInMap("IdentityGatewayLicenseStatus")
        @com.aliyun.core.annotation.Validation(maxLength = 8)
        private String identityGatewayLicenseStatus;

        @com.aliyun.core.annotation.NameInMap("M2mApplicationLicenseStatus")
        private String m2mApplicationLicenseStatus;

        @com.aliyun.core.annotation.NameInMap("M2mApplicationQuota")
        private Long m2mApplicationQuota;

        @com.aliyun.core.annotation.NameInMap("MimApplicationLicenseStatus")
        private String mimApplicationLicenseStatus;

        @com.aliyun.core.annotation.NameInMap("NetworkAccessEndpointQuota")
        private Long networkAccessEndpointQuota;

        @com.aliyun.core.annotation.NameInMap("PamActiveUserBaseQuota")
        private Long pamActiveUserBaseQuota;

        @com.aliyun.core.annotation.NameInMap("PamActiveUserPurchasedQuota")
        private Long pamActiveUserPurchasedQuota;

        @com.aliyun.core.annotation.NameInMap("PamElasticBillingEnabled")
        private Boolean pamElasticBillingEnabled;

        @com.aliyun.core.annotation.NameInMap("PamLicenseStatus")
        private String pamLicenseStatus;

        @com.aliyun.core.annotation.NameInMap("PrepaidActiveUserNumber")
        private Long prepaidActiveUserNumber;

        @com.aliyun.core.annotation.NameInMap("UserQuota")
        private Long userQuota;

        private InstanceLicenseDetail(Builder builder) {
            this.conditionalAccessPolicyLicenseStatus = builder.conditionalAccessPolicyLicenseStatus;
            this.identityGatewayLicenseStatus = builder.identityGatewayLicenseStatus;
            this.m2mApplicationLicenseStatus = builder.m2mApplicationLicenseStatus;
            this.m2mApplicationQuota = builder.m2mApplicationQuota;
            this.mimApplicationLicenseStatus = builder.mimApplicationLicenseStatus;
            this.networkAccessEndpointQuota = builder.networkAccessEndpointQuota;
            this.pamActiveUserBaseQuota = builder.pamActiveUserBaseQuota;
            this.pamActiveUserPurchasedQuota = builder.pamActiveUserPurchasedQuota;
            this.pamElasticBillingEnabled = builder.pamElasticBillingEnabled;
            this.pamLicenseStatus = builder.pamLicenseStatus;
            this.prepaidActiveUserNumber = builder.prepaidActiveUserNumber;
            this.userQuota = builder.userQuota;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceLicenseDetail create() {
            return builder().build();
        }

        /**
         * @return conditionalAccessPolicyLicenseStatus
         */
        public String getConditionalAccessPolicyLicenseStatus() {
            return this.conditionalAccessPolicyLicenseStatus;
        }

        /**
         * @return identityGatewayLicenseStatus
         */
        public String getIdentityGatewayLicenseStatus() {
            return this.identityGatewayLicenseStatus;
        }

        /**
         * @return m2mApplicationLicenseStatus
         */
        public String getM2mApplicationLicenseStatus() {
            return this.m2mApplicationLicenseStatus;
        }

        /**
         * @return m2mApplicationQuota
         */
        public Long getM2mApplicationQuota() {
            return this.m2mApplicationQuota;
        }

        /**
         * @return mimApplicationLicenseStatus
         */
        public String getMimApplicationLicenseStatus() {
            return this.mimApplicationLicenseStatus;
        }

        /**
         * @return networkAccessEndpointQuota
         */
        public Long getNetworkAccessEndpointQuota() {
            return this.networkAccessEndpointQuota;
        }

        /**
         * @return pamActiveUserBaseQuota
         */
        public Long getPamActiveUserBaseQuota() {
            return this.pamActiveUserBaseQuota;
        }

        /**
         * @return pamActiveUserPurchasedQuota
         */
        public Long getPamActiveUserPurchasedQuota() {
            return this.pamActiveUserPurchasedQuota;
        }

        /**
         * @return pamElasticBillingEnabled
         */
        public Boolean getPamElasticBillingEnabled() {
            return this.pamElasticBillingEnabled;
        }

        /**
         * @return pamLicenseStatus
         */
        public String getPamLicenseStatus() {
            return this.pamLicenseStatus;
        }

        /**
         * @return prepaidActiveUserNumber
         */
        public Long getPrepaidActiveUserNumber() {
            return this.prepaidActiveUserNumber;
        }

        /**
         * @return userQuota
         */
        public Long getUserQuota() {
            return this.userQuota;
        }

        public static final class Builder {
            private String conditionalAccessPolicyLicenseStatus; 
            private String identityGatewayLicenseStatus; 
            private String m2mApplicationLicenseStatus; 
            private Long m2mApplicationQuota; 
            private String mimApplicationLicenseStatus; 
            private Long networkAccessEndpointQuota; 
            private Long pamActiveUserBaseQuota; 
            private Long pamActiveUserPurchasedQuota; 
            private Boolean pamElasticBillingEnabled; 
            private String pamLicenseStatus; 
            private Long prepaidActiveUserNumber; 
            private Long userQuota; 

            private Builder() {
            } 

            private Builder(InstanceLicenseDetail model) {
                this.conditionalAccessPolicyLicenseStatus = model.conditionalAccessPolicyLicenseStatus;
                this.identityGatewayLicenseStatus = model.identityGatewayLicenseStatus;
                this.m2mApplicationLicenseStatus = model.m2mApplicationLicenseStatus;
                this.m2mApplicationQuota = model.m2mApplicationQuota;
                this.mimApplicationLicenseStatus = model.mimApplicationLicenseStatus;
                this.networkAccessEndpointQuota = model.networkAccessEndpointQuota;
                this.pamActiveUserBaseQuota = model.pamActiveUserBaseQuota;
                this.pamActiveUserPurchasedQuota = model.pamActiveUserPurchasedQuota;
                this.pamElasticBillingEnabled = model.pamElasticBillingEnabled;
                this.pamLicenseStatus = model.pamLicenseStatus;
                this.prepaidActiveUserNumber = model.prepaidActiveUserNumber;
                this.userQuota = model.userQuota;
            } 

            /**
             * <p>The conditional access license status.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder conditionalAccessPolicyLicenseStatus(String conditionalAccessPolicyLicenseStatus) {
                this.conditionalAccessPolicyLicenseStatus = conditionalAccessPolicyLicenseStatus;
                return this;
            }

            /**
             * <p>一级identity_gateway模块状态，enabled表示已开通，disabled表示未开通。</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder identityGatewayLicenseStatus(String identityGatewayLicenseStatus) {
                this.identityGatewayLicenseStatus = identityGatewayLicenseStatus;
                return this;
            }

            /**
             * <p>The M2M license status.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder m2mApplicationLicenseStatus(String m2mApplicationLicenseStatus) {
                this.m2mApplicationLicenseStatus = m2mApplicationLicenseStatus;
                return this;
            }

            /**
             * <p>The M2M application quota of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder m2mApplicationQuota(Long m2mApplicationQuota) {
                this.m2mApplicationQuota = m2mApplicationQuota;
                return this;
            }

            /**
             * <p>The machine identity status.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder mimApplicationLicenseStatus(String mimApplicationLicenseStatus) {
                this.mimApplicationLicenseStatus = mimApplicationLicenseStatus;
                return this;
            }

            /**
             * <p>The network access endpoint quota of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder networkAccessEndpointQuota(Long networkAccessEndpointQuota) {
                this.networkAccessEndpointQuota = networkAccessEndpointQuota;
                return this;
            }

            /**
             * <p>The base quota of monthly active users for PAM.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder pamActiveUserBaseQuota(Long pamActiveUserBaseQuota) {
                this.pamActiveUserBaseQuota = pamActiveUserBaseQuota;
                return this;
            }

            /**
             * <p>The additional quota of monthly active users purchased for PAM.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pamActiveUserPurchasedQuota(Long pamActiveUserPurchasedQuota) {
                this.pamActiveUserPurchasedQuota = pamActiveUserPurchasedQuota;
                return this;
            }

            /**
             * <p>Specifies whether elastic billing for PAM is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder pamElasticBillingEnabled(Boolean pamElasticBillingEnabled) {
                this.pamElasticBillingEnabled = pamElasticBillingEnabled;
                return this;
            }

            /**
             * <p>The Privileged Access Management (PAM) license status.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder pamLicenseStatus(String pamLicenseStatus) {
                this.pamLicenseStatus = pamLicenseStatus;
                return this;
            }

            /**
             * <p>The number of active users in the subscription plan.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder prepaidActiveUserNumber(Long prepaidActiveUserNumber) {
                this.prepaidActiveUserNumber = prepaidActiveUserNumber;
                return this;
            }

            /**
             * <p>The user quota of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder userQuota(Long userQuota) {
                this.userQuota = userQuota;
                return this;
            }

            public InstanceLicenseDetail build() {
                return new InstanceLicenseDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetInstanceLicenseResponseBody} extends {@link TeaModel}
     *
     * <p>GetInstanceLicenseResponseBody</p>
     */
    public static class License extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Edition")
        private String edition;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("InstanceLicenseDetail")
        private InstanceLicenseDetail instanceLicenseDetail;

        @com.aliyun.core.annotation.NameInMap("LicenseChargeType")
        private String licenseChargeType;

        @com.aliyun.core.annotation.NameInMap("LicenseConfigJson")
        private String licenseConfigJson;

        @com.aliyun.core.annotation.NameInMap("LicenseCreateTime")
        private Long licenseCreateTime;

        @com.aliyun.core.annotation.NameInMap("LicenseId")
        private String licenseId;

        @com.aliyun.core.annotation.NameInMap("LicenseStatus")
        private String licenseStatus;

        @com.aliyun.core.annotation.NameInMap("PurchaseChannel")
        private String purchaseChannel;

        @com.aliyun.core.annotation.NameInMap("PurchaseInstanceId")
        private String purchaseInstanceId;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("UserQuota")
        private Long userQuota;

        private License(Builder builder) {
            this.edition = builder.edition;
            this.endTime = builder.endTime;
            this.instanceLicenseDetail = builder.instanceLicenseDetail;
            this.licenseChargeType = builder.licenseChargeType;
            this.licenseConfigJson = builder.licenseConfigJson;
            this.licenseCreateTime = builder.licenseCreateTime;
            this.licenseId = builder.licenseId;
            this.licenseStatus = builder.licenseStatus;
            this.purchaseChannel = builder.purchaseChannel;
            this.purchaseInstanceId = builder.purchaseInstanceId;
            this.startTime = builder.startTime;
            this.userQuota = builder.userQuota;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static License create() {
            return builder().build();
        }

        /**
         * @return edition
         */
        public String getEdition() {
            return this.edition;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return instanceLicenseDetail
         */
        public InstanceLicenseDetail getInstanceLicenseDetail() {
            return this.instanceLicenseDetail;
        }

        /**
         * @return licenseChargeType
         */
        public String getLicenseChargeType() {
            return this.licenseChargeType;
        }

        /**
         * @return licenseConfigJson
         */
        public String getLicenseConfigJson() {
            return this.licenseConfigJson;
        }

        /**
         * @return licenseCreateTime
         */
        public Long getLicenseCreateTime() {
            return this.licenseCreateTime;
        }

        /**
         * @return licenseId
         */
        public String getLicenseId() {
            return this.licenseId;
        }

        /**
         * @return licenseStatus
         */
        public String getLicenseStatus() {
            return this.licenseStatus;
        }

        /**
         * @return purchaseChannel
         */
        public String getPurchaseChannel() {
            return this.purchaseChannel;
        }

        /**
         * @return purchaseInstanceId
         */
        public String getPurchaseInstanceId() {
            return this.purchaseInstanceId;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return userQuota
         */
        public Long getUserQuota() {
            return this.userQuota;
        }

        public static final class Builder {
            private String edition; 
            private Long endTime; 
            private InstanceLicenseDetail instanceLicenseDetail; 
            private String licenseChargeType; 
            private String licenseConfigJson; 
            private Long licenseCreateTime; 
            private String licenseId; 
            private String licenseStatus; 
            private String purchaseChannel; 
            private String purchaseInstanceId; 
            private Long startTime; 
            private Long userQuota; 

            private Builder() {
            } 

            private Builder(License model) {
                this.edition = model.edition;
                this.endTime = model.endTime;
                this.instanceLicenseDetail = model.instanceLicenseDetail;
                this.licenseChargeType = model.licenseChargeType;
                this.licenseConfigJson = model.licenseConfigJson;
                this.licenseCreateTime = model.licenseCreateTime;
                this.licenseId = model.licenseId;
                this.licenseStatus = model.licenseStatus;
                this.purchaseChannel = model.purchaseChannel;
                this.purchaseInstanceId = model.purchaseInstanceId;
                this.startTime = model.startTime;
                this.userQuota = model.userQuota;
            } 

            /**
             * <p>The edition of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>free</p>
             */
            public Builder edition(String edition) {
                this.edition = edition;
                return this;
            }

            /**
             * <p>The end date of the license validity period. The value is a UNIX timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1723996800000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The detailed license information of the instance.</p>
             */
            public Builder instanceLicenseDetail(InstanceLicenseDetail instanceLicenseDetail) {
                this.instanceLicenseDetail = instanceLicenseDetail;
                return this;
            }

            /**
             * <p>The billing method of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>prepay</p>
             */
            public Builder licenseChargeType(String licenseChargeType) {
                this.licenseChargeType = licenseChargeType;
                return this;
            }

            /**
             * <p>The JSON string of the detailed license configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;modules&quot;:[{&quot;features&quot;:[{&quot;name&quot;:&quot;urn:alibaba:idaas:license:module:ud:customField&quot;,&quot;status&quot;:&quot;enabled&quot;}]……{&quot;name&quot;:&quot;urn:alibaba:idaas:license:tag:enterprise&quot;,&quot;status&quot;:&quot;enabled&quot;}],&quot;version&quot;:&quot;1.0&quot;}</p>
             */
            public Builder licenseConfigJson(String licenseConfigJson) {
                this.licenseConfigJson = licenseConfigJson;
                return this;
            }

            /**
             * <p>The creation time of the license. The value is a UNIX timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1720509699000</p>
             */
            public Builder licenseCreateTime(Long licenseCreateTime) {
                this.licenseCreateTime = licenseCreateTime;
                return this;
            }

            /**
             * <p>The unique identifier of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>license_1234xxxx</p>
             */
            public Builder licenseId(String licenseId) {
                this.licenseId = licenseId;
                return this;
            }

            /**
             * <p>The status of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>valid</p>
             */
            public Builder licenseStatus(String licenseStatus) {
                this.licenseStatus = licenseStatus;
                return this;
            }

            /**
             * <p>The purchase channel of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>alibaba_cloud</p>
             */
            public Builder purchaseChannel(String purchaseChannel) {
                this.purchaseChannel = purchaseChannel;
                return this;
            }

            /**
             * <p>The unique identifier of the external commodity corresponding to the license.</p>
             * 
             * <strong>example:</strong>
             * <p>eiam-cn-xxxxx</p>
             */
            public Builder purchaseInstanceId(String purchaseInstanceId) {
                this.purchaseInstanceId = purchaseInstanceId;
                return this;
            }

            /**
             * <p>The start date of the license validity period. The value is a UNIX timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1720509699000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The user quota of the license.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder userQuota(Long userQuota) {
                this.userQuota = userQuota;
                return this;
            }

            public License build() {
                return new License(this);
            } 

        } 

    }
}
