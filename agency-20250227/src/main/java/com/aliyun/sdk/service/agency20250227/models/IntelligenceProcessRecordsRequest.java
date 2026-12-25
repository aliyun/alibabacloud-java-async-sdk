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
 * {@link IntelligenceProcessRecordsRequest} extends {@link RequestModel}
 *
 * <p>IntelligenceProcessRecordsRequest</p>
 */
public class IntelligenceProcessRecordsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    private Long groupId;

    private IntelligenceProcessRecordsRequest(Builder builder) {
        super(builder);
        this.groupId = builder.groupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IntelligenceProcessRecordsRequest create() {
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

    public static final class Builder extends Request.Builder<IntelligenceProcessRecordsRequest, Builder> {
        private Long groupId; 

        private Builder() {
            super();
        } 

        private Builder(IntelligenceProcessRecordsRequest request) {
            super(request);
            this.groupId = request.groupId;
        } 

        /**
         * <p>The intelligence group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12331</p>
         */
        public Builder groupId(Long groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        @Override
        public IntelligenceProcessRecordsRequest build() {
            return new IntelligenceProcessRecordsRequest(this);
        } 

    } 

}
