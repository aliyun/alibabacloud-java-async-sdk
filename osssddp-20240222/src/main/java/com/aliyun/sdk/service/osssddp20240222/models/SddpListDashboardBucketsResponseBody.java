// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpListDashboardBucketsResponseBody} extends {@link TeaModel}
 *
 * <p>SddpListDashboardBucketsResponseBody</p>
 */
public class SddpListDashboardBucketsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SyncStatus")
    private String syncStatus;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private SddpListDashboardBucketsResponseBody(Builder builder) {
        this.currentPage = builder.currentPage;
        this.items = builder.items;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.syncStatus = builder.syncStatus;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpListDashboardBucketsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return syncStatus
     */
    public String getSyncStatus() {
        return this.syncStatus;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer currentPage; 
        private java.util.List<Items> items; 
        private Integer pageSize; 
        private String requestId; 
        private String syncStatus; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(SddpListDashboardBucketsResponseBody model) {
            this.currentPage = model.currentPage;
            this.items = model.items;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.syncStatus = model.syncStatus;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The current page number returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The recognition statistics for each bucket on the current page.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The number of records per page used for the current pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the asynchronous query. Processing indicates that the query is in progress, and Completed indicates that the results are ready.</p>
         * 
         * <strong>example:</strong>
         * <p>Completed</p>
         */
        public Builder syncStatus(String syncStatus) {
            this.syncStatus = syncStatus;
            return this;
        }

        /**
         * <p>The total number of records that meet the current query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public SddpListDashboardBucketsResponseBody build() {
            return new SddpListDashboardBucketsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SddpListDashboardBucketsResponseBody} extends {@link TeaModel}
     *
     * <p>SddpListDashboardBucketsResponseBody</p>
     */
    public static class ModelTags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ModelTags(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelTags create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Long id; 
            private String name; 

            private Builder() {
            } 

            private Builder(ModelTags model) {
                this.id = model.id;
                this.name = model.name;
            } 

            /**
             * <p>The model tag ID.</p>
             * 
             * <strong>example:</strong>
             * <p>101</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The model tag name. Available only when the name is included in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>Sensitive data</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ModelTags build() {
                return new ModelTags(this);
            } 

        } 

    }
    /**
     * 
     * {@link SddpListDashboardBucketsResponseBody} extends {@link TeaModel}
     *
     * <p>SddpListDashboardBucketsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CountDetails")
        private String countDetails;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastFinishTime")
        private Long lastFinishTime;

        @com.aliyun.core.annotation.NameInMap("ModelTags")
        private java.util.List<ModelTags> modelTags;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RegionName")
        private String regionName;

        @com.aliyun.core.annotation.NameInMap("RiskLevelId")
        private Long riskLevelId;

        @com.aliyun.core.annotation.NameInMap("SensitiveCount")
        private Long sensitiveCount;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private Long templateId;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        private Items(Builder builder) {
            this.countDetails = builder.countDetails;
            this.id = builder.id;
            this.lastFinishTime = builder.lastFinishTime;
            this.modelTags = builder.modelTags;
            this.name = builder.name;
            this.productCode = builder.productCode;
            this.regionId = builder.regionId;
            this.regionName = builder.regionName;
            this.riskLevelId = builder.riskLevelId;
            this.sensitiveCount = builder.sensitiveCount;
            this.templateId = builder.templateId;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return countDetails
         */
        public String getCountDetails() {
            return this.countDetails;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastFinishTime
         */
        public Long getLastFinishTime() {
            return this.lastFinishTime;
        }

        /**
         * @return modelTags
         */
        public java.util.List<ModelTags> getModelTags() {
            return this.modelTags;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return regionName
         */
        public String getRegionName() {
            return this.regionName;
        }

        /**
         * @return riskLevelId
         */
        public Long getRiskLevelId() {
            return this.riskLevelId;
        }

        /**
         * @return sensitiveCount
         */
        public Long getSensitiveCount() {
            return this.sensitiveCount;
        }

        /**
         * @return templateId
         */
        public Long getTemplateId() {
            return this.templateId;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private String countDetails; 
            private String id; 
            private Long lastFinishTime; 
            private java.util.List<ModelTags> modelTags; 
            private String name; 
            private String productCode; 
            private String regionId; 
            private String regionName; 
            private Long riskLevelId; 
            private Long sensitiveCount; 
            private Long templateId; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.countDetails = model.countDetails;
                this.id = model.id;
                this.lastFinishTime = model.lastFinishTime;
                this.modelTags = model.modelTags;
                this.name = model.name;
                this.productCode = model.productCode;
                this.regionId = model.regionId;
                this.regionName = model.regionName;
                this.riskLevelId = model.riskLevelId;
                this.sensitiveCount = model.sensitiveCount;
                this.templateId = model.templateId;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of objects at each risk level, corresponding to S0 to S10 in sequence, separated by commas (,).</p>
             * 
             * <strong>example:</strong>
             * <p>22,0,8,0,0,0,0,0,0,0,0</p>
             */
            public Builder countDetails(String countDetails) {
                this.countDetails = countDetails;
                return this;
            }

            /**
             * <p>The bucket identifier, which is the same as the Name.</p>
             * 
             * <strong>example:</strong>
             * <p>example-archive</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The latest scan time among the recognized objects in the bucket, in the format of a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1797552000000</p>
             */
            public Builder lastFinishTime(Long lastFinishTime) {
                this.lastFinishTime = lastFinishTime;
                return this;
            }

            /**
             * <p>The list of model tags matched in the latest recognition results of the bucket.</p>
             */
            public Builder modelTags(java.util.List<ModelTags> modelTags) {
                this.modelTags = modelTags;
                return this;
            }

            /**
             * <p>The bucket name.</p>
             * 
             * <strong>example:</strong>
             * <p>example-archive</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The asset type code. OSS is returned for OSS buckets.</p>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The ID of the OSS region.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The name of the OSS region.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Hangzhou)</p>
             */
            public Builder regionName(String regionName) {
                this.regionName = regionName;
                return this;
            }

            /**
             * <p>The highest risk level of the recognized objects in the bucket. The risk level ID. ID <code>1</code> corresponds to <code>S0</code>, and IDs <code>2</code> to <code>11</code> correspond to <code>S1</code> to <code>S10</code> in sequence. A larger number indicates a higher risk level.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder riskLevelId(Long riskLevelId) {
                this.riskLevelId = riskLevelId;
                return this;
            }

            /**
             * <p>The number of objects in the bucket that match at least one piece of sensitive data.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder sensitiveCount(Long sensitiveCount) {
                this.sensitiveCount = sensitiveCount;
                return this;
            }

            /**
             * <p>The ID of the recognition template used by OSS.</p>
             * 
             * <strong>example:</strong>
             * <p>99</p>
             */
            public Builder templateId(Long templateId) {
                this.templateId = templateId;
                return this;
            }

            /**
             * <p>The number of objects included in the recognition result statistics for the bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
