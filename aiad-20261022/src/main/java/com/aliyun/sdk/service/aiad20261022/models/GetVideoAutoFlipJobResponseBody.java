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
         * <p>任务详情。</p>
         * <p>This parameter is required.</p>
         */
        public Builder job(Job job) {
            this.job = job;
            return this;
        }

        /**
         * <p>本次请求 ID，由平台生成并由后端回填。</p>
         * <p>This parameter is required.</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>成功响应固定为 true</p>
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
             * <p>产物视频的新媒资 ID；作为产物持久标识保存。</p>
             * <p>This parameter is required.</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>产物播放/下载签名 URL，每次查询从媒资服务获取。不要持久化；媒资不可用或地址查询失败时为 null，可稍后重查或通过 MediaId 查询。</p>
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
             * <p>当前任务步骤。</p>
             * <p>This parameter is required.</p>
             */
            public Builder currentStep(String currentStep) {
                this.currentStep = currentStep;
                return this;
            }

            /**
             * <p>仅 FAILED 时有值，可向用户展示，语言由本次查询的 YikeLang 决定。</p>
             */
            public Builder displayErrorMessage(String displayErrorMessage) {
                this.displayErrorMessage = displayErrorMessage;
                return this;
            }

            /**
             * <p>仅 FAILED 时有值，为任务错误码；不是请求级错误映射的根 ErrorCode。</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>仅 FAILED 时有值，任务失败的英文公共描述。</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>创建时间，ISO-8601 UTC 字符串。</p>
             * <p>This parameter is required.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-10T09:45:35.068+00:00</p>
             */
            public Builder gmtCreateTime(String gmtCreateTime) {
                this.gmtCreateTime = gmtCreateTime;
                return this;
            }

            /**
             * <p>最近修改时间，ISO-8601 UTC 字符串。</p>
             * <p>This parameter is required.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-10T09:47:50.819+00:00</p>
             */
            public Builder gmtModifiedTime(String gmtModifiedTime) {
                this.gmtModifiedTime = gmtModifiedTime;
                return this;
            }

            /**
             * <p>任务业务 ID，由提交接口返回。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>vaf_4e1aa349c07c417fa307a8d0792ea6ee</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>提交任务时的源视频媒资 ID。</p>
             * <p>This parameter is required.</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>输出视频高度（像素），必填正整数；无默认值。不限于竖屏或 9:16 比例。</p>
             * <p>This parameter is required.</p>
             */
            public Builder outputHeight(Integer outputHeight) {
                this.outputHeight = outputHeight;
                return this;
            }

            /**
             * <p>输出视频宽度（像素），必填正整数；无默认值。比例和实际处理能力由下游决定。</p>
             * <p>This parameter is required.</p>
             */
            public Builder outputWidth(Integer outputWidth) {
                this.outputWidth = outputWidth;
                return this;
            }

            /**
             * <p>仅 Status=FINISHED 时有值，其余为 null。</p>
             */
            public Builder result(Result result) {
                this.result = result;
                return this;
            }

            /**
             * <p>仅 FAILED 时有值，true 表示临时性错误；需要重做时换新的 ClientToken 提交，同 token 不复活任务。</p>
             */
            public Builder retryable(Boolean retryable) {
                this.retryable = retryable;
                return this;
            }

            /**
             * <p>业务任务状态。FINISHED 为成功，FAILED 为失败；查询成功不代表任务已成功。</p>
             * <p>This parameter is required.</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>提交时保存的自定义 JSON 字符串，未传为 null。</p>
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
