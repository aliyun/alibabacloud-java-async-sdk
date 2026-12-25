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
 * {@link GetAgentSessionArtifactMetaResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentSessionArtifactMetaResponseBody</p>
 */
public class GetAgentSessionArtifactMetaResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JsonRpcResponse")
    private JsonRpcResponse jsonRpcResponse;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAgentSessionArtifactMetaResponseBody(Builder builder) {
        this.jsonRpcResponse = builder.jsonRpcResponse;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentSessionArtifactMetaResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jsonRpcResponse
     */
    public JsonRpcResponse getJsonRpcResponse() {
        return this.jsonRpcResponse;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private JsonRpcResponse jsonRpcResponse; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetAgentSessionArtifactMetaResponseBody model) {
            this.jsonRpcResponse = model.jsonRpcResponse;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The JSON-RPC response result.</p>
         */
        public Builder jsonRpcResponse(JsonRpcResponse jsonRpcResponse) {
            this.jsonRpcResponse = jsonRpcResponse;
            return this;
        }

        /**
         * <p>The <code>trace_id</code> of the request. You can use it to correlate with logs.</p>
         * 
         * <strong>example:</strong>
         * <p>CE70C54F-A3BD-5C19-88EF-2A7D3451C449</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAgentSessionArtifactMetaResponseBody build() {
            return new GetAgentSessionArtifactMetaResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentSessionArtifactMetaResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentSessionArtifactMetaResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArtifactContent")
        private String artifactContent;

        @com.aliyun.core.annotation.NameInMap("ArtifactId")
        private String artifactId;

        @com.aliyun.core.annotation.NameInMap("ArtifactName")
        private String artifactName;

        @com.aliyun.core.annotation.NameInMap("ArtifactPath")
        private String artifactPath;

        @com.aliyun.core.annotation.NameInMap("ArtifactType")
        private String artifactType;

        @com.aliyun.core.annotation.NameInMap("DownloadUrl")
        private String downloadUrl;

        @com.aliyun.core.annotation.NameInMap("DownloadUrlExpireTime")
        private String downloadUrlExpireTime;

        @com.aliyun.core.annotation.NameInMap("FileSize")
        private Long fileSize;

        private Result(Builder builder) {
            this.artifactContent = builder.artifactContent;
            this.artifactId = builder.artifactId;
            this.artifactName = builder.artifactName;
            this.artifactPath = builder.artifactPath;
            this.artifactType = builder.artifactType;
            this.downloadUrl = builder.downloadUrl;
            this.downloadUrlExpireTime = builder.downloadUrlExpireTime;
            this.fileSize = builder.fileSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return artifactContent
         */
        public String getArtifactContent() {
            return this.artifactContent;
        }

        /**
         * @return artifactId
         */
        public String getArtifactId() {
            return this.artifactId;
        }

        /**
         * @return artifactName
         */
        public String getArtifactName() {
            return this.artifactName;
        }

        /**
         * @return artifactPath
         */
        public String getArtifactPath() {
            return this.artifactPath;
        }

        /**
         * @return artifactType
         */
        public String getArtifactType() {
            return this.artifactType;
        }

        /**
         * @return downloadUrl
         */
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        /**
         * @return downloadUrlExpireTime
         */
        public String getDownloadUrlExpireTime() {
            return this.downloadUrlExpireTime;
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        public static final class Builder {
            private String artifactContent; 
            private String artifactId; 
            private String artifactName; 
            private String artifactPath; 
            private String artifactType; 
            private String downloadUrl; 
            private String downloadUrlExpireTime; 
            private Long fileSize; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.artifactContent = model.artifactContent;
                this.artifactId = model.artifactId;
                this.artifactName = model.artifactName;
                this.artifactPath = model.artifactPath;
                this.artifactType = model.artifactType;
                this.downloadUrl = model.downloadUrl;
                this.downloadUrlExpireTime = model.downloadUrlExpireTime;
                this.fileSize = model.fileSize;
            } 

            /**
             * <p>The artifact content.</p>
             * 
             * <strong>example:</strong>
             * <p>This is md content</p>
             */
            public Builder artifactContent(String artifactContent) {
                this.artifactContent = artifactContent;
                return this;
            }

            /**
             * <p>The artifact ID, which is consistent with the artifact ID returned by ListAgentSessionArtifacts.</p>
             * 
             * <strong>example:</strong>
             * <p>artifact-example-id</p>
             */
            public Builder artifactId(String artifactId) {
                this.artifactId = artifactId;
                return this;
            }

            /**
             * <p>The artifact name.</p>
             * 
             * <strong>example:</strong>
             * <p>mock_report.md</p>
             */
            public Builder artifactName(String artifactName) {
                this.artifactName = artifactName;
                return this;
            }

            /**
             * <p>The artifact path.</p>
             * 
             * <strong>example:</strong>
             * <p>mock/mock_report.md</p>
             */
            public Builder artifactPath(String artifactPath) {
                this.artifactPath = artifactPath;
                return this;
            }

            /**
             * <p>The artifact type, which is usually the file name extension.</p>
             * 
             * <strong>example:</strong>
             * <p>csv</p>
             */
            public Builder artifactType(String artifactType) {
                this.artifactType = artifactType;
                return this;
            }

            /**
             * <p>The temporary HTTPS download URL issued only when IncludeDownloadUrl is set to true. The URL is valid for 10 minutes. Request a new URL after it expires. Use the URL as is. Do not log or forward it.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example.csv?signature=example">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/example.csv?signature=example</a></p>
             */
            public Builder downloadUrl(String downloadUrl) {
                this.downloadUrl = downloadUrl;
                return this;
            }

            /**
             * <p>The expiration time of the download URL in ISO 8601 format in UTC. This parameter is provided only when a download URL is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-22T02:30:00Z</p>
             */
            public Builder downloadUrlExpireTime(String downloadUrlExpireTime) {
                this.downloadUrlExpireTime = downloadUrlExpireTime;
                return this;
            }

            /**
             * <p>The size of the original file, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>71</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAgentSessionArtifactMetaResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentSessionArtifactMetaResponseBody</p>
     */
    public static class JsonRpcResponse extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Jsonrpc")
        private String jsonrpc;

        @com.aliyun.core.annotation.NameInMap("Result")
        private Result result;

        private JsonRpcResponse(Builder builder) {
            this.id = builder.id;
            this.jsonrpc = builder.jsonrpc;
            this.result = builder.result;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JsonRpcResponse create() {
            return builder().build();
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
         * @return result
         */
        public Result getResult() {
            return this.result;
        }

        public static final class Builder {
            private String id; 
            private String jsonrpc; 
            private Result result; 

            private Builder() {
            } 

            private Builder(JsonRpcResponse model) {
                this.id = model.id;
                this.jsonrpc = model.jsonrpc;
                this.result = model.result;
            } 

            /**
             * <p>The ID provided by the requester. This value is returned as-is.</p>
             * 
             * <strong>example:</strong>
             * <p>300010555</p>
             */
            public Builder id(String id) {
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
                this.jsonrpc = jsonrpc;
                return this;
            }

            /**
             * <p>The metadata of the model artifact.</p>
             */
            public Builder result(Result result) {
                this.result = result;
                return this;
            }

            public JsonRpcResponse build() {
                return new JsonRpcResponse(this);
            } 

        } 

    }
}
