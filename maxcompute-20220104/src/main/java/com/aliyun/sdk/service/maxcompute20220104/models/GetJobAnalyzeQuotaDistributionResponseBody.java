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
 * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
 *
 * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
 */
public class GetJobAnalyzeQuotaDistributionResponseBody extends TeaModel {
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

    private GetJobAnalyzeQuotaDistributionResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobAnalyzeQuotaDistributionResponseBody create() {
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

        private Builder(GetJobAnalyzeQuotaDistributionResponseBody model) {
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

        public GetJobAnalyzeQuotaDistributionResponseBody build() {
            return new GetJobAnalyzeQuotaDistributionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
     */
    public static class CurrentJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private Integer cu;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("percent")
        private Double percent;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        private CurrentJob(Builder builder) {
            this.cu = builder.cu;
            this.instanceId = builder.instanceId;
            this.percent = builder.percent;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CurrentJob create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public Integer getCu() {
            return this.cu;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return percent
         */
        public Double getPercent() {
            return this.percent;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private Integer cu; 
            private String instanceId; 
            private Double percent; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(CurrentJob model) {
                this.cu = model.cu;
                this.instanceId = model.instanceId;
                this.percent = model.percent;
                this.priority = model.priority;
            } 

            /**
             * cu.
             */
            public Builder cu(Integer cu) {
                this.cu = cu;
                return this;
            }

            /**
             * instanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * percent.
             */
            public Builder percent(Double percent) {
                this.percent = percent;
                return this;
            }

            /**
             * priority.
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public CurrentJob build() {
                return new CurrentJob(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
     */
    public static class Distribution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private Integer cu;

        @com.aliyun.core.annotation.NameInMap("jobCount")
        private Integer jobCount;

        @com.aliyun.core.annotation.NameInMap("percent")
        private Double percent;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        private Distribution(Builder builder) {
            this.cu = builder.cu;
            this.jobCount = builder.jobCount;
            this.percent = builder.percent;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Distribution create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public Integer getCu() {
            return this.cu;
        }

        /**
         * @return jobCount
         */
        public Integer getJobCount() {
            return this.jobCount;
        }

        /**
         * @return percent
         */
        public Double getPercent() {
            return this.percent;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private Integer cu; 
            private Integer jobCount; 
            private Double percent; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(Distribution model) {
                this.cu = model.cu;
                this.jobCount = model.jobCount;
                this.percent = model.percent;
                this.priority = model.priority;
            } 

            /**
             * cu.
             */
            public Builder cu(Integer cu) {
                this.cu = cu;
                return this;
            }

            /**
             * jobCount.
             */
            public Builder jobCount(Integer jobCount) {
                this.jobCount = jobCount;
                return this;
            }

            /**
             * percent.
             */
            public Builder percent(Double percent) {
                this.percent = percent;
                return this;
            }

            /**
             * priority.
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public Distribution build() {
                return new Distribution(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
     */
    public static class Running extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("currentJob")
        private CurrentJob currentJob;

        @com.aliyun.core.annotation.NameInMap("distribution")
        private java.util.List<Distribution> distribution;

        @com.aliyun.core.annotation.NameInMap("totalCu")
        private Integer totalCu;

        @com.aliyun.core.annotation.NameInMap("totalJobCount")
        private Integer totalJobCount;

        private Running(Builder builder) {
            this.currentJob = builder.currentJob;
            this.distribution = builder.distribution;
            this.totalCu = builder.totalCu;
            this.totalJobCount = builder.totalJobCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Running create() {
            return builder().build();
        }

        /**
         * @return currentJob
         */
        public CurrentJob getCurrentJob() {
            return this.currentJob;
        }

        /**
         * @return distribution
         */
        public java.util.List<Distribution> getDistribution() {
            return this.distribution;
        }

        /**
         * @return totalCu
         */
        public Integer getTotalCu() {
            return this.totalCu;
        }

        /**
         * @return totalJobCount
         */
        public Integer getTotalJobCount() {
            return this.totalJobCount;
        }

        public static final class Builder {
            private CurrentJob currentJob; 
            private java.util.List<Distribution> distribution; 
            private Integer totalCu; 
            private Integer totalJobCount; 

            private Builder() {
            } 

            private Builder(Running model) {
                this.currentJob = model.currentJob;
                this.distribution = model.distribution;
                this.totalCu = model.totalCu;
                this.totalJobCount = model.totalJobCount;
            } 

            /**
             * currentJob.
             */
            public Builder currentJob(CurrentJob currentJob) {
                this.currentJob = currentJob;
                return this;
            }

            /**
             * distribution.
             */
            public Builder distribution(java.util.List<Distribution> distribution) {
                this.distribution = distribution;
                return this;
            }

            /**
             * totalCu.
             */
            public Builder totalCu(Integer totalCu) {
                this.totalCu = totalCu;
                return this;
            }

            /**
             * totalJobCount.
             */
            public Builder totalJobCount(Integer totalJobCount) {
                this.totalJobCount = totalJobCount;
                return this;
            }

            public Running build() {
                return new Running(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
     */
    public static class WaitingCurrentJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private Integer cu;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("percent")
        private Double percent;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        private WaitingCurrentJob(Builder builder) {
            this.cu = builder.cu;
            this.instanceId = builder.instanceId;
            this.percent = builder.percent;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WaitingCurrentJob create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public Integer getCu() {
            return this.cu;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return percent
         */
        public Double getPercent() {
            return this.percent;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private Integer cu; 
            private String instanceId; 
            private Double percent; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(WaitingCurrentJob model) {
                this.cu = model.cu;
                this.instanceId = model.instanceId;
                this.percent = model.percent;
                this.priority = model.priority;
            } 

            /**
             * cu.
             */
            public Builder cu(Integer cu) {
                this.cu = cu;
                return this;
            }

            /**
             * instanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * percent.
             */
            public Builder percent(Double percent) {
                this.percent = percent;
                return this;
            }

            /**
             * priority.
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public WaitingCurrentJob build() {
                return new WaitingCurrentJob(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
     */
    public static class WaitingDistribution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private Integer cu;

        @com.aliyun.core.annotation.NameInMap("jobCount")
        private Integer jobCount;

        @com.aliyun.core.annotation.NameInMap("percent")
        private Double percent;

        @com.aliyun.core.annotation.NameInMap("priority")
        private Integer priority;

        private WaitingDistribution(Builder builder) {
            this.cu = builder.cu;
            this.jobCount = builder.jobCount;
            this.percent = builder.percent;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WaitingDistribution create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public Integer getCu() {
            return this.cu;
        }

        /**
         * @return jobCount
         */
        public Integer getJobCount() {
            return this.jobCount;
        }

        /**
         * @return percent
         */
        public Double getPercent() {
            return this.percent;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private Integer cu; 
            private Integer jobCount; 
            private Double percent; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(WaitingDistribution model) {
                this.cu = model.cu;
                this.jobCount = model.jobCount;
                this.percent = model.percent;
                this.priority = model.priority;
            } 

            /**
             * cu.
             */
            public Builder cu(Integer cu) {
                this.cu = cu;
                return this;
            }

            /**
             * jobCount.
             */
            public Builder jobCount(Integer jobCount) {
                this.jobCount = jobCount;
                return this;
            }

            /**
             * percent.
             */
            public Builder percent(Double percent) {
                this.percent = percent;
                return this;
            }

            /**
             * priority.
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public WaitingDistribution build() {
                return new WaitingDistribution(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
     */
    public static class Waiting extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("currentJob")
        private WaitingCurrentJob currentJob;

        @com.aliyun.core.annotation.NameInMap("distribution")
        private java.util.List<WaitingDistribution> distribution;

        @com.aliyun.core.annotation.NameInMap("totalCu")
        private Integer totalCu;

        @com.aliyun.core.annotation.NameInMap("totalJobCount")
        private Integer totalJobCount;

        private Waiting(Builder builder) {
            this.currentJob = builder.currentJob;
            this.distribution = builder.distribution;
            this.totalCu = builder.totalCu;
            this.totalJobCount = builder.totalJobCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Waiting create() {
            return builder().build();
        }

        /**
         * @return currentJob
         */
        public WaitingCurrentJob getCurrentJob() {
            return this.currentJob;
        }

        /**
         * @return distribution
         */
        public java.util.List<WaitingDistribution> getDistribution() {
            return this.distribution;
        }

        /**
         * @return totalCu
         */
        public Integer getTotalCu() {
            return this.totalCu;
        }

        /**
         * @return totalJobCount
         */
        public Integer getTotalJobCount() {
            return this.totalJobCount;
        }

        public static final class Builder {
            private WaitingCurrentJob currentJob; 
            private java.util.List<WaitingDistribution> distribution; 
            private Integer totalCu; 
            private Integer totalJobCount; 

            private Builder() {
            } 

            private Builder(Waiting model) {
                this.currentJob = model.currentJob;
                this.distribution = model.distribution;
                this.totalCu = model.totalCu;
                this.totalJobCount = model.totalJobCount;
            } 

            /**
             * currentJob.
             */
            public Builder currentJob(WaitingCurrentJob currentJob) {
                this.currentJob = currentJob;
                return this;
            }

            /**
             * distribution.
             */
            public Builder distribution(java.util.List<WaitingDistribution> distribution) {
                this.distribution = distribution;
                return this;
            }

            /**
             * totalCu.
             */
            public Builder totalCu(Integer totalCu) {
                this.totalCu = totalCu;
                return this;
            }

            /**
             * totalJobCount.
             */
            public Builder totalJobCount(Integer totalJobCount) {
                this.totalJobCount = totalJobCount;
                return this;
            }

            public Waiting build() {
                return new Waiting(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobAnalyzeQuotaDistributionResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobAnalyzeQuotaDistributionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("currentTime")
        private Long currentTime;

        @com.aliyun.core.annotation.NameInMap("quotaNickname")
        private String quotaNickname;

        @com.aliyun.core.annotation.NameInMap("running")
        private Running running;

        @com.aliyun.core.annotation.NameInMap("waiting")
        private Waiting waiting;

        private Data(Builder builder) {
            this.currentTime = builder.currentTime;
            this.quotaNickname = builder.quotaNickname;
            this.running = builder.running;
            this.waiting = builder.waiting;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return currentTime
         */
        public Long getCurrentTime() {
            return this.currentTime;
        }

        /**
         * @return quotaNickname
         */
        public String getQuotaNickname() {
            return this.quotaNickname;
        }

        /**
         * @return running
         */
        public Running getRunning() {
            return this.running;
        }

        /**
         * @return waiting
         */
        public Waiting getWaiting() {
            return this.waiting;
        }

        public static final class Builder {
            private Long currentTime; 
            private String quotaNickname; 
            private Running running; 
            private Waiting waiting; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.currentTime = model.currentTime;
                this.quotaNickname = model.quotaNickname;
                this.running = model.running;
                this.waiting = model.waiting;
            } 

            /**
             * currentTime.
             */
            public Builder currentTime(Long currentTime) {
                this.currentTime = currentTime;
                return this;
            }

            /**
             * quotaNickname.
             */
            public Builder quotaNickname(String quotaNickname) {
                this.quotaNickname = quotaNickname;
                return this;
            }

            /**
             * running.
             */
            public Builder running(Running running) {
                this.running = running;
                return this;
            }

            /**
             * waiting.
             */
            public Builder waiting(Waiting waiting) {
                this.waiting = waiting;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
