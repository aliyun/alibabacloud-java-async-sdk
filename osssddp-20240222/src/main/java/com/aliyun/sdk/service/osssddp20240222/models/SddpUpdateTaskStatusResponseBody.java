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
 * {@link SddpUpdateTaskStatusResponseBody} extends {@link TeaModel}
 *
 * <p>SddpUpdateTaskStatusResponseBody</p>
 */
public class SddpUpdateTaskStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Updated")
    private Boolean updated;

    private SddpUpdateTaskStatusResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.updated = builder.updated;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpUpdateTaskStatusResponseBody create() {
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
     * @return updated
     */
    public Boolean getUpdated() {
        return this.updated;
    }

    public static final class Builder {
        private String requestId; 
        private Boolean updated; 

        private Builder() {
        } 

        private Builder(SddpUpdateTaskStatusResponseBody model) {
            this.requestId = model.requestId;
            this.updated = model.updated;
        } 

        /**
         * <p>The unique identifier of the request. You can use the ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the task status has been updated. A value of true indicates that the request was successfully processed.</p>
         */
        public Builder updated(Boolean updated) {
            this.updated = updated;
            return this;
        }

        public SddpUpdateTaskStatusResponseBody build() {
            return new SddpUpdateTaskStatusResponseBody(this);
        } 

    } 

}
