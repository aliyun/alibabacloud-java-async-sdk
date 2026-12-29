// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.health20261215.models;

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
 * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
 *
 * <p>ListIncidentImpactResourcesResponseBody</p>
 */
public class ListIncidentImpactResourcesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListIncidentImpactResourcesResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIncidentImpactResourcesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Integer code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListIncidentImpactResourcesResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * Code.
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>分页的影响资源列表</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * Message.
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListIncidentImpactResourcesResponseBody build() {
            return new ListIncidentImpactResourcesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentImpactResourcesResponseBody</p>
     */
    public static class ApiPagination extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Limit")
        private Integer limit;

        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        private ApiPagination(Builder builder) {
            this.limit = builder.limit;
            this.page = builder.page;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApiPagination create() {
            return builder().build();
        }

        /**
         * @return limit
         */
        public Integer getLimit() {
            return this.limit;
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        public static final class Builder {
            private Integer limit; 
            private Integer page; 

            private Builder() {
            } 

            private Builder(ApiPagination model) {
                this.limit = model.limit;
                this.page = model.page;
            } 

            /**
             * Limit.
             */
            public Builder limit(Integer limit) {
                this.limit = limit;
                return this;
            }

            /**
             * Page.
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            public ApiPagination build() {
                return new ApiPagination(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentImpactResourcesResponseBody</p>
     */
    public static class ProductName extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("En")
        private String en;

        @com.aliyun.core.annotation.NameInMap("Zh")
        private String zh;

        private ProductName(Builder builder) {
            this.en = builder.en;
            this.zh = builder.zh;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProductName create() {
            return builder().build();
        }

        /**
         * @return en
         */
        public String getEn() {
            return this.en;
        }

        /**
         * @return zh
         */
        public String getZh() {
            return this.zh;
        }

        public static final class Builder {
            private String en; 
            private String zh; 

            private Builder() {
            } 

            private Builder(ProductName model) {
                this.en = model.en;
                this.zh = model.zh;
            } 

            /**
             * En.
             */
            public Builder en(String en) {
                this.en = en;
                return this;
            }

            /**
             * Zh.
             */
            public Builder zh(String zh) {
                this.zh = zh;
                return this;
            }

            public ProductName build() {
                return new ProductName(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentImpactResourcesResponseBody</p>
     */
    public static class Product extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("ProductName")
        private ProductName productName;

        private Product(Builder builder) {
            this.productCode = builder.productCode;
            this.productName = builder.productName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Product create() {
            return builder().build();
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        /**
         * @return productName
         */
        public ProductName getProductName() {
            return this.productName;
        }

        public static final class Builder {
            private String productCode; 
            private ProductName productName; 

            private Builder() {
            } 

            private Builder(Product model) {
                this.productCode = model.productCode;
                this.productName = model.productName;
            } 

            /**
             * ProductCode.
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * ProductName.
             */
            public Builder productName(ProductName productName) {
                this.productName = productName;
                return this;
            }

            public Product build() {
                return new Product(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentImpactResourcesResponseBody</p>
     */
    public static class RegionName extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("En")
        private String en;

        @com.aliyun.core.annotation.NameInMap("Zh")
        private String zh;

        private RegionName(Builder builder) {
            this.en = builder.en;
            this.zh = builder.zh;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RegionName create() {
            return builder().build();
        }

        /**
         * @return en
         */
        public String getEn() {
            return this.en;
        }

        /**
         * @return zh
         */
        public String getZh() {
            return this.zh;
        }

        public static final class Builder {
            private String en; 
            private String zh; 

            private Builder() {
            } 

            private Builder(RegionName model) {
                this.en = model.en;
                this.zh = model.zh;
            } 

            /**
             * En.
             */
            public Builder en(String en) {
                this.en = en;
                return this;
            }

            /**
             * Zh.
             */
            public Builder zh(String zh) {
                this.zh = zh;
                return this;
            }

            public RegionName build() {
                return new RegionName(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentImpactResourcesResponseBody</p>
     */
    public static class Region extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RegionCode")
        private String regionCode;

        @com.aliyun.core.annotation.NameInMap("RegionName")
        private RegionName regionName;

        private Region(Builder builder) {
            this.regionCode = builder.regionCode;
            this.regionName = builder.regionName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Region create() {
            return builder().build();
        }

        /**
         * @return regionCode
         */
        public String getRegionCode() {
            return this.regionCode;
        }

        /**
         * @return regionName
         */
        public RegionName getRegionName() {
            return this.regionName;
        }

        public static final class Builder {
            private String regionCode; 
            private RegionName regionName; 

            private Builder() {
            } 

            private Builder(Region model) {
                this.regionCode = model.regionCode;
                this.regionName = model.regionName;
            } 

            /**
             * RegionCode.
             */
            public Builder regionCode(String regionCode) {
                this.regionCode = regionCode;
                return this;
            }

            /**
             * RegionName.
             */
            public Builder regionName(RegionName regionName) {
                this.regionName = regionName;
                return this;
            }

            public Region build() {
                return new Region(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentImpactResourcesResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Product")
        private Product product;

        @com.aliyun.core.annotation.NameInMap("Region")
        private Region region;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        private DataData(Builder builder) {
            this.product = builder.product;
            this.region = builder.region;
            this.resourceId = builder.resourceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return product
         */
        public Product getProduct() {
            return this.product;
        }

        /**
         * @return region
         */
        public Region getRegion() {
            return this.region;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        public static final class Builder {
            private Product product; 
            private Region region; 
            private String resourceId; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.product = model.product;
                this.region = model.region;
                this.resourceId = model.resourceId;
            } 

            /**
             * Product.
             */
            public Builder product(Product product) {
                this.product = product;
                return this;
            }

            /**
             * Region.
             */
            public Builder region(Region region) {
                this.region = region;
                return this;
            }

            /**
             * ResourceId.
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListIncidentImpactResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>ListIncidentImpactResourcesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiPagination")
        private ApiPagination apiPagination;

        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<DataData> data;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        private Data(Builder builder) {
            this.apiPagination = builder.apiPagination;
            this.data = builder.data;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return apiPagination
         */
        public ApiPagination getApiPagination() {
            return this.apiPagination;
        }

        /**
         * @return data
         */
        public java.util.List<DataData> getData() {
            return this.data;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private ApiPagination apiPagination; 
            private java.util.List<DataData> data; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.apiPagination = model.apiPagination;
                this.data = model.data;
                this.total = model.total;
            } 

            /**
             * ApiPagination.
             */
            public Builder apiPagination(ApiPagination apiPagination) {
                this.apiPagination = apiPagination;
                return this;
            }

            /**
             * <p>分页的影响资源列表</p>
             */
            public Builder data(java.util.List<DataData> data) {
                this.data = data;
                return this;
            }

            /**
             * Total.
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
