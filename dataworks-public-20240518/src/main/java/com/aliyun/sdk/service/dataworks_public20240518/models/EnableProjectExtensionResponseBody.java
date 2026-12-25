// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link EnableProjectExtensionResponseBody} extends {@link TeaModel}
 *
 * <p>EnableProjectExtensionResponseBody</p>
 */
public class EnableProjectExtensionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private EnableProjectExtensionResponseBody(Builder builder) {
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EnableProjectExtensionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String requestId; 

        private Builder() {
        } 

        private Builder(EnableProjectExtensionResponseBody model) {
            this.requestId = model.requestId;
        } 

        /**
         * <p>The request ID of the operation. This operation does not return the extension list. You can call ListEnabledExtensionsForProject to verify the result.</p>
         * 
         * <strong>example:</strong>
         * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE823</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public EnableProjectExtensionResponseBody build() {
            return new EnableProjectExtensionResponseBody(this);
        } 

    } 

}
