// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link StopPostUserAuditLogRequest} extends {@link RequestModel}
 *
 * <p>StopPostUserAuditLogRequest</p>
 */
public class StopPostUserAuditLogRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SlsRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String slsRegionId;

    private StopPostUserAuditLogRequest(Builder builder) {
        super(builder);
        this.slsRegionId = builder.slsRegionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StopPostUserAuditLogRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return slsRegionId
     */
    public String getSlsRegionId() {
        return this.slsRegionId;
    }

    public static final class Builder extends Request.Builder<StopPostUserAuditLogRequest, Builder> {
        private String slsRegionId; 

        private Builder() {
            super();
        } 

        private Builder(StopPostUserAuditLogRequest request) {
            super(request);
            this.slsRegionId = request.slsRegionId;
        } 

        /**
         * <p>The region ID of Simple Log Service (SLS) used for user audit log delivery.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder slsRegionId(String slsRegionId) {
            this.putQueryParameter("SlsRegionId", slsRegionId);
            this.slsRegionId = slsRegionId;
            return this;
        }

        @Override
        public StopPostUserAuditLogRequest build() {
            return new StopPostUserAuditLogRequest(this);
        } 

    } 

}
