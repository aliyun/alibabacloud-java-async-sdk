// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link CreateUserCloudAccessRequest} extends {@link RequestModel}
 *
 * <p>CreateUserCloudAccessRequest</p>
 */
public class CreateUserCloudAccessRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccessDesc")
    private String cloudAccessDesc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccessKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cloudAccessKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccessSecret")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cloudAccessSecret;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cloudType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudUserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cloudUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KmsKeyRegion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String kmsKeyRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KmsMainKeyId")
    private String kmsMainKeyId;

    private CreateUserCloudAccessRequest(Builder builder) {
        super(builder);
        this.cloudAccessDesc = builder.cloudAccessDesc;
        this.cloudAccessKey = builder.cloudAccessKey;
        this.cloudAccessSecret = builder.cloudAccessSecret;
        this.cloudType = builder.cloudType;
        this.cloudUserId = builder.cloudUserId;
        this.kmsKeyRegion = builder.kmsKeyRegion;
        this.kmsMainKeyId = builder.kmsMainKeyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUserCloudAccessRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cloudAccessDesc
     */
    public String getCloudAccessDesc() {
        return this.cloudAccessDesc;
    }

    /**
     * @return cloudAccessKey
     */
    public String getCloudAccessKey() {
        return this.cloudAccessKey;
    }

    /**
     * @return cloudAccessSecret
     */
    public String getCloudAccessSecret() {
        return this.cloudAccessSecret;
    }

    /**
     * @return cloudType
     */
    public String getCloudType() {
        return this.cloudType;
    }

    /**
     * @return cloudUserId
     */
    public String getCloudUserId() {
        return this.cloudUserId;
    }

    /**
     * @return kmsKeyRegion
     */
    public String getKmsKeyRegion() {
        return this.kmsKeyRegion;
    }

    /**
     * @return kmsMainKeyId
     */
    public String getKmsMainKeyId() {
        return this.kmsMainKeyId;
    }

    public static final class Builder extends Request.Builder<CreateUserCloudAccessRequest, Builder> {
        private String cloudAccessDesc; 
        private String cloudAccessKey; 
        private String cloudAccessSecret; 
        private String cloudType; 
        private String cloudUserId; 
        private String kmsKeyRegion; 
        private String kmsMainKeyId; 

        private Builder() {
            super();
        } 

        private Builder(CreateUserCloudAccessRequest request) {
            super(request);
            this.cloudAccessDesc = request.cloudAccessDesc;
            this.cloudAccessKey = request.cloudAccessKey;
            this.cloudAccessSecret = request.cloudAccessSecret;
            this.cloudType = request.cloudType;
            this.cloudUserId = request.cloudUserId;
            this.kmsKeyRegion = request.kmsKeyRegion;
            this.kmsMainKeyId = request.kmsMainKeyId;
        } 

        /**
         * CloudAccessDesc.
         */
        public Builder cloudAccessDesc(String cloudAccessDesc) {
            this.putQueryParameter("CloudAccessDesc", cloudAccessDesc);
            this.cloudAccessDesc = cloudAccessDesc;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AKIAIOSFODNN****MPLE</p>
         */
        public Builder cloudAccessKey(String cloudAccessKey) {
            this.putQueryParameter("CloudAccessKey", cloudAccessKey);
            this.cloudAccessKey = cloudAccessKey;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>wJalrXUtnFEMI/K7MD****bPxRfiCYEXAMPLEKEY</p>
         */
        public Builder cloudAccessSecret(String cloudAccessSecret) {
            this.putQueryParameter("CloudAccessSecret", cloudAccessSecret);
            this.cloudAccessSecret = cloudAccessSecret;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>aws</p>
         */
        public Builder cloudType(String cloudType) {
            this.putQueryParameter("CloudType", cloudType);
            this.cloudType = cloudType;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder cloudUserId(String cloudUserId) {
            this.putQueryParameter("CloudUserId", cloudUserId);
            this.cloudUserId = cloudUserId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder kmsKeyRegion(String kmsKeyRegion) {
            this.putQueryParameter("KmsKeyRegion", kmsKeyRegion);
            this.kmsKeyRegion = kmsKeyRegion;
            return this;
        }

        /**
         * KmsMainKeyId.
         */
        public Builder kmsMainKeyId(String kmsMainKeyId) {
            this.putQueryParameter("KmsMainKeyId", kmsMainKeyId);
            this.kmsMainKeyId = kmsMainKeyId;
            return this;
        }

        @Override
        public CreateUserCloudAccessRequest build() {
            return new CreateUserCloudAccessRequest(this);
        } 

    } 

}
