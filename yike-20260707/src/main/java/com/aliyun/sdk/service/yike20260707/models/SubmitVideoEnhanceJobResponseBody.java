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
 * {@link SubmitVideoEnhanceJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitVideoEnhanceJobResponseBody</p>
 */
public class SubmitVideoEnhanceJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Artifacts")
    private java.util.List<Artifacts> artifacts;

    @com.aliyun.core.annotation.NameInMap("Job")
    private Job job;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SubmitVideoEnhanceJobResponseBody(Builder builder) {
        this.artifacts = builder.artifacts;
        this.job = builder.job;
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoEnhanceJobResponseBody create() {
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
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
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
        private String jobId; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SubmitVideoEnhanceJobResponseBody model) {
            this.artifacts = model.artifacts;
            this.job = model.job;
            this.jobId = model.jobId;
            this.requestId = model.requestId;
        } 

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>[{}]</p>
         */
        public Builder artifacts(java.util.List<Artifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }

        /**
         * <p>The task details.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder job(Job job) {
            this.job = job;
            return this;
        }

        /**
         * <p>The ID of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>ag_3e761e9d1140c42a1b7****</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong>63E8B7C7-4812-46AD-0FA56029AC86</strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SubmitVideoEnhanceJobResponseBody build() {
            return new SubmitVideoEnhanceJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitVideoEnhanceJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitVideoEnhanceJobResponseBody</p>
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
             * <p>The ID of the artifact, which is the media asset ID. This parameter is returned when the artifact status is completed.</p>
             * 
             * <strong>example:</strong>
             * <p>1980</p>
             */
            public Builder assetId(String assetId) {
                this.assetId = assetId;
                return this;
            }

            /**
             * <p>The name of the artifact. The name remains consistent across calls.</p>
             * 
             * <strong>example:</strong>
             * <p>test_00x</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The status of the artifact. Valid values: generating, completed, and failed.</p>
             * 
             * <strong>example:</strong>
             * <p>generating</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The asset type. Valid value: video.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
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
     * {@link SubmitVideoEnhanceJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitVideoEnhanceJobResponseBody</p>
     */
    public static class Job extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Codec")
        private String codec;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("Model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TargetShortEdge")
        private Integer targetShortEdge;

        private Job(Builder builder) {
            this.codec = builder.codec;
            this.jobId = builder.jobId;
            this.mediaId = builder.mediaId;
            this.model = builder.model;
            this.name = builder.name;
            this.status = builder.status;
            this.targetShortEdge = builder.targetShortEdge;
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
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return targetShortEdge
         */
        public Integer getTargetShortEdge() {
            return this.targetShortEdge;
        }

        public static final class Builder {
            private String codec; 
            private String jobId; 
            private String mediaId; 
            private String model; 
            private String name; 
            private String status; 
            private Integer targetShortEdge; 

            private Builder() {
            } 

            private Builder(Job model) {
                this.codec = model.codec;
                this.jobId = model.jobId;
                this.mediaId = model.mediaId;
                this.model = model.model;
                this.name = model.name;
                this.status = model.status;
                this.targetShortEdge = model.targetShortEdge;
            } 

            /**
             * <p>The output codec. Valid values: <code>H264</code> and <code>H265</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>H264</p>
             */
            public Builder codec(String codec) {
                this.codec = codec;
                return this;
            }

            /**
             * <p>The ID of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789abcdef0123456789abcdef</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The media asset ID in Wanjing Yike.</p>
             * 
             * <strong>example:</strong>
             * <p>c77204b0b30671f1a21be7f6c5496302</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The enhancement model type. Valid value: <code>WonderVSR-Pro</code>. This parameter is returned only if the Model parameter is specified when the task is submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>WonderVSR-Pro</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The name of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The status of the task. Valid values:</p>
             * <ul>
             * <li>Init: The task is initialized.</li>
             * <li>Processing: The task is running.</li>
             * <li>Success: The task is successful.</li>
             * <li>Fail: The task failed.</li>
             * <li>Cancelled: The task is canceled.</li>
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
             * <p>The target short edge of the resolution.</p>
             * 
             * <strong>example:</strong>
             * <p>720</p>
             */
            public Builder targetShortEdge(Integer targetShortEdge) {
                this.targetShortEdge = targetShortEdge;
                return this;
            }

            public Job build() {
                return new Job(this);
            } 

        } 

    }
}
