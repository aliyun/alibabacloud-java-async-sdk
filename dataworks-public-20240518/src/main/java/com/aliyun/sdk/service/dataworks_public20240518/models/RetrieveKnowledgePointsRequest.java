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
 * {@link RetrieveKnowledgePointsRequest} extends {@link RequestModel}
 *
 * <p>RetrieveKnowledgePointsRequest</p>
 */
public class RetrieveKnowledgePointsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FocusObjects")
    private java.util.List<FocusObjects> focusObjects;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseIds")
    private java.util.List<String> knowledgeBaseIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("KnowledgePointTypes")
    private java.util.List<String> knowledgePointTypes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 50, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Query")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 4096)
    private String query;

    private RetrieveKnowledgePointsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.focusObjects = builder.focusObjects;
        this.knowledgeBaseIds = builder.knowledgeBaseIds;
        this.knowledgePointTypes = builder.knowledgePointTypes;
        this.maxResults = builder.maxResults;
        this.query = builder.query;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RetrieveKnowledgePointsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return focusObjects
     */
    public java.util.List<FocusObjects> getFocusObjects() {
        return this.focusObjects;
    }

    /**
     * @return knowledgeBaseIds
     */
    public java.util.List<String> getKnowledgeBaseIds() {
        return this.knowledgeBaseIds;
    }

    /**
     * @return knowledgePointTypes
     */
    public java.util.List<String> getKnowledgePointTypes() {
        return this.knowledgePointTypes;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    public static final class Builder extends Request.Builder<RetrieveKnowledgePointsRequest, Builder> {
        private String regionId; 
        private java.util.List<FocusObjects> focusObjects; 
        private java.util.List<String> knowledgeBaseIds; 
        private java.util.List<String> knowledgePointTypes; 
        private Integer maxResults; 
        private String query; 

        private Builder() {
            super();
        } 

        private Builder(RetrieveKnowledgePointsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.focusObjects = request.focusObjects;
            this.knowledgeBaseIds = request.knowledgeBaseIds;
            this.knowledgePointTypes = request.knowledgePointTypes;
            this.maxResults = request.maxResults;
            this.query = request.query;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The graph objects to focus the search on. You can specify up to 2 unique objects. The objects must be within the current authorized search scope and do not expand permissions.</p>
         */
        public Builder focusObjects(java.util.List<FocusObjects> focusObjects) {
            String focusObjectsShrink = shrink(focusObjects, "FocusObjects", "json");
            this.putBodyParameter("FocusObjects", focusObjectsShrink);
            this.focusObjects = focusObjects;
            return this;
        }

        /**
         * <p>The list of knowledge base IDs to search. Specify 1 to 50 unique IDs. If omitted, the service discovers knowledge bases that the caller is authorized to access. If specified, the service checks access to each knowledge base. The entire request fails if the caller lacks access to any of them.</p>
         */
        public Builder knowledgeBaseIds(java.util.List<String> knowledgeBaseIds) {
            String knowledgeBaseIdsShrink = shrink(knowledgeBaseIds, "KnowledgeBaseIds", "json");
            this.putBodyParameter("KnowledgeBaseIds", knowledgeBaseIdsShrink);
            this.knowledgeBaseIds = knowledgeBaseIds;
            return this;
        }

        /**
         * <p>The types of knowledge points to include in the search. Specify 1 to 3 distinct types: <code>GRAPH</code> (knowledge graph), <code>WIKI</code> (wiki page), or <code>KNOWLEDGE_CONTENT</code> (knowledge content). If omitted, no type filter is applied. If you specify <code>FocusObjects</code>, the list must include <code>GRAPH</code>. The service returns results for a selected type only if it finds relevant matches of that type.</p>
         */
        public Builder knowledgePointTypes(java.util.List<String> knowledgePointTypes) {
            String knowledgePointTypesShrink = shrink(knowledgePointTypes, "KnowledgePointTypes", "json");
            this.putBodyParameter("KnowledgePointTypes", knowledgePointTypesShrink);
            this.knowledgePointTypes = knowledgePointTypes;
            return this;
        }

        /**
         * <p>The maximum number of hits across all knowledge bases combined. Default value: 10. Valid values: 1 to 50. This is not a quota per knowledge base, nor is it a page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putBodyParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The natural language question. After trimming leading and trailing whitespace, the question must be non-empty and contain no more than 256 Unicode code points.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>How is sales revenue calculated, and which tables does it come from?</p>
         */
        public Builder query(String query) {
            this.putBodyParameter("Query", query);
            this.query = query;
            return this;
        }

        @Override
        public RetrieveKnowledgePointsRequest build() {
            return new RetrieveKnowledgePointsRequest(this);
        } 

    } 

    /**
     * 
     * {@link RetrieveKnowledgePointsRequest} extends {@link TeaModel}
     *
     * <p>RetrieveKnowledgePointsRequest</p>
     */
    public static class FocusObjects extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String knowledgeBaseId;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private FocusObjects(Builder builder) {
            this.id = builder.id;
            this.knowledgeBaseId = builder.knowledgeBaseId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FocusObjects create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return knowledgeBaseId
         */
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String id; 
            private String knowledgeBaseId; 
            private String type; 

            private Builder() {
            } 

            private Builder(FocusObjects model) {
                this.id = model.id;
                this.knowledgeBaseId = model.knowledgeBaseId;
                this.type = model.type;
            } 

            /**
             * <p>The ID used to locate the knowledge point. Copy it exactly as shown in the search results and use it with the associated <code>KnowledgeBaseId</code> and <code>Type</code>. Do not parse or convert it.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>node-sales</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the knowledge base that contains the knowledge point. Use it with <code>Type</code> and <code>Id</code> to locate the knowledge point.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>12345678-1234-4234-8234-123456789abc</p>
             */
            public Builder knowledgeBaseId(String knowledgeBaseId) {
                this.knowledgeBaseId = knowledgeBaseId;
                return this;
            }

            /**
             * <p>The category used to read the knowledge point. Use <code>GRAPH</code> for current focus objects and graph nodes.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>GRAPH</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public FocusObjects build() {
                return new FocusObjects(this);
            } 

        } 

    }
}
