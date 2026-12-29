// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link CreateLoopieThreadResponseBody} extends {@link TeaModel}
 *
 * <p>CreateLoopieThreadResponseBody</p>
 */
public class CreateLoopieThreadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    private CreateLoopieThreadResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.threadId = builder.threadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLoopieThreadResponseBody create() {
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
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    public static final class Builder {
        private String requestId; 
        private String threadId; 

        private Builder() {
        } 

        private Builder(CreateLoopieThreadResponseBody model) {
            this.requestId = model.requestId;
            this.threadId = model.threadId;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-1234-5678-90AB-CDEF12345678</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the new session. Pass this value when you call CreateChat to send a message.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-abc123</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        public CreateLoopieThreadResponseBody build() {
            return new CreateLoopieThreadResponseBody(this);
        } 

    } 

}
