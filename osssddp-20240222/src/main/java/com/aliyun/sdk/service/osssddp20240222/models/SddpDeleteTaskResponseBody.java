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
 * {@link SddpDeleteTaskResponseBody} extends {@link TeaModel}
 *
 * <p>SddpDeleteTaskResponseBody</p>
 */
public class SddpDeleteTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Deleted")
    private Boolean deleted;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpDeleteTaskResponseBody(Builder builder) {
        this.deleted = builder.deleted;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpDeleteTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deleted
     */
    public Boolean getDeleted() {
        return this.deleted;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean deleted; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpDeleteTaskResponseBody model) {
            this.deleted = model.deleted;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether the deletion request is processed. A value of true indicates that the corresponding task is deleted or did not exist.</p>
         */
        public Builder deleted(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }

        /**
         * <p>The unique ID of the request. You can use this ID to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpDeleteTaskResponseBody build() {
            return new SddpDeleteTaskResponseBody(this);
        } 

    } 

}
