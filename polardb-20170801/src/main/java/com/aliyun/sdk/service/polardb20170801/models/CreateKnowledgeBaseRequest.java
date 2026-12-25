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
 * {@link CreateKnowledgeBaseRequest} extends {@link RequestModel}
 *
 * <p>CreateKnowledgeBaseRequest</p>
 */
public class CreateKnowledgeBaseRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Administrators")
    private String administrators;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EmbeddingDimension")
    private Integer embeddingDimension;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EmbeddingModel")
    private String embeddingModel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IndexMode")
    private String indexMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseType")
    private String knowledgeBaseType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KnowledgeSpaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String knowledgeSpaceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RerankModel")
    private String rerankModel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchMode")
    private String searchMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShardingStrategyConfig")
    private ShardingStrategyConfig shardingStrategyConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceDeleteSyncEnabled")
    private Boolean sourceDeleteSyncEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StagingEnabled")
    private Boolean stagingEnabled;

    private CreateKnowledgeBaseRequest(Builder builder) {
        super(builder);
        this.administrators = builder.administrators;
        this.description = builder.description;
        this.embeddingDimension = builder.embeddingDimension;
        this.embeddingModel = builder.embeddingModel;
        this.indexMode = builder.indexMode;
        this.knowledgeBaseType = builder.knowledgeBaseType;
        this.knowledgeSpaceId = builder.knowledgeSpaceId;
        this.name = builder.name;
        this.regionId = builder.regionId;
        this.rerankModel = builder.rerankModel;
        this.searchMode = builder.searchMode;
        this.shardingStrategyConfig = builder.shardingStrategyConfig;
        this.sourceDeleteSyncEnabled = builder.sourceDeleteSyncEnabled;
        this.stagingEnabled = builder.stagingEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateKnowledgeBaseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return administrators
     */
    public String getAdministrators() {
        return this.administrators;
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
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

    public static final class Builder extends Request.Builder<CreateKnowledgeBaseRequest, Builder> {
        private String administrators; 
        private String description; 
        private Integer embeddingDimension; 
        private String embeddingModel; 
        private String indexMode; 
        private String knowledgeBaseType; 
        private String knowledgeSpaceId; 
        private String name; 
        private String regionId; 
        private String rerankModel; 
        private String searchMode; 
        private ShardingStrategyConfig shardingStrategyConfig; 
        private Boolean sourceDeleteSyncEnabled; 
        private Boolean stagingEnabled; 

        private Builder() {
            super();
        } 

        private Builder(CreateKnowledgeBaseRequest request) {
            super(request);
            this.administrators = request.administrators;
            this.description = request.description;
            this.embeddingDimension = request.embeddingDimension;
            this.embeddingModel = request.embeddingModel;
            this.indexMode = request.indexMode;
            this.knowledgeBaseType = request.knowledgeBaseType;
            this.knowledgeSpaceId = request.knowledgeSpaceId;
            this.name = request.name;
            this.regionId = request.regionId;
            this.rerankModel = request.rerankModel;
            this.searchMode = request.searchMode;
            this.shardingStrategyConfig = request.shardingStrategyConfig;
            this.sourceDeleteSyncEnabled = request.sourceDeleteSyncEnabled;
            this.stagingEnabled = request.stagingEnabled;
        } 

        /**
         * <p>The JSON string array of the external_id of PAS administrator accounts. A public knowledge base supports up to 100 administrators, and a personal knowledge base supports up to 1 administrator who becomes the owner. This parameter is required when staging is enabled. Requires PolarRAG 1.0.15 or later.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;alice&quot;]</p>
         */
        public Builder administrators(String administrators) {
            this.putQueryParameter("Administrators", administrators);
            this.administrators = administrators;
            return this;
        }

        /**
         * <p>The description of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>testkbDesc</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The vector dimensions of the dedicated knowledge base. The value must be a dimension supported by the selected embedding model.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder embeddingDimension(Integer embeddingDimension) {
            this.putQueryParameter("EmbeddingDimension", embeddingDimension);
            this.embeddingDimension = embeddingDimension;
            return this;
        }

        /**
         * <p>The embedding model used by the dedicated knowledge base. If this parameter is omitted, the configuration of the knowledge space is inherited.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.7-text-embedding</p>
         */
        public Builder embeddingModel(String embeddingModel) {
            this.putQueryParameter("EmbeddingModel", embeddingModel);
            this.embeddingModel = embeddingModel;
            return this;
        }

        /**
         * <p>The index mode. Valid values: shared and dedicated. The shared value indicates a shared index, and the dedicated value indicates a dedicated index. Default value: shared. A dedicated index requires PolarRAG 1.0.16 or later.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        public Builder indexMode(String indexMode) {
            this.putQueryParameter("IndexMode", indexMode);
            this.indexMode = indexMode;
            return this;
        }

        /**
         * <p>The type of the knowledge base. Valid values: PERSONAL and PUBLIC.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder knowledgeBaseType(String knowledgeBaseType) {
            this.putQueryParameter("KnowledgeBaseType", knowledgeBaseType);
            this.knowledgeBaseType = knowledgeBaseType;
            return this;
        }

        /**
         * <p>The unique identifier of the knowledge space.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pks-xxxxxx</p>
         */
        public Builder knowledgeSpaceId(String knowledgeSpaceId) {
            this.putQueryParameter("KnowledgeSpaceId", knowledgeSpaceId);
            this.knowledgeSpaceId = knowledgeSpaceId;
            return this;
        }

        /**
         * <p>The name of the knowledge base.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testkb</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The rerank model used by the dedicated knowledge base. If this parameter is omitted, the configuration of the knowledge space is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-rerank</p>
         */
        public Builder rerankModel(String rerankModel) {
            this.putQueryParameter("RerankModel", rerankModel);
            this.rerankModel = rerankModel;
            return this;
        }

        /**
         * <p>The search mode. Valid values:</p>
         * <ul>
         * <li>balanced: Uses the balanced mode. This is the default value.</li>
         * <li>precise: Uses the precise mode.</li>
         * <li>semantic: Uses the semantic mode.</li>
         * <li>knn: Uses the KNN mode.</li>
         * <li>rrf: Uses the RRF fusion mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>balanced</p>
         */
        public Builder searchMode(String searchMode) {
            this.putQueryParameter("SearchMode", searchMode);
            this.searchMode = searchMode;
            return this;
        }

        /**
         * <p>The default chunking strategy configuration of the knowledge base. If this parameter is omitted, the strategy of the knowledge space is inherited. Simple strategies and composite strategies matched by content type are supported. Requires PolarRAG 1.0.16 or later.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;DefaultStrategy&quot;:{&quot;Type&quot;:&quot;hybrid&quot;}}</p>
         */
        public Builder shardingStrategyConfig(ShardingStrategyConfig shardingStrategyConfig) {
            String shardingStrategyConfigShrink = shrink(shardingStrategyConfig, "ShardingStrategyConfig", "json");
            this.putQueryParameter("ShardingStrategyConfig", shardingStrategyConfigShrink);
            this.shardingStrategyConfig = shardingStrategyConfig;
            return this;
        }

        /**
         * <p>Specifies whether to enable source deletion synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder sourceDeleteSyncEnabled(Boolean sourceDeleteSyncEnabled) {
            this.putQueryParameter("SourceDeleteSyncEnabled", sourceDeleteSyncEnabled);
            this.sourceDeleteSyncEnabled = sourceDeleteSyncEnabled;
            return this;
        }

        /**
         * <p>Specifies whether to enable staging review. After this feature is enabled, newly uploaded and synchronized documents can be retrieved only after they are reviewed and published. An administrator is required. Requires PolarRAG 1.0.15 or later.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder stagingEnabled(Boolean stagingEnabled) {
            this.putQueryParameter("StagingEnabled", stagingEnabled);
            this.stagingEnabled = stagingEnabled;
            return this;
        }

        @Override
        public CreateKnowledgeBaseRequest build() {
            return new CreateKnowledgeBaseRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The maximum number of tokens in a single chunk. The value must be a positive integer.</p>
             * 
             * <strong>example:</strong>
             * <p>512</p>
             */
            public Builder maxTokens(Integer maxTokens) {
                this.maxTokens = maxTokens;
                return this;
            }

            /**
             * <p>Specifies whether to merge adjacent small chunks under the same heading.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The parameters of the default chunking strategy. MaxTokens and MergePeers can be specified only when Type is set to hybrid.</p>
             */
            public Builder parameters(Parameters parameters) {
                this.parameters = parameters;
                return this;
            }

            /**
             * <p>This parameter is required when DefaultStrategy is passed. Valid values: hybrid and hierarchical.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>This parameter is required when Match is passed. Currently, only table is supported.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The maximum number of tokens in a single chunk of the matched content. The value must be a positive integer.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>The chunking strategy parameters of the override rule. MaxTokens can be specified only when Type is set to hybrid. MarkdownTables supports auto, on, or off.</p>
             */
            public Builder parameters(StrategyParameters parameters) {
                this.parameters = parameters;
                return this;
            }

            /**
             * <p>This parameter is required when Strategy is passed. Valid values: hybrid and hierarchical.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>This parameter is required when a rule is passed. Matches table content by content type equivalence.</p>
             */
            public Builder match(Match match) {
                this.match = match;
                return this;
            }

            /**
             * <p>This parameter is required when a rule is passed. This strategy is used after a successful match.</p>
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
     * {@link CreateKnowledgeBaseRequest} extends {@link TeaModel}
     *
     * <p>CreateKnowledgeBaseRequest</p>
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
             * <p>This parameter is required when ShardingStrategyConfig is passed. This strategy is used when no rules are hit.</p>
             */
            public Builder defaultStrategy(DefaultStrategy defaultStrategy) {
                this.defaultStrategy = defaultStrategy;
                return this;
            }

            /**
             * <p>The list of optional override rules. Currently, up to one rule is supported. Each rule must specify both Match and Strategy.</p>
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
