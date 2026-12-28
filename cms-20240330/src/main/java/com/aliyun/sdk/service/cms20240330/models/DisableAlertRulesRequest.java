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
 * {@link DisableAlertRulesRequest} extends {@link RequestModel}
 *
 * <p>DisableAlertRulesRequest</p>
 */
public class DisableAlertRulesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertRuleIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> alertRuleIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("partitionKey")
    private String partitionKey;

    private DisableAlertRulesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleIds = builder.alertRuleIds;
        this.partitionKey = builder.partitionKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableAlertRulesRequest create() {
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
     * @return alertRuleIds
     */
    public java.util.List<String> getAlertRuleIds() {
        return this.alertRuleIds;
    }

    /**
     * @return partitionKey
     */
    public String getPartitionKey() {
        return this.partitionKey;
    }

    public static final class Builder extends Request.Builder<DisableAlertRulesRequest, Builder> {
        private String regionId; 
        private java.util.List<String> alertRuleIds; 
        private String partitionKey; 

        private Builder() {
            super();
        } 

        private Builder(DisableAlertRulesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleIds = request.alertRuleIds;
            this.partitionKey = request.partitionKey;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The list of alert rule IDs.</p>
         * <p>This parameter is required.</p>
         */
        public Builder alertRuleIds(java.util.List<String> alertRuleIds) {
            String alertRuleIdsShrink = shrink(alertRuleIds, "alertRuleIds", "json");
            this.putQueryParameter("alertRuleIds", alertRuleIdsShrink);
            this.alertRuleIds = alertRuleIds;
            return this;
        }

        /**
         * <p>The partition key of the target alert rules. If you specify a partition key, the operation searches for the rules to disable by alert rule ID and partition key. If you omit or leave this parameter empty, the operation searches for the rules by alert rule ID.</p>
         * 
         * <strong>example:</strong>
         * <p>it-pk-20261201T093000</p>
         */
        public Builder partitionKey(String partitionKey) {
            this.putQueryParameter("partitionKey", partitionKey);
            this.partitionKey = partitionKey;
            return this;
        }

        @Override
        public DisableAlertRulesRequest build() {
            return new DisableAlertRulesRequest(this);
        } 

    } 

}
