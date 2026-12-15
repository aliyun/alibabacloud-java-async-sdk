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
 * {@link DeleteSourceModelResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteSourceModelResponseBody</p>
 */
public class DeleteSourceModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private DeleteSourceModelResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSourceModelResponseBody create() {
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

        private Builder(DeleteSourceModelResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The status of the call result. If the deletion is successful, success is returned. After the model is deleted, the model data of the project is no longer available, but you can recreate it. If no model has been created for the project, this operation returns 404.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DeleteSourceModelResponseBody build() {
            return new DeleteSourceModelResponseBody(this);
        } 

    } 

}
