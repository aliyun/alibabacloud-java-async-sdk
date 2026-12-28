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
 * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeProductMetaResponseBody</p>
 */
public class DescribeProductMetaResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("productCodes")
    private java.util.List<ProductCodes> productCodes;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Long totalCount;

    private DescribeProductMetaResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.productCodes = builder.productCodes;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProductMetaResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return productCodes
     */
    public java.util.List<ProductCodes> getProductCodes() {
        return this.productCodes;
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
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private java.util.List<ProductCodes> productCodes; 
        private String requestId; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(DescribeProductMetaResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.productCodes = model.productCodes;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The actual maximum number of products per page used in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. If more results are available, you can pass this value as is to the nextToken parameter in the next request. Asterisks in the example indicate masked characters.</p>
         * 
         * <strong>example:</strong>
         * <p>0a1b************************************************************************c2d3</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The list of Alibaba Cloud service metadata on the current page. Each entry aggregates metrics, system events, and inspection metadata by product code.</p>
         */
        public Builder productCodes(java.util.List<ProductCodes> productCodes) {
            this.productCodes = productCodes;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>3A6C9D71-4E20-5A83-8C42-0B792D6EF314</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of Alibaba Cloud services that meet the filter conditions, counted by product.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeProductMetaResponseBody build() {
            return new DescribeProductMetaResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class Products extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("product")
        private String product;

        private Products(Builder builder) {
            this.description = builder.description;
            this.product = builder.product;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Products create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return product
         */
        public String getProduct() {
            return this.product;
        }

        public static final class Builder {
            private String description; 
            private String product; 

            private Builder() {
            } 

            private Builder(Products model) {
                this.description = model.description;
                this.product = model.product;
            } 

            /**
             * <p>The description of the system event product. The language is specified by aliyunLang.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service (ECS)</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The product identifier on the system event side.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS</p>
             */
            public Builder product(String product) {
                this.product = product;
                return this;
            }

            public Products build() {
                return new Products(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class EventMeta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("products")
        private java.util.List<Products> products;

        private EventMeta(Builder builder) {
            this.products = builder.products;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EventMeta create() {
            return builder().build();
        }

        /**
         * @return products
         */
        public java.util.List<Products> getProducts() {
            return this.products;
        }

        public static final class Builder {
            private java.util.List<Products> products; 

            private Builder() {
            } 

            private Builder(EventMeta model) {
                this.products = model.products;
            } 

            /**
             * <p>The list of system event products under the Alibaba Cloud service.</p>
             */
            public Builder products(java.util.List<Products> products) {
                this.products = products;
                return this;
            }

            public EventMeta build() {
                return new EventMeta(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class Namespaces extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("entityTypes")
        private java.util.List<String> entityTypes;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        @com.aliyun.core.annotation.NameInMap("productCode")
        private String productCode;

        private Namespaces(Builder builder) {
            this.category = builder.category;
            this.displayName = builder.displayName;
            this.entityTypes = builder.entityTypes;
            this.namespace = builder.namespace;
            this.productCode = builder.productCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Namespaces create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return entityTypes
         */
        public java.util.List<String> getEntityTypes() {
            return this.entityTypes;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        public static final class Builder {
            private String category; 
            private String displayName; 
            private java.util.List<String> entityTypes; 
            private String namespace; 
            private String productCode; 

            private Builder() {
            } 

            private Builder(Namespaces model) {
                this.category = model.category;
                this.displayName = model.displayName;
                this.entityTypes = model.entityTypes;
                this.namespace = model.namespace;
                this.productCode = model.productCode;
            } 

            /**
             * <p>The inspection category code corresponding to the inspection namespace entry.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The display name of the inspection namespace entry.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service (ECS)</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The list of entity type identifiers associated with the inspection entry.</p>
             */
            public Builder entityTypes(java.util.List<String> entityTypes) {
                this.entityTypes = entityTypes;
                return this;
            }

            /**
             * <p>The namespace identifier of the inspection entry.</p>
             * 
             * <strong>example:</strong>
             * <p>acs_ecs_dashboard</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            /**
             * <p>The code of the Alibaba Cloud service to which the inspection namespace belongs. For example, for Elastic Compute Service (ECS), ecs is an indicative value when this field is present. The current implementation may omit this field. Read the product code from the outer productCodes[].productCode instead.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            public Namespaces build() {
                return new Namespaces(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class InspectionMeta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("namespaces")
        private java.util.List<Namespaces> namespaces;

        private InspectionMeta(Builder builder) {
            this.namespaces = builder.namespaces;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InspectionMeta create() {
            return builder().build();
        }

        /**
         * @return namespaces
         */
        public java.util.List<Namespaces> getNamespaces() {
            return this.namespaces;
        }

        public static final class Builder {
            private java.util.List<Namespaces> namespaces; 

            private Builder() {
            } 

            private Builder(InspectionMeta model) {
                this.namespaces = model.namespaces;
            } 

            /**
             * <p>The list of inspection namespace entries under the Alibaba Cloud service.</p>
             */
            public Builder namespaces(java.util.List<Namespaces> namespaces) {
                this.namespaces = namespaces;
                return this;
            }

            public InspectionMeta build() {
                return new InspectionMeta(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class Categories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("entityTypes")
        private java.util.List<String> entityTypes;

        private Categories(Builder builder) {
            this.category = builder.category;
            this.description = builder.description;
            this.entityTypes = builder.entityTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Categories create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return entityTypes
         */
        public java.util.List<String> getEntityTypes() {
            return this.entityTypes;
        }

        public static final class Builder {
            private String category; 
            private String description; 
            private java.util.List<String> entityTypes; 

            private Builder() {
            } 

            private Builder(Categories model) {
                this.category = model.category;
                this.description = model.description;
                this.entityTypes = model.entityTypes;
            } 

            /**
             * <p>The product specification category code under the metric namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The description of the product specification category. The language is specified by aliyunLang.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service (ECS)</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The list of entity type identifiers associated with the metric category.</p>
             */
            public Builder entityTypes(java.util.List<String> entityTypes) {
                this.entityTypes = entityTypes;
                return this;
            }

            public Categories build() {
                return new Categories(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class MetricMetaNamespaces extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("categories")
        private java.util.List<Categories> categories;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("namespace")
        private String namespace;

        private MetricMetaNamespaces(Builder builder) {
            this.categories = builder.categories;
            this.description = builder.description;
            this.namespace = builder.namespace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetricMetaNamespaces create() {
            return builder().build();
        }

        /**
         * @return categories
         */
        public java.util.List<Categories> getCategories() {
            return this.categories;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return namespace
         */
        public String getNamespace() {
            return this.namespace;
        }

        public static final class Builder {
            private java.util.List<Categories> categories; 
            private String description; 
            private String namespace; 

            private Builder() {
            } 

            private Builder(MetricMetaNamespaces model) {
                this.categories = model.categories;
                this.description = model.description;
                this.namespace = model.namespace;
            } 

            /**
             * <p>The list of product specification categories under the metric namespace.</p>
             */
            public Builder categories(java.util.List<Categories> categories) {
                this.categories = categories;
                return this;
            }

            /**
             * <p>The description of the metric namespace. The language is specified by aliyunLang.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service (ECS)</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The identifier of the metric namespace for the Alibaba Cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>acs_ecs_dashboard</p>
             */
            public Builder namespace(String namespace) {
                this.namespace = namespace;
                return this;
            }

            public MetricMetaNamespaces build() {
                return new MetricMetaNamespaces(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class MetricMeta extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("namespaces")
        private java.util.List<MetricMetaNamespaces> namespaces;

        private MetricMeta(Builder builder) {
            this.namespaces = builder.namespaces;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MetricMeta create() {
            return builder().build();
        }

        /**
         * @return namespaces
         */
        public java.util.List<MetricMetaNamespaces> getNamespaces() {
            return this.namespaces;
        }

        public static final class Builder {
            private java.util.List<MetricMetaNamespaces> namespaces; 

            private Builder() {
            } 

            private Builder(MetricMeta model) {
                this.namespaces = model.namespaces;
            } 

            /**
             * <p>The list of metric namespaces for the Alibaba Cloud service.</p>
             */
            public Builder namespaces(java.util.List<MetricMetaNamespaces> namespaces) {
                this.namespaces = namespaces;
                return this;
            }

            public MetricMeta build() {
                return new MetricMeta(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeProductMetaResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProductMetaResponseBody</p>
     */
    public static class ProductCodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("eventMeta")
        private EventMeta eventMeta;

        @com.aliyun.core.annotation.NameInMap("inspectionMeta")
        private InspectionMeta inspectionMeta;

        @com.aliyun.core.annotation.NameInMap("metricMeta")
        private MetricMeta metricMeta;

        @com.aliyun.core.annotation.NameInMap("productCode")
        private String productCode;

        private ProductCodes(Builder builder) {
            this.eventMeta = builder.eventMeta;
            this.inspectionMeta = builder.inspectionMeta;
            this.metricMeta = builder.metricMeta;
            this.productCode = builder.productCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProductCodes create() {
            return builder().build();
        }

        /**
         * @return eventMeta
         */
        public EventMeta getEventMeta() {
            return this.eventMeta;
        }

        /**
         * @return inspectionMeta
         */
        public InspectionMeta getInspectionMeta() {
            return this.inspectionMeta;
        }

        /**
         * @return metricMeta
         */
        public MetricMeta getMetricMeta() {
            return this.metricMeta;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        public static final class Builder {
            private EventMeta eventMeta; 
            private InspectionMeta inspectionMeta; 
            private MetricMeta metricMeta; 
            private String productCode; 

            private Builder() {
            } 

            private Builder(ProductCodes model) {
                this.eventMeta = model.eventMeta;
                this.inspectionMeta = model.inspectionMeta;
                this.metricMeta = model.metricMeta;
                this.productCode = model.productCode;
            } 

            /**
             * <p>The system event metadata of the Alibaba Cloud service.</p>
             */
            public Builder eventMeta(EventMeta eventMeta) {
                this.eventMeta = eventMeta;
                return this;
            }

            /**
             * <p>The inspection metadata of the Alibaba Cloud service.</p>
             */
            public Builder inspectionMeta(InspectionMeta inspectionMeta) {
                this.inspectionMeta = inspectionMeta;
                return this;
            }

            /**
             * <p>The metric metadata of the Alibaba Cloud service, organized by metric namespace.</p>
             */
            public Builder metricMeta(MetricMeta metricMeta) {
                this.metricMeta = metricMeta;
                return this;
            }

            /**
             * <p>The product code of the Alibaba Cloud service for which metrics, system events, and inspection metadata are aggregated.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            public ProductCodes build() {
                return new ProductCodes(this);
            } 

        } 

    }
}
