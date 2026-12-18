// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeSearchServerlessConfResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSearchServerlessConfResponseBody</p>
 */
public class DescribeSearchServerlessConfResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    private String DBClusterId;

    @com.aliyun.core.annotation.NameInMap("DBSearchClusterId")
    private String DBSearchClusterId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ScaleMax")
    private String scaleMax;

    @com.aliyun.core.annotation.NameInMap("ScaleMin")
    private String scaleMin;

    @com.aliyun.core.annotation.NameInMap("ServerlessRuleCpuEnlargeThreshold")
    private Integer serverlessRuleCpuEnlargeThreshold;

    @com.aliyun.core.annotation.NameInMap("ServerlessRuleCpuShrinkThreshold")
    private Integer serverlessRuleCpuShrinkThreshold;

    @com.aliyun.core.annotation.NameInMap("ServerlessRuleMode")
    private String serverlessRuleMode;

    @com.aliyun.core.annotation.NameInMap("Switchs")
    private String switchs;

    @com.aliyun.core.annotation.NameInMap("TraditionalScaleMaxThreshold")
    private String traditionalScaleMaxThreshold;

    private DescribeSearchServerlessConfResponseBody(Builder builder) {
        this.DBClusterId = builder.DBClusterId;
        this.DBSearchClusterId = builder.DBSearchClusterId;
        this.requestId = builder.requestId;
        this.scaleMax = builder.scaleMax;
        this.scaleMin = builder.scaleMin;
        this.serverlessRuleCpuEnlargeThreshold = builder.serverlessRuleCpuEnlargeThreshold;
        this.serverlessRuleCpuShrinkThreshold = builder.serverlessRuleCpuShrinkThreshold;
        this.serverlessRuleMode = builder.serverlessRuleMode;
        this.switchs = builder.switchs;
        this.traditionalScaleMaxThreshold = builder.traditionalScaleMaxThreshold;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSearchServerlessConfResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return DBSearchClusterId
     */
    public String getDBSearchClusterId() {
        return this.DBSearchClusterId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scaleMax
     */
    public String getScaleMax() {
        return this.scaleMax;
    }

    /**
     * @return scaleMin
     */
    public String getScaleMin() {
        return this.scaleMin;
    }

    /**
     * @return serverlessRuleCpuEnlargeThreshold
     */
    public Integer getServerlessRuleCpuEnlargeThreshold() {
        return this.serverlessRuleCpuEnlargeThreshold;
    }

    /**
     * @return serverlessRuleCpuShrinkThreshold
     */
    public Integer getServerlessRuleCpuShrinkThreshold() {
        return this.serverlessRuleCpuShrinkThreshold;
    }

    /**
     * @return serverlessRuleMode
     */
    public String getServerlessRuleMode() {
        return this.serverlessRuleMode;
    }

    /**
     * @return switchs
     */
    public String getSwitchs() {
        return this.switchs;
    }

    /**
     * @return traditionalScaleMaxThreshold
     */
    public String getTraditionalScaleMaxThreshold() {
        return this.traditionalScaleMaxThreshold;
    }

    public static final class Builder {
        private String DBClusterId; 
        private String DBSearchClusterId; 
        private String requestId; 
        private String scaleMax; 
        private String scaleMin; 
        private Integer serverlessRuleCpuEnlargeThreshold; 
        private Integer serverlessRuleCpuShrinkThreshold; 
        private String serverlessRuleMode; 
        private String switchs; 
        private String traditionalScaleMaxThreshold; 

        private Builder() {
        } 

        private Builder(DescribeSearchServerlessConfResponseBody model) {
            this.DBClusterId = model.DBClusterId;
            this.DBSearchClusterId = model.DBSearchClusterId;
            this.requestId = model.requestId;
            this.scaleMax = model.scaleMax;
            this.scaleMin = model.scaleMin;
            this.serverlessRuleCpuEnlargeThreshold = model.serverlessRuleCpuEnlargeThreshold;
            this.serverlessRuleCpuShrinkThreshold = model.serverlessRuleCpuShrinkThreshold;
            this.serverlessRuleMode = model.serverlessRuleMode;
            this.switchs = model.switchs;
            this.traditionalScaleMaxThreshold = model.traditionalScaleMaxThreshold;
        } 

        /**
         * <p>The ID of the PolarDB primary cluster to which the Search cluster belongs. This corresponds to the DBClusterId parameter in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-bp10gr51qasnl****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The ID of the Search cluster queried through the association with the PolarDB primary cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>psc-2zeibw6eox3m****</p>
         */
        public Builder DBSearchClusterId(String DBSearchClusterId) {
            this.DBSearchClusterId = DBSearchClusterId;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to locate the request. This is not a background task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>5E71541A-6007-4DCC-A38A-F872C31FEB45</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The upper limit of additional elastic PCUs per node, in PCUs. This value does not include defined specifications. If the feature is enabled, this value indicates the current saved upper limit of additional elastic PCUs. If the feature is disabled, this value indicates the maximum allowed additional elastic PCUs for the instance, which serves as a reference for enabling the feature. A non-zero value does not indicate that the feature is enabled. Use TraditionalScaleMaxThreshold to validate the upper limit setting during modification.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        public Builder scaleMax(String scaleMax) {
            this.scaleMax = scaleMax;
            return this;
        }

        /**
         * <p>The lower limit of additional elastic PCUs per node, in PCUs. This value does not include defined specifications. If the feature is enabled, this value indicates the current saved lower limit of additional elastic PCUs. If the feature is disabled, this value is 0. You cannot determine whether the feature is enabled based solely on this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder scaleMin(String scaleMin) {
            this.scaleMin = scaleMin;
            return this;
        }

        /**
         * <p>The current saved CPU scale-up threshold of Search, in percentage. This field may not be returned if the feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder serverlessRuleCpuEnlargeThreshold(Integer serverlessRuleCpuEnlargeThreshold) {
            this.serverlessRuleCpuEnlargeThreshold = serverlessRuleCpuEnlargeThreshold;
            return this;
        }

        /**
         * <p>The current saved CPU scale-down threshold of Search, in percentage. This field may not be returned if the feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder serverlessRuleCpuShrinkThreshold(Integer serverlessRuleCpuShrinkThreshold) {
            this.serverlessRuleCpuShrinkThreshold = serverlessRuleCpuShrinkThreshold;
            return this;
        }

        /**
         * <p>The current saved elastic sensitivity of Search. Valid values: normal: Standard. flexible: Sensitive. This field may not be returned if the feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>normal</p>
         */
        public Builder serverlessRuleMode(String serverlessRuleMode) {
            this.serverlessRuleMode = serverlessRuleMode;
            return this;
        }

        /**
         * <p>The enabling status of Search Serverless. A value of 1 indicates that the feature is enabled. A value of 0 indicates that the feature is disabled or not enabled. This field does not indicate the current PCU usage or the execution status of background tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder switchs(String switchs) {
            this.switchs = switchs;
            return this;
        }

        /**
         * <p>The maximum allowed additional elastic PCUs for the current instance, in PCUs. This value does not include defined specifications. This value is returned regardless of whether the feature is enabled or disabled. It is used to validate ScaleMax and does not represent the current configuration value or actual usage. The value is dynamically determined based on global configurations, customer UID policies, and instance configurations. Instance configurations have the highest priority.</p>
         * 
         * <strong>example:</strong>
         * <p>28</p>
         */
        public Builder traditionalScaleMaxThreshold(String traditionalScaleMaxThreshold) {
            this.traditionalScaleMaxThreshold = traditionalScaleMaxThreshold;
            return this;
        }

        public DescribeSearchServerlessConfResponseBody build() {
            return new DescribeSearchServerlessConfResponseBody(this);
        } 

    } 

}
