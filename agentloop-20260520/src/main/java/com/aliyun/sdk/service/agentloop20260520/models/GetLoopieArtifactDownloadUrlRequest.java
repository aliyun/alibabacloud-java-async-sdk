// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link GetLoopieArtifactDownloadUrlRequest} extends {@link RequestModel}
 *
 * <p>GetLoopieArtifactDownloadUrlRequest</p>
 */
public class GetLoopieArtifactDownloadUrlRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("artifactPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String artifactPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    private GetLoopieArtifactDownloadUrlRequest(Builder builder) {
        super(builder);
        this.artifactPath = builder.artifactPath;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLoopieArtifactDownloadUrlRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifactPath
     */
    public String getArtifactPath() {
        return this.artifactPath;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<GetLoopieArtifactDownloadUrlRequest, Builder> {
        private String artifactPath; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(GetLoopieArtifactDownloadUrlRequest request) {
            super(request);
            this.artifactPath = request.artifactPath;
            this.name = request.name;
        } 

        /**
         * <p>The path of the artifact file. Specify a file under threads/{threadId}/ or upload/. The maximum length of the path is 1,024 bytes.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>threads/thread-abc123/report.md</p>
         */
        public Builder artifactPath(String artifactPath) {
            this.putQueryParameter("artifactPath", artifactPath);
            this.artifactPath = artifactPath;
            return this;
        }

        /**
         * <p>The service name of the Loopie assistant. Set this parameter to agentloop_bot.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public GetLoopieArtifactDownloadUrlRequest build() {
            return new GetLoopieArtifactDownloadUrlRequest(this);
        } 

    } 

}
