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
 * {@link SubmitAgentToolResultRequest} extends {@link RequestModel}
 *
 * <p>SubmitAgentToolResultRequest</p>
 */
public class SubmitAgentToolResultRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Content")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 1024)
    private String content;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomToolUseId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String customToolUseId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IsError")
    private Boolean isError;

    private SubmitAgentToolResultRequest(Builder builder) {
        super(builder);
        this.sessionId = builder.sessionId;
        this.content = builder.content;
        this.customToolUseId = builder.customToolUseId;
        this.isError = builder.isError;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitAgentToolResultRequest create() {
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
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return customToolUseId
     */
    public String getCustomToolUseId() {
        return this.customToolUseId;
    }

    /**
     * @return isError
     */
    public Boolean getIsError() {
        return this.isError;
    }

    public static final class Builder extends Request.Builder<SubmitAgentToolResultRequest, Builder> {
        private String sessionId; 
        private String content; 
        private String customToolUseId; 
        private Boolean isError; 

        private Builder() {
            super();
        } 

        private Builder(SubmitAgentToolResultRequest request) {
            super(request);
            this.sessionId = request.sessionId;
            this.content = request.content;
            this.customToolUseId = request.customToolUseId;
            this.isError = request.isError;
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
         * <p>The text of the tool result, which is the user&quot;s response to the follow-up question. Maximum length: 8,000 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Select Option 1: Use the basic edition of Cloud Backup for ECS file backup</p>
         */
        public Builder content(String content) {
            this.putBodyParameter("Content", content);
            this.content = content;
            return this;
        }

        /**
         * <p>The event ID of the associated custom tool calling invoke (the event ID of agent.custom_tool_use).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        public Builder customToolUseId(String customToolUseId) {
            this.putBodyParameter("CustomToolUseId", customToolUseId);
            this.customToolUseId = customToolUseId;
            return this;
        }

        /**
         * <p>Specifies whether the tool execution encountered an error. Default value: false.</p>
         */
        public Builder isError(Boolean isError) {
            this.putBodyParameter("IsError", isError);
            this.isError = isError;
            return this;
        }

        @Override
        public SubmitAgentToolResultRequest build() {
            return new SubmitAgentToolResultRequest(this);
        } 

    } 

}
