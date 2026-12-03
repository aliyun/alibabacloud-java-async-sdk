// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link QueryDataAnalysisGraphRequest} extends {@link RequestModel}
 *
 * <p>QueryDataAnalysisGraphRequest</p>
 */
public class QueryDataAnalysisGraphRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("datasourceId")
    private String datasourceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("datasourceName")
    private String datasourceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("datasourceType")
    private String datasourceType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("direction")
    private String direction;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("domain")
    private String domain;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("domainRootsOnly")
    private Boolean domainRootsOnly;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("hops")
    private Integer hops;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("key")
    private String key;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("label")
    private String label;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("limit")
    private Integer limit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("matchMode")
    private String matchMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("maxEdges")
    private Integer maxEdges;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("maxNodes")
    private Integer maxNodes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("maxTaskRoots")
    private Integer maxTaskRoots;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operation")
    private String operation;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("page")
    private Integer page;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("query")
    private String query;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("relationType")
    private String relationType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("scope")
    private java.util.List<String> scope;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("size")
    private Integer size;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("skeleton")
    private Boolean skeleton;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sourceKey")
    private String sourceKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("targetKey")
    private String targetKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskRoots")
    private Boolean taskRoots;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("usageFilter")
    private Boolean usageFilter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("view")
    private String view;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("zone")
    private String zone;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("zoneMode")
    private String zoneMode;

    private QueryDataAnalysisGraphRequest(Builder builder) {
        super(builder);
        this.datasourceId = builder.datasourceId;
        this.datasourceName = builder.datasourceName;
        this.datasourceType = builder.datasourceType;
        this.direction = builder.direction;
        this.domain = builder.domain;
        this.domainRootsOnly = builder.domainRootsOnly;
        this.hops = builder.hops;
        this.key = builder.key;
        this.label = builder.label;
        this.limit = builder.limit;
        this.matchMode = builder.matchMode;
        this.maxEdges = builder.maxEdges;
        this.maxNodes = builder.maxNodes;
        this.maxTaskRoots = builder.maxTaskRoots;
        this.operation = builder.operation;
        this.page = builder.page;
        this.query = builder.query;
        this.relationType = builder.relationType;
        this.scope = builder.scope;
        this.size = builder.size;
        this.skeleton = builder.skeleton;
        this.sourceKey = builder.sourceKey;
        this.targetKey = builder.targetKey;
        this.taskRoots = builder.taskRoots;
        this.usageFilter = builder.usageFilter;
        this.view = builder.view;
        this.zone = builder.zone;
        this.zoneMode = builder.zoneMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryDataAnalysisGraphRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return datasourceId
     */
    public String getDatasourceId() {
        return this.datasourceId;
    }

    /**
     * @return datasourceName
     */
    public String getDatasourceName() {
        return this.datasourceName;
    }

    /**
     * @return datasourceType
     */
    public String getDatasourceType() {
        return this.datasourceType;
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return domainRootsOnly
     */
    public Boolean getDomainRootsOnly() {
        return this.domainRootsOnly;
    }

    /**
     * @return hops
     */
    public Integer getHops() {
        return this.hops;
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return label
     */
    public String getLabel() {
        return this.label;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return matchMode
     */
    public String getMatchMode() {
        return this.matchMode;
    }

    /**
     * @return maxEdges
     */
    public Integer getMaxEdges() {
        return this.maxEdges;
    }

    /**
     * @return maxNodes
     */
    public Integer getMaxNodes() {
        return this.maxNodes;
    }

    /**
     * @return maxTaskRoots
     */
    public Integer getMaxTaskRoots() {
        return this.maxTaskRoots;
    }

    /**
     * @return operation
     */
    public String getOperation() {
        return this.operation;
    }

    /**
     * @return page
     */
    public Integer getPage() {
        return this.page;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return relationType
     */
    public String getRelationType() {
        return this.relationType;
    }

    /**
     * @return scope
     */
    public java.util.List<String> getScope() {
        return this.scope;
    }

    /**
     * @return size
     */
    public Integer getSize() {
        return this.size;
    }

    /**
     * @return skeleton
     */
    public Boolean getSkeleton() {
        return this.skeleton;
    }

    /**
     * @return sourceKey
     */
    public String getSourceKey() {
        return this.sourceKey;
    }

    /**
     * @return targetKey
     */
    public String getTargetKey() {
        return this.targetKey;
    }

    /**
     * @return taskRoots
     */
    public Boolean getTaskRoots() {
        return this.taskRoots;
    }

    /**
     * @return usageFilter
     */
    public Boolean getUsageFilter() {
        return this.usageFilter;
    }

    /**
     * @return view
     */
    public String getView() {
        return this.view;
    }

    /**
     * @return zone
     */
    public String getZone() {
        return this.zone;
    }

    /**
     * @return zoneMode
     */
    public String getZoneMode() {
        return this.zoneMode;
    }

    public static final class Builder extends Request.Builder<QueryDataAnalysisGraphRequest, Builder> {
        private String datasourceId; 
        private String datasourceName; 
        private String datasourceType; 
        private String direction; 
        private String domain; 
        private Boolean domainRootsOnly; 
        private Integer hops; 
        private String key; 
        private String label; 
        private Integer limit; 
        private String matchMode; 
        private Integer maxEdges; 
        private Integer maxNodes; 
        private Integer maxTaskRoots; 
        private String operation; 
        private Integer page; 
        private String query; 
        private String relationType; 
        private java.util.List<String> scope; 
        private Integer size; 
        private Boolean skeleton; 
        private String sourceKey; 
        private String targetKey; 
        private Boolean taskRoots; 
        private Boolean usageFilter; 
        private String view; 
        private String zone; 
        private String zoneMode; 

        private Builder() {
            super();
        } 

        private Builder(QueryDataAnalysisGraphRequest request) {
            super(request);
            this.datasourceId = request.datasourceId;
            this.datasourceName = request.datasourceName;
            this.datasourceType = request.datasourceType;
            this.direction = request.direction;
            this.domain = request.domain;
            this.domainRootsOnly = request.domainRootsOnly;
            this.hops = request.hops;
            this.key = request.key;
            this.label = request.label;
            this.limit = request.limit;
            this.matchMode = request.matchMode;
            this.maxEdges = request.maxEdges;
            this.maxNodes = request.maxNodes;
            this.maxTaskRoots = request.maxTaskRoots;
            this.operation = request.operation;
            this.page = request.page;
            this.query = request.query;
            this.relationType = request.relationType;
            this.scope = request.scope;
            this.size = request.size;
            this.skeleton = request.skeleton;
            this.sourceKey = request.sourceKey;
            this.targetKey = request.targetKey;
            this.taskRoots = request.taskRoots;
            this.usageFilter = request.usageFilter;
            this.view = request.view;
            this.zone = request.zone;
            this.zoneMode = request.zoneMode;
        } 

        /**
         * <p>The data source ID. The value must be 1 to 256 characters in length. This parameter is required for full graph queries. For incremental operations, only the global and datasources operations support this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>ds-01J5ZKQ8M7N2P4R6</p>
         */
        public Builder datasourceId(String datasourceId) {
            this.putBodyParameter("datasourceId", datasourceId);
            this.datasourceId = datasourceId;
            return this;
        }

        /**
         * <p>The data source name filter. The value can be up to 500 characters in length. This parameter is used for the datasources operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales data source</p>
         */
        public Builder datasourceName(String datasourceName) {
            this.putBodyParameter("datasourceName", datasourceName);
            this.datasourceName = datasourceName;
            return this;
        }

        /**
         * <p>The data source type filter. The value can be up to 128 characters in length. This parameter is used for the datasources operation.</p>
         * 
         * <strong>example:</strong>
         * <p>maxcompute</p>
         */
        public Builder datasourceType(String datasourceType) {
            this.putBodyParameter("datasourceType", datasourceType);
            this.datasourceType = datasourceType;
            return this;
        }

        /**
         * <p>The expansion direction. Valid values: in (inbound edge), out (outbound edge, default value), up (upward), and down (downward). This parameter is used for the expandLayer operation.</p>
         * 
         * <strong>example:</strong>
         * <p>out</p>
         */
        public Builder direction(String direction) {
            this.putBodyParameter("direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The business domain name. The value can be up to 500 characters in length. This parameter is required for the domain operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales domain</p>
         */
        public Builder domain(String domain) {
            this.putBodyParameter("domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>Specifies whether to return only the root nodes of the business domain. Valid values: true and false. The default value for full graph queries is false.</p>
         */
        public Builder domainRootsOnly(Boolean domainRootsOnly) {
            this.putBodyParameter("domainRootsOnly", domainRootsOnly);
            this.domainRootsOnly = domainRootsOnly;
            return this;
        }

        /**
         * <p>The number of hops for subgraph expansion. Valid values: 1 to 3. Default value: 1. This parameter is used for the searchSubgraph operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder hops(Integer hops) {
            this.putBodyParameter("hops", hops);
            this.hops = hops;
            return this;
        }

        /**
         * <p>The node key. The value can be up to 2,000 characters in length. This parameter is required for the node, crossGraph, expandNode, and expandLayer operations.</p>
         * 
         * <strong>example:</strong>
         * <p>metadata/odps_project/sales_orders</p>
         */
        public Builder key(String key) {
            this.putBodyParameter("key", key);
            this.key = key;
            return this;
        }

        /**
         * <p>The node label filter. The value must be 1 to 128 characters in length. This parameter is used for the expandNode operation.</p>
         * 
         * <strong>example:</strong>
         * <p>table</p>
         */
        public Builder label(String label) {
            this.putBodyParameter("label", label);
            this.label = label;
            return this;
        }

        /**
         * <p>The maximum number of entries to return. Valid values: 1 to 2000. The limit varies by operation: the maximum value for the search operation is 100 (default value: 100), the maximum value for the searchSubgraph operation is 200 (default value: 100), the maximum value for the crossGraph operation is 500 (default value: 500), and the default value for the expandNode and expandLayer operations is 500.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder limit(Integer limit) {
            this.putBodyParameter("limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * <p>The match mode. Valid values: exact (exact match, default value) and fuzzy (fuzzy match). This parameter is used for the searchSubgraph operation.</p>
         * 
         * <strong>example:</strong>
         * <p>exact</p>
         */
        public Builder matchMode(String matchMode) {
            this.putBodyParameter("matchMode", matchMode);
            this.matchMode = matchMode;
            return this;
        }

        /**
         * <p>The maximum number of edges to return. Valid values: 1 to 20000. The default value for full graph queries is 3000.</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        public Builder maxEdges(Integer maxEdges) {
            this.putBodyParameter("maxEdges", maxEdges);
            this.maxEdges = maxEdges;
            return this;
        }

        /**
         * <p>The maximum number of nodes to return. Valid values: 1 to 50000. The default value for full graph queries is 800. For the domain operation, the maximum value is 2000, and the default value is 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>800</p>
         */
        public Builder maxNodes(Integer maxNodes) {
            this.putBodyParameter("maxNodes", maxNodes);
            this.maxNodes = maxNodes;
            return this;
        }

        /**
         * <p>The maximum number of task root nodes. Valid values: 0 to 200. Default value: 40.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        public Builder maxTaskRoots(Integer maxTaskRoots) {
            this.putBodyParameter("maxTaskRoots", maxTaskRoots);
            this.maxTaskRoots = maxTaskRoots;
            return this;
        }

        /**
         * <p>The type of the incremental graph operation. Valid values: global (global graph), domain (business domain graph), expandNode (expand node), expandLayer (expand by layer), search (search node), searchSubgraph (search subgraph), node (node details), crossGraph (cross-graph association), edge (edge details), schema (graph schema), domains (business domain list), and datasources (data source directory). If this parameter is not specified, the request is processed as a full graph query.</p>
         * 
         * <strong>example:</strong>
         * <p>search</p>
         */
        public Builder operation(String operation) {
            this.putBodyParameter("operation", operation);
            this.operation = operation;
            return this;
        }

        /**
         * <p>The page number. Valid values: 1 to 10000. Default value: 1. This parameter is used for the datasources operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Integer page) {
            this.putBodyParameter("page", page);
            this.page = page;
            return this;
        }

        /**
         * <p>The search keyword. The value can be up to 500 characters in length. This parameter is required for the search and searchSubgraph operations.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales order</p>
         */
        public Builder query(String query) {
            this.putBodyParameter("query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The relationship type. The value can be up to 128 characters in length. It must start with a letter and can contain letters, digits, and underscores. This parameter is required for the edge operation.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCES</p>
         */
        public Builder relationType(String relationType) {
            this.putBodyParameter("relationType", relationType);
            this.relationType = relationType;
            return this;
        }

        /**
         * <p>The search partition scope. Valid values: metadata (metadata), trace (trace), and knowledge (knowledge). You can specify up to three items. This parameter is used for the searchSubgraph operation. If this parameter is not specified, all partitions are used by default for the own view, and the metadata partition is used by default for the global view.</p>
         */
        public Builder scope(java.util.List<String> scope) {
            this.putBodyParameter("scope", scope);
            this.scope = scope;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 1000. Default value: 100. This parameter is used for the datasources operation.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder size(Integer size) {
            this.putBodyParameter("size", size);
            this.size = size;
            return this;
        }

        /**
         * <p>Specifies whether to return only the skeleton graph. Valid values: true and false. The default value for full graph queries is false.</p>
         */
        public Builder skeleton(Boolean skeleton) {
            this.putBodyParameter("skeleton", skeleton);
            this.skeleton = skeleton;
            return this;
        }

        /**
         * <p>The source node key of the edge. The value can be up to 2,000 characters in length. This parameter is required for the edge operation.</p>
         * 
         * <strong>example:</strong>
         * <p>metadata/odps_project/sales_orders</p>
         */
        public Builder sourceKey(String sourceKey) {
            this.putBodyParameter("sourceKey", sourceKey);
            this.sourceKey = sourceKey;
            return this;
        }

        /**
         * <p>The target node key of the edge. The value can be up to 2,000 characters in length. This parameter is required for the edge operation.</p>
         * 
         * <strong>example:</strong>
         * <p>metadata/odps_project/customers</p>
         */
        public Builder targetKey(String targetKey) {
            this.putBodyParameter("targetKey", targetKey);
            this.targetKey = targetKey;
            return this;
        }

        /**
         * <p>Specifies whether to return the task root nodes. Valid values: true and false. The default value for full graph queries is true.</p>
         */
        public Builder taskRoots(Boolean taskRoots) {
            this.putBodyParameter("taskRoots", taskRoots);
            this.taskRoots = taskRoots;
            return this;
        }

        /**
         * <p>Specifies whether to enable usage filtering. Valid values: true and false. This parameter is used for the global operation.</p>
         */
        public Builder usageFilter(Boolean usageFilter) {
            this.putBodyParameter("usageFilter", usageFilter);
            this.usageFilter = usageFilter;
            return this;
        }

        /**
         * <p>The visible scope of the graph. Valid values: global (global view, default value) and own (graph visible only to the current account).</p>
         * 
         * <strong>example:</strong>
         * <p>global</p>
         */
        public Builder view(String view) {
            this.putBodyParameter("view", view);
            this.view = view;
            return this;
        }

        /**
         * <p>The partition filter. Valid values: metadata (metadata), trace (trace), and knowledge (knowledge). This parameter is used for the expandNode operation.</p>
         * 
         * <strong>example:</strong>
         * <p>metadata</p>
         */
        public Builder zone(String zone) {
            this.putBodyParameter("zone", zone);
            this.zone = zone;
            return this;
        }

        /**
         * <p>The partition mode. Valid values: all (all partitions, default value), metadata (metadata), trace (trace), and knowledge (knowledge). This parameter is used for full graph queries and the global operation.</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        public Builder zoneMode(String zoneMode) {
            this.putBodyParameter("zoneMode", zoneMode);
            this.zoneMode = zoneMode;
            return this;
        }

        @Override
        public QueryDataAnalysisGraphRequest build() {
            return new QueryDataAnalysisGraphRequest(this);
        } 

    } 

}
