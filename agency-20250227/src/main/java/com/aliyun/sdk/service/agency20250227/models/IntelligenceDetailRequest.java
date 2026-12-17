// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link IntelligenceDetailRequest} extends {@link RequestModel}
 *
 * <p>IntelligenceDetailRequest</p>
 */
public class IntelligenceDetailRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long groupId;

    private IntelligenceDetailRequest(Builder builder) {
        super(builder);
        this.groupId = builder.groupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IntelligenceDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return groupId
     */
    public Long getGroupId() {
        return this.groupId;
    }

    public static final class Builder extends Request.Builder<IntelligenceDetailRequest, Builder> {
        private Long groupId; 

        private Builder() {
            super();
        } 

        private Builder(IntelligenceDetailRequest request) {
            super(request);
            this.groupId = request.groupId;
        } 

        /**
         * <p>The ID of the intelligence group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>18912</p>
         */
        public Builder groupId(Long groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        @Override
        public IntelligenceDetailRequest build() {
            return new IntelligenceDetailRequest(this);
        } 

    } 

}
