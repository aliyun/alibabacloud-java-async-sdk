// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link GetAgentSessionArtifactMetaRequest} extends {@link RequestModel}
 *
 * <p>GetAgentSessionArtifactMetaRequest</p>
 */
public class GetAgentSessionArtifactMetaRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Jsonrpc")
    private String jsonrpc;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Params")
    private Params params;

    private GetAgentSessionArtifactMetaRequest(Builder builder) {
        super(builder);
        this.id = builder.id;
        this.jsonrpc = builder.jsonrpc;
        this.params = builder.params;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentSessionArtifactMetaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return jsonrpc
     */
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    /**
     * @return params
     */
    public Params getParams() {
        return this.params;
    }

    public static final class Builder extends Request.Builder<GetAgentSessionArtifactMetaRequest, Builder> {
        private String id; 
        private String jsonrpc; 
        private Params params; 

        private Builder() {
            super();
        } 

        private Builder(GetAgentSessionArtifactMetaRequest request) {
            super(request);
            this.id = request.id;
            this.jsonrpc = request.jsonrpc;
            this.params = request.params;
        } 

        /**
         * <p>The ID provided by the requester. This value is returned as-is.</p>
         * 
         * <strong>example:</strong>
         * <p>900335678024</p>
         */
        public Builder id(String id) {
            this.putBodyParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The JSON-RPC version. Fixed at 2.0.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0</p>
         */
        public Builder jsonrpc(String jsonrpc) {
            this.putBodyParameter("Jsonrpc", jsonrpc);
            this.jsonrpc = jsonrpc;
            return this;
        }

        /**
         * <p>The business parameters.</p>
         */
        public Builder params(Params params) {
            String paramsShrink = shrink(params, "Params", "json");
            this.putBodyParameter("Params", paramsShrink);
            this.params = params;
            return this;
        }

        @Override
        public GetAgentSessionArtifactMetaRequest build() {
            return new GetAgentSessionArtifactMetaRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentSessionArtifactMetaRequest} extends {@link TeaModel}
     *
     * <p>GetAgentSessionArtifactMetaRequest</p>
     */
    public static class Params extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArtifactPath")
        private String artifactPath;

        @com.aliyun.core.annotation.NameInMap("IncludeContent")
        private Boolean includeContent;

        @com.aliyun.core.annotation.NameInMap("IncludeDownloadUrl")
        private Boolean includeDownloadUrl;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        private String sessionId;

        private Params(Builder builder) {
            this.artifactPath = builder.artifactPath;
            this.includeContent = builder.includeContent;
            this.includeDownloadUrl = builder.includeDownloadUrl;
            this.sessionId = builder.sessionId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Params create() {
            return builder().build();
        }

        /**
         * @return artifactPath
         */
        public String getArtifactPath() {
            return this.artifactPath;
        }

        /**
         * @return includeContent
         */
        public Boolean getIncludeContent() {
            return this.includeContent;
        }

        /**
         * @return includeDownloadUrl
         */
        public Boolean getIncludeDownloadUrl() {
            return this.includeDownloadUrl;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        public static final class Builder {
            private String artifactPath; 
            private Boolean includeContent; 
            private Boolean includeDownloadUrl; 
            private String sessionId; 

            private Builder() {
            } 

            private Builder(Params model) {
                this.artifactPath = model.artifactPath;
                this.includeContent = model.includeContent;
                this.includeDownloadUrl = model.includeDownloadUrl;
                this.sessionId = model.sessionId;
            } 

            /**
             * <p>The artifact path. This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>mock/mock_report.md</p>
             */
            public Builder artifactPath(String artifactPath) {
                this.artifactPath = artifactPath;
                return this;
            }

            /**
             * <p>Specifies whether to include the content. Default value: true. If both optional parameters are omitted, the original content reading method is retained. Set this parameter to false and omit IncludeDownloadUrl when only metadata is required.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder includeContent(Boolean includeContent) {
                this.includeContent = includeContent;
                return this;
            }

            /**
             * <p>Specifies whether to issue a temporary download URL for the current file. Default value: false. Set this parameter to true and set IncludeContent to false when downloading binary files.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder includeDownloadUrl(Boolean includeDownloadUrl) {
                this.includeDownloadUrl = includeDownloadUrl;
                return this;
            }

            /**
             * <p>The session ID. This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>sess_0f12abc34</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            public Params build() {
                return new Params(this);
            } 

        } 

    }
}
