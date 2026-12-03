// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link GetSessionRequest} extends {@link RequestModel}
 *
 * <p>GetSessionRequest</p>
 */
public class GetSessionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MessageLimit")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer messageLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RunId")
    private String runId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private GetSessionRequest(Builder builder) {
        super(builder);
        this.messageLimit = builder.messageLimit;
        this.runId = builder.runId;
        this.sessionId = builder.sessionId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return messageLimit
     */
    public Integer getMessageLimit() {
        return this.messageLimit;
    }

    /**
     * @return runId
     */
    public String getRunId() {
        return this.runId;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<GetSessionRequest, Builder> {
        private Integer messageLimit; 
        private String runId; 
        private String sessionId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(GetSessionRequest request) {
            super(request);
            this.messageLimit = request.messageLimit;
            this.runId = request.runId;
            this.sessionId = request.sessionId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>快照的近期消息条数，1–100，默认为 20。</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder messageLimit(Integer messageLimit) {
            this.putQueryParameter("MessageLimit", messageLimit);
            this.messageLimit = messageLimit;
            return this;
        }

        /**
         * <p>调用方为一轮生成并保存的 UUID。按该轮查询、取消或重试时复用。</p>
         * 
         * <strong>example:</strong>
         * <p>51c15571-98e4-432f-879a-b9a6dd7af590</p>
         */
        public Builder runId(String runId) {
            this.putQueryParameter("RunId", runId);
            this.runId = runId;
            return this;
        }

        /**
         * <p>CreateSession 返回的 Data.SessionId。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>65b027f1-b896-4ca8-aabb-0c97be3592df</p>
         */
        public Builder sessionId(String sessionId) {
            this.putQueryParameter("SessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>从授权工作空间配置或 ListWorkspaces 取得的 UUID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10508330-906a-4b02-94e8-665fe94085a1</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public GetSessionRequest build() {
            return new GetSessionRequest(this);
        } 

    } 

}
