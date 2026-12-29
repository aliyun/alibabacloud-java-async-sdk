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
 * {@link CreateLoopieArtifactUploadTokenRequest} extends {@link RequestModel}
 *
 * <p>CreateLoopieArtifactUploadTokenRequest</p>
 */
public class CreateLoopieArtifactUploadTokenRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("artifactPath")
    private String artifactPath;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    private CreateLoopieArtifactUploadTokenRequest(Builder builder) {
        super(builder);
        this.artifactPath = builder.artifactPath;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLoopieArtifactUploadTokenRequest create() {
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

    public static final class Builder extends Request.Builder<CreateLoopieArtifactUploadTokenRequest, Builder> {
        private String artifactPath; 
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(CreateLoopieArtifactUploadTokenRequest request) {
            super(request);
            this.artifactPath = request.artifactPath;
            this.name = request.name;
        } 

        /**
         * <p>The upload directory. If you leave this parameter empty, the default directory is used. If you specify a value, it must start with upload/ and end with /. The maximum length of the path is 1024 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>upload/</p>
         */
        public Builder artifactPath(String artifactPath) {
            this.putBodyParameter("artifactPath", artifactPath);
            this.artifactPath = artifactPath;
            return this;
        }

        /**
         * <p>The business name of the Loopie assistant. Set this parameter to agentloop_bot.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public CreateLoopieArtifactUploadTokenRequest build() {
            return new CreateLoopieArtifactUploadTokenRequest(this);
        } 

    } 

}
