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
 * {@link SetCreditsQuotaRequest} extends {@link RequestModel}
 *
 * <p>SetCreditsQuotaRequest</p>
 */
public class SetCreditsQuotaRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("quota")
    private Long quota;

    private SetCreditsQuotaRequest(Builder builder) {
        super(builder);
        this.quota = builder.quota;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetCreditsQuotaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return quota
     */
    public Long getQuota() {
        return this.quota;
    }

    public static final class Builder extends Request.Builder<SetCreditsQuotaRequest, Builder> {
        private Long quota; 

        private Builder() {
            super();
        } 

        private Builder(SetCreditsQuotaRequest request) {
            super(request);
            this.quota = request.quota;
        } 

        /**
         * <p>The monthly OSS Agent Credits usage quota configuration for the Alibaba Cloud account.</p>
         * 
         * <strong>example:</strong>
         * <p>1500</p>
         */
        public Builder quota(Long quota) {
            this.putBodyParameter("quota", quota);
            this.quota = quota;
            return this;
        }

        @Override
        public SetCreditsQuotaRequest build() {
            return new SetCreditsQuotaRequest(this);
        } 

    } 

}
