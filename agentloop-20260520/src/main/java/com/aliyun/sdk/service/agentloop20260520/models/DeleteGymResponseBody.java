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
 * {@link DeleteGymResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteGymResponseBody</p>
 */
public class DeleteGymResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("deleted")
    private Boolean deleted;

    @com.aliyun.core.annotation.NameInMap("gymId")
    private String gymId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private DeleteGymResponseBody(Builder builder) {
        this.deleted = builder.deleted;
        this.gymId = builder.gymId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteGymResponseBody create() {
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
     * @return gymId
     */
    public String getGymId() {
        return this.gymId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean deleted; 
        private String gymId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DeleteGymResponseBody model) {
            this.deleted = model.deleted;
            this.gymId = model.gymId;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether the deletion was successful or the target no longer exists. A value of true is returned in both cases.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder deleted(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }

        /**
         * <p>The ID of the deleted gym.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440001</p>
         */
        public Builder gymId(String gymId) {
            this.gymId = gymId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DeleteGymResponseBody build() {
            return new DeleteGymResponseBody(this);
        } 

    } 

}
