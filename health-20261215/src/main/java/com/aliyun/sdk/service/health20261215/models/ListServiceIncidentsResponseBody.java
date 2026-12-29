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
 * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
 *
 * <p>ListServiceIncidentsResponseBody</p>
 */
public class ListServiceIncidentsResponseBody extends TeaModel {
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

    private ListServiceIncidentsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListServiceIncidentsResponseBody create() {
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

        private Builder(ListServiceIncidentsResponseBody model) {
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
         * <p>分页的服务异常事件列表</p>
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

        public ListServiceIncidentsResponseBody build() {
            return new ListServiceIncidentsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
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
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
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
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
     */
    public static class ImpactProducts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("ProductName")
        private ProductName productName;

        private ImpactProducts(Builder builder) {
            this.productCode = builder.productCode;
            this.productName = builder.productName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ImpactProducts create() {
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

            private Builder(ImpactProducts model) {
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

            public ImpactProducts build() {
                return new ImpactProducts(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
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
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
     */
    public static class ImpactRegions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RegionCode")
        private String regionCode;

        @com.aliyun.core.annotation.NameInMap("RegionName")
        private RegionName regionName;

        private ImpactRegions(Builder builder) {
            this.regionCode = builder.regionCode;
            this.regionName = builder.regionName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ImpactRegions create() {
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

            private Builder(ImpactRegions model) {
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

            public ImpactRegions build() {
                return new ImpactRegions(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
     */
    public static class Title extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("En")
        private String en;

        @com.aliyun.core.annotation.NameInMap("Zh")
        private String zh;

        private Title(Builder builder) {
            this.en = builder.en;
            this.zh = builder.zh;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Title create() {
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

            private Builder(Title model) {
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

            public Title build() {
                return new Title(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GmtCreateTimeStamp")
        private Long gmtCreateTimeStamp;

        @com.aliyun.core.annotation.NameInMap("ImpactProducts")
        private java.util.List<ImpactProducts> impactProducts;

        @com.aliyun.core.annotation.NameInMap("ImpactRegions")
        private java.util.List<ImpactRegions> impactRegions;

        @com.aliyun.core.annotation.NameInMap("LastUpdateTimeStamp")
        private Long lastUpdateTimeStamp;

        @com.aliyun.core.annotation.NameInMap("PhdType")
        private String phdType;

        @com.aliyun.core.annotation.NameInMap("StartTimeStamp")
        private Long startTimeStamp;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Title")
        private Title title;

        @com.aliyun.core.annotation.NameInMap("Vid")
        private String vid;

        private DataData(Builder builder) {
            this.gmtCreateTimeStamp = builder.gmtCreateTimeStamp;
            this.impactProducts = builder.impactProducts;
            this.impactRegions = builder.impactRegions;
            this.lastUpdateTimeStamp = builder.lastUpdateTimeStamp;
            this.phdType = builder.phdType;
            this.startTimeStamp = builder.startTimeStamp;
            this.status = builder.status;
            this.title = builder.title;
            this.vid = builder.vid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return gmtCreateTimeStamp
         */
        public Long getGmtCreateTimeStamp() {
            return this.gmtCreateTimeStamp;
        }

        /**
         * @return impactProducts
         */
        public java.util.List<ImpactProducts> getImpactProducts() {
            return this.impactProducts;
        }

        /**
         * @return impactRegions
         */
        public java.util.List<ImpactRegions> getImpactRegions() {
            return this.impactRegions;
        }

        /**
         * @return lastUpdateTimeStamp
         */
        public Long getLastUpdateTimeStamp() {
            return this.lastUpdateTimeStamp;
        }

        /**
         * @return phdType
         */
        public String getPhdType() {
            return this.phdType;
        }

        /**
         * @return startTimeStamp
         */
        public Long getStartTimeStamp() {
            return this.startTimeStamp;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return title
         */
        public Title getTitle() {
            return this.title;
        }

        /**
         * @return vid
         */
        public String getVid() {
            return this.vid;
        }

        public static final class Builder {
            private Long gmtCreateTimeStamp; 
            private java.util.List<ImpactProducts> impactProducts; 
            private java.util.List<ImpactRegions> impactRegions; 
            private Long lastUpdateTimeStamp; 
            private String phdType; 
            private Long startTimeStamp; 
            private Integer status; 
            private Title title; 
            private String vid; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.gmtCreateTimeStamp = model.gmtCreateTimeStamp;
                this.impactProducts = model.impactProducts;
                this.impactRegions = model.impactRegions;
                this.lastUpdateTimeStamp = model.lastUpdateTimeStamp;
                this.phdType = model.phdType;
                this.startTimeStamp = model.startTimeStamp;
                this.status = model.status;
                this.title = model.title;
                this.vid = model.vid;
            } 

            /**
             * GmtCreateTimeStamp.
             */
            public Builder gmtCreateTimeStamp(Long gmtCreateTimeStamp) {
                this.gmtCreateTimeStamp = gmtCreateTimeStamp;
                return this;
            }

            /**
             * ImpactProducts.
             */
            public Builder impactProducts(java.util.List<ImpactProducts> impactProducts) {
                this.impactProducts = impactProducts;
                return this;
            }

            /**
             * ImpactRegions.
             */
            public Builder impactRegions(java.util.List<ImpactRegions> impactRegions) {
                this.impactRegions = impactRegions;
                return this;
            }

            /**
             * LastUpdateTimeStamp.
             */
            public Builder lastUpdateTimeStamp(Long lastUpdateTimeStamp) {
                this.lastUpdateTimeStamp = lastUpdateTimeStamp;
                return this;
            }

            /**
             * <p>事件类型，service_failure为服务异常</p>
             */
            public Builder phdType(String phdType) {
                this.phdType = phdType;
                return this;
            }

            /**
             * StartTimeStamp.
             */
            public Builder startTimeStamp(Long startTimeStamp) {
                this.startTimeStamp = startTimeStamp;
                return this;
            }

            /**
             * <p>状态，1处理中，2已完成</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * Title.
             */
            public Builder title(Title title) {
                this.title = title;
                return this;
            }

            /**
             * <p>事件单号</p>
             */
            public Builder vid(String vid) {
                this.vid = vid;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListServiceIncidentsResponseBody} extends {@link TeaModel}
     *
     * <p>ListServiceIncidentsResponseBody</p>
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
             * <p>分页的服务异常事件列表</p>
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
