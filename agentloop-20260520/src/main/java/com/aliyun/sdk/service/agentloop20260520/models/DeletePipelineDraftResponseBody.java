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
 * {@link DeletePipelineDraftResponseBody} extends {@link TeaModel}
 *
 * <p>DeletePipelineDraftResponseBody</p>
 */
public class DeletePipelineDraftResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("deleted")
    private Boolean deleted;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DeletePipelineDraftResponseBody(Builder builder) {
        this.deleted = builder.deleted;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeletePipelineDraftResponseBody create() {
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

        private Builder(DeletePipelineDraftResponseBody model) {
            this.deleted = model.deleted;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether a record was actually deleted. A value of true indicates that the record was deleted. A value of false indicates that the draft did not originally exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder deleted(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }

        /**
         * <p>The request ID used to trace the call.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-4D4E-8F60-0123456789AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DeletePipelineDraftResponseBody build() {
            return new DeletePipelineDraftResponseBody(this);
        } 

    } 

}
