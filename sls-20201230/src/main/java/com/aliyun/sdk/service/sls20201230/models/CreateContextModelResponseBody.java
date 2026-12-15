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
 * {@link CreateContextModelResponseBody} extends {@link TeaModel}
 *
 * <p>CreateContextModelResponseBody</p>
 */
public class CreateContextModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private CreateContextModelResponseBody(Builder builder) {
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateContextModelResponseBody create() {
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

        private Builder(CreateContextModelResponseBody model) {
            this.status = model.status;
        } 

        /**
         * <p>The call result status. If the creation is successful, <code>success</code> is returned. If the call fails, the error is indicated by the HTTP status code and <code>errorCode</code>, and this field is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public CreateContextModelResponseBody build() {
            return new CreateContextModelResponseBody(this);
        } 

    } 

}
