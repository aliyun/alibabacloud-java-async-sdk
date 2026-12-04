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
 * {@link UpdateCloudAccountRequest} extends {@link RequestModel}
 *
 * <p>UpdateCloudAccountRequest</p>
 */
public class UpdateCloudAccountRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String cloudAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountName")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String cloudAccountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudAccountOwner")
    private CloudAccountOwner cloudAccountOwner;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String instanceId;

    private UpdateCloudAccountRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.clientToken = builder.clientToken;
        this.cloudAccountId = builder.cloudAccountId;
        this.cloudAccountName = builder.cloudAccountName;
        this.cloudAccountOwner = builder.cloudAccountOwner;
        this.instanceId = builder.instanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCloudAccountRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return cloudAccountId
     */
    public String getCloudAccountId() {
        return this.cloudAccountId;
    }

    /**
     * @return cloudAccountName
     */
    public String getCloudAccountName() {
        return this.cloudAccountName;
    }

    /**
     * @return cloudAccountOwner
     */
    public CloudAccountOwner getCloudAccountOwner() {
        return this.cloudAccountOwner;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    public static final class Builder extends Request.Builder<UpdateCloudAccountRequest, Builder> {
        private String regionId; 
        private String clientToken; 
        private String cloudAccountId; 
        private String cloudAccountName; 
        private CloudAccountOwner cloudAccountOwner; 
        private String instanceId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateCloudAccountRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.clientToken = request.clientToken;
            this.cloudAccountId = request.cloudAccountId;
            this.cloudAccountName = request.cloudAccountName;
            this.cloudAccountOwner = request.cloudAccountOwner;
            this.instanceId = request.instanceId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Ensures the idempotence of the request. You can generate a parameter value from your client to ensure that the parameter value is unique among different requests. The ClientToken can contain only ASCII characters and cannot exceed 64 characters in length. For more information, see References: <a href="https://www.alibabacloud.com/help/zh/ecs/developer-reference/how-to-ensure-idempotence">How to ensure idempotence</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>client-token-example</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The cloud account ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ca_01kmegjc11qa1txxxxx</p>
         */
        public Builder cloudAccountId(String cloudAccountId) {
            this.putQueryParameter("CloudAccountId", cloudAccountId);
            this.cloudAccountId = cloudAccountId;
            return this;
        }

        /**
         * <p>The cloud account name.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_account_xxx</p>
         */
        public Builder cloudAccountName(String cloudAccountName) {
            this.putQueryParameter("CloudAccountName", cloudAccountName);
            this.cloudAccountName = cloudAccountName;
            return this;
        }

        /**
         * <p>The cloud account approval owner.</p>
         */
        public Builder cloudAccountOwner(CloudAccountOwner cloudAccountOwner) {
            this.putQueryParameter("CloudAccountOwner", cloudAccountOwner);
            this.cloudAccountOwner = cloudAccountOwner;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        @Override
        public UpdateCloudAccountRequest build() {
            return new UpdateCloudAccountRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateCloudAccountRequest} extends {@link TeaModel}
     *
     * <p>UpdateCloudAccountRequest</p>
     */
    public static class CloudAccountOwner extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("UserIds")
        private java.util.List<String> userIds;

        private CloudAccountOwner(Builder builder) {
            this.userIds = builder.userIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudAccountOwner create() {
            return builder().build();
        }

        /**
         * @return userIds
         */
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

        public static final class Builder {
            private java.util.List<String> userIds; 

            private Builder() {
            } 

            private Builder(CloudAccountOwner model) {
                this.userIds = model.userIds;
            } 

            /**
             * <p>The list of owner user IDs.</p>
             */
            public Builder userIds(java.util.List<String> userIds) {
                this.userIds = userIds;
                return this;
            }

            public CloudAccountOwner build() {
                return new CloudAccountOwner(this);
            } 

        } 

    }
}
