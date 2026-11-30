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
 * {@link ModifySearchServerlessConfRequest} extends {@link RequestModel}
 *
 * <p>ModifySearchServerlessConfRequest</p>
 */
public class ModifySearchServerlessConfRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScaleMax")
    private String scaleMax;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScaleMin")
    private String scaleMin;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerlessRuleCpuEnlargeThreshold")
    private Integer serverlessRuleCpuEnlargeThreshold;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerlessRuleCpuShrinkThreshold")
    private Integer serverlessRuleCpuShrinkThreshold;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerlessRuleMode")
    private String serverlessRuleMode;

    private ModifySearchServerlessConfRequest(Builder builder) {
        super(builder);
        this.DBClusterId = builder.DBClusterId;
        this.scaleMax = builder.scaleMax;
        this.scaleMin = builder.scaleMin;
        this.serverlessRuleCpuEnlargeThreshold = builder.serverlessRuleCpuEnlargeThreshold;
        this.serverlessRuleCpuShrinkThreshold = builder.serverlessRuleCpuShrinkThreshold;
        this.serverlessRuleMode = builder.serverlessRuleMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifySearchServerlessConfRequest create() {
        return builder().build();
    }

@Override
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

    public static final class Builder extends Request.Builder<ModifySearchServerlessConfRequest, Builder> {
        private String DBClusterId; 
        private String scaleMax; 
        private String scaleMin; 
        private Integer serverlessRuleCpuEnlargeThreshold; 
        private Integer serverlessRuleCpuShrinkThreshold; 
        private String serverlessRuleMode; 

        private Builder() {
            super();
        } 

        private Builder(ModifySearchServerlessConfRequest request) {
            super(request);
            this.DBClusterId = request.DBClusterId;
            this.scaleMax = request.scaleMax;
            this.scaleMin = request.scaleMin;
            this.serverlessRuleCpuEnlargeThreshold = request.serverlessRuleCpuEnlargeThreshold;
            this.serverlessRuleCpuShrinkThreshold = request.serverlessRuleCpuShrinkThreshold;
            this.serverlessRuleMode = request.serverlessRuleMode;
        } 

        /**
         * <p>The ID of the parent PolarDB primary cluster. This ID is used to locate the associated Search cluster and is not the Search cluster ID. This operation only manages Search and does not synchronize with DB serverless.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pc-bp10gr51qasnl****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The upper limit of additional elastic resources for a single node, in PCUs. This limit does not include defined specifications. The value must be a non-negative number, a multiple of 0.5, greater than or equal to ScaleMin, and less than or equal to the TraditionalScaleMaxThreshold value returned by DescribeSearchServerlessConf. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is disabled and you want to enable it, you must specify both this parameter and ScaleMin. If you explicitly specify 0 for both this parameter and ScaleMin, a shutdown is performed if the feature is enabled, or the shutdown state is maintained if it is already in a shutdown state.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        public Builder scaleMax(String scaleMax) {
            this.putQueryParameter("ScaleMax", scaleMax);
            this.scaleMax = scaleMax;
            return this;
        }

        /**
         * <p>The lower limit of additional elastic resources for a single node, in PCUs. This limit does not include defined specifications. The value must be a non-negative number, a multiple of 0.5, and less than or equal to ScaleMax. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is disabled and you want to enable it, you must specify both this parameter and ScaleMax. If you explicitly specify 0 for both this parameter and ScaleMax, a shutdown is performed if the feature is enabled, or the shutdown state is maintained if it is already in a shutdown state.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder scaleMin(String scaleMin) {
            this.putQueryParameter("ScaleMin", scaleMin);
            this.scaleMin = scaleMin;
            return this;
        }

        /**
         * <p>The CPU scale-up threshold, in percentage. The value must be an integer from 0 to 100. The value must be at least 30 percentage points higher than the CPU scale-down threshold. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is being enabled and this parameter is not specified, the default configurations of the Search enabling flow are used. The default value is 80. The threshold is evaluated based on the elastic rule window and does not indicate that the scale-up is immediately completed when the threshold is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder serverlessRuleCpuEnlargeThreshold(Integer serverlessRuleCpuEnlargeThreshold) {
            this.putQueryParameter("ServerlessRuleCpuEnlargeThreshold", serverlessRuleCpuEnlargeThreshold);
            this.serverlessRuleCpuEnlargeThreshold = serverlessRuleCpuEnlargeThreshold;
            return this;
        }

        /**
         * <p>The CPU scale-down threshold, in percentage. The value must be an integer from 0 to 100. The value must be at least 30 percentage points lower than the CPU scale-up threshold. If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is being enabled and this parameter is not specified, the default configurations of the Search enabling flow are used. The default value is 50. The threshold is evaluated based on the elastic rule window and does not indicate that the scale-down is immediately completed when the threshold is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder serverlessRuleCpuShrinkThreshold(Integer serverlessRuleCpuShrinkThreshold) {
            this.putQueryParameter("ServerlessRuleCpuShrinkThreshold", serverlessRuleCpuShrinkThreshold);
            this.serverlessRuleCpuShrinkThreshold = serverlessRuleCpuShrinkThreshold;
            return this;
        }

        /**
         * <p>The elastic sensitivity of Search. Valid values: normal (standard) and flexible (sensitive). If the feature is enabled and this parameter is not specified, the original value is retained. If the feature is being enabled and this parameter is not specified, the default configurations of the Search enabling flow are used. This value is saved independently of the database, and automatic synchronization with the database is not performed.</p>
         * 
         * <strong>example:</strong>
         * <p>normal</p>
         */
        public Builder serverlessRuleMode(String serverlessRuleMode) {
            this.putQueryParameter("ServerlessRuleMode", serverlessRuleMode);
            this.serverlessRuleMode = serverlessRuleMode;
            return this;
        }

        @Override
        public ModifySearchServerlessConfRequest build() {
            return new ModifySearchServerlessConfRequest(this);
        } 

    } 

}
