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
 * {@link InterruptRequest} extends {@link RequestModel}
 *
 * <p>InterruptRequest</p>
 */
public class InterruptRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("sessionId")
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("env")
    private String env;

    private InterruptRequest(Builder builder) {
        super(builder);
        this.sessionId = builder.sessionId;
        this.env = builder.env;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InterruptRequest create() {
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
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    public static final class Builder extends Request.Builder<InterruptRequest, Builder> {
        private String sessionId; 
        private String env; 

        private Builder() {
            super();
        } 

        private Builder(InterruptRequest request) {
            super(request);
            this.sessionId = request.sessionId;
            this.env = request.env;
        } 

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>UUID</p>
         */
        public Builder sessionId(String sessionId) {
            this.putPathParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The name of the dedicated environment for the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>poc</p>
         */
        public Builder env(String env) {
            this.putQueryParameter("env", env);
            this.env = env;
            return this;
        }

        @Override
        public InterruptRequest build() {
            return new InterruptRequest(this);
        } 

    } 

}
