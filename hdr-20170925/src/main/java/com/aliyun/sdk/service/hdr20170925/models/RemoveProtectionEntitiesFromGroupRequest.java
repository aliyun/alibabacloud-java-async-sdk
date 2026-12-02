// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link RemoveProtectionEntitiesFromGroupRequest} extends {@link RequestModel}
 *
 * <p>RemoveProtectionEntitiesFromGroupRequest</p>
 */
public class RemoveProtectionEntitiesFromGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DeletionProtection")
    private Boolean deletionProtection;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EntityIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String entityIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupId;

    private RemoveProtectionEntitiesFromGroupRequest(Builder builder) {
        super(builder);
        this.deletionProtection = builder.deletionProtection;
        this.entityIds = builder.entityIds;
        this.groupId = builder.groupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveProtectionEntitiesFromGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deletionProtection
     */
    public Boolean getDeletionProtection() {
        return this.deletionProtection;
    }

    /**
     * @return entityIds
     */
    public String getEntityIds() {
        return this.entityIds;
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    public static final class Builder extends Request.Builder<RemoveProtectionEntitiesFromGroupRequest, Builder> {
        private Boolean deletionProtection; 
        private String entityIds; 
        private String groupId; 

        private Builder() {
            super();
        } 

        private Builder(RemoveProtectionEntitiesFromGroupRequest request) {
            super(request);
            this.deletionProtection = request.deletionProtection;
            this.entityIds = request.entityIds;
            this.groupId = request.groupId;
        } 

        /**
         * <p>Specifies whether to enable deletion protection. Valid values: true and false.</p>
         */
        public Builder deletionProtection(Boolean deletionProtection) {
            this.putBodyParameter("DeletionProtection", deletionProtection);
            this.deletionProtection = deletionProtection;
            return this;
        }

        /**
         * <p>The protected instance IDs. Separate multiple IDs with commas. You can specify a maximum of 10 IDs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pi-0000000000001</p>
         */
        public Builder entityIds(String entityIds) {
            this.putBodyParameter("EntityIds", entityIds);
            this.entityIds = entityIds;
            return this;
        }

        /**
         * <p>The ID of the protection group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0000000000001</p>
         */
        public Builder groupId(String groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        @Override
        public RemoveProtectionEntitiesFromGroupRequest build() {
            return new RemoveProtectionEntitiesFromGroupRequest(this);
        } 

    } 

}
