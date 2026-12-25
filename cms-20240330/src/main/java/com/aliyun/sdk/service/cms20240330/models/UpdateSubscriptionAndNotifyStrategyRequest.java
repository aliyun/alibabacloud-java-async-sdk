// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link UpdateSubscriptionAndNotifyStrategyRequest} extends {@link RequestModel}
 *
 * <p>UpdateSubscriptionAndNotifyStrategyRequest</p>
 */
public class UpdateSubscriptionAndNotifyStrategyRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private SubscriptionAndNotifyStrategyForModify body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private UpdateSubscriptionAndNotifyStrategyRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.body = builder.body;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSubscriptionAndNotifyStrategyRequest create() {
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
     * @return body
     */
    public SubscriptionAndNotifyStrategyForModify getBody() {
        return this.body;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<UpdateSubscriptionAndNotifyStrategyRequest, Builder> {
        private String regionId; 
        private SubscriptionAndNotifyStrategyForModify body; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSubscriptionAndNotifyStrategyRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.body = request.body;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The update content of the subscription and notification policy. The uuid field specifies the target policy, and the version field is used to verify the policy version. You can specify the basic information, subscription configuration, or notification configuration to be modified.</p>
         */
        public Builder body(SubscriptionAndNotifyStrategyForModify body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The identifier of the workspace to which the subscription and notification policy to be updated belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1234567890123456-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public UpdateSubscriptionAndNotifyStrategyRequest build() {
            return new UpdateSubscriptionAndNotifyStrategyRequest(this);
        } 

    } 

}
