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
 * {@link UpdateAlertEventIntegrationPolicyTokenResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateAlertEventIntegrationPolicyTokenResponseBody</p>
 */
public class UpdateAlertEventIntegrationPolicyTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alertEventIntegrationPolicyId")
    private String alertEventIntegrationPolicyId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateAlertEventIntegrationPolicyTokenResponseBody(Builder builder) {
        this.alertEventIntegrationPolicyId = builder.alertEventIntegrationPolicyId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertEventIntegrationPolicyTokenResponseBody create() {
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

        private Builder(UpdateAlertEventIntegrationPolicyTokenResponseBody model) {
            this.alertEventIntegrationPolicyId = model.alertEventIntegrationPolicyId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The integration ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123123123123</p>
         */
        public Builder alertEventIntegrationPolicyId(String alertEventIntegrationPolicyId) {
            this.alertEventIntegrationPolicyId = alertEventIntegrationPolicyId;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateAlertEventIntegrationPolicyTokenResponseBody build() {
            return new UpdateAlertEventIntegrationPolicyTokenResponseBody(this);
        } 

    } 

}
