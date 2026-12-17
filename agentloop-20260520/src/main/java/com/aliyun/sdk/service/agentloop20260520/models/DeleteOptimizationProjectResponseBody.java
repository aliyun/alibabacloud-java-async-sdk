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
 * {@link DeleteOptimizationProjectResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteOptimizationProjectResponseBody</p>
 */
public class DeleteOptimizationProjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("deleted")
    private Boolean deleted;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DeleteOptimizationProjectResponseBody(Builder builder) {
        this.deleted = builder.deleted;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteOptimizationProjectResponseBody create() {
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

        private Builder(DeleteOptimizationProjectResponseBody model) {
            this.deleted = model.deleted;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether the deletion operation is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder deleted(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-3D4E-5F6A-7B8C9D0E1F2A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DeleteOptimizationProjectResponseBody build() {
            return new DeleteOptimizationProjectResponseBody(this);
        } 

    } 

}
