// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link GetMediaConnectFlowInputRequest} extends {@link RequestModel}
 *
 * <p>GetMediaConnectFlowInputRequest</p>
 */
public class GetMediaConnectFlowInputRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FlowId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String flowId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WithInternalVip")
    private String withInternalVip;

    private GetMediaConnectFlowInputRequest(Builder builder) {
        super(builder);
        this.flowId = builder.flowId;
        this.withInternalVip = builder.withInternalVip;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMediaConnectFlowInputRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return flowId
     */
    public String getFlowId() {
        return this.flowId;
    }

    /**
     * @return withInternalVip
     */
    public String getWithInternalVip() {
        return this.withInternalVip;
    }

    public static final class Builder extends Request.Builder<GetMediaConnectFlowInputRequest, Builder> {
        private String flowId; 
        private String withInternalVip; 

        private Builder() {
            super();
        } 

        private Builder(GetMediaConnectFlowInputRequest request) {
            super(request);
            this.flowId = request.flowId;
            this.withInternalVip = request.withInternalVip;
        } 

        /**
         * <p>The instance ID of the flow.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>34900dc6-90ec-4968-af3c-fcd87f231a5f</p>
         */
        public Builder flowId(String flowId) {
            this.putQueryParameter("FlowId", flowId);
            this.flowId = flowId;
            return this;
        }

        /**
         * <p>Specifies whether to return the internal IP address for stream pushing. This parameter is valid only when cloud access is established through an Express Connect circuit.</p>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        public Builder withInternalVip(String withInternalVip) {
            this.putQueryParameter("WithInternalVip", withInternalVip);
            this.withInternalVip = withInternalVip;
            return this;
        }

        @Override
        public GetMediaConnectFlowInputRequest build() {
            return new GetMediaConnectFlowInputRequest(this);
        } 

    } 

}
