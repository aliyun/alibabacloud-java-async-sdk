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
 * {@link DisableEscalationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DisableEscalationPolicyResponseBody</p>
 */
public class DisableEscalationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private DisableEscalationPolicyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableEscalationPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder {
        private String requestId; 
        private String uuid; 

        private Builder() {
        } 

        private Builder(DisableEscalationPolicyResponseBody model) {
            this.requestId = model.requestId;
            this.uuid = model.uuid;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>01A2BC34-56DE-4789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the successfully disabled upgrade policy, which is the same as the <code>uuid</code> in the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>7c4f2a19b6e84d50a3f18c2790d5e6ba</p>
         */
        public Builder uuid(String uuid) {
            this.uuid = uuid;
            return this;
        }

        public DisableEscalationPolicyResponseBody build() {
            return new DisableEscalationPolicyResponseBody(this);
        } 

    } 

}
