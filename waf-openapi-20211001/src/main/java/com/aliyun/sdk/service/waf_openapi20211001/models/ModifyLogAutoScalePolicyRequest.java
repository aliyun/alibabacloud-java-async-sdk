// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20211001.models;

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
 * {@link ModifyLogAutoScalePolicyRequest} extends {@link RequestModel}
 *
 * <p>ModifyLogAutoScalePolicyRequest</p>
 */
public class ModifyLogAutoScalePolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpandEnabled")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean expandEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpandMaxCapacityTB")
    @com.aliyun.core.annotation.Validation(maximum = 500)
    private Double expandMaxCapacityTB;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpandStepTB")
    @com.aliyun.core.annotation.Validation(maximum = 10)
    private Double expandStepTB;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpandThresholdPercent")
    @com.aliyun.core.annotation.Validation(maximum = 95, minimum = 50)
    private Integer expandThresholdPercent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceManagerResourceGroupId")
    private String resourceManagerResourceGroupId;

    private ModifyLogAutoScalePolicyRequest(Builder builder) {
        super(builder);
        this.expandEnabled = builder.expandEnabled;
        this.expandMaxCapacityTB = builder.expandMaxCapacityTB;
        this.expandStepTB = builder.expandStepTB;
        this.expandThresholdPercent = builder.expandThresholdPercent;
        this.instanceId = builder.instanceId;
        this.regionId = builder.regionId;
        this.resourceManagerResourceGroupId = builder.resourceManagerResourceGroupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyLogAutoScalePolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expandEnabled
     */
    public Boolean getExpandEnabled() {
        return this.expandEnabled;
    }

    /**
     * @return expandMaxCapacityTB
     */
    public Double getExpandMaxCapacityTB() {
        return this.expandMaxCapacityTB;
    }

    /**
     * @return expandStepTB
     */
    public Double getExpandStepTB() {
        return this.expandStepTB;
    }

    /**
     * @return expandThresholdPercent
     */
    public Integer getExpandThresholdPercent() {
        return this.expandThresholdPercent;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceManagerResourceGroupId
     */
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    public static final class Builder extends Request.Builder<ModifyLogAutoScalePolicyRequest, Builder> {
        private Boolean expandEnabled; 
        private Double expandMaxCapacityTB; 
        private Double expandStepTB; 
        private Integer expandThresholdPercent; 
        private String instanceId; 
        private String regionId; 
        private String resourceManagerResourceGroupId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyLogAutoScalePolicyRequest request) {
            super(request);
            this.expandEnabled = request.expandEnabled;
            this.expandMaxCapacityTB = request.expandMaxCapacityTB;
            this.expandStepTB = request.expandStepTB;
            this.expandThresholdPercent = request.expandThresholdPercent;
            this.instanceId = request.instanceId;
            this.regionId = request.regionId;
            this.resourceManagerResourceGroupId = request.resourceManagerResourceGroupId;
        } 

        /**
         * <p>Specifies whether to enable automatic scaling for log storage capacity. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: enables automatic scaling.</li>
         * <li><strong>false</strong>: disables automatic scaling.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder expandEnabled(Boolean expandEnabled) {
            this.putQueryParameter("ExpandEnabled", expandEnabled);
            this.expandEnabled = expandEnabled;
            return this;
        }

        /**
         * <p>The maximum log storage capacity for automatic scaling. Unit: TB. Valid values: 0.1 to 500. The value can be rounded to one decimal place. This parameter is required when <strong>ExpandEnabled</strong> is set to <strong>true</strong>.</p>
         * <blockquote>
         * <p>Automatic scaling stops when the capacity of the Logstore reaches or exceeds the specified upper limit.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder expandMaxCapacityTB(Double expandMaxCapacityTB) {
            this.putQueryParameter("ExpandMaxCapacityTB", expandMaxCapacityTB);
            this.expandMaxCapacityTB = expandMaxCapacityTB;
            return this;
        }

        /**
         * <p>The log storage capacity increment for each scaling event. Unit: TB. Valid values: 0.1 to 10. The value can be rounded to one decimal place. This parameter is required when <strong>ExpandEnabled</strong> is set to <strong>true</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        public Builder expandStepTB(Double expandStepTB) {
            this.putQueryParameter("ExpandStepTB", expandStepTB);
            this.expandStepTB = expandStepTB;
            return this;
        }

        /**
         * <p>The log usage threshold that triggers automatic scaling. Unit: percentage. Valid values: 50 to 95. This parameter is required when <strong>ExpandEnabled</strong> is set to <strong>true</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>70</p>
         */
        public Builder expandThresholdPercent(Integer expandThresholdPercent) {
            this.putQueryParameter("ExpandThresholdPercent", expandThresholdPercent);
            this.expandThresholdPercent = expandThresholdPercent;
            return this;
        }

        /**
         * <p>Instance ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query instance ID of the WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf_v3prepaid_public_cn-***</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The region where the WAF instance resides. Valid values:</p>
         * <ul>
         * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
         * </li>
         * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-dyrdyz****</p>
         */
        public Builder resourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
            this.putQueryParameter("ResourceManagerResourceGroupId", resourceManagerResourceGroupId);
            this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
            return this;
        }

        @Override
        public ModifyLogAutoScalePolicyRequest build() {
            return new ModifyLogAutoScalePolicyRequest(this);
        } 

    } 

}
