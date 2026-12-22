// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.iacservice20210806.models;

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
 * {@link GetStackTriggerResultRequest} extends {@link RequestModel}
 *
 * <p>GetStackTriggerResultRequest</p>
 */
public class GetStackTriggerResultRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("stackId")
    private String stackId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("triggerId")
    private String triggerId;

    private GetStackTriggerResultRequest(Builder builder) {
        super(builder);
        this.stackId = builder.stackId;
        this.triggerId = builder.triggerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStackTriggerResultRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return stackId
     */
    public String getStackId() {
        return this.stackId;
    }

    /**
     * @return triggerId
     */
    public String getTriggerId() {
        return this.triggerId;
    }

    public static final class Builder extends Request.Builder<GetStackTriggerResultRequest, Builder> {
        private String stackId; 
        private String triggerId; 

        private Builder() {
            super();
        } 

        private Builder(GetStackTriggerResultRequest request) {
            super(request);
            this.stackId = request.stackId;
            this.triggerId = request.triggerId;
        } 

        /**
         * <p>The ID of the stack. You must use the stack ID specified during the trigger operation to query the results.</p>
         * 
         * <strong>example:</strong>
         * <p>stack-as151av2iacootes2k0****</p>
         */
        public Builder stackId(String stackId) {
            this.putPathParameter("stackId", stackId);
            this.stackId = stackId;
            return this;
        }

        /**
         * <p>The ID of the trigger operation. It is used together with the stack ID to query the execution results of this operation.</p>
         * 
         * <strong>example:</strong>
         * <p>event-as151av2iadc5f6c2k0****</p>
         */
        public Builder triggerId(String triggerId) {
            this.putPathParameter("triggerId", triggerId);
            this.triggerId = triggerId;
            return this;
        }

        @Override
        public GetStackTriggerResultRequest build() {
            return new GetStackTriggerResultRequest(this);
        } 

    } 

}
