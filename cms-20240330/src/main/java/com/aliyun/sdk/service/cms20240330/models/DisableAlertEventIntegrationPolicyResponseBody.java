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
 * {@link DisableAlertEventIntegrationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DisableAlertEventIntegrationPolicyResponseBody</p>
 */
public class DisableAlertEventIntegrationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicyId")
    private String alertEventIntegrationPolicyId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DisableAlertEventIntegrationPolicyResponseBody(Builder builder) {
        this.alertEventIntegrationPolicyId = builder.alertEventIntegrationPolicyId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableAlertEventIntegrationPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertEventIntegrationPolicyId
     */
    public String getAlertEventIntegrationPolicyId() {
        return this.alertEventIntegrationPolicyId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String alertEventIntegrationPolicyId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DisableAlertEventIntegrationPolicyResponseBody model) {
            this.alertEventIntegrationPolicyId = model.alertEventIntegrationPolicyId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the paused integration.</p>
         * 
         * <strong>example:</strong>
         * <p>11ebd9ef8b614829bcb492af2c941a3f</p>
         */
        public Builder alertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
            this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123-123-234-345-123</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DisableAlertEventIntegrationPolicyResponseBody build() {
            return new DisableAlertEventIntegrationPolicyResponseBody(this);
        } 

    } 

}
