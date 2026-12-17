// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link GetVideoSuperResolutionJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetVideoSuperResolutionJobResponseBody</p>
 */
public class GetVideoSuperResolutionJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Job")
    @com.aliyun.core.annotation.Validation(required = true)
    private Job job;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private GetVideoSuperResolutionJobResponseBody(Builder builder) {
        this.job = builder.job;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVideoSuperResolutionJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return job
     */
    public Job getJob() {
        return this.job;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Job job; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetVideoSuperResolutionJobResponseBody model) {
            this.job = model.job;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The job details.</p>
         * <p>This parameter is required.</p>
         */
        public Builder job(Job job) {
            this.job = job;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>C2F39EDC-5806-5A97-A254-CF6B63F43F57</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. The value is true if the request is successful.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetVideoSuperResolutionJobResponseBody build() {
            return new GetVideoSuperResolutionJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetVideoSuperResolutionJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoSuperResolutionJobResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MediaId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("MediaUrl")
        private String mediaUrl;

        private Result(Builder builder) {
            this.mediaId = builder.mediaId;
            this.mediaUrl = builder.mediaUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return mediaUrl
         */
        public String getMediaUrl() {
            return this.mediaUrl;
        }

        public static final class Builder {
            private String mediaId; 
            private String mediaUrl; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.mediaId = model.mediaId;
                this.mediaUrl = model.mediaUrl;
            } 

            /**
             * <p>The new media asset ID of the output video. This is saved as a persistent identifier for the output.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>427b4e9c393871f1bbf333f728366402</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The temporary playback or download URL of the super-resolved video. This field can be null if the URL is temporarily unavailable. You can query it later by MediaId.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/assets/2030/01/07/08/video/427b4e9c393871f1bbf333f728366402.mp4">https://cdn.example.com/assets/2030/01/07/08/video/427b4e9c393871f1bbf333f728366402.mp4</a></p>
             */
            public Builder mediaUrl(String mediaUrl) {
                this.mediaUrl = mediaUrl;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetVideoSuperResolutionJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoSuperResolutionJobResponseBody</p>
     */
    public static class Job extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlgoType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String algoType;

        @com.aliyun.core.annotation.NameInMap("CurrentStep")
        @com.aliyun.core.annotation.Validation(required = true)
        private String currentStep;

        @com.aliyun.core.annotation.NameInMap("DisplayErrorMessage")
        private String displayErrorMessage;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
        @com.aliyun.core.annotation.Validation(required = true)
        private String gmtCreateTime;

        @com.aliyun.core.annotation.NameInMap("GmtModifiedTime")
        @com.aliyun.core.annotation.Validation(required = true)
        private String gmtModifiedTime;

        @com.aliyun.core.annotation.NameInMap("JobId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("Result")
        private Result result;

        @com.aliyun.core.annotation.NameInMap("Retryable")
        private Boolean retryable;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("Strength")
        private String strength;

        @com.aliyun.core.annotation.NameInMap("TargetResolution")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer targetResolution;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private Job(Builder builder) {
            this.algoType = builder.algoType;
            this.currentStep = builder.currentStep;
            this.displayErrorMessage = builder.displayErrorMessage;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.gmtCreateTime = builder.gmtCreateTime;
            this.gmtModifiedTime = builder.gmtModifiedTime;
            this.jobId = builder.jobId;
            this.mediaId = builder.mediaId;
            this.result = builder.result;
            this.retryable = builder.retryable;
            this.status = builder.status;
            this.strength = builder.strength;
            this.targetResolution = builder.targetResolution;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Job create() {
            return builder().build();
        }

        /**
         * @return algoType
         */
        public String getAlgoType() {
            return this.algoType;
        }

        /**
         * @return currentStep
         */
        public String getCurrentStep() {
            return this.currentStep;
        }

        /**
         * @return displayErrorMessage
         */
        public String getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return gmtCreateTime
         */
        public String getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        /**
         * @return gmtModifiedTime
         */
        public String getGmtModifiedTime() {
            return this.gmtModifiedTime;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return result
         */
        public Result getResult() {
            return this.result;
        }

        /**
         * @return retryable
         */
        public Boolean getRetryable() {
            return this.retryable;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return strength
         */
        public String getStrength() {
            return this.strength;
        }

        /**
         * @return targetResolution
         */
        public Integer getTargetResolution() {
            return this.targetResolution;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String algoType; 
            private String currentStep; 
            private String displayErrorMessage; 
            private String errorCode; 
            private String errorMessage; 
            private String gmtCreateTime; 
            private String gmtModifiedTime; 
            private String jobId; 
            private String mediaId; 
            private Result result; 
            private Boolean retryable; 
            private String status; 
            private String strength; 
            private Integer targetResolution; 
            private String userData; 

            private Builder() {
            } 

            private Builder(Job model) {
                this.algoType = model.algoType;
                this.currentStep = model.currentStep;
                this.displayErrorMessage = model.displayErrorMessage;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.gmtCreateTime = model.gmtCreateTime;
                this.gmtModifiedTime = model.gmtModifiedTime;
                this.jobId = model.jobId;
                this.mediaId = model.mediaId;
                this.result = model.result;
                this.retryable = model.retryable;
                this.status = model.status;
                this.strength = model.strength;
                this.targetResolution = model.targetResolution;
                this.userData = model.userData;
            } 

            /**
             * <p>The actual effective algorithm tier.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>pro</p>
             */
            public Builder algoType(String algoType) {
                this.algoType = algoType;
                return this;
            }

            /**
             * <p>The current processing stage. SUPER_RESOLUTION indicates video super resolution, and MEDIA_REGISTER indicates registering the video after super resolution.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>MEDIA_REGISTER</p>
             */
            public Builder currentStep(String currentStep) {
                this.currentStep = currentStep;
                return this;
            }

            /**
             * <p>The error message that can be displayed to users. This field has a value only when the status is FAILED. The language is determined by the YikeLang parameter of the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>No relevant resources found</p>
             */
            public Builder displayErrorMessage(String displayErrorMessage) {
                this.displayErrorMessage = displayErrorMessage;
                return this;
            }

            /**
             * <p>The error code when the job fails.</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceNotFound</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The common English description of the job failure. This field has a value only when the status is FAILED.</p>
             * 
             * <strong>example:</strong>
             * <p>The requested resource was not found</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 format.</p>
             * <p>This parameter is required.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2030-01-07T08:00:00Z</p>
             */
            public Builder gmtCreateTime(String gmtCreateTime) {
                this.gmtCreateTime = gmtCreateTime;
                return this;
            }

            /**
             * <p>The last update time in ISO 8601 format.</p>
             * <p>This parameter is required.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2030-01-07T08:00:05Z</p>
             */
            public Builder gmtModifiedTime(String gmtModifiedTime) {
                this.gmtModifiedTime = gmtModifiedTime;
                return this;
            }

            /**
             * <p>The business ID of the job, which is returned by the submit operation.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>vsr_6219895b81ce472a93d28a7466ffa24e</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The media asset ID of the source video when the job is submitted.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>29fe30a0efa971f1ae2a7937aca6df02</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The super-resolution result. This is returned when the job status is FINISHED, and is null in other states.</p>
             */
            public Builder result(Result result) {
                this.result = result;
                return this;
            }

            /**
             * <p>Provided when the job fails. A value of true indicates that the job can be resubmitted. A new ClientToken must be used to re-execute the job.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder retryable(Boolean retryable) {
                this.retryable = retryable;
                return this;
            }

            /**
             * <p>The business status of the job. FINISHED indicates success, and FAILED indicates failure. A successful query does not mean that the job is successful. Valid values: CREATED, EXECUTING, FINISHED, and FAILED.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>FINISHED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The actual effective enhancement strength. This value is null for standard. If not specified for pro, the value is mid.</p>
             * 
             * <strong>example:</strong>
             * <p>mid</p>
             */
            public Builder strength(String strength) {
                this.strength = strength;
                return this;
            }

            /**
             * <p>The actual effective pixel count of the short side of the output.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1080</p>
             */
            public Builder targetResolution(Integer targetResolution) {
                this.targetResolution = targetResolution;
                return this;
            }

            /**
             * <p>The custom JSON string saved during submission. This value is null if not provided.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;campaign&quot;:&quot;spring-demo&quot;}</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            public Job build() {
                return new Job(this);
            } 

        } 

    }
}
