// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListEndpointConnectorsResponseBody} extends {@link TeaModel}
 *
 * <p>ListEndpointConnectorsResponseBody</p>
 */
public class ListEndpointConnectorsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("endpointConnectors")
    private java.util.List<EndpointConnectors> endpointConnectors;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListEndpointConnectorsResponseBody(Builder builder) {
        this.endpointConnectors = builder.endpointConnectors;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEndpointConnectorsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endpointConnectors
     */
    public java.util.List<EndpointConnectors> getEndpointConnectors() {
        return this.endpointConnectors;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<EndpointConnectors> endpointConnectors; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListEndpointConnectorsResponseBody model) {
            this.endpointConnectors = model.endpointConnectors;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of endpoint connectors returned in the current query.</p>
         */
        public Builder endpointConnectors(java.util.List<EndpointConnectors> endpointConnectors) {
            this.endpointConnectors = endpointConnectors;
            return this;
        }

        /**
         * <p>The maximum number of items returned per page during paging in the current paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token used to retrieve the next page of results. The value is a string. To retrieve the next page, pass the nextToken returned in the current response to the next request.</p>
         * 
         * <strong>example:</strong>
         * <p>c2FtcGxlLXBhZ2UtMw==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>7D21C4A9-6BE3-4E50-92D8-157AC6B034FE</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of endpoint connectors that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListEndpointConnectorsResponseBody build() {
            return new ListEndpointConnectorsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEndpointConnectorsResponseBody} extends {@link TeaModel}
     *
     * <p>ListEndpointConnectorsResponseBody</p>
     */
    public static class EndpointConnectors extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alias")
        private String alias;

        @com.aliyun.core.annotation.NameInMap("connectorId")
        private String connectorId;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private Integer createdAt;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("endpoint")
        private String endpoint;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("properties")
        private java.util.Map<String, String> properties;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private Integer updatedAt;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private EndpointConnectors(Builder builder) {
            this.alias = builder.alias;
            this.connectorId = builder.connectorId;
            this.createdAt = builder.createdAt;
            this.description = builder.description;
            this.endpoint = builder.endpoint;
            this.name = builder.name;
            this.properties = builder.properties;
            this.type = builder.type;
            this.updatedAt = builder.updatedAt;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EndpointConnectors create() {
            return builder().build();
        }

        /**
         * @return alias
         */
        public String getAlias() {
            return this.alias;
        }

        /**
         * @return connectorId
         */
        public String getConnectorId() {
            return this.connectorId;
        }

        /**
         * @return createdAt
         */
        public Integer getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return endpoint
         */
        public String getEndpoint() {
            return this.endpoint;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return properties
         */
        public java.util.Map<String, String> getProperties() {
            return this.properties;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return updatedAt
         */
        public Integer getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String alias; 
            private String connectorId; 
            private Integer createdAt; 
            private String description; 
            private String endpoint; 
            private String name; 
            private java.util.Map<String, String> properties; 
            private String type; 
            private Integer updatedAt; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(EndpointConnectors model) {
                this.alias = model.alias;
                this.connectorId = model.connectorId;
                this.createdAt = model.createdAt;
                this.description = model.description;
                this.endpoint = model.endpoint;
                this.name = model.name;
                this.properties = model.properties;
                this.type = model.type;
                this.updatedAt = model.updatedAt;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The display alias of the endpoint connector.</p>
             * 
             * <strong>example:</strong>
             * <p>Demo model</p>
             */
            public Builder alias(String alias) {
                this.alias = alias;
                return this;
            }

            /**
             * <p>The ID of the endpoint connector.</p>
             * 
             * <strong>example:</strong>
             * <p>connector-demo-001</p>
             */
            public Builder connectorId(String connectorId) {
                this.connectorId = connectorId;
                return this;
            }

            /**
             * <p>The time when the endpoint connector was created.</p>
             * 
             * <strong>example:</strong>
             * <p>1782816000</p>
             */
            public Builder createdAt(Integer createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The configuration description of the endpoint connector.</p>
             * 
             * <strong>example:</strong>
             * <p>Model service connector for demonstration</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The service endpoint URL configured for the endpoint connector.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://model.example.com">https://model.example.com</a></p>
             */
            public Builder endpoint(String endpoint) {
                this.endpoint = endpoint;
                return this;
            }

            /**
             * <p>The configuration name of the endpoint connector. The name is unique within the same workspace and connector type.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-model</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The extended configuration specific to the connector type. Each key represents a configuration item, and the value is a string. The actual properties depend on the connector configuration. The example shows the key-value structure of custom properties.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;model&quot;:&quot;demo-model&quot;}</p>
             */
            public Builder properties(java.util.Map<String, String> properties) {
                this.properties = properties;
                return this;
            }

            /**
             * <p>The connector type. Valid values: <code>model_service</code> (model service) and <code>agent_app</code> (agent application).</p>
             * 
             * <strong>example:</strong>
             * <p>model_service</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The time when the endpoint connector was updated.</p>
             * 
             * <strong>example:</strong>
             * <p>1782816600</p>
             */
            public Builder updatedAt(Integer updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The name of the workspace to which the endpoint connector belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-workspace</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public EndpointConnectors build() {
                return new EndpointConnectors(this);
            } 

        } 

    }
}
