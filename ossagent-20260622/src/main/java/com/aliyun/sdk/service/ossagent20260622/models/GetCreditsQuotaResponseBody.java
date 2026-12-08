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
 * {@link GetCreditsQuotaResponseBody} extends {@link TeaModel}
 *
 * <p>GetCreditsQuotaResponseBody</p>
 */
public class GetCreditsQuotaResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("quota")
    private Long quota;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetCreditsQuotaResponseBody(Builder builder) {
        this.quota = builder.quota;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCreditsQuotaResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return quota
     */
    public Long getQuota() {
        return this.quota;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Long quota; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetCreditsQuotaResponseBody model) {
            this.quota = model.quota;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The monthly Credits usage quota configuration for the OSS Agent Alibaba Cloud account.</p>
         * 
         * <strong>example:</strong>
         * <p>1500</p>
         */
        public Builder quota(Long quota) {
            this.quota = quota;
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

        public GetCreditsQuotaResponseBody build() {
            return new GetCreditsQuotaResponseBody(this);
        } 

    } 

}
