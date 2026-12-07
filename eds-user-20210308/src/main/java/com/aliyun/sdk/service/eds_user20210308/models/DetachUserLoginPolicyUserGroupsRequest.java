// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link DetachUserLoginPolicyUserGroupsRequest} extends {@link RequestModel}
 *
 * <p>DetachUserLoginPolicyUserGroupsRequest</p>
 */
public class DetachUserLoginPolicyUserGroupsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserGroupIds")
    private java.util.List<String> userGroupIds;

    private DetachUserLoginPolicyUserGroupsRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.userGroupIds = builder.userGroupIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DetachUserLoginPolicyUserGroupsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return userGroupIds
     */
    public java.util.List<String> getUserGroupIds() {
        return this.userGroupIds;
    }

    public static final class Builder extends Request.Builder<DetachUserLoginPolicyUserGroupsRequest, Builder> {
        private String businessChannel; 
        private java.util.List<String> userGroupIds; 

        private Builder() {
            super();
        } 

        private Builder(DetachUserLoginPolicyUserGroupsRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.userGroupIds = request.userGroupIds;
        } 

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The list of user group IDs to dissociate.</p>
         */
        public Builder userGroupIds(java.util.List<String> userGroupIds) {
            this.putQueryParameter("UserGroupIds", userGroupIds);
            this.userGroupIds = userGroupIds;
            return this;
        }

        @Override
        public DetachUserLoginPolicyUserGroupsRequest build() {
            return new DetachUserLoginPolicyUserGroupsRequest(this);
        } 

    } 

}
