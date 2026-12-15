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
 * {@link UpsertContextModelResponseBody} extends {@link TeaModel}
 *
 * <p>UpsertContextModelResponseBody</p>
 */
public class UpsertContextModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private UpsertContextModelResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpsertContextModelResponseBody create() {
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

        private Builder(UpsertContextModelResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The status of the call result. If the write operation is successful, success is returned. A single model can contain up to 50,000 elements, and a single request can include up to 2,000 elements. If either limit is exceeded, no elements are written in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public UpsertContextModelResponseBody build() {
            return new UpsertContextModelResponseBody(this);
        } 

    } 

}
