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
 * {@link GetJobSummaryByPreComputeResponseBody} extends {@link TeaModel}
 *
 * <p>GetJobSummaryByPreComputeResponseBody</p>
 */
public class GetJobSummaryByPreComputeResponseBody extends TeaModel {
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

    private GetJobSummaryByPreComputeResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobSummaryByPreComputeResponseBody create() {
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

        private Builder(GetJobSummaryByPreComputeResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * errorCode.
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * errorMsg.
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * httpCode.
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * requestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetJobSummaryByPreComputeResponseBody build() {
            return new GetJobSummaryByPreComputeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetJobSummaryByPreComputeResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobSummaryByPreComputeResponseBody</p>
     */
    public static class JobSummaryInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("endNum")
        private Integer endNum;

        @com.aliyun.core.annotation.NameInMap("runNum")
        private Integer runNum;

        @com.aliyun.core.annotation.NameInMap("submittedNum")
        private Integer submittedNum;

        @com.aliyun.core.annotation.NameInMap("time")
        private Long time;

        @com.aliyun.core.annotation.NameInMap("total")
        private Integer total;

        private JobSummaryInfoList(Builder builder) {
            this.endNum = builder.endNum;
            this.runNum = builder.runNum;
            this.submittedNum = builder.submittedNum;
            this.time = builder.time;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobSummaryInfoList create() {
            return builder().build();
        }

        /**
         * @return endNum
         */
        public Integer getEndNum() {
            return this.endNum;
        }

        /**
         * @return runNum
         */
        public Integer getRunNum() {
            return this.runNum;
        }

        /**
         * @return submittedNum
         */
        public Integer getSubmittedNum() {
            return this.submittedNum;
        }

        /**
         * @return time
         */
        public Long getTime() {
            return this.time;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Integer endNum; 
            private Integer runNum; 
            private Integer submittedNum; 
            private Long time; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(JobSummaryInfoList model) {
                this.endNum = model.endNum;
                this.runNum = model.runNum;
                this.submittedNum = model.submittedNum;
                this.time = model.time;
                this.total = model.total;
            } 

            /**
             * endNum.
             */
            public Builder endNum(Integer endNum) {
                this.endNum = endNum;
                return this;
            }

            /**
             * runNum.
             */
            public Builder runNum(Integer runNum) {
                this.runNum = runNum;
                return this;
            }

            /**
             * submittedNum.
             */
            public Builder submittedNum(Integer submittedNum) {
                this.submittedNum = submittedNum;
                return this;
            }

            /**
             * time.
             */
            public Builder time(Long time) {
                this.time = time;
                return this;
            }

            /**
             * total.
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public JobSummaryInfoList build() {
                return new JobSummaryInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobSummaryByPreComputeResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobSummaryByPreComputeResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("jobSummaryInfoList")
        private java.util.List<JobSummaryInfoList> jobSummaryInfoList;

        private Data(Builder builder) {
            this.jobSummaryInfoList = builder.jobSummaryInfoList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return jobSummaryInfoList
         */
        public java.util.List<JobSummaryInfoList> getJobSummaryInfoList() {
            return this.jobSummaryInfoList;
        }

        public static final class Builder {
            private java.util.List<JobSummaryInfoList> jobSummaryInfoList; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.jobSummaryInfoList = model.jobSummaryInfoList;
            } 

            /**
             * jobSummaryInfoList.
             */
            public Builder jobSummaryInfoList(java.util.List<JobSummaryInfoList> jobSummaryInfoList) {
                this.jobSummaryInfoList = jobSummaryInfoList;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
