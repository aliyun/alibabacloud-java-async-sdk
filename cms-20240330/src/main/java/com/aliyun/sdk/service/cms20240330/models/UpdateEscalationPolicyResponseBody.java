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
 * {@link UpdateEscalationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateEscalationPolicyResponseBody</p>
 */
public class UpdateEscalationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private UpdateEscalationPolicyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateEscalationPolicyResponseBody create() {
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

        private Builder(UpdateEscalationPolicyResponseBody model) {
            this.requestId = model.requestId;
            this.uuid = model.uuid;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>4D7A5C31-8E26-4B60-9F35-0AC172BD4E98</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the updated incident escalation policy. The value is the same as the <code>uuid</code> in the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>7db18a2c4e59473ea15c9b678203df40</p>
         */
        public Builder uuid(String uuid) {
            this.uuid = uuid;
            return this;
        }

        public UpdateEscalationPolicyResponseBody build() {
            return new UpdateEscalationPolicyResponseBody(this);
        } 

    } 

}
