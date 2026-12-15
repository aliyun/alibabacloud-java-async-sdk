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
 * {@link DeleteContextModelElementResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteContextModelElementResponseBody</p>
 */
public class DeleteContextModelElementResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private DeleteContextModelElementResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteContextModelElementResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String status; 

        private Builder() {
        } 

        private Builder(DeleteContextModelElementResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The status of the operation. The value success is returned when the deletion is successful. Deleting a non-existent element also returns success.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DeleteContextModelElementResponseBody build() {
            return new DeleteContextModelElementResponseBody(this);
        } 

    } 

}
