// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link SendAgentMessageRequest} extends {@link RequestModel}
 *
 * <p>SendAgentMessageRequest</p>
 */
public class SendAgentMessageRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Message")
    @com.aliyun.core.annotation.Validation(required = true)
    private String message;

    private SendAgentMessageRequest(Builder builder) {
        super(builder);
        this.sessionId = builder.sessionId;
        this.message = builder.message;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendAgentMessageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    public static final class Builder extends Request.Builder<SendAgentMessageRequest, Builder> {
        private String sessionId; 
        private String message; 

        private Builder() {
            super();
        } 

        private Builder(SendAgentMessageRequest request) {
            super(request);
            this.sessionId = request.sessionId;
            this.message = request.message;
        } 

        /**
         * <p>The session ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_00***i62s</p>
         */
        public Builder sessionId(String sessionId) {
            this.putPathParameter("SessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The content of the message sent to the agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Help me query the backup protection status of ECS instances in the China (Hangzhou) region</p>
         */
        public Builder message(String message) {
            this.putBodyParameter("Message", message);
            this.message = message;
            return this;
        }

        @Override
        public SendAgentMessageRequest build() {
            return new SendAgentMessageRequest(this);
        } 

    } 

}
