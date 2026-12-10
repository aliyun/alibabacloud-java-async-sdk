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
 * {@link ListProjectDrProgressResponseBody} extends {@link TeaModel}
 *
 * <p>ListProjectDrProgressResponseBody</p>
 */
public class ListProjectDrProgressResponseBody extends TeaModel {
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

    private ListProjectDrProgressResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListProjectDrProgressResponseBody create() {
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

        private Builder(ListProjectDrProgressResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The paging query results of the zone-disaster recovery transition progress for projects.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>NO_PERMISSION</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Access denied.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code in the response body. This parameter is empty if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListProjectDrProgressResponseBody build() {
            return new ListProjectDrProgressResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListProjectDrProgressResponseBody} extends {@link TeaModel}
     *
     * <p>ListProjectDrProgressResponseBody</p>
     */
    public static class DisasterRecoveriesProgress extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("drStatus")
        private String drStatus;

        @com.aliyun.core.annotation.NameInMap("progress")
        private Double progress;

        @com.aliyun.core.annotation.NameInMap("projectName")
        private String projectName;

        private DisasterRecoveriesProgress(Builder builder) {
            this.drStatus = builder.drStatus;
            this.progress = builder.progress;
            this.projectName = builder.projectName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DisasterRecoveriesProgress create() {
            return builder().build();
        }

        /**
         * @return drStatus
         */
        public String getDrStatus() {
            return this.drStatus;
        }

        /**
         * @return progress
         */
        public Double getProgress() {
            return this.progress;
        }

        /**
         * @return projectName
         */
        public String getProjectName() {
            return this.projectName;
        }

        public static final class Builder {
            private String drStatus; 
            private Double progress; 
            private String projectName; 

            private Builder() {
            } 

            private Builder(DisasterRecoveriesProgress model) {
                this.drStatus = model.drStatus;
                this.progress = model.progress;
                this.projectName = model.projectName;
            } 

            /**
             * <p>The storage disaster recovery status of the project. Valid values:</p>
             * <ul>
             * <li>preparing: enabling</li>
             * <li>inuse: enabled</li>
             * <li>shrinking: disabling</li>
             * <li>normal: restored to normal storage</li>
             * <li>failed: transition failed
             * If progress data is missing for a project in the list, the system returns preparing for the project and 0.0 for the progress.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>preparing</p>
             */
            public Builder drStatus(String drStatus) {
                this.drStatus = drStatus;
                return this;
            }

            /**
             * <p>The completion ratio of the current enabling or disabling operation. Valid values: 0.0 to 1.0. For example, 0.75 indicates that the current operation is 75% complete. The system returns 1.0 if the transition is successful, and 0.0 if the transition fails. The system also returns 1.0 if no objects are involved in the statistics during the transition. You must check the status together with drStatus.</p>
             * 
             * <strong>example:</strong>
             * <p>0.75</p>
             */
            public Builder progress(Double progress) {
                this.progress = progress;
                return this;
            }

            /**
             * <p>The name of the project that corresponds to the progress record.</p>
             * 
             * <strong>example:</strong>
             * <p>demo_sales_prod</p>
             */
            public Builder projectName(String projectName) {
                this.projectName = projectName;
                return this;
            }

            public DisasterRecoveriesProgress build() {
                return new DisasterRecoveriesProgress(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListProjectDrProgressResponseBody} extends {@link TeaModel}
     *
     * <p>ListProjectDrProgressResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("disasterRecoveriesProgress")
        private java.util.List<DisasterRecoveriesProgress> disasterRecoveriesProgress;

        @com.aliyun.core.annotation.NameInMap("pageNumber")
        private Long pageNumber;

        @com.aliyun.core.annotation.NameInMap("pageSize")
        private Long pageSize;

        @com.aliyun.core.annotation.NameInMap("totalCount")
        private Long totalCount;

        private Data(Builder builder) {
            this.disasterRecoveriesProgress = builder.disasterRecoveriesProgress;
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
         * @return disasterRecoveriesProgress
         */
        public java.util.List<DisasterRecoveriesProgress> getDisasterRecoveriesProgress() {
            return this.disasterRecoveriesProgress;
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
            private java.util.List<DisasterRecoveriesProgress> disasterRecoveriesProgress; 
            private Long pageNumber; 
            private Long pageSize; 
            private Long totalCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.disasterRecoveriesProgress = model.disasterRecoveriesProgress;
                this.pageNumber = model.pageNumber;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The list of project progress entries on the current page. If an empty list is returned, the pagination fields are omitted in the response.</p>
             */
            public Builder disasterRecoveriesProgress(java.util.List<DisasterRecoveriesProgress> disasterRecoveriesProgress) {
                this.disasterRecoveriesProgress = disasterRecoveriesProgress;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNumber(Long pageNumber) {
                this.pageNumber = pageNumber;
                return this;
            }

            /**
             * <p>The actual number of entries returned per page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Long pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of disaster recovery registration records that meet the filter conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>12</p>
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
