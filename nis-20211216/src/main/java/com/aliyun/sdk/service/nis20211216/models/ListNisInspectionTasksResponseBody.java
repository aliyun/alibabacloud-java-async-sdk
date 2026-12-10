// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link ListNisInspectionTasksResponseBody} extends {@link TeaModel}
 *
 * <p>ListNisInspectionTasksResponseBody</p>
 */
public class ListNisInspectionTasksResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InspectionTaskList")
    private java.util.List<InspectionTaskList> inspectionTaskList;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListNisInspectionTasksResponseBody(Builder builder) {
        this.inspectionTaskList = builder.inspectionTaskList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNisInspectionTasksResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inspectionTaskList
     */
    public java.util.List<InspectionTaskList> getInspectionTaskList() {
        return this.inspectionTaskList;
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
        private java.util.List<InspectionTaskList> inspectionTaskList; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListNisInspectionTasksResponseBody model) {
            this.inspectionTaskList = model.inspectionTaskList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of inspection tasks.</p>
         */
        public Builder inspectionTaskList(java.util.List<InspectionTaskList> inspectionTaskList) {
            this.inspectionTaskList = inspectionTaskList;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>Indicates whether a token for the next query is available. If NextToken is empty, no subsequent query is available. If NextToken returns a value, the value indicates the token used to start the next query.</p>
         * 
         * <strong>example:</strong>
         * <p>hKrS+MVXkuOgztXnvdml194Cz/lMNdmr+DEh0th6dVlNEo/F148UPCh2itDku7Qj</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A7F0D6EC-E19E-58AC-AC9F-08036763960F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of returned entries.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListNisInspectionTasksResponseBody build() {
            return new ListNisInspectionTasksResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListNisInspectionTasksResponseBody} extends {@link TeaModel}
     *
     * <p>ListNisInspectionTasksResponseBody</p>
     */
    public static class InspectionTaskList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("InspectionName")
        private String inspectionName;

        @com.aliyun.core.annotation.NameInMap("InspectionProject")
        private String inspectionProject;

        @com.aliyun.core.annotation.NameInMap("InspectionTaskId")
        private String inspectionTaskId;

        @com.aliyun.core.annotation.NameInMap("LastUpdateReportId")
        private String lastUpdateReportId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private InspectionTaskList(Builder builder) {
            this.createTime = builder.createTime;
            this.inspectionName = builder.inspectionName;
            this.inspectionProject = builder.inspectionProject;
            this.inspectionTaskId = builder.inspectionTaskId;
            this.lastUpdateReportId = builder.lastUpdateReportId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InspectionTaskList create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return inspectionName
         */
        public String getInspectionName() {
            return this.inspectionName;
        }

        /**
         * @return inspectionProject
         */
        public String getInspectionProject() {
            return this.inspectionProject;
        }

        /**
         * @return inspectionTaskId
         */
        public String getInspectionTaskId() {
            return this.inspectionTaskId;
        }

        /**
         * @return lastUpdateReportId
         */
        public String getLastUpdateReportId() {
            return this.lastUpdateReportId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String createTime; 
            private String inspectionName; 
            private String inspectionProject; 
            private String inspectionTaskId; 
            private String lastUpdateReportId; 
            private String status; 

            private Builder() {
            } 

            private Builder(InspectionTaskList model) {
                this.createTime = model.createTime;
                this.inspectionName = model.inspectionName;
                this.inspectionProject = model.inspectionProject;
                this.inspectionTaskId = model.inspectionTaskId;
                this.lastUpdateReportId = model.lastUpdateReportId;
                this.status = model.status;
            } 

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-06-18 00:14:46</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The name of the inspection task.</p>
             * 
             * <strong>example:</strong>
             * <p>NIS inspection</p>
             */
            public Builder inspectionName(String inspectionName) {
                this.inspectionName = inspectionName;
                return this;
            }

            /**
             * <p>The category of the inspection plan used by the inspection task. Valid values: basic and customized.</p>
             * 
             * <strong>example:</strong>
             * <p>basic</p>
             */
            public Builder inspectionProject(String inspectionProject) {
                this.inspectionProject = inspectionProject;
                return this;
            }

            /**
             * <p>The ID of the inspection task.</p>
             * 
             * <strong>example:</strong>
             * <p>ni-8svm******hzr7fh79</p>
             */
            public Builder inspectionTaskId(String inspectionTaskId) {
                this.inspectionTaskId = inspectionTaskId;
                return this;
            }

            /**
             * <p>The ID of the latest report.</p>
             * 
             * <strong>example:</strong>
             * <p>nir-b4c4c9******8a25e</p>
             */
            public Builder lastUpdateReportId(String lastUpdateReportId) {
                this.lastUpdateReportId = lastUpdateReportId;
                return this;
            }

            /**
             * <p>The running status of the task. Valid values:</p>
             * <ul>
             * <li><p>Creating: The task is being created.</p>
             * </li>
             * <li><p>Active: The task is enabled.</p>
             * </li>
             * <li><p>Running: The task is running.</p>
             * </li>
             * <li><p>Inactive: The task is disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public InspectionTaskList build() {
                return new InspectionTaskList(this);
            } 

        } 

    }
}
