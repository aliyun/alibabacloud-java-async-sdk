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
 * {@link GetIncidentResponseBody} extends {@link TeaModel}
 *
 * <p>GetIncidentResponseBody</p>
 */
public class GetIncidentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private IncidentForView data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetIncidentResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetIncidentResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public IncidentForView getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private IncidentForView data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetIncidentResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The incident details object.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder data(IncidentForView data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8FDE2569-626B-5176-9844-28877A*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetIncidentResponseBody build() {
            return new GetIncidentResponseBody(this);
        } 

    } 

}
