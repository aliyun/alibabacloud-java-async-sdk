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
 * {@link DeleteSessionRequest} extends {@link RequestModel}
 *
 * <p>DeleteSessionRequest</p>
 */
public class DeleteSessionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedLifecycleETag")
    @com.aliyun.core.annotation.Validation(required = true)
    private String expectedLifecycleETag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private DeleteSessionRequest(Builder builder) {
        super(builder);
        this.expectedLifecycleETag = builder.expectedLifecycleETag;
        this.sessionId = builder.sessionId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expectedLifecycleETag
     */
    public String getExpectedLifecycleETag() {
        return this.expectedLifecycleETag;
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

    public static final class Builder extends Request.Builder<DeleteSessionRequest, Builder> {
        private String expectedLifecycleETag; 
        private String sessionId; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSessionRequest request) {
            super(request);
            this.expectedLifecycleETag = request.expectedLifecycleETag;
            this.sessionId = request.sessionId;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>GetSession、ListSessions 或最近一次写入返回的 LifecycleETag（含双引号）。删除时必填。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;lifecycle-1&quot;</p>
         */
        public Builder expectedLifecycleETag(String expectedLifecycleETag) {
            this.putQueryParameter("ExpectedLifecycleETag", expectedLifecycleETag);
            this.expectedLifecycleETag = expectedLifecycleETag;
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
        public DeleteSessionRequest build() {
            return new DeleteSessionRequest(this);
        } 

    } 

}
