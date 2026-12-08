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
 * {@link GetSessionContentRequest} extends {@link RequestModel}
 *
 * <p>GetSessionContentRequest</p>
 */
public class GetSessionContentRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("env")
    private String env;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sessionId")
    private String sessionId;

    private GetSessionContentRequest(Builder builder) {
        super(builder);
        this.env = builder.env;
        this.sessionId = builder.sessionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSessionContentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    public static final class Builder extends Request.Builder<GetSessionContentRequest, Builder> {
        private String env; 
        private String sessionId; 

        private Builder() {
            super();
        } 

        private Builder(GetSessionContentRequest request) {
            super(request);
            this.env = request.env;
            this.sessionId = request.sessionId;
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

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>UUID</p>
         */
        public Builder sessionId(String sessionId) {
            this.putQueryParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        @Override
        public GetSessionContentRequest build() {
            return new GetSessionContentRequest(this);
        } 

    } 

}
