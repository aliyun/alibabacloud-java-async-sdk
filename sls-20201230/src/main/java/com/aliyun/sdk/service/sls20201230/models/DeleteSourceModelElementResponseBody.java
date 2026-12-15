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
 * {@link DeleteSourceModelElementResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteSourceModelElementResponseBody</p>
 */
public class DeleteSourceModelElementResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private DeleteSourceModelElementResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSourceModelElementResponseBody create() {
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

        private Builder(DeleteSourceModelElementResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The status of the operation. A value of success is returned if the deletion succeeds. Deleting a non-existent element also returns success. When an element is deleted, storage links that use it as an endpoint are also deleted. However, other elements that are no longer referenced are not reclaimed.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DeleteSourceModelElementResponseBody build() {
            return new DeleteSourceModelElementResponseBody(this);
        } 

    } 

}
