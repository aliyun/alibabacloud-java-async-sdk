// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link ListDoctorReportsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDoctorReportsResponseBody</p>
 */
public class ListDoctorReportsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListDoctorReportsResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDoctorReportsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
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
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListDoctorReportsResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of reports.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of records returned in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token that indicates the position of the returned data.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C89568980</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records that meet the request conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListDoctorReportsResponseBody build() {
            return new ListDoctorReportsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDoctorReportsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorReportsResponseBody</p>
     */
    public static class SummaryReport extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Score")
        private Integer score;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Summary")
        private String summary;

        private SummaryReport(Builder builder) {
            this.score = builder.score;
            this.suggestion = builder.suggestion;
            this.summary = builder.summary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SummaryReport create() {
            return builder().build();
        }

        /**
         * @return score
         */
        public Integer getScore() {
            return this.score;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return summary
         */
        public String getSummary() {
            return this.summary;
        }

        public static final class Builder {
            private Integer score; 
            private String suggestion; 
            private String summary; 

            private Builder() {
            } 

            private Builder(SummaryReport model) {
                this.score = model.score;
                this.suggestion = model.suggestion;
                this.summary = model.summary;
            } 

            /**
             * <p>The score.</p>
             * 
             * <strong>example:</strong>
             * <p>88</p>
             */
            public Builder score(Integer score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The optimization suggestions.</p>
             * 
             * <strong>example:</strong>
             * <h3> The compute health score is 88. The cluster is in a healthy state. Keep it up. </h3><ul><li><strong>Compute task scan</strong><ul><li>A total of 1,518 compute tasks in the cluster were scanned, including <span style=\"\"color: #D93026; \"\">209 tasks in an unhealthy state</span>, <span style=\"\"color: #F1A600; \"\">596 tasks in a sub-healthy state</span>, and <span style=\"\"color: #1E8E3E; \"\">713 tasks in a healthy state</span>. </ul><ul>Details:<li>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;There are 1,518 Tez tasks with a weighted average score of 88. The memory usage accounts for 100.0% of the overall cluster, and the CPU usage accounts for 100.0% of the overall cluster. Among them, 209 tasks are in an unhealthy state and 596 tasks are in a sub-healthy state.</li></ul><ul>You can click \"\"View Details\"\" in the task details list below to view specific issues and solutions. The \"\"Top 20 Low-score Tasks by Memory Compute Time (GB*Sec)\"\" table is sorted by memory compute time. Because large tasks may have a greater impact on the overall cluster, prioritize them.</ul><li><strong><span style=\"\"color: #D93026; \"\">Low memory utilization</span></strong><ul><li>The overall memory utilization of the cluster is 47.8%, which is relatively low. This indicates a waste of compute resources. Prioritize optimizing the top tasks that have large memory compute time and low memory utilization.</ul><ul><li>Among them, the average memory utilization of Tez jobs is 47.8%. </ul></ul>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The summary of the report.</p>
             * 
             * <strong>example:</strong>
             * <h4> [Compute Detection] The compute health score is 88, which indicates good health. Keep up the good work. </h4><p style=\"\"text-indent:2em\"\">Most tasks in the cluster remain in a healthy state. </p><p style=\"\"text-indent:2em\"\">The memory utilization of the cluster is 47.8%, which is relatively low. </p>
             */
            public Builder summary(String summary) {
                this.summary = summary;
                return this;
            }

            public SummaryReport build() {
                return new SummaryReport(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListDoctorReportsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDoctorReportsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComponentTypes")
        private java.util.List<String> componentTypes;

        @com.aliyun.core.annotation.NameInMap("DateTime")
        private String dateTime;

        @com.aliyun.core.annotation.NameInMap("SummaryReport")
        private SummaryReport summaryReport;

        private Data(Builder builder) {
            this.componentTypes = builder.componentTypes;
            this.dateTime = builder.dateTime;
            this.summaryReport = builder.summaryReport;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return componentTypes
         */
        public java.util.List<String> getComponentTypes() {
            return this.componentTypes;
        }

        /**
         * @return dateTime
         */
        public String getDateTime() {
            return this.dateTime;
        }

        /**
         * @return summaryReport
         */
        public SummaryReport getSummaryReport() {
            return this.summaryReport;
        }

        public static final class Builder {
            private java.util.List<String> componentTypes; 
            private String dateTime; 
            private SummaryReport summaryReport; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.componentTypes = model.componentTypes;
                this.dateTime = model.dateTime;
                this.summaryReport = model.summaryReport;
            } 

            /**
             * <p>The list of component types.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;compute&quot;]</p>
             */
            public Builder componentTypes(java.util.List<String> componentTypes) {
                this.componentTypes = componentTypes;
                return this;
            }

            /**
             * <p>The date of the report. The format is YYYY-MM-DD.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-29</p>
             */
            public Builder dateTime(String dateTime) {
                this.dateTime = dateTime;
                return this;
            }

            /**
             * <p>The summary of the report.</p>
             */
            public Builder summaryReport(SummaryReport summaryReport) {
                this.summaryReport = summaryReport;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
