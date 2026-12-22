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
 * {@link GetDoctorReportComponentSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>GetDoctorReportComponentSummaryResponseBody</p>
 */
public class GetDoctorReportComponentSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetDoctorReportComponentSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDoctorReportComponentSummaryResponseBody create() {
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetDoctorReportComponentSummaryResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The report content.</p>
         */
        public Builder data(Data data) {
            this.data = data;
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

        public GetDoctorReportComponentSummaryResponseBody build() {
            return new GetDoctorReportComponentSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDoctorReportComponentSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>GetDoctorReportComponentSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Score")
        private Integer score;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("Summary")
        private String summary;

        private Data(Builder builder) {
            this.score = builder.score;
            this.suggestion = builder.suggestion;
            this.summary = builder.summary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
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

            private Builder(Data model) {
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
             * <p>The compute health score is 88. The cluster is in a healthy state. Keep it up. 
             * Compute task scan
             * A total of 1,518 compute tasks in the cluster were scanned, including 209 unhealthy tasks, 596 subhealthy tasks, and 713 healthy tasks. 
             * Details:
             *        There are 1,518 Tez tasks with a weighted average score of 88. The memory usage accounts for 100.0% of the overall cluster, and the CPU usage accounts for 100.0% of the overall cluster. Among them, 209 tasks are unhealthy and 596 tasks are subhealthy.
             * You can click &quot;&quot;View Details&quot;&quot; in the task details list below to view specific issues and solutions. The &quot;&quot;Top 20 Low-Score Tasks by Memory Compute Time (GB*Sec)&quot;&quot; table is sorted by memory compute time. Since large tasks may have a greater impact on the overall cluster, prioritize them.
             * Low memory utilization
             * The overall memory utilization of the cluster is 47.8%, which is low. Compute resources are wasted. Prioritize optimizing the top tasks with high memory compute time and low memory utilization.
             * Among them, the average memory utilization of Tez jobs is 47.8%</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The report summary.</p>
             * 
             * <strong>example:</strong>
             * <p>[Compute Detection] The compute health score is 88. The health status is good. Keep up the good work.
             * Most tasks in the cluster remain healthy.
             * The cluster memory utilization is 47.8%, which is low</p>
             */
            public Builder summary(String summary) {
                this.summary = summary;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
