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
 * {@link GetVideoRemakeRenderJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetVideoRemakeRenderJobResponseBody</p>
 */
public class GetVideoRemakeRenderJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Job")
    private Job job;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetVideoRemakeRenderJobResponseBody(Builder builder) {
        this.job = builder.job;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVideoRemakeRenderJobResponseBody create() {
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

    public static final class Builder {
        private Job job; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetVideoRemakeRenderJobResponseBody model) {
            this.job = model.job;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The job details. The results are returned incrementally as the job progresses through stages. Artifacts that are not yet generated may be empty.</p>
         */
        public Builder job(Job job) {
            this.job = job;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4321-ABCD-123456789012</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetVideoRemakeRenderJobResponseBody build() {
            return new GetVideoRemakeRenderJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetVideoRemakeRenderJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoRemakeRenderJobResponseBody</p>
     */
    public static class Output extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EditingProjectId")
        private String editingProjectId;

        @com.aliyun.core.annotation.NameInMap("Language")
        private String language;

        @com.aliyun.core.annotation.NameInMap("MediaUrl")
        private String mediaUrl;

        private Output(Builder builder) {
            this.editingProjectId = builder.editingProjectId;
            this.language = builder.language;
            this.mediaUrl = builder.mediaUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Output create() {
            return builder().build();
        }

        /**
         * @return editingProjectId
         */
        public String getEditingProjectId() {
            return this.editingProjectId;
        }

        /**
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        /**
         * @return mediaUrl
         */
        public String getMediaUrl() {
            return this.mediaUrl;
        }

        public static final class Builder {
            private String editingProjectId; 
            private String language; 
            private String mediaUrl; 

            private Builder() {
            } 

            private Builder(Output model) {
                this.editingProjectId = model.editingProjectId;
                this.language = model.language;
                this.mediaUrl = model.mediaUrl;
            } 

            /**
             * <p>The ID of the online editing project. You can use this ID to perform secondary editing on the rendered video. This field may be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>8239345231244512***</p>
             */
            public Builder editingProjectId(String editingProjectId) {
                this.editingProjectId = editingProjectId;
                return this;
            }

            /**
             * <p>The voiceover language of the rendered video.</p>
             * 
             * <strong>example:</strong>
             * <p>zh</p>
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            /**
             * <p>The download URL of the rendered video.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://xxxx.mp4">https://xxxx.mp4</a></p>
             */
            public Builder mediaUrl(String mediaUrl) {
                this.mediaUrl = mediaUrl;
                return this;
            }

            public Output build() {
                return new Output(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetVideoRemakeRenderJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoRemakeRenderJobResponseBody</p>
     */
    public static class JobResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComprehensionResult")
        private String comprehensionResult;

        @com.aliyun.core.annotation.NameInMap("Output")
        private Output output;

        @com.aliyun.core.annotation.NameInMap("ScriptResult")
        private String scriptResult;

        private JobResult(Builder builder) {
            this.comprehensionResult = builder.comprehensionResult;
            this.output = builder.output;
            this.scriptResult = builder.scriptResult;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobResult create() {
            return builder().build();
        }

        /**
         * @return comprehensionResult
         */
        public String getComprehensionResult() {
            return this.comprehensionResult;
        }

        /**
         * @return output
         */
        public Output getOutput() {
            return this.output;
        }

        /**
         * @return scriptResult
         */
        public String getScriptResult() {
            return this.scriptResult;
        }

        public static final class Builder {
            private String comprehensionResult; 
            private Output output; 
            private String scriptResult; 

            private Builder() {
            } 

            private Builder(JobResult model) {
                this.comprehensionResult = model.comprehensionResult;
                this.output = model.output;
                this.scriptResult = model.scriptResult;
            } 

            /**
             * <p>The download URL of the JSON file for the content comprehension result.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example-bucket.oss-cn-shanghai.aliyuncs.com/comprehension-result.json">https://example-bucket.oss-cn-shanghai.aliyuncs.com/comprehension-result.json</a></p>
             */
            public Builder comprehensionResult(String comprehensionResult) {
                this.comprehensionResult = comprehensionResult;
                return this;
            }

            /**
             * <p>The rendered video result. This field is empty if no valid video is generated.</p>
             */
            public Builder output(Output output) {
                this.output = output;
                return this;
            }

            /**
             * <p>The download URL of the JSON file for the creative script.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/creative-script.json">https://example.com/creative-script.json</a></p>
             */
            public Builder scriptResult(String scriptResult) {
                this.scriptResult = scriptResult;
                return this;
            }

            public JobResult build() {
                return new JobResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetVideoRemakeRenderJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoRemakeRenderJobResponseBody</p>
     */
    public static class Job extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("JobResult")
        private JobResult jobResult;

        @com.aliyun.core.annotation.NameInMap("RemakeType")
        private String remakeType;

        @com.aliyun.core.annotation.NameInMap("Stage")
        private String stage;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private Job(Builder builder) {
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.jobId = builder.jobId;
            this.jobResult = builder.jobResult;
            this.remakeType = builder.remakeType;
            this.stage = builder.stage;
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
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return jobResult
         */
        public JobResult getJobResult() {
            return this.jobResult;
        }

        /**
         * @return remakeType
         */
        public String getRemakeType() {
            return this.remakeType;
        }

        /**
         * @return stage
         */
        public String getStage() {
            return this.stage;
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
            private String errorCode; 
            private String errorMessage; 
            private String jobId; 
            private JobResult jobResult; 
            private String remakeType; 
            private String stage; 
            private String status; 
            private String userData; 

            private Builder() {
            } 

            private Builder(Job model) {
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.jobId = model.jobId;
                this.jobResult = model.jobResult;
                this.remakeType = model.remakeType;
                this.stage = model.stage;
                this.status = model.status;
                this.userData = model.userData;
            } 

            /**
             * <p>The error code. This field is empty if the job is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>InvalidMediaDuration</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message. This field is empty if the job is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>Video remake preparing failed</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The ID of the viral video remake job.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789abcdef0123456789abcdef</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The task result of the node, which includes partially or fully generated artifacts. Artifacts that are not yet generated are empty.</p>
             */
            public Builder jobResult(JobResult jobResult) {
                this.jobResult = jobResult;
                return this;
            }

            /**
             * <p>The remake type specified when the job was submitted. Valid values: structure-remake (structure remake) and element-remake (element remake).</p>
             * 
             * <strong>example:</strong>
             * <p>element-remake</p>
             */
            public Builder remakeType(String remakeType) {
                this.remakeType = remakeType;
                return this;
            }

            /**
             * <p>The current generation stage. Valid values: Preparing (preparation), Analyzing (content comprehension), Generating (creative script generation), and Rendering (rendering).</p>
             * 
             * <strong>example:</strong>
             * <p>Rendering</p>
             */
            public Builder stage(String stage) {
                this.stage = stage;
                return this;
            }

            /**
             * <p>The job status.</p>
             * 
             * <strong>example:</strong>
             * <p>Executing</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The user-defined data. The user data specified when the job was submitted is returned as is.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *   &quot;NotifyAddress&quot;: &quot;<a href="https://example.com/callback">https://example.com/callback</a>&quot;
             * }</p>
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
