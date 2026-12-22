// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwencreate20261120.models;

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
 * {@link GetGenerationTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GetGenerationTaskResponseBody</p>
 */
public class GetGenerationTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetGenerationTaskResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGenerationTaskResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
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

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetGenerationTaskResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The result code of the request. A value of OK indicates that the call is successful, and the task progress is subject to data.taskStatus. If the call fails, the corresponding error code is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The current status and time information of the queried task. If the task is successful, this field also contains the list of generation results. If the call fails, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;taskId&quot;:&quot;tsk_8a7247f39b2c4d80a6e51c70fd93b142&quot;,&quot;taskType&quot;:&quot;VIDEO_GENERATION&quot;,&quot;taskStatus&quot;:&quot;SUCCEEDED&quot;,&quot;submitTime&quot;:&quot;2026-11-20T20:00:00+08:00&quot;,&quot;endTime&quot;:&quot;2026-11-20T20:01:00+08:00&quot;,&quot;results&quot;:[{&quot;url&quot;:&quot;<a href="https://example.com/videos/generated-video.mp4%22%7D%5D%7D">https://example.com/videos/generated-video.mp4&quot;}]}</a></p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The result description of the API call. The value is SUCCESS if the call is successful, or the cause of the failure if the call fails.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID of the API call. Provide this value when you troubleshoot call issues. To query the task progress, use data.taskId.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-request-001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetGenerationTaskResponseBody build() {
            return new GetGenerationTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetGenerationTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetGenerationTaskResponseBody</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("lastFrameUrl")
        private String lastFrameUrl;

        @com.aliyun.core.annotation.NameInMap("outputFormat")
        private String outputFormat;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        private Results(Builder builder) {
            this.lastFrameUrl = builder.lastFrameUrl;
            this.outputFormat = builder.outputFormat;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Results create() {
            return builder().build();
        }

        /**
         * @return lastFrameUrl
         */
        public String getLastFrameUrl() {
            return this.lastFrameUrl;
        }

        /**
         * @return outputFormat
         */
        public String getOutputFormat() {
            return this.outputFormat;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String lastFrameUrl; 
            private String outputFormat; 
            private String url; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.lastFrameUrl = model.lastFrameUrl;
                this.outputFormat = model.outputFormat;
                this.url = model.url;
            } 

            /**
             * <p>The URL of the last frame image of the generated video. This field is returned when returnLastFrame is set to true and the last frame is successfully generated.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/last-frame.jpg">https://example.com/last-frame.jpg</a></p>
             */
            public Builder lastFrameUrl(String lastFrameUrl) {
                this.lastFrameUrl = lastFrameUrl;
                return this;
            }

            /**
             * <p>The file format of the generated video. Valid values: mp4 and mov.</p>
             * 
             * <strong>example:</strong>
             * <p>mp4</p>
             */
            public Builder outputFormat(String outputFormat) {
                this.outputFormat = outputFormat;
                return this;
            }

            /**
             * <p>The URL of the generated video. You can use this URL to obtain the video file generated by the task.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/videos/generated-video.mp4">https://example.com/videos/generated-video.mp4</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGenerationTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetGenerationTaskResponseBody</p>
     */
    public static class Usage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("duration")
        private Double duration;

        @com.aliyun.core.annotation.NameInMap("inputVideoDuration")
        private Double inputVideoDuration;

        @com.aliyun.core.annotation.NameInMap("outputVideoDuration")
        private Double outputVideoDuration;

        @com.aliyun.core.annotation.NameInMap("ratio")
        private String ratio;

        @com.aliyun.core.annotation.NameInMap("sr")
        private Integer sr;

        @com.aliyun.core.annotation.NameInMap("videoCount")
        private Integer videoCount;

        private Usage(Builder builder) {
            this.duration = builder.duration;
            this.inputVideoDuration = builder.inputVideoDuration;
            this.outputVideoDuration = builder.outputVideoDuration;
            this.ratio = builder.ratio;
            this.sr = builder.sr;
            this.videoCount = builder.videoCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Usage create() {
            return builder().build();
        }

        /**
         * @return duration
         */
        public Double getDuration() {
            return this.duration;
        }

        /**
         * @return inputVideoDuration
         */
        public Double getInputVideoDuration() {
            return this.inputVideoDuration;
        }

        /**
         * @return outputVideoDuration
         */
        public Double getOutputVideoDuration() {
            return this.outputVideoDuration;
        }

        /**
         * @return ratio
         */
        public String getRatio() {
            return this.ratio;
        }

        /**
         * @return sr
         */
        public Integer getSr() {
            return this.sr;
        }

        /**
         * @return videoCount
         */
        public Integer getVideoCount() {
            return this.videoCount;
        }

        public static final class Builder {
            private Double duration; 
            private Double inputVideoDuration; 
            private Double outputVideoDuration; 
            private String ratio; 
            private Integer sr; 
            private Integer videoCount; 

            private Builder() {
            } 

            private Builder(Usage model) {
                this.duration = model.duration;
                this.inputVideoDuration = model.inputVideoDuration;
                this.outputVideoDuration = model.outputVideoDuration;
                this.ratio = model.ratio;
                this.sr = model.sr;
                this.videoCount = model.videoCount;
            } 

            /**
             * <p>The sum of the input video duration and the output video duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>10.75</p>
             */
            public Builder duration(Double duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The total duration of the input videos, in seconds. For viral video replication, only the main video is counted.</p>
             * 
             * <strong>example:</strong>
             * <p>5.23</p>
             */
            public Builder inputVideoDuration(Double inputVideoDuration) {
                this.inputVideoDuration = inputVideoDuration;
                return this;
            }

            /**
             * <p>The total duration of the actually generated videos, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>5.52</p>
             */
            public Builder outputVideoDuration(Double outputVideoDuration) {
                this.outputVideoDuration = outputVideoDuration;
                return this;
            }

            /**
             * <p>The aspect ratio of the output video.</p>
             * 
             * <strong>example:</strong>
             * <p>16:9</p>
             */
            public Builder ratio(String ratio) {
                this.ratio = ratio;
                return this;
            }

            /**
             * <p>The output resolution tier. For example, 720 indicates 720p.</p>
             * 
             * <strong>example:</strong>
             * <p>720</p>
             */
            public Builder sr(Integer sr) {
                this.sr = sr;
                return this;
            }

            /**
             * <p>The number of generated videos.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder videoCount(Integer videoCount) {
                this.videoCount = videoCount;
                return this;
            }

            public Usage build() {
                return new Usage(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetGenerationTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetGenerationTaskResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("results")
        private java.util.List<Results> results;

        @com.aliyun.core.annotation.NameInMap("submitTime")
        private String submitTime;

        @com.aliyun.core.annotation.NameInMap("taskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("taskStatus")
        private String taskStatus;

        @com.aliyun.core.annotation.NameInMap("taskType")
        private String taskType;

        @com.aliyun.core.annotation.NameInMap("usage")
        private Usage usage;

        private Data(Builder builder) {
            this.code = builder.code;
            this.endTime = builder.endTime;
            this.message = builder.message;
            this.results = builder.results;
            this.submitTime = builder.submitTime;
            this.taskId = builder.taskId;
            this.taskStatus = builder.taskStatus;
            this.taskType = builder.taskType;
            this.usage = builder.usage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return results
         */
        public java.util.List<Results> getResults() {
            return this.results;
        }

        /**
         * @return submitTime
         */
        public String getSubmitTime() {
            return this.submitTime;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        /**
         * @return taskStatus
         */
        public String getTaskStatus() {
            return this.taskStatus;
        }

        /**
         * @return taskType
         */
        public String getTaskType() {
            return this.taskType;
        }

        /**
         * @return usage
         */
        public Usage getUsage() {
            return this.usage;
        }

        public static final class Builder {
            private String code; 
            private String endTime; 
            private String message; 
            private java.util.List<Results> results; 
            private String submitTime; 
            private String taskId; 
            private String taskStatus; 
            private String taskType; 
            private Usage usage; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.code = model.code;
                this.endTime = model.endTime;
                this.message = model.message;
                this.results = model.results;
                this.submitTime = model.submitTime;
                this.taskId = model.taskId;
                this.taskStatus = model.taskStatus;
                this.taskType = model.taskType;
                this.usage = model.usage;
            } 

            /**
             * <p>The error code returned when the task execution fails. This code is used to locate the cause of the task failure. The top-level code field indicates the result of the API call. For the task status, see data.taskStatus.</p>
             * 
             * <strong>example:</strong>
             * <p>InvalidParameter</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The time when the task ended. The time is in ISO 8601 format with the UTC+8 offset. This field is omitted if the task has not ended.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-19T00:00:00+08:00</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The cause description returned when the task execution fails. You can use this description together with data.code for troubleshooting. The top-level message field describes the result of the API call.</p>
             * 
             * <strong>example:</strong>
             * <p>Input material URL is unavailable or expired</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The list of generation results. This field is returned only when taskStatus is SUCCEEDED. Each item contains the URL of a generated video.</p>
             */
            public Builder results(java.util.List<Results> results) {
                this.results = results;
                return this;
            }

            /**
             * <p>The time when the task was submitted. The time is in ISO 8601 format with the UTC+8 offset, such as 2026-11-19T00:00:00+08:00.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-19T00:00:00+08:00</p>
             */
            public Builder submitTime(String submitTime) {
                this.submitTime = submitTime;
                return this;
            }

            /**
             * <p>The ID of the task corresponding to this query. This value corresponds to the data.taskId returned by the create operation.</p>
             * 
             * <strong>example:</strong>
             * <p>tsk_8a7247f39b2c4d80a6e51c70fd93b142</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            /**
             * <p>The status of the task. Valid values: PENDING: The task is waiting to be processed. RUNNING: The task is being processed. SUCCEEDED: The task is successful. FAILED: The task failed. CANCELED: The task is canceled.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCEEDED</p>
             */
            public Builder taskStatus(String taskStatus) {
                this.taskStatus = taskStatus;
                return this;
            }

            /**
             * <p>The type of the task. A value of VIDEO_GENERATION indicates video generation, and a value of VIRAL_REPLICA indicates viral video replication.</p>
             * 
             * <strong>example:</strong>
             * <p>VIDEO_GENERATION</p>
             */
            public Builder taskType(String taskType) {
                this.taskType = taskType;
                return this;
            }

            /**
             * <p>The usage information returned after a video is generated or a viral video is successfully replicated. Durations are rounded to two decimal places, and fields that cannot be retrieved are omitted.</p>
             */
            public Builder usage(Usage usage) {
                this.usage = usage;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
