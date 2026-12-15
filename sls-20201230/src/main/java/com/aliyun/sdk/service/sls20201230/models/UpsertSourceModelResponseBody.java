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
 * {@link UpsertSourceModelResponseBody} extends {@link TeaModel}
 *
 * <p>UpsertSourceModelResponseBody</p>
 */
public class UpsertSourceModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private UpsertSourceModelResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpsertSourceModelResponseBody create() {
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

        private Builder(UpsertSourceModelResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The status of the operation. If the write operation succeeds, success is returned. A single model supports up to 50,000 elements, and a single request supports up to 2,000 elements. If the limit is exceeded, no elements are written in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public UpsertSourceModelResponseBody build() {
            return new UpsertSourceModelResponseBody(this);
        } 

    } 

}
