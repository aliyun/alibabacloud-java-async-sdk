// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpCreateTaskResponseBody} extends {@link TeaModel}
 *
 * <p>SddpCreateTaskResponseBody</p>
 */
public class SddpCreateTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Content")
    private Long content;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpCreateTaskResponseBody(Builder builder) {
        this.content = builder.content;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpCreateTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public Long getContent() {
        return this.content;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Long content; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpCreateTaskResponseBody model) {
            this.content = model.content;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The ID of the detection task returned after the task is created. If the task already exists, the ID of the existing task is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>452801</p>
         */
        public Builder content(Long content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to query the call history.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpCreateTaskResponseBody build() {
            return new SddpCreateTaskResponseBody(this);
        } 

    } 

}
