// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link ModifyDiskPoolAttributeRequest} extends {@link RequestModel}
 *
 * <p>ModifyDiskPoolAttributeRequest</p>
 */
public class ModifyDiskPoolAttributeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DiskPoolId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String diskPoolId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DiskPoolName")
    private String diskPoolName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableAutoExpand")
    private Boolean enableAutoExpand;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpandTargetThreshold")
    private Double expandTargetThreshold;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpandTriggerFreeThreshold")
    private Double expandTriggerFreeThreshold;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private ModifyDiskPoolAttributeRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.diskPoolId = builder.diskPoolId;
        this.diskPoolName = builder.diskPoolName;
        this.enableAutoExpand = builder.enableAutoExpand;
        this.expandTargetThreshold = builder.expandTargetThreshold;
        this.expandTriggerFreeThreshold = builder.expandTriggerFreeThreshold;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDiskPoolAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return diskPoolId
     */
    public String getDiskPoolId() {
        return this.diskPoolId;
    }

    /**
     * @return diskPoolName
     */
    public String getDiskPoolName() {
        return this.diskPoolName;
    }

    /**
     * @return enableAutoExpand
     */
    public Boolean getEnableAutoExpand() {
        return this.enableAutoExpand;
    }

    /**
     * @return expandTargetThreshold
     */
    public Double getExpandTargetThreshold() {
        return this.expandTargetThreshold;
    }

    /**
     * @return expandTriggerFreeThreshold
     */
    public Double getExpandTriggerFreeThreshold() {
        return this.expandTriggerFreeThreshold;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<ModifyDiskPoolAttributeRequest, Builder> {
        private String clientToken; 
        private String diskPoolId; 
        private String diskPoolName; 
        private Boolean enableAutoExpand; 
        private Double expandTargetThreshold; 
        private Double expandTriggerFreeThreshold; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDiskPoolAttributeRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.diskPoolId = request.diskPoolId;
            this.diskPoolName = request.diskPoolName;
            this.enableAutoExpand = request.enableAutoExpand;
            this.expandTargetThreshold = request.expandTargetThreshold;
            this.expandTriggerFreeThreshold = request.expandTriggerFreeThreshold;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The client token that uniquely identifies the request.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-42665544****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The ID of the disk pool.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dp-xxxx</p>
         */
        public Builder diskPoolId(String diskPoolId) {
            this.putBodyParameter("DiskPoolId", diskPoolId);
            this.diskPoolId = diskPoolId;
            return this;
        }

        /**
         * <p>The name of the disk pool.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder diskPoolName(String diskPoolName) {
            this.putBodyParameter("DiskPoolName", diskPoolName);
            this.diskPoolName = diskPoolName;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic capacity expansion.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableAutoExpand(Boolean enableAutoExpand) {
            this.putBodyParameter("EnableAutoExpand", enableAutoExpand);
            this.enableAutoExpand = enableAutoExpand;
            return this;
        }

        /**
         * <p>The expansion step for automatic capacity expansion. The expanded capacity equals the total capacity of the disk pool multiplied by the expansion step. Valid values: 0.1 to 1, which indicates 10% to 100%.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        public Builder expandTargetThreshold(Double expandTargetThreshold) {
            this.putBodyParameter("ExpandTargetThreshold", expandTargetThreshold);
            this.expandTargetThreshold = expandTargetThreshold;
            return this;
        }

        /**
         * <p>The percentage of remaining capacity in the disk pool that triggers automatic expansion. When the remaining capacity percentage is less than or equal to this threshold, automatic expansion is triggered. Valid values: 0.1 to 0.5, which indicates 10% to 50%.</p>
         * 
         * <strong>example:</strong>
         * <p>0.2</p>
         */
        public Builder expandTriggerFreeThreshold(Double expandTriggerFreeThreshold) {
            this.putBodyParameter("ExpandTriggerFreeThreshold", expandTriggerFreeThreshold);
            this.expandTriggerFreeThreshold = expandTriggerFreeThreshold;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public ModifyDiskPoolAttributeRequest build() {
            return new ModifyDiskPoolAttributeRequest(this);
        } 

    } 

}
