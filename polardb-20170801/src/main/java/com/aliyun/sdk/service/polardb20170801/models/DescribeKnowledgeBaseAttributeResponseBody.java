// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
 */
public class DescribeKnowledgeBaseAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Administrators")
    private java.util.List<String> administrators;

    @com.aliyun.core.annotation.NameInMap("BindingAppCount")
    private Integer bindingAppCount;

    @com.aliyun.core.annotation.NameInMap("CreationTime")
    private String creationTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EmbeddingDimension")
    private Integer embeddingDimension;

    @com.aliyun.core.annotation.NameInMap("EmbeddingModel")
    private String embeddingModel;

    @com.aliyun.core.annotation.NameInMap("IndexMode")
    private String indexMode;

    @com.aliyun.core.annotation.NameInMap("InheritSpaceStrategy")
    private Boolean inheritSpaceStrategy;

    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseType")
    private String knowledgeBaseType;

    @com.aliyun.core.annotation.NameInMap("KnowledgeSpaceId")
    private String knowledgeSpaceId;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RerankModel")
    private String rerankModel;

    @com.aliyun.core.annotation.NameInMap("SearchMode")
    private String searchMode;

    @com.aliyun.core.annotation.NameInMap("ShardCount")
    private Integer shardCount;

    @com.aliyun.core.annotation.NameInMap("ShardingStrategyConfig")
    private ShardingStrategyConfig shardingStrategyConfig;

    @com.aliyun.core.annotation.NameInMap("SourceDeleteSyncEnabled")
    private Boolean sourceDeleteSyncEnabled;

    @com.aliyun.core.annotation.NameInMap("StagingEnabled")
    private Boolean stagingEnabled;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TotalDocs")
    private Integer totalDocs;

    @com.aliyun.core.annotation.NameInMap("TotalSizeBytes")
    private Long totalSizeBytes;

    private DescribeKnowledgeBaseAttributeResponseBody(Builder builder) {
        this.administrators = builder.administrators;
        this.bindingAppCount = builder.bindingAppCount;
        this.creationTime = builder.creationTime;
        this.description = builder.description;
        this.embeddingDimension = builder.embeddingDimension;
        this.embeddingModel = builder.embeddingModel;
        this.indexMode = builder.indexMode;
        this.inheritSpaceStrategy = builder.inheritSpaceStrategy;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.knowledgeBaseType = builder.knowledgeBaseType;
        this.knowledgeSpaceId = builder.knowledgeSpaceId;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.rerankModel = builder.rerankModel;
        this.searchMode = builder.searchMode;
        this.shardCount = builder.shardCount;
        this.shardingStrategyConfig = builder.shardingStrategyConfig;
        this.sourceDeleteSyncEnabled = builder.sourceDeleteSyncEnabled;
        this.stagingEnabled = builder.stagingEnabled;
        this.status = builder.status;
        this.totalDocs = builder.totalDocs;
        this.totalSizeBytes = builder.totalSizeBytes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeKnowledgeBaseAttributeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return administrators
     */
    public java.util.List<String> getAdministrators() {
        return this.administrators;
    }

    /**
     * @return bindingAppCount
     */
    public Integer getBindingAppCount() {
        return this.bindingAppCount;
    }

    /**
     * @return creationTime
     */
    public String getCreationTime() {
        return this.creationTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return embeddingDimension
     */
    public Integer getEmbeddingDimension() {
        return this.embeddingDimension;
    }

    /**
     * @return embeddingModel
     */
    public String getEmbeddingModel() {
        return this.embeddingModel;
    }

    /**
     * @return indexMode
     */
    public String getIndexMode() {
        return this.indexMode;
    }

    /**
     * @return inheritSpaceStrategy
     */
    public Boolean getInheritSpaceStrategy() {
        return this.inheritSpaceStrategy;
    }

    /**
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return knowledgeBaseType
     */
    public String getKnowledgeBaseType() {
        return this.knowledgeBaseType;
    }

    /**
     * @return knowledgeSpaceId
     */
    public String getKnowledgeSpaceId() {
        return this.knowledgeSpaceId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return rerankModel
     */
    public String getRerankModel() {
        return this.rerankModel;
    }

    /**
     * @return searchMode
     */
    public String getSearchMode() {
        return this.searchMode;
    }

    /**
     * @return shardCount
     */
    public Integer getShardCount() {
        return this.shardCount;
    }

    /**
     * @return shardingStrategyConfig
     */
    public ShardingStrategyConfig getShardingStrategyConfig() {
        return this.shardingStrategyConfig;
    }

    /**
     * @return sourceDeleteSyncEnabled
     */
    public Boolean getSourceDeleteSyncEnabled() {
        return this.sourceDeleteSyncEnabled;
    }

    /**
     * @return stagingEnabled
     */
    public Boolean getStagingEnabled() {
        return this.stagingEnabled;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return totalDocs
     */
    public Integer getTotalDocs() {
        return this.totalDocs;
    }

    /**
     * @return totalSizeBytes
     */
    public Long getTotalSizeBytes() {
        return this.totalSizeBytes;
    }

    public static final class Builder {
        private java.util.List<String> administrators; 
        private Integer bindingAppCount; 
        private String creationTime; 
        private String description; 
        private Integer embeddingDimension; 
        private String embeddingModel; 
        private String indexMode; 
        private Boolean inheritSpaceStrategy; 
        private String knowledgeBaseId; 
        private String knowledgeBaseType; 
        private String knowledgeSpaceId; 
        private String name; 
        private String requestId; 
        private String rerankModel; 
        private String searchMode; 
        private Integer shardCount; 
        private ShardingStrategyConfig shardingStrategyConfig; 
        private Boolean sourceDeleteSyncEnabled; 
        private Boolean stagingEnabled; 
        private String status; 
        private Integer totalDocs; 
        private Long totalSizeBytes; 

        private Builder() {
        } 

        private Builder(DescribeKnowledgeBaseAttributeResponseBody model) {
            this.administrators = model.administrators;
            this.bindingAppCount = model.bindingAppCount;
            this.creationTime = model.creationTime;
            this.description = model.description;
            this.embeddingDimension = model.embeddingDimension;
            this.embeddingModel = model.embeddingModel;
            this.indexMode = model.indexMode;
            this.inheritSpaceStrategy = model.inheritSpaceStrategy;
            this.knowledgeBaseId = model.knowledgeBaseId;
            this.knowledgeBaseType = model.knowledgeBaseType;
            this.knowledgeSpaceId = model.knowledgeSpaceId;
            this.name = model.name;
            this.requestId = model.requestId;
            this.rerankModel = model.rerankModel;
            this.searchMode = model.searchMode;
            this.shardCount = model.shardCount;
            this.shardingStrategyConfig = model.shardingStrategyConfig;
            this.sourceDeleteSyncEnabled = model.sourceDeleteSyncEnabled;
            this.stagingEnabled = model.stagingEnabled;
            this.status = model.status;
            this.totalDocs = model.totalDocs;
            this.totalSizeBytes = model.totalSizeBytes;
        } 

        /**
         * <p>The list of administrator accounts.</p>
         */
        public Builder administrators(java.util.List<String> administrators) {
            this.administrators = administrators;
            return this;
        }

        /**
         * <p>The number of associated AI applications.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder bindingAppCount(Integer bindingAppCount) {
            this.bindingAppCount = bindingAppCount;
            return this;
        }

        /**
         * <p>The creation time. The time is displayed in ISO 8601 format in UTC (YYYY-MM-DDTHH:mm:ssZ).</p>
         * 
         * <strong>example:</strong>
         * <p>2020-08-14T05:58:42Z</p>
         */
        public Builder creationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }

        /**
         * <p>The description of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>testDesc</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The vector dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>1536</p>
         */
        public Builder embeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }

        /**
         * <p>The name of the embedding model.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        public Builder embeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }

        /**
         * <p>The index mode. Valid values: shared (shared index) and dedicated (dedicated index).</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        public Builder indexMode(String indexMode) {
            this.indexMode = indexMode;
            return this;
        }

        /**
         * <p>Indicates whether the space chunking strategy is inherited.</p>
         */
        public Builder inheritSpaceStrategy(Boolean inheritSpaceStrategy) {
            this.inheritSpaceStrategy = inheritSpaceStrategy;
            return this;
        }

        /**
         * <p>The unique identifier of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>pkb-xxxxx</p>
         */
        public Builder knowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * <p>The type of the knowledge base. Valid values: PUBLIC and PERSONAL.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder knowledgeBaseType(String knowledgeBaseType) {
            this.knowledgeBaseType = knowledgeBaseType;
            return this;
        }

        /**
         * <p>The ID of the knowledge space.</p>
         * 
         * <strong>example:</strong>
         * <p>pks-xxxxxx</p>
         */
        public Builder knowledgeSpaceId(String knowledgeSpaceId) {
            this.knowledgeSpaceId = knowledgeSpaceId;
            return this;
        }

        /**
         * <p>The name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>testName</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>E56531A4-E552-40BA-9C58-137B80******</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The name of the reranking model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-rerank</p>
         */
        public Builder rerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }

        /**
         * <p>The search mode. Valid values:</p>
         * <ul>
         * <li>balanced (default)</li>
         * <li>precise</li>
         * <li>semantic</li>
         * <li>knn</li>
         * <li>rrf</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>balanced</p>
         */
        public Builder searchMode(String searchMode) {
            this.searchMode = searchMode;
            return this;
        }

        /**
         * <p>The number of shards.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        public Builder shardCount(Integer shardCount) {
            this.shardCount = shardCount;
            return this;
        }

        /**
         * <p>The default chunking strategy for the knowledge base. This parameter is empty when the space configuration is inherited.</p>
         */
        public Builder shardingStrategyConfig(ShardingStrategyConfig shardingStrategyConfig) {
            this.shardingStrategyConfig = shardingStrategyConfig;
            return this;
        }

        /**
         * <p>Specifies whether source deletion synchronization is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder sourceDeleteSyncEnabled(Boolean sourceDeleteSyncEnabled) {
            this.sourceDeleteSyncEnabled = sourceDeleteSyncEnabled;
            return this;
        }

        /**
         * <p>Indicates whether staging audit is enabled.</p>
         */
        public Builder stagingEnabled(Boolean stagingEnabled) {
            this.stagingEnabled = stagingEnabled;
            return this;
        }

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>Activation</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The total number of documents.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalDocs(Integer totalDocs) {
            this.totalDocs = totalDocs;
            return this;
        }

        /**
         * <p>The total size in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>318881</p>
         */
        public Builder totalSizeBytes(Long totalSizeBytes) {
            this.totalSizeBytes = totalSizeBytes;
            return this;
        }

        public DescribeKnowledgeBaseAttributeResponseBody build() {
            return new DescribeKnowledgeBaseAttributeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
     */
    public static class Parameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MaxTokens")
        private Integer maxTokens;

        @com.aliyun.core.annotation.NameInMap("MergePeers")
        private Boolean mergePeers;

        private Parameters(Builder builder) {
            this.maxTokens = builder.maxTokens;
            this.mergePeers = builder.mergePeers;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameters create() {
            return builder().build();
        }

        /**
         * @return maxTokens
         */
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        /**
         * @return mergePeers
         */
        public Boolean getMergePeers() {
            return this.mergePeers;
        }

        public static final class Builder {
            private Integer maxTokens; 
            private Boolean mergePeers; 

            private Builder() {
            } 

            private Builder(Parameters model) {
                this.maxTokens = model.maxTokens;
                this.mergePeers = model.mergePeers;
            } 

            /**
             * <p>The maximum number of tokens in a single chunk.</p>
             * 
             * <strong>example:</strong>
             * <p>512</p>
             */
            public Builder maxTokens(Integer maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            /**
             * <p>Indicates whether to merge adjacent small chunks under the same heading.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder mergePeers(Boolean mergePeers) {
                this.mergePeers = mergePeers;
                return this;
            }

            public Parameters build() {
                return new Parameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
     */
    public static class DefaultStrategy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Parameters")
        private Parameters parameters;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private DefaultStrategy(Builder builder) {
            this.parameters = builder.parameters;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DefaultStrategy create() {
            return builder().build();
        }

        /**
         * @return parameters
         */
        public Parameters getParameters() {
            return this.parameters;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Parameters parameters; 
            private String type; 

            private Builder() {
            } 

            private Builder(DefaultStrategy model) {
                this.parameters = model.parameters;
                this.type = model.type;
            } 

            /**
             * <p>The parameters of the default chunking strategy.</p>
             */
            public Builder parameters(Parameters parameters) {
                this.parameters = parameters;
                return this;
            }

            /**
             * <p>The type of the default chunking strategy. Valid values: hybrid and hierarchical.</p>
             * 
             * <strong>example:</strong>
             * <p>hybrid</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public DefaultStrategy build() {
                return new DefaultStrategy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
     */
    public static class Match extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ContentType")
        private String contentType;

        private Match(Builder builder) {
            this.contentType = builder.contentType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Match create() {
            return builder().build();
        }

        /**
         * @return contentType
         */
        public String getContentType() {
            return this.contentType;
        }

        public static final class Builder {
            private String contentType; 

            private Builder() {
            } 

            private Builder(Match model) {
                this.contentType = model.contentType;
            } 

            /**
             * <p>The content type. Currently, only table is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>table</p>
             */
            public Builder contentType(String contentType) {
                this.contentType = contentType;
                return this;
            }

            public Match build() {
                return new Match(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
     */
    public static class StrategyParameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MarkdownTables")
        private String markdownTables;

        @com.aliyun.core.annotation.NameInMap("MaxTokens")
        private Integer maxTokens;

        private StrategyParameters(Builder builder) {
            this.markdownTables = builder.markdownTables;
            this.maxTokens = builder.maxTokens;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StrategyParameters create() {
            return builder().build();
        }

        /**
         * @return markdownTables
         */
        public String getMarkdownTables() {
            return this.markdownTables;
        }

        /**
         * @return maxTokens
         */
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        public static final class Builder {
            private String markdownTables; 
            private Integer maxTokens; 

            private Builder() {
            } 

            private Builder(StrategyParameters model) {
                this.markdownTables = model.markdownTables;
                this.maxTokens = model.maxTokens;
            } 

            /**
             * <p>The Markdown table processing mode. Valid values: auto, on, and off.</p>
             * 
             * <strong>example:</strong>
             * <p>auto</p>
             */
            public Builder markdownTables(String markdownTables) {
                this.markdownTables = markdownTables;
                return this;
            }

            /**
             * <p>The maximum number of tokens in a single chunk for the matched content.</p>
             * 
             * <strong>example:</strong>
             * <p>512</p>
             */
            public Builder maxTokens(Integer maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            public StrategyParameters build() {
                return new StrategyParameters(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
     */
    public static class Strategy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Parameters")
        private StrategyParameters parameters;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Strategy(Builder builder) {
            this.parameters = builder.parameters;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Strategy create() {
            return builder().build();
        }

        /**
         * @return parameters
         */
        public StrategyParameters getParameters() {
            return this.parameters;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private StrategyParameters parameters; 
            private String type; 

            private Builder() {
            } 

            private Builder(Strategy model) {
                this.parameters = model.parameters;
                this.type = model.type;
            } 

            /**
             * <p>The chunking strategy parameters used for the override rule.</p>
             */
            public Builder parameters(StrategyParameters parameters) {
                this.parameters = parameters;
                return this;
            }

            /**
             * <p>The type of the chunking strategy used after a rule is matched.</p>
             * 
             * <strong>example:</strong>
             * <p>hierarchical</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Strategy build() {
                return new Strategy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
     */
    public static class Rules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Match")
        private Match match;

        @com.aliyun.core.annotation.NameInMap("Strategy")
        private Strategy strategy;

        private Rules(Builder builder) {
            this.match = builder.match;
            this.strategy = builder.strategy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rules create() {
            return builder().build();
        }

        /**
         * @return match
         */
        public Match getMatch() {
            return this.match;
        }

        /**
         * @return strategy
         */
        public Strategy getStrategy() {
            return this.strategy;
        }

        public static final class Builder {
            private Match match; 
            private Strategy strategy; 

            private Builder() {
            } 

            private Builder(Rules model) {
                this.match = model.match;
                this.strategy = model.strategy;
            } 

            /**
             * <p>The match conditions for the override rule.</p>
             */
            public Builder match(Match match) {
                this.match = match;
                return this;
            }

            /**
             * <p>The chunking strategy used when a match is successful.</p>
             */
            public Builder strategy(Strategy strategy) {
                this.strategy = strategy;
                return this;
            }

            public Rules build() {
                return new Rules(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeKnowledgeBaseAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeKnowledgeBaseAttributeResponseBody</p>
     */
    public static class ShardingStrategyConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultStrategy")
        private DefaultStrategy defaultStrategy;

        @com.aliyun.core.annotation.NameInMap("Rules")
        private java.util.List<Rules> rules;

        private ShardingStrategyConfig(Builder builder) {
            this.defaultStrategy = builder.defaultStrategy;
            this.rules = builder.rules;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ShardingStrategyConfig create() {
            return builder().build();
        }

        /**
         * @return defaultStrategy
         */
        public DefaultStrategy getDefaultStrategy() {
            return this.defaultStrategy;
        }

        /**
         * @return rules
         */
        public java.util.List<Rules> getRules() {
            return this.rules;
        }

        public static final class Builder {
            private DefaultStrategy defaultStrategy; 
            private java.util.List<Rules> rules; 

            private Builder() {
            } 

            private Builder(ShardingStrategyConfig model) {
                this.defaultStrategy = model.defaultStrategy;
                this.rules = model.rules;
            } 

            /**
             * <p>The default chunking strategy. This strategy is used when no rules are matched.</p>
             */
            public Builder defaultStrategy(DefaultStrategy defaultStrategy) {
                this.defaultStrategy = defaultStrategy;
                return this;
            }

            /**
             * <p>The list of override rules matched in sequence.</p>
             */
            public Builder rules(java.util.List<Rules> rules) {
                this.rules = rules;
                return this;
            }

            public ShardingStrategyConfig build() {
                return new ShardingStrategyConfig(this);
            } 

        } 

    }
}
