// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.kvcachestore20260617.models;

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
 * {@link GetObservabilityConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetObservabilityConfigResponseBody</p>
 */
public class GetObservabilityConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ObservabilityTag")
    private String observabilityTag;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private GetObservabilityConfigResponseBody(Builder builder) {
        this.observabilityTag = builder.observabilityTag;
        this.requestId = builder.requestId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetObservabilityConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return observabilityTag
     */
    public String getObservabilityTag() {
        return this.observabilityTag;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String observabilityTag; 
        private String requestId; 
        private String status; 

        private Builder() {
        } 

        private Builder(GetObservabilityConfigResponseBody model) {
            this.observabilityTag = model.observabilityTag;
            this.requestId = model.requestId;
            this.status = model.status;
        } 

        /**
         * ObservabilityTag.
         */
        public Builder observabilityTag(String observabilityTag) {
            this.observabilityTag = observabilityTag;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public GetObservabilityConfigResponseBody build() {
            return new GetObservabilityConfigResponseBody(this);
        } 

    } 

}
