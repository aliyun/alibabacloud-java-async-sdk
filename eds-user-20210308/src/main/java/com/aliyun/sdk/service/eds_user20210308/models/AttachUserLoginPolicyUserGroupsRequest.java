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
 * {@link AttachUserLoginPolicyUserGroupsRequest} extends {@link RequestModel}
 *
 * <p>AttachUserLoginPolicyUserGroupsRequest</p>
 */
public class AttachUserLoginPolicyUserGroupsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyId")
    private String policyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserGroupIds")
    private java.util.List<String> userGroupIds;

    private AttachUserLoginPolicyUserGroupsRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.policyId = builder.policyId;
        this.userGroupIds = builder.userGroupIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AttachUserLoginPolicyUserGroupsRequest create() {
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
     * @return policyId
     */
    public String getPolicyId() {
        return this.policyId;
    }

    /**
     * @return userGroupIds
     */
    public java.util.List<String> getUserGroupIds() {
        return this.userGroupIds;
    }

    public static final class Builder extends Request.Builder<AttachUserLoginPolicyUserGroupsRequest, Builder> {
        private String businessChannel; 
        private String policyId; 
        private java.util.List<String> userGroupIds; 

        private Builder() {
            super();
        } 

        private Builder(AttachUserLoginPolicyUserGroupsRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.policyId = request.policyId;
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
         * <p>The ID of the logon policy to which you want to associate the user groups.</p>
         * 
         * <strong>example:</strong>
         * <p>up-89unlabdl****</p>
         */
        public Builder policyId(String policyId) {
            this.putQueryParameter("PolicyId", policyId);
            this.policyId = policyId;
            return this;
        }

        /**
         * <p>The list of user group IDs to associate.</p>
         */
        public Builder userGroupIds(java.util.List<String> userGroupIds) {
            this.putQueryParameter("UserGroupIds", userGroupIds);
            this.userGroupIds = userGroupIds;
            return this;
        }

        @Override
        public AttachUserLoginPolicyUserGroupsRequest build() {
            return new AttachUserLoginPolicyUserGroupsRequest(this);
        } 

    } 

}
