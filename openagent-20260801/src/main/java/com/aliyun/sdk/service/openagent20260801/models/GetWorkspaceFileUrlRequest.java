// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801.models;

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
 * {@link GetWorkspaceFileUrlRequest} extends {@link RequestModel}
 *
 * <p>GetWorkspaceFileUrlRequest</p>
 */
public class GetWorkspaceFileUrlRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("sessionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sessionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("path")
    @com.aliyun.core.annotation.Validation(required = true)
    private String path;

    private GetWorkspaceFileUrlRequest(Builder builder) {
        super(builder);
        this.sessionId = builder.sessionId;
        this.path = builder.path;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetWorkspaceFileUrlRequest create() {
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
     * @return path
     */
    public String getPath() {
        return this.path;
    }

    public static final class Builder extends Request.Builder<GetWorkspaceFileUrlRequest, Builder> {
        private String sessionId; 
        private String path; 

        private Builder() {
            super();
        } 

        private Builder(GetWorkspaceFileUrlRequest request) {
            super(request);
            this.sessionId = request.sessionId;
            this.path = request.path;
        } 

        /**
         * <p>The session ID. You can obtain this ID by calling CreateSession or ListSessions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>session_example_001</p>
         */
        public Builder sessionId(String sessionId) {
            this.putPathParameter("sessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        /**
         * <p>The relative path of the file to download in the workspace. This value is obtained from the files[].path field returned by the file list API operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>output/report.md</p>
         */
        public Builder path(String path) {
            this.putQueryParameter("path", path);
            this.path = path;
            return this;
        }

        @Override
        public GetWorkspaceFileUrlRequest build() {
            return new GetWorkspaceFileUrlRequest(this);
        } 

    } 

}
