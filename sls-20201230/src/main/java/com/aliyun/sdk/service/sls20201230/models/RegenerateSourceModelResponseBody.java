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
 * {@link RegenerateSourceModelResponseBody} extends {@link TeaModel}
 *
 * <p>RegenerateSourceModelResponseBody</p>
 */
public class RegenerateSourceModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private RegenerateSourceModelResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RegenerateSourceModelResponseBody create() {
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

        private Builder(RegenerateSourceModelResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The status of the operation. If the request is accepted, success is returned. Regeneration is an asynchronous process. A success response only indicates that the task has been submitted. To check whether the model is ready, call GetSourceModelStatus.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public RegenerateSourceModelResponseBody build() {
            return new RegenerateSourceModelResponseBody(this);
        } 

    } 

}
