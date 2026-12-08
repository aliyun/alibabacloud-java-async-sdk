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
 * {@link SetCreditsQuotaResponseBody} extends {@link TeaModel}
 *
 * <p>SetCreditsQuotaResponseBody</p>
 */
public class SetCreditsQuotaResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("quota")
    private Long quota;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private SetCreditsQuotaResponseBody(Builder builder) {
        this.quota = builder.quota;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetCreditsQuotaResponseBody create() {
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

        private Builder(SetCreditsQuotaResponseBody model) {
            this.quota = model.quota;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The monthly OSS Agent Credits usage quota configuration for the Alibaba Cloud account.</p>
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

        public SetCreditsQuotaResponseBody build() {
            return new SetCreditsQuotaResponseBody(this);
        } 

    } 

}
