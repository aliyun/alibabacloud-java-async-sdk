// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.modelstudio20260210.models;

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
 * {@link SetPayAsYouGoQuotaRuleRequest} extends {@link RequestModel}
 *
 * <p>SetPayAsYouGoQuotaRuleRequest</p>
 */
public class SetPayAsYouGoQuotaRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("accSubObjType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accSubObjType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("accSubObjValues")
    private java.util.List<String> accSubObjValues;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private String alertStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertThresholdAmount")
    @com.aliyun.core.annotation.Validation(required = true)
    private Double alertThresholdAmount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    @com.aliyun.core.annotation.Validation(required = true)
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("thresholdAmount")
    @com.aliyun.core.annotation.Validation(required = true)
    private Double thresholdAmount;

    private SetPayAsYouGoQuotaRuleRequest(Builder builder) {
        super(builder);
        this.accSubObjType = builder.accSubObjType;
        this.accSubObjValues = builder.accSubObjValues;
        this.alertStatus = builder.alertStatus;
        this.alertThresholdAmount = builder.alertThresholdAmount;
        this.status = builder.status;
        this.thresholdAmount = builder.thresholdAmount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetPayAsYouGoQuotaRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accSubObjType
     */
    public String getAccSubObjType() {
        return this.accSubObjType;
    }

    /**
     * @return accSubObjValues
     */
    public java.util.List<String> getAccSubObjValues() {
        return this.accSubObjValues;
    }

    /**
     * @return alertStatus
     */
    public String getAlertStatus() {
        return this.alertStatus;
    }

    /**
     * @return alertThresholdAmount
     */
    public Double getAlertThresholdAmount() {
        return this.alertThresholdAmount;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return thresholdAmount
     */
    public Double getThresholdAmount() {
        return this.thresholdAmount;
    }

    public static final class Builder extends Request.Builder<SetPayAsYouGoQuotaRuleRequest, Builder> {
        private String accSubObjType; 
        private java.util.List<String> accSubObjValues; 
        private String alertStatus; 
        private Double alertThresholdAmount; 
        private String status; 
        private Double thresholdAmount; 

        private Builder() {
            super();
        } 

        private Builder(SetPayAsYouGoQuotaRuleRequest request) {
            super(request);
            this.accSubObjType = request.accSubObjType;
            this.accSubObjValues = request.accSubObjValues;
            this.alertStatus = request.alertStatus;
            this.alertThresholdAmount = request.alertThresholdAmount;
            this.status = request.status;
            this.thresholdAmount = request.thresholdAmount;
        } 

        /**
         * <p>The budget object type. Valid values:</p>
         * <ul>
         * <li><p>uid</p>
         * </li>
         * <li><p>workSpaceId</p>
         * </li>
         * <li><p>apiKeyId</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>workSpaceId</p>
         */
        public Builder accSubObjType(String accSubObjType) {
            this.putQueryParameter("accSubObjType", accSubObjType);
            this.accSubObjType = accSubObjType;
            return this;
        }

        /**
         * <p>The list of budget objects.</p>
         * <ul>
         * <li><p>If accSubObjType is set to uid, specify the UID of the Alibaba Cloud account that initiates the request.</p>
         * </li>
         * <li><p>If accSubObjType is set to workSpaceId, specify the workspace ID.</p>
         * </li>
         * <li><p>If accSubObjType is set to apiKeyId, specify the API key ID.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ws-123abc&quot;]</p>
         */
        public Builder accSubObjValues(java.util.List<String> accSubObjValues) {
            String accSubObjValuesShrink = shrink(accSubObjValues, "accSubObjValues", "json");
            this.putQueryParameter("accSubObjValues", accSubObjValuesShrink);
            this.accSubObjValues = accSubObjValues;
            return this;
        }

        /**
         * <p>The status of the alert rule. Valid values:</p>
         * <ul>
         * <li><p>active: Valid.</p>
         * </li>
         * <li><p>disabled: Disabled.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        public Builder alertStatus(String alertStatus) {
            this.putQueryParameter("alertStatus", alertStatus);
            this.alertStatus = alertStatus;
            return this;
        }

        /**
         * <p>The budget alert threshold. Specify a percentage value. For example, to set the alert threshold to 80%, enter 80.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder alertThresholdAmount(Double alertThresholdAmount) {
            this.putQueryParameter("alertThresholdAmount", alertThresholdAmount);
            this.alertThresholdAmount = alertThresholdAmount;
            return this;
        }

        /**
         * <p>Specifies whether to immediately stop services when the budget is reached. Valid values:</p>
         * <ul>
         * <li><p>active: Enabled.</p>
         * </li>
         * <li><p>disabled: Disabled.</p>
         * <blockquote>
         * <p>Notice: If AlertStatus is set to disabled, the server forcibly sets this parameter to disabled. If alerting is disabled, the start and stop feature is also disabled.</p>
         * </blockquote>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The upper limit threshold of the budget. Unit: CNY or USD, depending on the currency of the customer.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder thresholdAmount(Double thresholdAmount) {
            this.putQueryParameter("thresholdAmount", thresholdAmount);
            this.thresholdAmount = thresholdAmount;
            return this;
        }

        @Override
        public SetPayAsYouGoQuotaRuleRequest build() {
            return new SetPayAsYouGoQuotaRuleRequest(this);
        } 

    } 

}
