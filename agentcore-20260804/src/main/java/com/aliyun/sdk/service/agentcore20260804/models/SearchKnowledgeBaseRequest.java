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
 * {@link SearchKnowledgeBaseRequest} extends {@link RequestModel}
 *
 * <p>SearchKnowledgeBaseRequest</p>
 */
public class SearchKnowledgeBaseRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("knowledgeBaseId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    @com.aliyun.core.annotation.Validation(required = true)
    private SearchKnowledgeBaseRequestBody body;

    private SearchKnowledgeBaseRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SearchKnowledgeBaseRequest create() {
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
     * @return body
     */
    public SearchKnowledgeBaseRequestBody getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<SearchKnowledgeBaseRequest, Builder> {
        private String workspaceId; 
        private String knowledgeBaseId; 
        private SearchKnowledgeBaseRequestBody body; 

        private Builder() {
            super();
        } 

        private Builder(SearchKnowledgeBaseRequest request) {
            super(request);
            this.workspaceId = request.workspaceId;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.body = request.body;
        } 

        /**
         * <p>The workspace ID. Magic resolves the tenantId from the trusted gateway call identity and verifies workspace ownership. Knowledge bases are created or accessed within this tenant and workspace. You cannot perform cross-tenant queries by specifying only the knowledgeBaseId.</p>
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
         * <p>The unique identifier of the knowledge base to search.</p>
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
         * <p>The search text and the search configuration overrides for the current request. If mode, count, fusion, and reranking parameters are omitted, the knowledge base configuration is used. If the knowledge base is not configured, the system default values specified in each field description are used. If metadataFilter is omitted, no metadata filtering is applied.</p>
         * <p>This parameter is required.</p>
         */
        public Builder body(SearchKnowledgeBaseRequestBody body) {
            String bodyShrink = shrink(body, "body", "json");
            this.putBodyParameter("body", bodyShrink);
            this.body = body;
            return this;
        }

        @Override
        public SearchKnowledgeBaseRequest build() {
            return new SearchKnowledgeBaseRequest(this);
        } 

    } 

    /**
     * 
     * {@link SearchKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseRequest</p>
     */
    public static class Audios extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("data")
        @com.aliyun.core.annotation.Validation(maxLength = 4194304)
        private String data;

        @com.aliyun.core.annotation.NameInMap("format")
        private String format;

        private Audios(Builder builder) {
            this.data = builder.data;
            this.format = builder.format;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Audios create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public String getData() {
            return this.data;
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        public static final class Builder {
            private String data; 
            private String format; 

            private Builder() {
            } 

            private Builder(Audios model) {
                this.data = model.data;
                this.format = model.format;
            } 

            /**
             * <p>The pure Base64-encoded audio content. The decoded size cannot exceed 3 MiB, and the maximum duration is 30 seconds. Do not include URL or data URI prefixes.</p>
             * 
             * <strong>example:</strong>
             * <p>AAAAHGZ0eXBpc29t</p>
             */
            public Builder data(String data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The audio format. MP3, WAV, and M4A are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>mp3</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            public Audios build() {
                return new Audios(this);
            } 

        } 

    }
    /**
     * 
     * {@link SearchKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseRequest</p>
     */
    public static class Images extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("data")
        @com.aliyun.core.annotation.Validation(maxLength = 6990508)
        private String data;

        @com.aliyun.core.annotation.NameInMap("format")
        private String format;

        private Images(Builder builder) {
            this.data = builder.data;
            this.format = builder.format;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Images create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public String getData() {
            return this.data;
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        public static final class Builder {
            private String data; 
            private String format; 

            private Builder() {
            } 

            private Builder(Images model) {
                this.data = model.data;
                this.format = model.format;
            } 

            /**
             * <p>The pure Base64-encoded image content. The decoded size cannot exceed 5 MiB, and the total number of pixels cannot exceed 20 million. Do not include URL or data URI prefixes.</p>
             * 
             * <strong>example:</strong>
             * <p>iVBORw0KGgo=</p>
             */
            public Builder data(String data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The image format. PNG and JPEG are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>png</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            public Images build() {
                return new Images(this);
            } 

        } 

    }
    /**
     * 
     * {@link SearchKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseRequest</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("andAll")
        private java.util.List<String> andAll;

        @com.aliyun.core.annotation.NameInMap("orAll")
        private java.util.List<String> orAll;

        private Tags(Builder builder) {
            this.andAll = builder.andAll;
            this.orAll = builder.orAll;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return andAll
         */
        public java.util.List<String> getAndAll() {
            return this.andAll;
        }

        /**
         * @return orAll
         */
        public java.util.List<String> getOrAll() {
            return this.orAll;
        }

        public static final class Builder {
            private java.util.List<String> andAll; 
            private java.util.List<String> orAll; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.andAll = model.andAll;
                this.orAll = model.orAll;
            } 

            /**
             * <p>The document must contain all the specified tags.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;设备维护&quot;,&quot;水泵&quot;]</p>
             */
            public Builder andAll(java.util.List<String> andAll) {
                this.andAll = andAll;
                return this;
            }

            /**
             * <p>The document matches if it contains any of the specified tags.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;设备维护&quot;,&quot;水泵&quot;]</p>
             */
            public Builder orAll(java.util.List<String> orAll) {
                this.orAll = orAll;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link SearchKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseRequest</p>
     */
    public static class Videos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("data")
        @com.aliyun.core.annotation.Validation(maxLength = 6990508)
        private String data;

        @com.aliyun.core.annotation.NameInMap("format")
        private String format;

        private Videos(Builder builder) {
            this.data = builder.data;
            this.format = builder.format;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Videos create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public String getData() {
            return this.data;
        }

        /**
         * @return format
         */
        public String getFormat() {
            return this.format;
        }

        public static final class Builder {
            private String data; 
            private String format; 

            private Builder() {
            } 

            private Builder(Videos model) {
                this.data = model.data;
                this.format = model.format;
            } 

            /**
             * <p>The pure Base64-encoded video content. The decoded size cannot exceed 5 MiB, and the maximum duration is 60 seconds. Do not include URL or data URI prefixes.</p>
             * 
             * <strong>example:</strong>
             * <p>AAAAHGZ0eXBpc29t</p>
             */
            public Builder data(String data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The video format. MP4, MOV, and WebM are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>mp4</p>
             */
            public Builder format(String format) {
                this.format = format;
                return this;
            }

            public Videos build() {
                return new Videos(this);
            } 

        } 

    }
    /**
     * 
     * {@link SearchKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>SearchKnowledgeBaseRequest</p>
     */
    public static class SearchKnowledgeBaseRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("audios")
        private java.util.List<Audios> audios;

        @com.aliyun.core.annotation.NameInMap("images")
        private java.util.List<Images> images;

        @com.aliyun.core.annotation.NameInMap("mediaReturnMode")
        private String mediaReturnMode;

        @com.aliyun.core.annotation.NameInMap("metadataFilter")
        @com.aliyun.core.annotation.Validation(maxLength = 8192)
        private String metadataFilter;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("query")
        @com.aliyun.core.annotation.Validation(maxLength = 4096)
        private String query;

        @com.aliyun.core.annotation.NameInMap("rankAlgorithm")
        private String rankAlgorithm;

        @com.aliyun.core.annotation.NameInMap("rerank")
        private Boolean rerank;

        @com.aliyun.core.annotation.NameInMap("rerankModel")
        private String rerankModel;

        @com.aliyun.core.annotation.NameInMap("resultTypes")
        private java.util.List<String> resultTypes;

        @com.aliyun.core.annotation.NameInMap("rrfK")
        private Integer rrfK;

        @com.aliyun.core.annotation.NameInMap("tags")
        private Tags tags;

        @com.aliyun.core.annotation.NameInMap("topK")
        @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
        private Integer topK;

        @com.aliyun.core.annotation.NameInMap("vectorWeight")
        @com.aliyun.core.annotation.Validation(maximum = 1)
        private Double vectorWeight;

        @com.aliyun.core.annotation.NameInMap("videos")
        private java.util.List<Videos> videos;

        private SearchKnowledgeBaseRequestBody(Builder builder) {
            this.audios = builder.audios;
            this.images = builder.images;
            this.mediaReturnMode = builder.mediaReturnMode;
            this.metadataFilter = builder.metadataFilter;
            this.mode = builder.mode;
            this.query = builder.query;
            this.rankAlgorithm = builder.rankAlgorithm;
            this.rerank = builder.rerank;
            this.rerankModel = builder.rerankModel;
            this.resultTypes = builder.resultTypes;
            this.rrfK = builder.rrfK;
            this.tags = builder.tags;
            this.topK = builder.topK;
            this.vectorWeight = builder.vectorWeight;
            this.videos = builder.videos;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SearchKnowledgeBaseRequestBody create() {
            return builder().build();
        }

        /**
         * @return audios
         */
        public java.util.List<Audios> getAudios() {
            return this.audios;
        }

        /**
         * @return images
         */
        public java.util.List<Images> getImages() {
            return this.images;
        }

        /**
         * @return mediaReturnMode
         */
        public String getMediaReturnMode() {
            return this.mediaReturnMode;
        }

        /**
         * @return metadataFilter
         */
        public String getMetadataFilter() {
            return this.metadataFilter;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        /**
         * @return rankAlgorithm
         */
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        /**
         * @return rerank
         */
        public Boolean getRerank() {
            return this.rerank;
        }

        /**
         * @return rerankModel
         */
        public String getRerankModel() {
            return this.rerankModel;
        }

        /**
         * @return resultTypes
         */
        public java.util.List<String> getResultTypes() {
            return this.resultTypes;
        }

        /**
         * @return rrfK
         */
        public Integer getRrfK() {
            return this.rrfK;
        }

        /**
         * @return tags
         */
        public Tags getTags() {
            return this.tags;
        }

        /**
         * @return topK
         */
        public Integer getTopK() {
            return this.topK;
        }

        /**
         * @return vectorWeight
         */
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

        /**
         * @return videos
         */
        public java.util.List<Videos> getVideos() {
            return this.videos;
        }

        public static final class Builder {
            private java.util.List<Audios> audios; 
            private java.util.List<Images> images; 
            private String mediaReturnMode; 
            private String metadataFilter; 
            private String mode; 
            private String query; 
            private String rankAlgorithm; 
            private Boolean rerank; 
            private String rerankModel; 
            private java.util.List<String> resultTypes; 
            private Integer rrfK; 
            private Tags tags; 
            private Integer topK; 
            private Double vectorWeight; 
            private java.util.List<Videos> videos; 

            private Builder() {
            } 

            private Builder(SearchKnowledgeBaseRequestBody model) {
                this.audios = model.audios;
                this.images = model.images;
                this.mediaReturnMode = model.mediaReturnMode;
                this.metadataFilter = model.metadataFilter;
                this.mode = model.mode;
                this.query = model.query;
                this.rankAlgorithm = model.rankAlgorithm;
                this.rerank = model.rerank;
                this.rerankModel = model.rerankModel;
                this.resultTypes = model.resultTypes;
                this.rrfK = model.rrfK;
                this.tags = model.tags;
                this.topK = model.topK;
                this.vectorWeight = model.vectorWeight;
                this.videos = model.videos;
            } 

            /**
             * <p>The audio query. If this parameter is provided, you must provide both the format and the pure Base64-encoded data. MP3, WAV, and M4A formats are supported. The decoded size cannot exceed 3 MiB, and the maximum duration is 30 seconds.</p>
             */
            public Builder audios(java.util.List<Audios> audios) {
                this.audios = audios;
                return this;
            }

            /**
             * <p>The image query. If this parameter is provided, you must provide both the format and the pure Base64-encoded data. PNG and JPEG formats are supported. The decoded size cannot exceed 5 MiB, and the total number of pixels cannot exceed 20 million.</p>
             */
            public Builder images(java.util.List<Images> images) {
                this.images = images;
                return this;
            }

            /**
             * <p>The media return mode. Default value: REFERENCE. For ready media results, a mediaToken is returned. You can use the mediaToken to call agentcore:GetChunkMediaUrl to obtain the media download URL. In URL mode, the mediaUrl, expiresAt, and contentType are returned directly based on search permissions. The tokens and signed URLs in both modes are valid for 15 minutes.</p>
             * 
             * <strong>example:</strong>
             * <p>REFERENCE</p>
             */
            public Builder mediaReturnMode(String mediaReturnMode) {
                this.mediaReturnMode = mediaReturnMode;
                return this;
            }

            /**
             * <p>The JSON expression tree used to filter search results based on document metadata. The maximum length is 8,192 characters. Logical nodes include {&quot;AndAll&quot;:[child nodes...]} (all conditions met), {&quot;OrAll&quot;:[child nodes...]} (any condition met), and {&quot;NotAll&quot;:[child nodes...]} (no conditions met). Nesting is supported. Leaf nodes are formatted as {&quot;Key&quot;:field name,&quot;Operator&quot;:operator,&quot;Value&quot;:value}. For In and NotIn operators, use &quot;Values&quot;:[values...]. Valid operators are Equals, NotEquals, In, NotIn, GreaterThan, GreaterThanOrEqual, LessThan, LessThanOrEqual, StartsWith, and StringContains. Range operators apply only to LONG, DOUBLE, and DATETIME types. String operators apply only to the STRING type. Fields must be declared in the knowledge base metadataSchema. The nesting depth cannot exceed 5, and the total number of leaf conditions cannot exceed 20. DATETIME values accept ISO-8601 format with time zones, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd. OTS DSL, system fields, and tenant-controlled fields are not accepted.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;AndAll&quot;:[{&quot;Key&quot;:&quot;env&quot;,&quot;Operator&quot;:&quot;In&quot;,&quot;Values&quot;:[&quot;prod&quot;,&quot;staging&quot;]},{&quot;Key&quot;:&quot;score&quot;,&quot;Operator&quot;:&quot;GreaterThan&quot;,&quot;Value&quot;:&quot;0.8&quot;}]}</p>
             */
            public Builder metadataFilter(String metadataFilter) {
                this.metadataFilter = metadataFilter;
                return this;
            }

            /**
             * <p>The retrieval mode. KEYWORD indicates keyword retrieval, VECTOR indicates vector retrieval, and HYBRID indicates hybrid retrieval. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is HYBRID.</p>
             * 
             * <strong>example:</strong>
             * <p>HYBRID</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The text used for both keyword retrieval and vector retrieval. The maximum length is 4,096 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Product documentation</p>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only in HYBRID mode. If WEIGHTED is explicitly passed in a non-HYBRID mode, an InvalidParameter error is returned. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is RRF.</p>
             * 
             * <strong>example:</strong>
             * <p>RRF</p>
             */
            public Builder rankAlgorithm(String rankAlgorithm) {
                this.rankAlgorithm = rankAlgorithm;
                return this;
            }

            /**
             * <p>Specifies whether to enable reranking. This parameter applies to the KEYWORD, VECTOR, and HYBRID modes. An explicit value overrides the knowledge base configuration. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is false.</p>
             */
            public Builder rerank(Boolean rerank) {
                this.rerank = rerank;
                return this;
            }

            /**
             * <p>The reranking model. This parameter takes effect in all search modes when reranking is enabled. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is qwen3-rerank. Score distributions of different models cannot be compared horizontally. Use the same model for a specific knowledge base.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-rerank</p>
             */
            public Builder rerankModel(String rerankModel) {
                this.rerankModel = rerankModel;
                return this;
            }

            /**
             * <p>The returned chunk types. You can specify a combination of TEXT, IMAGE, AUDIO, or VIDEO. Empty arrays or duplicate values are not allowed. If omitted, all chunk types supported by the knowledge base are searched. For plain text knowledge bases, only TEXT is searched. This parameter can also be omitted when using image, audio, or video queries. Specify TEXT to search only the body text.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;IMAGE&quot;]</p>
             */
            public Builder resultTypes(java.util.List<String> resultTypes) {
                this.resultTypes = resultTypes;
                return this;
            }

            /**
             * <p>The RRF fusion parameter k that overrides the knowledge base configuration for the current request. This parameter takes effect only in HYBRID mode and must be greater than 0. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 60.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder rrfK(Integer rrfK) {
                this.rrfK = rrfK;
                return this;
            }

            /**
             * <p>The document tag filter used to filter chunks. If omitted, no tag filtering is applied. If specified, you can fill in only one of orAll and andAll. Each item supports 1 to 64 tags. Each tag must be 1 to 128 characters in length. Duplicate tags are automatically deduplicated. If metadataFilter is also specified, the document must meet both the tag and metadata filtering conditions.</p>
             */
            public Builder tags(Tags tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The expected number of results. Valid values: 1 to 100. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 10. The actual number of results may be smaller after permission and filtering verification.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder topK(Integer topK) {
                this.topK = topK;
                return this;
            }

            /**
             * <p>The vector path weight for WEIGHTED fusion. Valid values: 0 to 1. The keyword path weight is 1 minus this value. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 0.7.</p>
             * 
             * <strong>example:</strong>
             * <p>0.7</p>
             */
            public Builder vectorWeight(Double vectorWeight) {
                this.vectorWeight = vectorWeight;
                return this;
            }

            /**
             * <p>The video query. If this parameter is provided, you must provide both the format and the pure Base64-encoded data. MP4, MOV, and WebM formats are supported. The decoded size cannot exceed 5 MiB, and the maximum duration is 60 seconds.</p>
             */
            public Builder videos(java.util.List<Videos> videos) {
                this.videos = videos;
                return this;
            }

            public SearchKnowledgeBaseRequestBody build() {
                return new SearchKnowledgeBaseRequestBody(this);
            } 

        } 

    }
}
