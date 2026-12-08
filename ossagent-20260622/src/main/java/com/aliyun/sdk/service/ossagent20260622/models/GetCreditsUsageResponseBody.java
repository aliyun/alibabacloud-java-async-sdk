// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ossagent20260622.models;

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
 * {@link GetCreditsUsageResponseBody} extends {@link TeaModel}
 *
 * <p>GetCreditsUsageResponseBody</p>
 */
public class GetCreditsUsageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("credits")
    private Double credits;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetCreditsUsageResponseBody(Builder builder) {
        this.credits = builder.credits;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCreditsUsageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return credits
     */
    public Double getCredits() {
        return this.credits;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Double credits; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetCreditsUsageResponseBody model) {
            this.credits = model.credits;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The monthly cumulative credits usage.</p>
         * 
         * <strong>example:</strong>
         * <p>13721.15</p>
         */
        public Builder credits(Double credits) {
            this.credits = credits;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>UUID</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetCreditsUsageResponseBody build() {
            return new GetCreditsUsageResponseBody(this);
        } 

    } 

}
