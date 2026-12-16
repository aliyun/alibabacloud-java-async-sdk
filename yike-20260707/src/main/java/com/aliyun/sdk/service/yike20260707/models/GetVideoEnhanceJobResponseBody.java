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
 * {@link GetVideoEnhanceJobResponseBody} extends {@link TeaModel}
 *
 * <p>GetVideoEnhanceJobResponseBody</p>
 */
public class GetVideoEnhanceJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Artifacts")
    private java.util.List<Artifacts> artifacts;

    @com.aliyun.core.annotation.NameInMap("Job")
    private Job job;

    @com.aliyun.core.annotation.NameInMap("Polling")
    private Integer polling;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetVideoEnhanceJobResponseBody(Builder builder) {
        this.artifacts = builder.artifacts;
        this.job = builder.job;
        this.polling = builder.polling;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetVideoEnhanceJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifacts
     */
    public java.util.List<Artifacts> getArtifacts() {
        return this.artifacts;
    }

    /**
     * @return job
     */
    public Job getJob() {
        return this.job;
    }

    /**
     * @return polling
     */
    public Integer getPolling() {
        return this.polling;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Artifacts> artifacts; 
        private Job job; 
        private Integer polling; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetVideoEnhanceJobResponseBody model) {
            this.artifacts = model.artifacts;
            this.job = model.job;
            this.polling = model.polling;
            this.requestId = model.requestId;
        } 

        /**
         * <p><strong>[Deprecated]</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>[{}]</p>
         */
        public Builder artifacts(java.util.List<Artifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }

        /**
         * <p>The job details.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder job(Job job) {
            this.job = job;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder polling(Integer polling) {
            this.polling = polling;
            return this;
        }

        /**
         * <p>RequestId</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong>63E8B7C7-4812-46AD-0FA56029AC86</strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetVideoEnhanceJobResponseBody build() {
            return new GetVideoEnhanceJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetVideoEnhanceJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoEnhanceJobResponseBody</p>
     */
    public static class Artifacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetId")
        private String assetId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Artifacts(Builder builder) {
            this.assetId = builder.assetId;
            this.name = builder.name;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Artifacts create() {
            return builder().build();
        }

        /**
         * @return assetId
         */
        public String getAssetId() {
            return this.assetId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String assetId; 
            private String name; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(Artifacts model) {
                this.assetId = model.assetId;
                this.name = model.name;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The artifact ID, which is the media asset ID. This parameter is returned only when the status is completed.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The artifact name, which remains consistent across calls.</p>
             * 
             * <strong>example:</strong>
             * <p>test_pre</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The artifact status. Valid values: generating, completed, and failed.</p>
             * 
             * <strong>example:</strong>
             * <p>generating</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The Asset Type (video).</p>
             * 
             * <strong>example:</strong>
             * <p>video</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Artifacts build() {
                return new Artifacts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetVideoEnhanceJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoEnhanceJobResponseBody</p>
     */
    public static class EnhanceResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileSize")
        private Long fileSize;

        @com.aliyun.core.annotation.NameInMap("OutputUrl")
        private String outputUrl;

        @com.aliyun.core.annotation.NameInMap("SignedUrl")
        private String signedUrl;

        private EnhanceResult(Builder builder) {
            this.fileSize = builder.fileSize;
            this.outputUrl = builder.outputUrl;
            this.signedUrl = builder.signedUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EnhanceResult create() {
            return builder().build();
        }

        /**
         * @return fileSize
         */
        public Long getFileSize() {
            return this.fileSize;
        }

        /**
         * @return outputUrl
         */
        public String getOutputUrl() {
            return this.outputUrl;
        }

        /**
         * @return signedUrl
         */
        public String getSignedUrl() {
            return this.signedUrl;
        }

        public static final class Builder {
            private Long fileSize; 
            private String outputUrl; 
            private String signedUrl; 

            private Builder() {
            } 

            private Builder(EnhanceResult model) {
                this.fileSize = model.fileSize;
                this.outputUrl = model.outputUrl;
                this.signedUrl = model.signedUrl;
            } 

            /**
             * <p>The size of the output file, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>201</p>
             */
            public Builder fileSize(Long fileSize) {
                this.fileSize = fileSize;
                return this;
            }

            /**
             * <p>The URL of the output file.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://xxxxxx">http://xxxxxx</a></p>
             */
            public Builder outputUrl(String outputUrl) {
                this.outputUrl = outputUrl;
                return this;
            }

            /**
             * <p>The signed download URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://xxxxxx">http://xxxxxx</a></p>
             */
            public Builder signedUrl(String signedUrl) {
                this.signedUrl = signedUrl;
                return this;
            }

            public EnhanceResult build() {
                return new EnhanceResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetVideoEnhanceJobResponseBody} extends {@link TeaModel}
     *
     * <p>GetVideoEnhanceJobResponseBody</p>
     */
    public static class Job extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Codec")
        private String codec;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("EnhanceResult")
        private EnhanceResult enhanceResult;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("FinishTime")
        private String finishTime;

        @com.aliyun.core.annotation.NameInMap("Input")
        private String input;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("Model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Output")
        private String output;

        @com.aliyun.core.annotation.NameInMap("Progress")
        private Integer progress;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SubmitTime")
        private String submitTime;

        @com.aliyun.core.annotation.NameInMap("TargetShortEdge")
        private Integer targetShortEdge;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private Job(Builder builder) {
            this.codec = builder.codec;
            this.createTime = builder.createTime;
            this.enhanceResult = builder.enhanceResult;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.finishTime = builder.finishTime;
            this.input = builder.input;
            this.jobId = builder.jobId;
            this.mediaId = builder.mediaId;
            this.model = builder.model;
            this.name = builder.name;
            this.output = builder.output;
            this.progress = builder.progress;
            this.status = builder.status;
            this.submitTime = builder.submitTime;
            this.targetShortEdge = builder.targetShortEdge;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Job create() {
            return builder().build();
        }

        /**
         * @return codec
         */
        public String getCodec() {
            return this.codec;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return enhanceResult
         */
        public EnhanceResult getEnhanceResult() {
            return this.enhanceResult;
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
         * @return finishTime
         */
        public String getFinishTime() {
            return this.finishTime;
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
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return output
         */
        public String getOutput() {
            return this.output;
        }

        /**
         * @return progress
         */
        public Integer getProgress() {
            return this.progress;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return submitTime
         */
        public String getSubmitTime() {
            return this.submitTime;
        }

        /**
         * @return targetShortEdge
         */
        public Integer getTargetShortEdge() {
            return this.targetShortEdge;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String codec; 
            private String createTime; 
            private EnhanceResult enhanceResult; 
            private String errorCode; 
            private String errorMessage; 
            private String finishTime; 
            private String input; 
            private String jobId; 
            private String mediaId; 
            private String model; 
            private String name; 
            private String output; 
            private Integer progress; 
            private String status; 
            private String submitTime; 
            private Integer targetShortEdge; 
            private String userData; 

            private Builder() {
            } 

            private Builder(Job model) {
                this.codec = model.codec;
                this.createTime = model.createTime;
                this.enhanceResult = model.enhanceResult;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.finishTime = model.finishTime;
                this.input = model.input;
                this.jobId = model.jobId;
                this.mediaId = model.mediaId;
                this.model = model.model;
                this.name = model.name;
                this.output = model.output;
                this.progress = model.progress;
                this.status = model.status;
                this.submitTime = model.submitTime;
                this.targetShortEdge = model.targetShortEdge;
                this.userData = model.userData;
            } 

            /**
             * <p>The output codec. Valid values: H264 and H265.</p>
             * 
             * <strong>example:</strong>
             * <p>H264</p>
             */
            public Builder codec(String codec) {
                this.codec = codec;
                return this;
            }

            /**
             * <p>The time when the task was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-06T02:06:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The task result.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder enhanceResult(EnhanceResult enhanceResult) {
                this.enhanceResult = enhanceResult;
                return this;
            }

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>400</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>Task processing failed.</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The time when the task was completed.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-25T01:48:48Z</p>
             */
            public Builder finishTime(String finishTime) {
                this.finishTime = finishTime;
                return this;
            }

            /**
             * <p>The input configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Type&quot;:&quot;Media&quot;,&quot;Media&quot;:&quot;xxxxxxxx&quot;}</p>
             */
            public Builder input(String input) {
                this.input = input;
                return this;
            }

            /**
             * <p>The job ID.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789abcdef0123456789abcdef</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The output media asset ID.</p>
             * 
             * <strong>example:</strong>
             * <p>b2fae2e0ec6371f19b2ce6e7c4586001</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The enhancement model type. Valid value: WonderVSR-Pro.</p>
             * 
             * <strong>example:</strong>
             * <p>WonderVSR-Pro</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The job name.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The output configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Type&quot;:&quot;Media&quot;}</p>
             */
            public Builder output(String output) {
                this.output = output;
                return this;
            }

            /**
             * <p>The task progress. Valid values: 0 to 100.</p>
             * 
             * <strong>example:</strong>
             * <p>89</p>
             */
            public Builder progress(Integer progress) {
                this.progress = progress;
                return this;
            }

            /**
             * <p>The job status. Valid values:</p>
             * <ul>
             * <li>Init: Initialized.</li>
             * <li>Processing: Running.</li>
             * <li>Success: Succeeded.</li>
             * <li>Fail: Failed.</li>
             * <li>Cancelled: Canceled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Processing</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the task was submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-09-09T03:29:24Z</p>
             */
            public Builder submitTime(String submitTime) {
                this.submitTime = submitTime;
                return this;
            }

            /**
             * <p>The short edge of the target resolution.</p>
             * 
             * <strong>example:</strong>
             * <p>720</p>
             */
            public Builder targetShortEdge(Integer targetShortEdge) {
                this.targetShortEdge = targetShortEdge;
                return this;
            }

            /**
             * <p>The user pass-through data.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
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
