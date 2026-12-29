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
 * {@link GetChunkMediaUrlRequest} extends {@link RequestModel}
 *
 * <p>GetChunkMediaUrlRequest</p>
 */
public class GetChunkMediaUrlRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("knowledgeBaseId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("mediaToken")
    @com.aliyun.core.annotation.Validation(required = true)
    private String mediaToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("mediaVariant")
    private String mediaVariant;

    private GetChunkMediaUrlRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.mediaToken = builder.mediaToken;
        this.mediaVariant = builder.mediaVariant;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetChunkMediaUrlRequest create() {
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
     * @return mediaToken
     */
    public String getMediaToken() {
        return this.mediaToken;
    }

    /**
     * @return mediaVariant
     */
    public String getMediaVariant() {
        return this.mediaVariant;
    }

    public static final class Builder extends Request.Builder<GetChunkMediaUrlRequest, Builder> {
        private String workspaceId; 
        private String knowledgeBaseId; 
        private String mediaToken; 
        private String mediaVariant; 

        private Builder() {
            super();
        } 

        private Builder(GetChunkMediaUrlRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.mediaToken = request.mediaToken;
            this.mediaVariant = request.mediaVariant;
        } 

        /**
         * <p>The ID of the workspace to which the target knowledge base belongs. This ID must be the same as the workspaceId used when obtaining the mediaToken.</p>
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
         * <p>The ID of the knowledge base that issued the mediaToken. The token can only be used in this knowledge base.</p>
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
         * <p>The media access token. Pass the mediaToken returned during chunk retrieval or query exactly as it is. Pass only one non-empty value with a maximum length of 512 characters. The token is valid for 15 minutes. After it expires, retrieve or query the chunk again. Do not pass the chunkToken used for editing chunks.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ev1.asset-example.1.1797387240.****</p>
         */
        public Builder mediaToken(String mediaToken) {
            this.putQueryParameter("mediaToken", mediaToken);
            this.mediaToken = mediaToken;
            return this;
        }

        /**
         * <p>The media variant to download. This parameter is optional. If specified, only one uppercase value is allowed.</p>
         * <ul>
         * <li>IMAGE: Applies to image chunks and returns an image by default.</li>
         * <li>CLIP: Applies to audio and video chunks and returns an audio or video clip by default.</li>
         * <li>FRAME: Applies only to video chunks with representative frames and returns a representative frame image. The image may not correspond to the exact time point matched in the search.</li>
         * </ul>
         * <p>If the specified media variant does not match the chunk type, or if a video clip has no available representative frame when FRAME is requested, the operation returns 404 Resource.NotFound.</p>
         * 
         * <strong>example:</strong>
         * <p>FRAME</p>
         */
        public Builder mediaVariant(String mediaVariant) {
            this.putQueryParameter("mediaVariant", mediaVariant);
            this.mediaVariant = mediaVariant;
            return this;
        }

        @Override
        public GetChunkMediaUrlRequest build() {
            return new GetChunkMediaUrlRequest(this);
        } 

    } 

}
