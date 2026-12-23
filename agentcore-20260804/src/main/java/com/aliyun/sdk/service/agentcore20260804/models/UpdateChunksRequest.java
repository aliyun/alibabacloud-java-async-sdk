// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link UpdateChunksRequest} extends {@link RequestModel}
 *
 * <p>UpdateChunksRequest</p>
 */
public class UpdateChunksRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("knowledgeBaseId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("assetId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String assetId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private UpdateChunksRequestBody body;

    private UpdateChunksRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.assetId = builder.assetId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateChunksRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return assetId
     */
    public String getAssetId() {
        return this.assetId;
    }

    /**
     * @return body
     */
    public UpdateChunksRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<UpdateChunksRequest, Builder> {
        private String workspaceId; 
        private String knowledgeBaseId; 
        private String assetId; 
        private UpdateChunksRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(UpdateChunksRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.assetId = request.assetId;
            this.body = request.body;
        } 

        /**
         * <p>The workspace ID. Magic resolves the tenantId from the trusted gateway and validates the workspace ownership. Knowledge bases are created or accessed within this tenant and workspace. Cross-tenant queries cannot be performed solely based on knowledgeBaseId.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-2f5f9c5a8d0e4c3b</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putPathParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The unique identifier of the knowledge base to which the asset belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-2f5f9c5a8d0e4c3b</p>
         */
        public Builder knowledgeBaseId(String knowledgeBaseId) {
            this.putPathParameter("knowledgeBaseId", knowledgeBaseId);
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * <p>The stable identifier of the asset to which the chunks to be updated in batches belong.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        public Builder assetId(String assetId) {
            this.putPathParameter("assetId", assetId);
            this.assetId = assetId;
            return this;
        }

        /**
         * <p>A maximum of 100 items within the same asset.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(UpdateChunksRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public UpdateChunksRequest build() {
            return new UpdateChunksRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateChunksRequest} extends {@link TeaModel}
     *
     * <p>UpdateChunksRequest</p>
     */
    public static class Chunks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunkSeq")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer chunkSeq;

        @com.aliyun.core.annotation.NameInMap("chunkToken")
        @com.aliyun.core.annotation.Validation(required = true)
        private String chunkToken;

        @com.aliyun.core.annotation.NameInMap("enabled")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean enabled;

        private Chunks(Builder builder) {
            this.chunkSeq = builder.chunkSeq;
            this.chunkToken = builder.chunkToken;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Chunks create() {
            return builder().build();
        }

        /**
         * @return chunkSeq
         */
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        /**
         * @return chunkToken
         */
        public String getChunkToken() {
            return this.chunkToken;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Integer chunkSeq; 
            private String chunkToken; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(Chunks model) {
                this.chunkSeq = model.chunkSeq;
                this.chunkToken = model.chunkToken;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The logical sequence number of the chunk within the asset, starting from 1. This number must be returned together with the chunkToken of the item.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder chunkSeq(Integer chunkSeq) {
                this.chunkSeq = chunkSeq;
                return this;
            }

            /**
             * <p>The chunk token returned by the query. Pass this value back as is. If the token has expired at the start of the request, Chunk.VersionConflict is returned.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
             */
            public Builder chunkToken(String chunkToken) {
                this.chunkToken = chunkToken;
                return this;
            }

            /**
             * <p>Specifies whether to enable the chunk. Valid values:</p>
             * <ul>
             * <li>true: Enabled.</li>
             * <li>false: Disabled.
             * Only the published results determined at the start of the request are modified. Indexes are synchronized asynchronously, and retrieval may experience brief delays.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public Chunks build() {
                return new Chunks(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateChunksRequest} extends {@link TeaModel}
     *
     * <p>UpdateChunksRequest</p>
     */
    public static class UpdateChunksRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("chunks")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Chunks> chunks;

        private UpdateChunksRequestBody(Builder builder) {
            this.chunks = builder.chunks;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpdateChunksRequestBody create() {
            return builder().build();
        }

        /**
         * @return chunks
         */
        public java.util.List<Chunks> getChunks() {
            return this.chunks;
        }

        public static final class Builder {
            private java.util.List<Chunks> chunks; 

            private Builder() {
            } 

            private Builder(UpdateChunksRequestBody model) {
                this.chunks = model.chunks;
            } 

            /**
             * <p>The list of chunks. 1 to 100 items are supported, and chunkSeq must be unique. All tokens are validated and write targets are fixed based on the published results read at the start of the request.</p>
             * <p>This parameter is required.</p>
             */
            public Builder chunks(java.util.List<Chunks> chunks) {
                this.chunks = chunks;
                return this;
            }

            public UpdateChunksRequestBody build() {
                return new UpdateChunksRequestBody(this);
            } 

        } 

    }
}
