// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetSparkSessionRequest} extends {@link RequestModel}
 *
 * <p>GetSparkSessionRequest</p>
 */
public class GetSparkSessionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("ticketId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ticketId;

    private GetSparkSessionRequest(Builder builder) {
        super(builder);
        this.ticketId = builder.ticketId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSparkSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ticketId
     */
    public String getTicketId() {
        return this.ticketId;
    }

    public static final class Builder extends Request.Builder<GetSparkSessionRequest, Builder> {
        private String ticketId; 

        private Builder() {
            super();
        } 

        private Builder(GetSparkSessionRequest request) {
            super(request);
            this.ticketId = request.ticketId;
        } 

        /**
         * <p>The asynchronous ticket ID returned by CreateSparkSession.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3f82546c-fc23-49cb-97b9-001d69cc5218</p>
         */
        public Builder ticketId(String ticketId) {
            this.putPathParameter("ticketId", ticketId);
            this.ticketId = ticketId;
            return this;
        }

        @Override
        public GetSparkSessionRequest build() {
            return new GetSparkSessionRequest(this);
        } 

    } 

}
