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
 * {@link CreateAlertRuleResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAlertRuleResponseBody</p>
 */
public class CreateAlertRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertRuleId")
    private String alertRuleId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private CreateAlertRuleResponseBody(Builder builder) {
        this.alertRuleId = builder.alertRuleId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAlertRuleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertRuleId
     */
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String alertRuleId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateAlertRuleResponseBody model) {
            this.alertRuleId = model.alertRuleId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The unique ID of the newly created alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>a809e3c7-5db6-451a-80f8-bd0f07cf84a2</p>
         */
        public Builder alertRuleId(String alertRuleId) {
            this.alertRuleId = alertRuleId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>3430AE20-AFFF-597C-B553-2DF04B2933AA</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateAlertRuleResponseBody build() {
            return new CreateAlertRuleResponseBody(this);
        } 

    } 

}
