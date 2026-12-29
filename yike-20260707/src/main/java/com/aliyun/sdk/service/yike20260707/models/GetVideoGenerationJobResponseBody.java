// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link GetVideoGenerationJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetVideoGenerationJobResponseBody</p>
 */
public class GetVideoGenerationJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("VideoGenerationJob")
    private VideoGenerationJob videoGenerationJob;

    private GetVideoGenerationJobResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.videoGenerationJob = builder.videoGenerationJob;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVideoGenerationJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return videoGenerationJob
     */
    public VideoGenerationJob getVideoGenerationJob() {
        return this.videoGenerationJob;
    }

    public static final class Builder {
        private String requestId; 
        private VideoGenerationJob videoGenerationJob; 

        private Builder() {
        } 

        private Builder(GetVideoGenerationJobResponseBody model) {
            this.requestId = model.requestId;
            this.videoGenerationJob = model.videoGenerationJob;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong>63E8B7C7-4812-46AD-0FA56029AC86</strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The video generation job.</p>
         */
        public Builder videoGenerationJob(VideoGenerationJob videoGenerationJob) {
            this.videoGenerationJob = videoGenerationJob;
            return this;
        }

        public GetVideoGenerationJobResponseBody build() {
            return new GetVideoGenerationJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetVideoGenerationJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoGenerationJobResponseBody</p>
     */
    public static class VideoGenerationJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AspectRatio")
        private String aspectRatio;

        @com.aliyun.core.annotation.NameInMap("Duration")
        private String duration;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("ExtendData")
        private String extendData;

        @com.aliyun.core.annotation.NameInMap("Input")
        private String input;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("JobParameters")
        private String jobParameters;

        @com.aliyun.core.annotation.NameInMap("JobType")
        private String jobType;

        @com.aliyun.core.annotation.NameInMap("Model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("N")
        private Integer n;

        @com.aliyun.core.annotation.NameInMap("Output")
        private String output;

        @com.aliyun.core.annotation.NameInMap("Resolution")
        private String resolution;

        @com.aliyun.core.annotation.NameInMap("Scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private VideoGenerationJob(Builder builder) {
            this.aspectRatio = builder.aspectRatio;
            this.duration = builder.duration;
            this.errorMessage = builder.errorMessage;
            this.extendData = builder.extendData;
            this.input = builder.input;
            this.jobId = builder.jobId;
            this.jobParameters = builder.jobParameters;
            this.jobType = builder.jobType;
            this.model = builder.model;
            this.n = builder.n;
            this.output = builder.output;
            this.resolution = builder.resolution;
            this.scene = builder.scene;
            this.status = builder.status;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VideoGenerationJob create() {
            return builder().build();
        }

        /**
         * @return aspectRatio
         */
        public String getAspectRatio() {
            return this.aspectRatio;
        }

        /**
         * @return duration
         */
        public String getDuration() {
            return this.duration;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return extendData
         */
        public String getExtendData() {
            return this.extendData;
        }

        /**
         * @return input
         */
        public String getInput() {
            return this.input;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return jobParameters
         */
        public String getJobParameters() {
            return this.jobParameters;
        }

        /**
         * @return jobType
         */
        public String getJobType() {
            return this.jobType;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return n
         */
        public Integer getN() {
            return this.n;
        }

        /**
         * @return output
         */
        public String getOutput() {
            return this.output;
        }

        /**
         * @return resolution
         */
        public String getResolution() {
            return this.resolution;
        }

        /**
         * @return scene
         */
        public String getScene() {
            return this.scene;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String aspectRatio; 
            private String duration; 
            private String errorMessage; 
            private String extendData; 
            private String input; 
            private String jobId; 
            private String jobParameters; 
            private String jobType; 
            private String model; 
            private Integer n; 
            private String output; 
            private String resolution; 
            private String scene; 
            private String status; 
            private String userData; 

            private Builder() {
            } 

            private Builder(VideoGenerationJob model) {
                this.aspectRatio = model.aspectRatio;
                this.duration = model.duration;
                this.errorMessage = model.errorMessage;
                this.extendData = model.extendData;
                this.input = model.input;
                this.jobId = model.jobId;
                this.jobParameters = model.jobParameters;
                this.jobType = model.jobType;
                this.model = model.model;
                this.n = model.n;
                this.output = model.output;
                this.resolution = model.resolution;
                this.scene = model.scene;
                this.status = model.status;
                this.userData = model.userData;
            } 

            /**
             * <p>The aspect ratio.</p>
             * 
             * <strong>example:</strong>
             * <p>16:9</p>
             */
            public Builder aspectRatio(String aspectRatio) {
                this.aspectRatio = aspectRatio;
                return this;
            }

            /**
             * <p>The video duration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder duration(String duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The error message. This field is of the String type and is returned when the job status is Failed.</p>
             * 
             * <strong>example:</strong>
             * <p>Input file not found.</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The extended response fields.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;ErrorCode&quot;:&quot;InvalidParameter&quot;,&quot;ErrorMessage&quot;:&quot;media[1]: Audio duration must be 2 to 45 seconds&quot;</p>
             */
            public Builder extendData(String extendData) {
                this.extendData = extendData;
                return this;
            }

            /**
             * <p>The job input.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Prompt&quot;:&quot;Image 1 is on the basketball court, performing a slam dunk with Image 2&quot;,&quot;Medias&quot;:[{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;<a href="https://xxx/xxx.jpg%22%7D,%7B%22Type%22:%22image%22,%22Url%22:%22https://xxx/xxx.jpg%22%7D%5D%7D">https://xxx/xxx.jpg&quot;},{&quot;Type&quot;:&quot;image&quot;,&quot;Url&quot;:&quot;https://xxx/xxx.jpg&quot;}]}</a></p>
             */
            public Builder input(String input) {
                this.input = input;
                return this;
            }

            /**
             * <p>The job ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ag_68ca759b4903b255*******</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The job feature configuration. No configuration is required at this time.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder jobParameters(String jobParameters) {
                this.jobParameters = jobParameters;
                return this;
            }

            /**
             * <p>The job type.</p>
             * 
             * <strong>example:</strong>
             * <p>first_last_frame</p>
             */
            public Builder jobType(String jobType) {
                this.jobType = jobType;
                return this;
            }

            /**
             * <p>The model name.</p>
             * 
             * <strong>example:</strong>
             * <p>happyhorse-1.1</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The number of generated videos.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder n(Integer n) {
                this.n = n;
                return this;
            }

            /**
             * <p>The generation result in JSON string format. It contains the following fields:</p>
             * <p>Medias: the list of media information (Media objects). The fields of a Media object include:
             * MediaId: String. The media asset ID.
             * OutputUrl: String. The media URL, including the authentication string.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Medias&quot;:[{&quot;MediaId&quot;:&quot;<em><strong><strong>470732171f1bfcaf7f6d44</strong></strong></em>&quot;,&quot;OutputUrl&quot;:&quot;<a href="https://xxxxxxx/.../xxxxx.mp4?Expires=xxxx&OSSAccessKeyId=xxx&Signature=xxxx%5C%22%7D%5D%7D">https://xxxxxxx/.../xxxxx.mp4?Expires=xxxx&amp;OSSAccessKeyId=xxx&amp;Signature=xxxx\&quot;}]}</a></p>
             */
            public Builder output(String output) {
                this.output = output;
                return this;
            }

            /**
             * <p>The resolution.</p>
             * 
             * <strong>example:</strong>
             * <p>720P</p>
             */
            public Builder resolution(String resolution) {
                this.resolution = resolution;
                return this;
            }

            /**
             * <p>The scene type. Currently, only general is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>general</p>
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * <p>The job status. Valid values:</p>
             * <ul>
             * <li>Created: The job is created.</li>
             * <li>Queuing: The job is in the queue.</li>
             * <li>Executing: The job is being executed.</li>
             * <li>Finished: The job succeeded.</li>
             * <li>Failed: The job failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Executing</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The user business data.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            public VideoGenerationJob build() {
                return new VideoGenerationJob(this);
            } 

        } 

    }
}
