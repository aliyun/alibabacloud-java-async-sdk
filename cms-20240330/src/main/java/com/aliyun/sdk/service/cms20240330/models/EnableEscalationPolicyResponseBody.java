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
 * {@link EnableEscalationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>EnableEscalationPolicyResponseBody</p>
 */
public class EnableEscalationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private EnableEscalationPolicyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EnableEscalationPolicyResponseBody create() {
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

        private Builder(EnableEscalationPolicyResponseBody model) {
            this.requestId = model.requestId;
            this.uuid = model.uuid;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>7C3A12F0-2B56-4C81-9E43-11D9B234568A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the enabled upgrade policy, which is the same as the <code>uuid</code> in the request path.</p>
         * 
         * <strong>example:</strong>
         * <p>3f0a78b27c2d4e93a6f1d0c5b8e24719</p>
         */
        public Builder uuid(String uuid) {
            this.uuid = uuid;
            return this;
        }

        public EnableEscalationPolicyResponseBody build() {
            return new EnableEscalationPolicyResponseBody(this);
        } 

    } 

}
