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
 * {@link ListManagedCollectorRuntimeVersionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListManagedCollectorRuntimeVersionsResponseBody</p>
 */
public class ListManagedCollectorRuntimeVersionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListManagedCollectorRuntimeVersionsResponseBody(Builder builder) {
        this.items = builder.items;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListManagedCollectorRuntimeVersionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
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

    public static final class Builder {
        private java.util.List<Items> items; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListManagedCollectorRuntimeVersionsResponseBody model) {
            this.items = model.items;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The query results on the current page. To query the next page, use the nextToken value returned in the response.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The actual page size used. If this parameter is omitted or set to 0, the default value 20 is used. The maximum value is 100.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. An empty value indicates that no more pages are available.</p>
         * 
         * <strong>example:</strong>
         * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDowLjE2NS4w</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to locate the request on the server and troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListManagedCollectorRuntimeVersionsResponseBody build() {
            return new ListManagedCollectorRuntimeVersionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListManagedCollectorRuntimeVersionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListManagedCollectorRuntimeVersionsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("collectorVersion")
        private String collectorVersion;

        @com.aliyun.core.annotation.NameInMap("components")
        private java.util.List<String> components;

        @com.aliyun.core.annotation.NameInMap("exampleYaml")
        private String exampleYaml;

        @com.aliyun.core.annotation.NameInMap("recommended")
        private Boolean recommended;

        private Items(Builder builder) {
            this.collectorVersion = builder.collectorVersion;
            this.components = builder.components;
            this.exampleYaml = builder.exampleYaml;
            this.recommended = builder.recommended;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return collectorVersion
         */
        public String getCollectorVersion() {
            return this.collectorVersion;
        }

        /**
         * @return components
         */
        public java.util.List<String> getComponents() {
            return this.components;
        }

        /**
         * @return exampleYaml
         */
        public String getExampleYaml() {
            return this.exampleYaml;
        }

        /**
         * @return recommended
         */
        public Boolean getRecommended() {
            return this.recommended;
        }

        public static final class Builder {
            private String collectorVersion; 
            private java.util.List<String> components; 
            private String exampleYaml; 
            private Boolean recommended; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.collectorVersion = model.collectorVersion;
                this.components = model.components;
                this.exampleYaml = model.exampleYaml;
                this.recommended = model.recommended;
            } 

            /**
             * <p>The open-source version number of the Collector. The available values are returned by the ListManagedCollectorRuntimeVersions operation in the current region. When you switch versions, you must also submit a complete configYaml that matches the target version.</p>
             * 
             * <strong>example:</strong>
             * <p>0.165.0</p>
             */
            public Builder collectorVersion(String collectorVersion) {
                this.collectorVersion = collectorVersion;
                return this;
            }

            /**
             * <p>The list of component names supported by the current Collector version.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;otlp&quot;]</p>
             */
            public Builder components(java.util.List<String> components) {
                this.components = components;
                return this;
            }

            /**
             * <p>The initial native YAML example for this version. Before you create an instance, adjust the example based on the actual receiving protocol and data processing requirements, and submit it as configYaml.</p>
             * 
             * <strong>example:</strong>
             * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
             */
            public Builder exampleYaml(String exampleYaml) {
                this.exampleYaml = exampleYaml;
                return this;
            }

            /**
             * <p>Specifies whether the Collector version is recommended in the current region. A value of true indicates that the version is recommended. A value of false indicates that the version is available but not recommended.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder recommended(Boolean recommended) {
                this.recommended = recommended;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
