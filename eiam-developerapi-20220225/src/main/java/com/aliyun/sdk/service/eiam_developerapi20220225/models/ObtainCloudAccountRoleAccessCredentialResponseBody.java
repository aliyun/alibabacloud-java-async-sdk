// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam_developerapi20220225.models;

import com.aliyun.sdk.gateway.eiam.dev.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eiam.dev.models.*;

/**
 * 
 * {@link ObtainCloudAccountRoleAccessCredentialResponseBody} extends {@link TeaModel}
 *
 * <p>ObtainCloudAccountRoleAccessCredentialResponseBody</p>
 */
public class ObtainCloudAccountRoleAccessCredentialResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("cloudAccountId")
    private String cloudAccountId;

    @com.aliyun.core.annotation.NameInMap("cloudAccountRoleAccessCredential")
    private CloudAccountRoleAccessCredential cloudAccountRoleAccessCredential;

    @com.aliyun.core.annotation.NameInMap("cloudAccountRoleExternalId")
    private String cloudAccountRoleExternalId;

    @com.aliyun.core.annotation.NameInMap("cloudAccountRoleId")
    private String cloudAccountRoleId;

    @com.aliyun.core.annotation.NameInMap("cloudAccountRoleName")
    private String cloudAccountRoleName;

    @com.aliyun.core.annotation.NameInMap("cloudAccountVendorType")
    private String cloudAccountVendorType;

    private ObtainCloudAccountRoleAccessCredentialResponseBody(Builder builder) {
        this.cloudAccountId = builder.cloudAccountId;
        this.cloudAccountRoleAccessCredential = builder.cloudAccountRoleAccessCredential;
        this.cloudAccountRoleExternalId = builder.cloudAccountRoleExternalId;
        this.cloudAccountRoleId = builder.cloudAccountRoleId;
        this.cloudAccountRoleName = builder.cloudAccountRoleName;
        this.cloudAccountVendorType = builder.cloudAccountVendorType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObtainCloudAccountRoleAccessCredentialResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cloudAccountId
     */
    public String getCloudAccountId() {
        return this.cloudAccountId;
    }

    /**
     * @return cloudAccountRoleAccessCredential
     */
    public CloudAccountRoleAccessCredential getCloudAccountRoleAccessCredential() {
        return this.cloudAccountRoleAccessCredential;
    }

    /**
     * @return cloudAccountRoleExternalId
     */
    public String getCloudAccountRoleExternalId() {
        return this.cloudAccountRoleExternalId;
    }

    /**
     * @return cloudAccountRoleId
     */
    public String getCloudAccountRoleId() {
        return this.cloudAccountRoleId;
    }

    /**
     * @return cloudAccountRoleName
     */
    public String getCloudAccountRoleName() {
        return this.cloudAccountRoleName;
    }

    /**
     * @return cloudAccountVendorType
     */
    public String getCloudAccountVendorType() {
        return this.cloudAccountVendorType;
    }

    public static final class Builder {
        private String cloudAccountId; 
        private CloudAccountRoleAccessCredential cloudAccountRoleAccessCredential; 
        private String cloudAccountRoleExternalId; 
        private String cloudAccountRoleId; 
        private String cloudAccountRoleName; 
        private String cloudAccountVendorType; 

        private Builder() {
        } 

        private Builder(ObtainCloudAccountRoleAccessCredentialResponseBody model) {
            this.cloudAccountId = model.cloudAccountId;
            this.cloudAccountRoleAccessCredential = model.cloudAccountRoleAccessCredential;
            this.cloudAccountRoleExternalId = model.cloudAccountRoleExternalId;
            this.cloudAccountRoleId = model.cloudAccountRoleId;
            this.cloudAccountRoleName = model.cloudAccountRoleName;
            this.cloudAccountVendorType = model.cloudAccountVendorType;
        } 

        /**
         * <p>The cloud account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ca_01kmegjc11qa1txxxxx</p>
         */
        public Builder cloudAccountId(String cloudAccountId) {
            this.cloudAccountId = cloudAccountId;
            return this;
        }

        /**
         * <p>The temporary access credentials that can be used to assume the cloud account role.</p>
         */
        public Builder cloudAccountRoleAccessCredential(CloudAccountRoleAccessCredential cloudAccountRoleAccessCredential) {
            this.cloudAccountRoleAccessCredential = cloudAccountRoleAccessCredential;
            return this;
        }

        /**
         * <p>The business identifier of the cloud account role.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::xxx:role/role-test</p>
         */
        public Builder cloudAccountRoleExternalId(String cloudAccountRoleExternalId) {
            this.cloudAccountRoleExternalId = cloudAccountRoleExternalId;
            return this;
        }

        /**
         * <p>The cloud account role ID.</p>
         * 
         * <strong>example:</strong>
         * <p>carole_01kmek49aqxxxx</p>
         */
        public Builder cloudAccountRoleId(String cloudAccountRoleId) {
            this.cloudAccountRoleId = cloudAccountRoleId;
            return this;
        }

        /**
         * <p>The name of the cloud account role.</p>
         * 
         * <strong>example:</strong>
         * <p>role-test</p>
         */
        public Builder cloudAccountRoleName(String cloudAccountRoleName) {
            this.cloudAccountRoleName = cloudAccountRoleName;
            return this;
        }

        /**
         * <p>The cloud account type. Valid values:</p>
         * <ul>
         * <li>alibaba_cloud: Alibaba Cloud.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alibaba_cloud</p>
         */
        public Builder cloudAccountVendorType(String cloudAccountVendorType) {
            this.cloudAccountVendorType = cloudAccountVendorType;
            return this;
        }

        public ObtainCloudAccountRoleAccessCredentialResponseBody build() {
            return new ObtainCloudAccountRoleAccessCredentialResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ObtainCloudAccountRoleAccessCredentialResponseBody} extends {@link TeaModel}
     *
     * <p>ObtainCloudAccountRoleAccessCredentialResponseBody</p>
     */
    public static class AlibabaCloudStsToken extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessKeyId")
        private String accessKeyId;

        @com.aliyun.core.annotation.NameInMap("accessKeySecret")
        private String accessKeySecret;

        @com.aliyun.core.annotation.NameInMap("expiration")
        private String expiration;

        @com.aliyun.core.annotation.NameInMap("securityToken")
        private String securityToken;

        private AlibabaCloudStsToken(Builder builder) {
            this.accessKeyId = builder.accessKeyId;
            this.accessKeySecret = builder.accessKeySecret;
            this.expiration = builder.expiration;
            this.securityToken = builder.securityToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AlibabaCloudStsToken create() {
            return builder().build();
        }

        /**
         * @return accessKeyId
         */
        public String getAccessKeyId() {
            return this.accessKeyId;
        }

        /**
         * @return accessKeySecret
         */
        public String getAccessKeySecret() {
            return this.accessKeySecret;
        }

        /**
         * @return expiration
         */
        public String getExpiration() {
            return this.expiration;
        }

        /**
         * @return securityToken
         */
        public String getSecurityToken() {
            return this.securityToken;
        }

        public static final class Builder {
            private String accessKeyId; 
            private String accessKeySecret; 
            private String expiration; 
            private String securityToken; 

            private Builder() {
            } 

            private Builder(AlibabaCloudStsToken model) {
                this.accessKeyId = model.accessKeyId;
                this.accessKeySecret = model.accessKeySecret;
                this.expiration = model.expiration;
                this.securityToken = model.securityToken;
            } 

            /**
             * <p>The AccessKey ID.</p>
             * 
             * <strong>example:</strong>
             * <p>STS.NUgYrLnoC37mZZCNnAbez****</p>
             */
            public Builder accessKeyId(String accessKeyId) {
                this.accessKeyId = accessKeyId;
                return this;
            }

            /**
             * <p>The AccessKey secret.</p>
             * 
             * <strong>example:</strong>
             * <p>CVwjCkNzTMupZ8NbTCxCBRq3K16jtcWFTJAyBEv2****</p>
             */
            public Builder accessKeySecret(String accessKeySecret) {
                this.accessKeySecret = accessKeySecret;
                return this;
            }

            /**
             * <p>The time when the token expires. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-10-20T04:27:09Z</p>
             */
            public Builder expiration(String expiration) {
                this.expiration = expiration;
                return this;
            }

            /**
             * <p>The security token.</p>
             * 
             * <strong>example:</strong>
             * <p>CAIShwJ1q6Ft5B2yfSjIr5bSEsj4g7BihPWGWHz****</p>
             */
            public Builder securityToken(String securityToken) {
                this.securityToken = securityToken;
                return this;
            }

            public AlibabaCloudStsToken build() {
                return new AlibabaCloudStsToken(this);
            } 

        } 

    }
    /**
     * 
     * {@link ObtainCloudAccountRoleAccessCredentialResponseBody} extends {@link TeaModel}
     *
     * <p>ObtainCloudAccountRoleAccessCredentialResponseBody</p>
     */
    public static class AwsStsToken extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessKeyId")
        private String accessKeyId;

        @com.aliyun.core.annotation.NameInMap("expiration")
        private String expiration;

        @com.aliyun.core.annotation.NameInMap("secretAccessKey")
        private String secretAccessKey;

        @com.aliyun.core.annotation.NameInMap("sessionToken")
        private String sessionToken;

        private AwsStsToken(Builder builder) {
            this.accessKeyId = builder.accessKeyId;
            this.expiration = builder.expiration;
            this.secretAccessKey = builder.secretAccessKey;
            this.sessionToken = builder.sessionToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AwsStsToken create() {
            return builder().build();
        }

        /**
         * @return accessKeyId
         */
        public String getAccessKeyId() {
            return this.accessKeyId;
        }

        /**
         * @return expiration
         */
        public String getExpiration() {
            return this.expiration;
        }

        /**
         * @return secretAccessKey
         */
        public String getSecretAccessKey() {
            return this.secretAccessKey;
        }

        /**
         * @return sessionToken
         */
        public String getSessionToken() {
            return this.sessionToken;
        }

        public static final class Builder {
            private String accessKeyId; 
            private String expiration; 
            private String secretAccessKey; 
            private String sessionToken; 

            private Builder() {
            } 

            private Builder(AwsStsToken model) {
                this.accessKeyId = model.accessKeyId;
                this.expiration = model.expiration;
                this.secretAccessKey = model.secretAccessKey;
                this.sessionToken = model.sessionToken;
            } 

            /**
             * <p>The AccessKey ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ASIAYBGN7XJKRFOM****</p>
             */
            public Builder accessKeyId(String accessKeyId) {
                this.accessKeyId = accessKeyId;
                return this;
            }

            /**
             * <p>The time when the STS token expires. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-10-20T04:27:09Z</p>
             */
            public Builder expiration(String expiration) {
                this.expiration = expiration;
                return this;
            }

            /**
             * <p>The secret access key.</p>
             * 
             * <strong>example:</strong>
             * <p>CVwjCkNzTMupZ8NbTCxCBRq3K16jtcWFTJAyBEv2****</p>
             */
            public Builder secretAccessKey(String secretAccessKey) {
                this.secretAccessKey = secretAccessKey;
                return this;
            }

            /**
             * <p>The session token.</p>
             * 
             * <strong>example:</strong>
             * <p>FwoDYXdzEJzfSjIr5bSEsj4g7BihPWGWHz****</p>
             */
            public Builder sessionToken(String sessionToken) {
                this.sessionToken = sessionToken;
                return this;
            }

            public AwsStsToken build() {
                return new AwsStsToken(this);
            } 

        } 

    }
    /**
     * 
     * {@link ObtainCloudAccountRoleAccessCredentialResponseBody} extends {@link TeaModel}
     *
     * <p>ObtainCloudAccountRoleAccessCredentialResponseBody</p>
     */
    public static class TencentCloudStsToken extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("expiration")
        private String expiration;

        @com.aliyun.core.annotation.NameInMap("tmpSecretId")
        private String tmpSecretId;

        @com.aliyun.core.annotation.NameInMap("tmpSecretKey")
        private String tmpSecretKey;

        @com.aliyun.core.annotation.NameInMap("token")
        private String token;

        private TencentCloudStsToken(Builder builder) {
            this.expiration = builder.expiration;
            this.tmpSecretId = builder.tmpSecretId;
            this.tmpSecretKey = builder.tmpSecretKey;
            this.token = builder.token;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TencentCloudStsToken create() {
            return builder().build();
        }

        /**
         * @return expiration
         */
        public String getExpiration() {
            return this.expiration;
        }

        /**
         * @return tmpSecretId
         */
        public String getTmpSecretId() {
            return this.tmpSecretId;
        }

        /**
         * @return tmpSecretKey
         */
        public String getTmpSecretKey() {
            return this.tmpSecretKey;
        }

        /**
         * @return token
         */
        public String getToken() {
            return this.token;
        }

        public static final class Builder {
            private String expiration; 
            private String tmpSecretId; 
            private String tmpSecretKey; 
            private String token; 

            private Builder() {
            } 

            private Builder(TencentCloudStsToken model) {
                this.expiration = model.expiration;
                this.tmpSecretId = model.tmpSecretId;
                this.tmpSecretKey = model.tmpSecretKey;
                this.token = model.token;
            } 

            /**
             * <p>The time when the STS token expires. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-10-20T04:27:09Z</p>
             */
            public Builder expiration(String expiration) {
                this.expiration = expiration;
                return this;
            }

            /**
             * <p>The AccessKey ID.</p>
             * 
             * <strong>example:</strong>
             * <p>AKIDq2UjXVflTbnaxpFl0RFdN9yj****</p>
             */
            public Builder tmpSecretId(String tmpSecretId) {
                this.tmpSecretId = tmpSecretId;
                return this;
            }

            /**
             * <p>The secret access key.</p>
             * 
             * <strong>example:</strong>
             * <p>3fGkJjyI+ZHWTxnq8VJHtYGRg****</p>
             */
            public Builder tmpSecretKey(String tmpSecretKey) {
                this.tmpSecretKey = tmpSecretKey;
                return this;
            }

            /**
             * <p>The session token.</p>
             * 
             * <strong>example:</strong>
             * <p>aHv1Z6aO7sxRbV4G2vjAij50jdew5Kaa****</p>
             */
            public Builder token(String token) {
                this.token = token;
                return this;
            }

            public TencentCloudStsToken build() {
                return new TencentCloudStsToken(this);
            } 

        } 

    }
    /**
     * 
     * {@link ObtainCloudAccountRoleAccessCredentialResponseBody} extends {@link TeaModel}
     *
     * <p>ObtainCloudAccountRoleAccessCredentialResponseBody</p>
     */
    public static class CloudAccountRoleAccessCredential extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessCredentialExpiresAt")
        private Long accessCredentialExpiresAt;

        @com.aliyun.core.annotation.NameInMap("alibabaCloudStsToken")
        private AlibabaCloudStsToken alibabaCloudStsToken;

        @com.aliyun.core.annotation.NameInMap("awsStsToken")
        private AwsStsToken awsStsToken;

        @com.aliyun.core.annotation.NameInMap("tencentCloudStsToken")
        private TencentCloudStsToken tencentCloudStsToken;

        private CloudAccountRoleAccessCredential(Builder builder) {
            this.accessCredentialExpiresAt = builder.accessCredentialExpiresAt;
            this.alibabaCloudStsToken = builder.alibabaCloudStsToken;
            this.awsStsToken = builder.awsStsToken;
            this.tencentCloudStsToken = builder.tencentCloudStsToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudAccountRoleAccessCredential create() {
            return builder().build();
        }

        /**
         * @return accessCredentialExpiresAt
         */
        public Long getAccessCredentialExpiresAt() {
            return this.accessCredentialExpiresAt;
        }

        /**
         * @return alibabaCloudStsToken
         */
        public AlibabaCloudStsToken getAlibabaCloudStsToken() {
            return this.alibabaCloudStsToken;
        }

        /**
         * @return awsStsToken
         */
        public AwsStsToken getAwsStsToken() {
            return this.awsStsToken;
        }

        /**
         * @return tencentCloudStsToken
         */
        public TencentCloudStsToken getTencentCloudStsToken() {
            return this.tencentCloudStsToken;
        }

        public static final class Builder {
            private Long accessCredentialExpiresAt; 
            private AlibabaCloudStsToken alibabaCloudStsToken; 
            private AwsStsToken awsStsToken; 
            private TencentCloudStsToken tencentCloudStsToken; 

            private Builder() {
            } 

            private Builder(CloudAccountRoleAccessCredential model) {
                this.accessCredentialExpiresAt = model.accessCredentialExpiresAt;
                this.alibabaCloudStsToken = model.alibabaCloudStsToken;
                this.awsStsToken = model.awsStsToken;
                this.tencentCloudStsToken = model.tencentCloudStsToken;
            } 

            /**
             * <p>The expiration time of the temporary access credentials for the cloud account role. The value is a UNIX timestamp in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767196800</p>
             */
            public Builder accessCredentialExpiresAt(Long accessCredentialExpiresAt) {
                this.accessCredentialExpiresAt = accessCredentialExpiresAt;
                return this;
            }

            /**
             * <p>The temporary identity credential (STS token) used to assume the Alibaba Cloud RAM role.</p>
             * <blockquote>
             * <p>This parameter is returned only when the cloud account type associated with the cloud account role is Alibaba Cloud (alibaba_cloud).</p>
             * </blockquote>
             */
            public Builder alibabaCloudStsToken(AlibabaCloudStsToken alibabaCloudStsToken) {
                this.alibabaCloudStsToken = alibabaCloudStsToken;
                return this;
            }

            /**
             * <p>The STS token for the AWS role.</p>
             */
            public Builder awsStsToken(AwsStsToken awsStsToken) {
                this.awsStsToken = awsStsToken;
                return this;
            }

            /**
             * <p>The STS token for the Tencent Cloud role.</p>
             */
            public Builder tencentCloudStsToken(TencentCloudStsToken tencentCloudStsToken) {
                this.tencentCloudStsToken = tencentCloudStsToken;
                return this;
            }

            public CloudAccountRoleAccessCredential build() {
                return new CloudAccountRoleAccessCredential(this);
            } 

        } 

    }
}
