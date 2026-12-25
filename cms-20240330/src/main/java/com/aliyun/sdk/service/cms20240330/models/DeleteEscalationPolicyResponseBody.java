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
 * {@link DeleteEscalationPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteEscalationPolicyResponseBody</p>
 */
public class DeleteEscalationPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private DeleteEscalationPolicyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteEscalationPolicyResponseBody create() {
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

        private Builder(DeleteEscalationPolicyResponseBody model) {
            this.requestId = model.requestId;
            this.uuid = model.uuid;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>6D9E4B18-C2A7-41F0-88B5-4E3D6CC1A280</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the deleted escalation policy, which is the same as the <code>uuid</code> in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>e317cd2170444fb187523ae50a9a690c</p>
         */
        public Builder uuid(String uuid) {
            this.uuid = uuid;
            return this;
        }

        public DeleteEscalationPolicyResponseBody build() {
            return new DeleteEscalationPolicyResponseBody(this);
        } 

    } 

}
