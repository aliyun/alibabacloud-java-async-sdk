// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link CloneStandardGroupRequest} extends {@link RequestModel}
 *
 * <p>CloneStandardGroupRequest</p>
 */
public class CloneStandardGroupRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(required = true)
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceGroupId;

    private CloneStandardGroupRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.description = builder.description;
        this.groupName = builder.groupName;
        this.sourceGroupId = builder.sourceGroupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CloneStandardGroupRequest create() {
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
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return groupName
     */
    public String getGroupName() {
        return this.groupName;
    }

    /**
     * @return sourceGroupId
     */
    public String getSourceGroupId() {
        return this.sourceGroupId;
    }

    public static final class Builder extends Request.Builder<CloneStandardGroupRequest, Builder> {
        private String regionId; 
        private String description; 
        private String groupName; 
        private String sourceGroupId; 

        private Builder() {
            super();
        } 

        private Builder(CloneStandardGroupRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.description = request.description;
            this.groupName = request.groupName;
            this.sourceGroupId = request.sourceGroupId;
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
         * <p>The description of the destination security rule set.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Group for instances in finance production environment</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the destination security rule set.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>finance-production</p>
         */
        public Builder groupName(String groupName) {
            this.putQueryParameter("GroupName", groupName);
            this.groupName = groupName;
            return this;
        }

        /**
         * <p>The ID of the source security rule set.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sourceGroupId(String sourceGroupId) {
            this.putQueryParameter("SourceGroupId", sourceGroupId);
            this.sourceGroupId = sourceGroupId;
            return this;
        }

        @Override
        public CloneStandardGroupRequest build() {
            return new CloneStandardGroupRequest(this);
        } 

    } 

}
