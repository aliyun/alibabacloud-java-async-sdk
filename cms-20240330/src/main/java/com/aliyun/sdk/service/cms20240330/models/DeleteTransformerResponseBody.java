// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DeleteTransformerResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteTransformerResponseBody</p>
 */
public class DeleteTransformerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("transformerId")
    private String transformerId;

    private DeleteTransformerResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.transformerId = builder.transformerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteTransformerResponseBody create() {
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

    /**
     * @return transformerId
     */
    public String getTransformerId() {
        return this.transformerId;
    }

    public static final class Builder {
        private String requestId; 
        private String transformerId; 

        private Builder() {
        } 

        private Builder(DeleteTransformerResponseBody model) {
            this.requestId = model.requestId;
            this.transformerId = model.transformerId;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>8FDE2569-626B-5176-9844-28877A*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the deleted event processing flow.</p>
         * 
         * <strong>example:</strong>
         * <p>1123123123123</p>
         */
        public Builder transformerId(String transformerId) {
            this.transformerId = transformerId;
            return this;
        }

        public DeleteTransformerResponseBody build() {
            return new DeleteTransformerResponseBody(this);
        } 

    } 

}
