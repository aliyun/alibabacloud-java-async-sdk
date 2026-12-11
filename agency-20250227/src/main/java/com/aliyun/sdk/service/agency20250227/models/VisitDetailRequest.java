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
 * {@link VisitDetailRequest} extends {@link RequestModel}
 *
 * <p>VisitDetailRequest</p>
 */
public class VisitDetailRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VisitId")
    private Long visitId;

    private VisitDetailRequest(Builder builder) {
        super(builder);
        this.visitId = builder.visitId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VisitDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return visitId
     */
    public Long getVisitId() {
        return this.visitId;
    }

    public static final class Builder extends Request.Builder<VisitDetailRequest, Builder> {
        private Long visitId; 

        private Builder() {
            super();
        } 

        private Builder(VisitDetailRequest request) {
            super(request);
            this.visitId = request.visitId;
        } 

        /**
         * <p>The visit ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        public Builder visitId(Long visitId) {
            this.putBodyParameter("VisitId", visitId);
            this.visitId = visitId;
            return this;
        }

        @Override
        public VisitDetailRequest build() {
            return new VisitDetailRequest(this);
        } 

    } 

}
