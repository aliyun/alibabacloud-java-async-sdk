// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link ModifyDiskPoolAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>ModifyDiskPoolAttributeResponseBody</p>
 */
public class ModifyDiskPoolAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ModifyDiskPoolAttributeResponseBody(Builder builder) {
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDiskPoolAttributeResponseBody create() {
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

        private Builder(ModifyDiskPoolAttributeResponseBody model) {
            this.requestId = model.requestId;
        } 

        /**
         * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>17EE62D8-064E-5404-8B0D-72122478****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ModifyDiskPoolAttributeResponseBody build() {
            return new ModifyDiskPoolAttributeResponseBody(this);
        } 

    } 

}
