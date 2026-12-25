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
 * {@link GetEscalationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>GetEscalationPolicyResponseBody</p>
 */
public class GetEscalationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("escalationPolicy")
    private IncidentEscalationPolicyForView escalationPolicy;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetEscalationPolicyResponseBody(Builder builder) {
        this.escalationPolicy = builder.escalationPolicy;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEscalationPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return escalationPolicy
     */
    public IncidentEscalationPolicyForView getEscalationPolicy() {
        return this.escalationPolicy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private IncidentEscalationPolicyForView escalationPolicy; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetEscalationPolicyResponseBody model) {
            this.escalationPolicy = model.escalationPolicy;
            this.requestId = model.requestId;
        } 

        /**
         * escalationPolicy.
         */
        public Builder escalationPolicy(IncidentEscalationPolicyForView escalationPolicy) {
            this.escalationPolicy = escalationPolicy;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>01A1D000-2A3B-1C4D-8E5F-0123456789AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetEscalationPolicyResponseBody build() {
            return new GetEscalationPolicyResponseBody(this);
        } 

    } 

}
