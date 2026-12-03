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
 * {@link UpdateSessionRequest} extends {@link RequestModel}
 *
 * <p>UpdateSessionRequest</p>
 */
public class UpdateSessionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Archived")
    private Boolean archived;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedLifecycleETag")
    private String expectedLifecycleETag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Title")
    @com.aliyun.core.annotation.Validation(maxLength = 40, minLength = 1)
    private String title;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private UpdateSessionRequest(Builder builder) {
        super(builder);
        this.archived = builder.archived;
        this.expectedLifecycleETag = builder.expectedLifecycleETag;
        this.sessionId = builder.sessionId;
        this.title = builder.title;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return archived
     */
    public Boolean getArchived() {
        return this.archived;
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
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<UpdateSessionRequest, Builder> {
        private Boolean archived; 
        private String expectedLifecycleETag; 
        private String sessionId; 
        private String title; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSessionRequest request) {
            super(request);
            this.archived = request.archived;
            this.expectedLifecycleETag = request.expectedLifecycleETag;
            this.sessionId = request.sessionId;
            this.title = request.title;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>true 归档，false 取消归档。与 Title 恰选一项，须携带 ExpectedLifecycleETag。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder archived(Boolean archived) {
            this.putQueryParameter("Archived", archived);
            this.archived = archived;
            return this;
        }

        /**
         * <p>GetSession、ListSessions 或最近一次写入返回的 LifecycleETag（含双引号）。传 Archived 时必填，仅改 Title 时省略。</p>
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
         * <p>新标题，1–40 个可读字符，与 Archived 恰选一项。</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        public Builder title(String title) {
            this.putQueryParameter("Title", title);
            this.title = title;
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
        public UpdateSessionRequest build() {
            return new UpdateSessionRequest(this);
        } 

    } 

}
