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
 * {@link UpdateAlertEventIntegrationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateAlertEventIntegrationPolicyResponseBody</p>
 */
public class UpdateAlertEventIntegrationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicyId")
    private String alertEventIntegrationPolicyId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateAlertEventIntegrationPolicyResponseBody(Builder builder) {
        this.alertEventIntegrationPolicyId = builder.alertEventIntegrationPolicyId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertEventIntegrationPolicyResponseBody create() {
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

        private Builder(UpdateAlertEventIntegrationPolicyResponseBody model) {
            this.alertEventIntegrationPolicyId = model.alertEventIntegrationPolicyId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the integration.</p>
         * 
         * <strong>example:</strong>
         * <p>123123123</p>
         */
        public Builder alertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
            this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>111111-222-333-1111-33333</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateAlertEventIntegrationPolicyResponseBody build() {
            return new UpdateAlertEventIntegrationPolicyResponseBody(this);
        } 

    } 

}
