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
         * <p>The workspace ID. Magic resolves the tenant ID from the trusted gateway call identity and verifies workspace ownership. A knowledge base is created or accessed within the specified tenant and workspace. Cross-tenant queries cannot be performed by using only the knowledgeBaseId.</p>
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
         * <p>The unique identifier of the knowledge base to be searched.</p>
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
         * <p>The search text and the search configuration overrides for the current request. If the mode, count, fusion, and reranking parameters are omitted, the knowledge base configuration is used. If the knowledge base is not configured, the system default values specified in each field description are used. If metadataFilter is omitted, no metadata filtering is applied.</p>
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
             * <p>纯 Base64 编码，解码后不超过 3 MiB。最长 30 秒。禁止传入 URL 或 data URI 前缀。</p>
             * 
             * <strong>example:</strong>
             * <p>AAAAHGZ0eXBpc29t</p>
             */
            public Builder data(String data) {
                this.data = data;
                return this;
            }

            /**
             * <p>支持 mp3、wav、m4a。</p>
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
             * <p>纯 Base64 编码，解码后不超过 5 MiB，像素总数不超过 2000 万。禁止传入 URL 或 data URI 前缀。</p>
             * 
             * <strong>example:</strong>
             * <p>iVBORw0KGgo=</p>
             */
            public Builder data(String data) {
                this.data = data;
                return this;
            }

            /**
             * <p>支持 png 和 jpeg。</p>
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
             * <p>文档必须同时包含全部指定标签。</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;设备维护&quot;,&quot;水泵&quot;]</p>
             */
            public Builder andAll(java.util.List<String> andAll) {
                this.andAll = andAll;
                return this;
            }

            /**
             * <p>文档包含任一指定标签即可。</p>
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
             * <p>纯 Base64 编码，解码后不超过 5 MiB，最长 60 秒。禁止传入 URL 或 data URI 前缀。</p>
             * 
             * <strong>example:</strong>
             * <p>AAAAHGZ0eXBpc29t</p>
             */
            public Builder data(String data) {
                this.data = data;
                return this;
            }

            /**
             * <p>支持 mp4、mov、webm。</p>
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
             * <p>提供此项时，须同时提供 format 和纯 Base64 编码的 data。支持 mp3、wav、m4a，解码后不超过 3 MiB，最长 30 秒。</p>
             */
            public Builder audios(java.util.List<Audios> audios) {
                this.audios = audios;
                return this;
            }

            /**
             * <p>提供此项时，须同时提供 format 和纯 Base64 编码的 data。支持 png 和 jpeg，解码后不超过 5 MiB，像素总数不超过 2000 万。</p>
             */
            public Builder images(java.util.List<Images> images) {
                this.images = images;
                return this;
            }

            /**
             * <p>默认 REFERENCE。已就绪的媒体结果返回 mediaToken，使用 mediaToken 通过 agentcore:GetChunkMediaUrl 换取媒体下载地址。URL 模式凭检索权限直接返回 mediaUrl、expiresAt 和 contentType。两种模式的令牌和签名地址有效期均为 15 分钟。</p>
             * 
             * <strong>example:</strong>
             * <p>REFERENCE</p>
             */
            public Builder mediaReturnMode(String mediaReturnMode) {
                this.mediaReturnMode = mediaReturnMode;
                return this;
            }

            /**
             * <p>The JSON expression tree used to filter search results by document metadata. The maximum length is 8,192 characters. Logical nodes include {&quot;AndAll&quot;:[child nodes...]} (all conditions met), {&quot;OrAll&quot;:[child nodes...]} (any condition met), and {&quot;NotAll&quot;:[child nodes...]} (no conditions met). Nesting is supported. Leaf nodes are formatted as {&quot;Key&quot;:field name,&quot;Operator&quot;:operator,&quot;Value&quot;:value}. For In and NotIn operators, use &quot;Values&quot;:[values...]. Valid operators include Equals, NotEquals, In, NotIn, GreaterThan, GreaterThanOrEqual, LessThan, LessThanOrEqual, StartsWith, and StringContains. Range operators apply only to LONG, DOUBLE, and DATETIME types. String operators apply only to the STRING type. Fields must be declared in the metadataSchema of the knowledge base. The nesting depth cannot exceed 5, and the total number of leaf conditions cannot exceed 20. DATETIME values accept ISO-8601 format with time zones, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd. OTS DSL, system fields, and tenant control fields are not accepted.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;AndAll&quot;:[{&quot;Key&quot;:&quot;env&quot;,&quot;Operator&quot;:&quot;In&quot;,&quot;Values&quot;:[&quot;prod&quot;,&quot;staging&quot;]},{&quot;Key&quot;:&quot;score&quot;,&quot;Operator&quot;:&quot;GreaterThan&quot;,&quot;Value&quot;:&quot;0.8&quot;}]}</p>
             */
            public Builder metadataFilter(String metadataFilter) {
                this.metadataFilter = metadataFilter;
                return this;
            }

            /**
             * <p>The retrieve mode. Valid values:</p>
             * <ul>
             * <li>KEYWORD: Keyword retrieve.</li>
             * <li>VECTOR: Vector retrieve.</li>
             * <li>HYBRID: Hybrid retrieve.
             * If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is HYBRID.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>HYBRID</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The text used for both keyword retrieve and vector retrieve. The maximum length is 4,096 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Product documentation</p>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            /**
             * <p>The fusion algorithm. Valid values:</p>
             * <ul>
             * <li>RRF: Reciprocal rank fusion.</li>
             * <li>WEIGHTED: Weighted normalization fusion.
             * This parameter takes effect only in HYBRID mode. If WEIGHTED is explicitly passed in a non-HYBRID mode, an InvalidParameter error is returned. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is RRF.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>RRF</p>
             */
            public Builder rankAlgorithm(String rankAlgorithm) {
                this.rankAlgorithm = rankAlgorithm;
                return this;
            }

            /**
             * <p>Specifies whether to rerank the results. This parameter applies to the KEYWORD, VECTOR, and HYBRID modes. An explicit value overrides the knowledge base configuration. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is false.</p>
             */
            public Builder rerank(Boolean rerank) {
                this.rerank = rerank;
                return this;
            }

            /**
             * <p>The reranking model. This parameter takes effect in all search modes when reranking is enabled. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is qwen3-rerank. Score distributions across different models are not comparable. Use a fixed model for each knowledge base.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen3-rerank</p>
             */
            public Builder rerankModel(String rerankModel) {
                this.rerankModel = rerankModel;
                return this;
            }

            /**
             * <p>可组合指定 TEXT、IMAGE、AUDIO 或 VIDEO，不允许空数组或重复值。省略时检索知识库支持的全部切片类型，纯文本库仅检索 TEXT。使用图片、音频或视频查询时也可省略。仅检索正文时请指定 TEXT。</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;IMAGE&quot;]</p>
             */
            public Builder resultTypes(java.util.List<String> resultTypes) {
                this.resultTypes = resultTypes;
                return this;
            }

            /**
             * <p>The RRF fusion parameter k that overrides the knowledge base configuration for the current request. This parameter takes effect only in HYBRID mode and must be greater than 0. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 60.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder rrfK(Integer rrfK) {
                this.rrfK = rrfK;
                return this;
            }

            /**
             * <p>按文档标签筛选切片。省略时不按标签过滤。指定时只能填写 orAll 和 andAll 中的一项。每项支持 1 至 64 个标签，每个标签为 1 至 128 个字符，重复标签会去重。同时指定 metadataFilter 时，文档必须同时满足标签和元数据过滤条件。</p>
             */
            public Builder tags(Tags tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The expected number of results. Valid values: 1 to 100. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 10. The actual number of results may be smaller after permission and filtering verification.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder topK(Integer topK) {
                this.topK = topK;
                return this;
            }

            /**
             * <p>The vector path weight for WEIGHTED fusion. Valid values: 0 to 1. The keyword path weight is 1 minus this value. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 0.7.</p>
             * 
             * <strong>example:</strong>
             * <p>0.7</p>
             */
            public Builder vectorWeight(Double vectorWeight) {
                this.vectorWeight = vectorWeight;
                return this;
            }

            /**
             * <p>提供此项时，须同时提供 format 和纯 Base64 编码的 data。支持 mp4、mov、webm，解码后不超过 5 MiB，最长 60 秒。</p>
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
