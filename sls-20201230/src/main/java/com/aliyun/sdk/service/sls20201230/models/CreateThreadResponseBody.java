// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link CreateThreadResponseBody} extends {@link TeaModel}
 *
 * <p>CreateThreadResponseBody</p>
 */
public class CreateThreadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    private CreateThreadResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.threadId = builder.threadId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateThreadResponseBody create() {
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

        private Builder(CreateThreadResponseBody model) {
            this.requestId = model.requestId;
            this.threadId = model.threadId;
        } 

        /**
         * <p>The ID of the request, which is used to locate the call during troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>5B0A6B60BB6EE39764D458B5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the newly created thread. It is used when you initiate a conversation by calling CreateChat, or when you query, modify, or delete the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        public CreateThreadResponseBody build() {
            return new CreateThreadResponseBody(this);
        } 

    } 

}
