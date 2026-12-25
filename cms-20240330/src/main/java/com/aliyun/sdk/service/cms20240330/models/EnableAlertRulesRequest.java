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
 * {@link EnableAlertRulesRequest} extends {@link RequestModel}
 *
 * <p>EnableAlertRulesRequest</p>
 */
public class EnableAlertRulesRequest extends Request {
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

    private EnableAlertRulesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleIds = builder.alertRuleIds;
        this.partitionKey = builder.partitionKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EnableAlertRulesRequest create() {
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

    public static final class Builder extends Request.Builder<EnableAlertRulesRequest, Builder> {
        private String regionId; 
        private java.util.List<String> alertRuleIds; 
        private String partitionKey; 

        private Builder() {
            super();
        } 

        private Builder(EnableAlertRulesRequest request) {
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
         * <p>The list of unique IDs of the alert rules.</p>
         * <p>This parameter is required.</p>
         */
        public Builder alertRuleIds(java.util.List<String> alertRuleIds) {
            String alertRuleIdsShrink = shrink(alertRuleIds, "alertRuleIds", "json");
            this.putQueryParameter("alertRuleIds", alertRuleIdsShrink);
            this.alertRuleIds = alertRuleIds;
            return this;
        }

        /**
         * <p>The partition key to which the alert rules belong. If you specify a non-blank value, the system searches for each rule ID in alertRuleIds and matches the partition key in the rule record. If you omit this parameter or specify a blank value, the system searches only by rule ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder partitionKey(String partitionKey) {
            this.putQueryParameter("partitionKey", partitionKey);
            this.partitionKey = partitionKey;
            return this;
        }

        @Override
        public EnableAlertRulesRequest build() {
            return new EnableAlertRulesRequest(this);
        } 

    } 

}
