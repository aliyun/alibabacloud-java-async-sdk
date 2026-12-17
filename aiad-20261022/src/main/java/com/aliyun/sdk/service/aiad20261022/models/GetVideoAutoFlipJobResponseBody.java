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
 * {@link GetVideoAutoFlipJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetVideoAutoFlipJobResponseBody</p>
 */
public class GetVideoAutoFlipJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Job")
    @com.aliyun.core.annotation.Validation(required = true)
    private Job job;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private GetVideoAutoFlipJobResponseBody(Builder builder) {
        this.job = builder.job;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVideoAutoFlipJobResponseBody create() {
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

        private Builder(GetVideoAutoFlipJobResponseBody model) {
            this.job = model.job;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The task details.</p>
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
         * <p>D08F270C-FFBA-583B-A5C9-2364043CE20C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. A value of true indicates that the request is successful.</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetVideoAutoFlipJobResponseBody build() {
            return new GetVideoAutoFlipJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetVideoAutoFlipJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoAutoFlipJobResponseBody</p>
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
             * <p>The new media asset ID of the output video. This ID is saved as a persistent identifier for the output.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>c0ceaa22b24b71f1bb0aa60d9a55df02</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The temporary playback or download URL of the output. If the media asset is temporarily unavailable, you can query it again later by using MediaId.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://cdn.example.com/assets/2030/01/07/08/video/c0ceaa22b24b71f1bb0aa60d9a55df02.mp4">https://cdn.example.com/assets/2030/01/07/08/video/c0ceaa22b24b71f1bb0aa60d9a55df02.mp4</a></p>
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
     * {@link GetVideoAutoFlipJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoAutoFlipJobResponseBody</p>
     */
    public static class Job extends TeaModel {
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

        @com.aliyun.core.annotation.NameInMap("OutputHeight")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer outputHeight;

        @com.aliyun.core.annotation.NameInMap("OutputWidth")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer outputWidth;

        @com.aliyun.core.annotation.NameInMap("Result")
        private Result result;

        @com.aliyun.core.annotation.NameInMap("Retryable")
        private Boolean retryable;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private Job(Builder builder) {
            this.currentStep = builder.currentStep;
            this.displayErrorMessage = builder.displayErrorMessage;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.gmtCreateTime = builder.gmtCreateTime;
            this.gmtModifiedTime = builder.gmtModifiedTime;
            this.jobId = builder.jobId;
            this.mediaId = builder.mediaId;
            this.outputHeight = builder.outputHeight;
            this.outputWidth = builder.outputWidth;
            this.result = builder.result;
            this.retryable = builder.retryable;
            this.status = builder.status;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Job create() {
            return builder().build();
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
         * @return outputHeight
         */
        public Integer getOutputHeight() {
            return this.outputHeight;
        }

        /**
         * @return outputWidth
         */
        public Integer getOutputWidth() {
            return this.outputWidth;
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
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String currentStep; 
            private String displayErrorMessage; 
            private String errorCode; 
            private String errorMessage; 
            private String gmtCreateTime; 
            private String gmtModifiedTime; 
            private String jobId; 
            private String mediaId; 
            private Integer outputHeight; 
            private Integer outputWidth; 
            private Result result; 
            private Boolean retryable; 
            private String status; 
            private String userData; 

            private Builder() {
            } 

            private Builder(Job model) {
                this.currentStep = model.currentStep;
                this.displayErrorMessage = model.displayErrorMessage;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.gmtCreateTime = model.gmtCreateTime;
                this.gmtModifiedTime = model.gmtModifiedTime;
                this.jobId = model.jobId;
                this.mediaId = model.mediaId;
                this.outputHeight = model.outputHeight;
                this.outputWidth = model.outputWidth;
                this.result = model.result;
                this.retryable = model.retryable;
                this.status = model.status;
                this.userData = model.userData;
            } 

            /**
             * <p>The current task step of the node.</p>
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
             * <p>The error message that can be displayed to users. This parameter has a value only when the status is FAILED. The language is determined by the YikeLang parameter in the current query.</p>
             * 
             * <strong>example:</strong>
             * <p>The specified resource is not found</p>
             */
            public Builder displayErrorMessage(String displayErrorMessage) {
                this.displayErrorMessage = displayErrorMessage;
                return this;
            }

            /**
             * <p>The error code returned when the task fails.</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceNotFound</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The common English description of the task failure. This parameter has a value only when the status is FAILED.</p>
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
             * <p>The business ID of the task, which is returned by the submit operation.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>vaf_1e513a549c2e45d1abfd1c1493f524a0</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The media asset ID of the source video when the task is submitted.</p>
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
             * <p>The height of the output video in pixels. This parameter is required and must be a positive integer. No default value is provided. The height is not limited to portrait mode or a 9:16 aspect ratio.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1920</p>
             */
            public Builder outputHeight(Integer outputHeight) {
                this.outputHeight = outputHeight;
                return this;
            }

            /**
             * <p>The width of the output video in pixels. This parameter is required and must be a positive integer. No default value is provided.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1080</p>
             */
            public Builder outputWidth(Integer outputWidth) {
                this.outputWidth = outputWidth;
                return this;
            }

            /**
             * <p>The task result. This parameter has a value only when Status is FINISHED. Otherwise, the value is null.</p>
             */
            public Builder result(Result result) {
                this.result = result;
                return this;
            }

            /**
             * <p>Indicates whether the task can be retried. This parameter is provided when the task fails. A value of true indicates that the task can be resubmitted. To re-execute the task, you must use a new ClientToken.</p>
             */
            public Builder retryable(Boolean retryable) {
                this.retryable = retryable;
                return this;
            }

            /**
             * <p>The business status of the task. A value of FINISHED indicates that the task is successful, and a value of FAILED indicates that the task has failed. A successful query response does not indicate that the task is successful. Valid values: CREATED, EXECUTING, FINISHED, and FAILED.</p>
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
             * <p>The custom JSON string saved during submission. If this parameter is not passed, the value is null.</p>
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
