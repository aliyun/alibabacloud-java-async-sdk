// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListCspmAiReportHistoryResponseBody} extends {@link TeaModel}
 *
 * <p>ListCspmAiReportHistoryResponseBody</p>
 */
public class ListCspmAiReportHistoryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("List")
    private java.util.List<List> list;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListCspmAiReportHistoryResponseBody(Builder builder) {
        this.list = builder.list;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCspmAiReportHistoryResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return list
     */
    public java.util.List<List> getList() {
        return this.list;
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
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<List> list; 
        private Integer maxResults; 
        private String nextToken; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListCspmAiReportHistoryResponseBody model) {
            this.list = model.list;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of historical task records for AI-generated reports.</p>
         */
        public Builder list(java.util.List<List> list) {
            this.list = list;
            return this;
        }

        /**
         * <p>The maximum number of entries per page for token-based pagination. This is a reserved field. The current implementation does not return this field, and it is always empty.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for fetching the next page. This is a reserved field. The current implementation does not return this field, and it is always empty. Use PageInfo for pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The pagination information.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>E67A3BDF-934E-17FA-81EB-4A562465714B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListCspmAiReportHistoryResponseBody build() {
            return new ListCspmAiReportHistoryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListCspmAiReportHistoryResponseBody} extends {@link TeaModel}
     *
     * <p>ListCspmAiReportHistoryResponseBody</p>
     */
    public static class CheckScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("StandardIds")
        private java.util.List<Long> standardIds;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private CheckScope(Builder builder) {
            this.standardIds = builder.standardIds;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CheckScope create() {
            return builder().build();
        }

        /**
         * @return standardIds
         */
        public java.util.List<Long> getStandardIds() {
            return this.standardIds;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private java.util.List<Long> standardIds; 
            private String type; 

            private Builder() {
            } 

            private Builder(CheckScope model) {
                this.standardIds = model.standardIds;
                this.type = model.type;
            } 

            /**
             * <p>The secondary category of the check scope: the list of standard IDs. These values are obtained from the standard IDs returned by ListCheckStandard and represent a snapshot of the check scope when the report was submitted.</p>
             */
            public Builder standardIds(java.util.List<Long> standardIds) {
                this.standardIds = standardIds;
                return this;
            }

            /**
             * <p>The primary category of the check scope, which is the check item standard type. This value is obtained from the standard Type returned by ListCheckStandard and is driven by configuration. Valid values in the code: AISPM (AI security posture), IDENTITY_PERMISSION (identity and permissions), RISK (risk), and COMPLIANCE (compliance).</p>
             * 
             * <strong>example:</strong>
             * <p>IDENTITY_PERMISSION</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public CheckScope build() {
                return new CheckScope(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCspmAiReportHistoryResponseBody} extends {@link TeaModel}
     *
     * <p>ListCspmAiReportHistoryResponseBody</p>
     */
    public static class List extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CheckScope")
        private java.util.List<CheckScope> checkScope;

        @com.aliyun.core.annotation.NameInMap("DownloadUrl")
        private String downloadUrl;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("FailReason")
        private String failReason;

        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ReportId")
        private String reportId;

        @com.aliyun.core.annotation.NameInMap("ReportName")
        private String reportName;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private Long startTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TaskType")
        private Integer taskType;

        @com.aliyun.core.annotation.NameInMap("Vendors")
        private java.util.List<String> vendors;

        private List(Builder builder) {
            this.checkScope = builder.checkScope;
            this.downloadUrl = builder.downloadUrl;
            this.endTime = builder.endTime;
            this.failReason = builder.failReason;
            this.mode = builder.mode;
            this.reportId = builder.reportId;
            this.reportName = builder.reportName;
            this.startTime = builder.startTime;
            this.status = builder.status;
            this.taskType = builder.taskType;
            this.vendors = builder.vendors;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static List create() {
            return builder().build();
        }

        /**
         * @return checkScope
         */
        public java.util.List<CheckScope> getCheckScope() {
            return this.checkScope;
        }

        /**
         * @return downloadUrl
         */
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return failReason
         */
        public String getFailReason() {
            return this.failReason;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return reportId
         */
        public String getReportId() {
            return this.reportId;
        }

        /**
         * @return reportName
         */
        public String getReportName() {
            return this.reportName;
        }

        /**
         * @return startTime
         */
        public Long getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return taskType
         */
        public Integer getTaskType() {
            return this.taskType;
        }

        /**
         * @return vendors
         */
        public java.util.List<String> getVendors() {
            return this.vendors;
        }

        public static final class Builder {
            private java.util.List<CheckScope> checkScope; 
            private String downloadUrl; 
            private Long endTime; 
            private String failReason; 
            private String mode; 
            private String reportId; 
            private String reportName; 
            private Long startTime; 
            private String status; 
            private Integer taskType; 
            private java.util.List<String> vendors; 

            private Builder() {
            } 

            private Builder(List model) {
                this.checkScope = model.checkScope;
                this.downloadUrl = model.downloadUrl;
                this.endTime = model.endTime;
                this.failReason = model.failReason;
                this.mode = model.mode;
                this.reportId = model.reportId;
                this.reportName = model.reportName;
                this.startTime = model.startTime;
                this.status = model.status;
                this.taskType = model.taskType;
                this.vendors = model.vendors;
            } 

            /**
             * <p>The check scope.</p>
             */
            public Builder checkScope(java.util.List<CheckScope> checkScope) {
                this.checkScope = checkScope;
                return this;
            }

            /**
             * <p>The download URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-report/example.pdf">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-report/example.pdf</a></p>
             */
            public Builder downloadUrl(String downloadUrl) {
                this.downloadUrl = downloadUrl;
                return this;
            }

            /**
             * <p>The end time of the report data, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1779178400000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The reason for the failure.</p>
             * 
             * <strong>example:</strong>
             * <p>GenerateEmail timeout</p>
             */
            public Builder failReason(String failReason) {
                this.failReason = failReason;
                return this;
            }

            /**
             * <p>The generation mode.</p>
             * 
             * <strong>example:</strong>
             * <p>HISTORY_DATA</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The ID of the report.</p>
             * 
             * <strong>example:</strong>
             * <p>e25d171bf21a487b819a96d607641e36</p>
             */
            public Builder reportId(String reportId) {
                this.reportId = reportId;
                return this;
            }

            /**
             * <p>The name of the report.</p>
             * 
             * <strong>example:</strong>
             * <p>CSPM AI-generated report</p>
             */
            public Builder reportName(String reportName) {
                this.reportName = reportName;
                return this;
            }

            /**
             * <p>The start time of the report data, in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1778573600000</p>
             */
            public Builder startTime(Long startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The status of the report.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The task type. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: Manual, initiated by an API operation.</li>
             * <li><strong>2</strong>: Automatic, triggered by a scheduled task.
             * If the historical data is empty, 1 is returned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder taskType(Integer taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The list of cloud providers covered by the report. This is a snapshot of the provider filter when the report was submitted. Valid values are the same as those of the Vendor request parameter, such as ALIYUN, AWS, and AZURE.</p>
             */
            public Builder vendors(java.util.List<String> vendors) {
                this.vendors = vendors;
                return this;
            }

            public List build() {
                return new List(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListCspmAiReportHistoryResponseBody} extends {@link TeaModel}
     *
     * <p>ListCspmAiReportHistoryResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer count; 
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The actual number of entries returned on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The number of entries displayed per page. This value is the effective value of the PageSize parameter in the echo request.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of reports that meet the filter conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>30</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
}
