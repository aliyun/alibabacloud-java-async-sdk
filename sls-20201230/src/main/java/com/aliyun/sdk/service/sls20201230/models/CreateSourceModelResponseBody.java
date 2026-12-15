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
 * {@link CreateSourceModelResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSourceModelResponseBody</p>
 */
public class CreateSourceModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private CreateSourceModelResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSourceModelResponseBody create() {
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

        private Builder(CreateSourceModelResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The status of the call result. If the request is accepted, the value is fixed to success. Modeling is an asynchronous process. A return value of success only indicates that the task has been submitted. To check whether the model is ready, call GetSourceModelStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public CreateSourceModelResponseBody build() {
            return new CreateSourceModelResponseBody(this);
        } 

    } 

}
