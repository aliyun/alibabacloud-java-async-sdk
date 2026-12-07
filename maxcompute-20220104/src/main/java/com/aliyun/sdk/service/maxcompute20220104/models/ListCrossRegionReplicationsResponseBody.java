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
 * {@link ListCrossRegionReplicationsResponseBody} extends {@link TeaModel}
 *
 * <p>ListCrossRegionReplicationsResponseBody</p>
 */
public class ListCrossRegionReplicationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListCrossRegionReplicationsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCrossRegionReplicationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListCrossRegionReplicationsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The paging query results, which include the list of replication tasks on the current page and the paging information.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_PERMISSION</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Access denied.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can provide this value for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListCrossRegionReplicationsResponseBody build() {
            return new ListCrossRegionReplicationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCrossRegionReplicationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossRegionReplicationsResponseBody</p>
     */
    public static class CrossRegionReplications extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("backupRegion")
        private String backupRegion;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("lastBackupTime")
        private String lastBackupTime;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("repFlowDataSize")
        private Long repFlowDataSize;

        @com.aliyun.core.annotation.NameInMap("replicatedDataSize")
        private Long replicatedDataSize;

        @com.aliyun.core.annotation.NameInMap("totalDataSize")
        private Long totalDataSize;

        @com.aliyun.core.annotation.NameInMap("totalRepDataSize")
        private Long totalRepDataSize;

        private CrossRegionReplications(Builder builder) {
            this.backupRegion = builder.backupRegion;
            this.createTime = builder.createTime;
            this.id = builder.id;
            this.lastBackupTime = builder.lastBackupTime;
            this.projectName = builder.projectName;
            this.region = builder.region;
            this.repFlowDataSize = builder.repFlowDataSize;
            this.replicatedDataSize = builder.replicatedDataSize;
            this.totalDataSize = builder.totalDataSize;
            this.totalRepDataSize = builder.totalRepDataSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CrossRegionReplications create() {
            return builder().build();
        }

        /**
         * @return backupRegion
         */
        public String getBackupRegion() {
            return this.backupRegion;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastBackupTime
         */
        public String getLastBackupTime() {
            return this.lastBackupTime;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return repFlowDataSize
         */
        public Long getRepFlowDataSize() {
            return this.repFlowDataSize;
        }

        /**
         * @return replicatedDataSize
         */
        public Long getReplicatedDataSize() {
            return this.replicatedDataSize;
        }

        /**
         * @return totalDataSize
         */
        public Long getTotalDataSize() {
            return this.totalDataSize;
        }

        /**
         * @return totalRepDataSize
         */
        public Long getTotalRepDataSize() {
            return this.totalRepDataSize;
        }

        public static final class Builder {
            private String backupRegion; 
            private String createTime; 
            private Long id; 
            private String lastBackupTime; 
            private String projectName; 
            private String region; 
            private Long repFlowDataSize; 
            private Long replicatedDataSize; 
            private Long totalDataSize; 
            private Long totalRepDataSize; 

            private Builder() {
            } 

            private Builder(CrossRegionReplications model) {
                this.backupRegion = model.backupRegion;
                this.createTime = model.createTime;
                this.id = model.id;
                this.lastBackupTime = model.lastBackupTime;
                this.projectName = model.projectName;
                this.region = model.region;
                this.repFlowDataSize = model.repFlowDataSize;
                this.replicatedDataSize = model.replicatedDataSize;
                this.totalDataSize = model.totalDataSize;
                this.totalRepDataSize = model.totalRepDataSize;
            } 

            /**
             * <p>The ID of the backup region for the replication task.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder backupRegion(String backupRegion) {
                this.backupRegion = backupRegion;
                return this;
            }

            /**
             * <p>The creation time of the replication task. The time is displayed in UTC+8 in the yyyy-MM-dd HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01 09:30:00</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The ID of the cross-region replication task.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time of the most recent backup security snapshot. The time is displayed in UTC+8 in the yyyy-MM-dd HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-03 16:20:00</p>
             */
            public Builder lastBackupTime(String lastBackupTime) {
                this.lastBackupTime = lastBackupTime;
                return this;
            }

            /**
             * <p>The name of the MaxCompute project that serves as the replication source.</p>
             * 
             * <strong>example:</strong>
             * <p>example_project</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            /**
             * <p>The ID of the region where the source project resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The cross-region replication transfer volume of the task on the current day.</p>
             * 
             * <strong>example:</strong>
             * <p>131072</p>
             */
            public Builder repFlowDataSize(Long repFlowDataSize) {
                this.repFlowDataSize = repFlowDataSize;
                return this;
            }

            /**
             * <p>The amount of data replicated in the backup region.</p>
             * 
             * <strong>example:</strong>
             * <p>524288</p>
             */
            public Builder replicatedDataSize(Long replicatedDataSize) {
                this.replicatedDataSize = replicatedDataSize;
                return this;
            }

            /**
             * <p>The total amount of data in the source project.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576</p>
             */
            public Builder totalDataSize(Long totalDataSize) {
                this.totalDataSize = totalDataSize;
                return this;
            }

            /**
             * <p>The estimated cumulative cross-region replication traffic. Currently, this value is the amount of data replicated in the backup region.</p>
             * 
             * <strong>example:</strong>
             * <p>524288</p>
             */
            public Builder totalRepDataSize(Long totalRepDataSize) {
                this.totalRepDataSize = totalRepDataSize;
                return this;
            }

            public CrossRegionReplications build() {
                return new CrossRegionReplications(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCrossRegionReplicationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListCrossRegionReplicationsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("crossRegionReplications")
        private java.util.List<CrossRegionReplications> crossRegionReplications;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.crossRegionReplications = builder.crossRegionReplications;
            this.pageNumber = builder.pageNumber;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return crossRegionReplications
         */
        public java.util.List<CrossRegionReplications> getCrossRegionReplications() {
            return this.crossRegionReplications;
        }

        /**
         * @return pageNumber
         */
        public Long getPageNumber() {
            return this.pageNumber;
        }

        /**
         * @return pageSize
         */
        public Long getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private java.util.List<CrossRegionReplications> crossRegionReplications; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.crossRegionReplications = model.crossRegionReplications;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of cross-region replication tasks on the current page. An empty list is returned if no matching tasks are found on the current page.</p>
             */
            public Builder crossRegionReplications(java.util.List<CrossRegionReplications> crossRegionReplications) {
                this.crossRegionReplications = crossRegionReplications;
                return this;
            }

            /**
             * <p>The page number used for the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The actual maximum number of entries per page used for the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of tasks that meet the filter conditions across all pages.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
