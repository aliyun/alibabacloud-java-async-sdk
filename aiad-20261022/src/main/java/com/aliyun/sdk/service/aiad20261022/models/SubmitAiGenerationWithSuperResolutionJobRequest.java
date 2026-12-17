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
 * {@link SubmitAiGenerationWithSuperResolutionJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitAiGenerationWithSuperResolutionJobRequest</p>
 */
public class SubmitAiGenerationWithSuperResolutionJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AspectRatio")
    private String aspectRatio;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Duration")
    @com.aliyun.core.annotation.Validation(maximum = 45, minimum = 2)
    private Integer duration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InputAssets")
    private java.util.List<InputAssets> inputAssets;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobParams")
    private JobParams jobParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Model")
    @com.aliyun.core.annotation.Validation(required = true)
    private String model;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Prompt")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 10000, minLength = 1)
    private String prompt;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resolution")
    private String resolution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SuperResolution")
    @com.aliyun.core.annotation.Validation(required = true)
    private SuperResolution superResolution;

    private SubmitAiGenerationWithSuperResolutionJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.aspectRatio = builder.aspectRatio;
        this.clientToken = builder.clientToken;
        this.duration = builder.duration;
        this.inputAssets = builder.inputAssets;
        this.jobParams = builder.jobParams;
        this.jobType = builder.jobType;
        this.model = builder.model;
        this.prompt = builder.prompt;
        this.resolution = builder.resolution;
        this.superResolution = builder.superResolution;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitAiGenerationWithSuperResolutionJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return aspectRatio
     */
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return duration
     */
    public Integer getDuration() {
        return this.duration;
    }

    /**
     * @return inputAssets
     */
    public java.util.List<InputAssets> getInputAssets() {
        return this.inputAssets;
    }

    /**
     * @return jobParams
     */
    public JobParams getJobParams() {
        return this.jobParams;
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
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    /**
     * @return resolution
     */
    public String getResolution() {
        return this.resolution;
    }

    /**
     * @return superResolution
     */
    public SuperResolution getSuperResolution() {
        return this.superResolution;
    }

    public static final class Builder extends Request.Builder<SubmitAiGenerationWithSuperResolutionJobRequest, Builder> {
        private String regionId; 
        private String aspectRatio; 
        private String clientToken; 
        private Integer duration; 
        private java.util.List<InputAssets> inputAssets; 
        private JobParams jobParams; 
        private String jobType; 
        private String model; 
        private String prompt; 
        private String resolution; 
        private SuperResolution superResolution; 

        private Builder() {
            super();
        } 

        private Builder(SubmitAiGenerationWithSuperResolutionJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.aspectRatio = request.aspectRatio;
            this.clientToken = request.clientToken;
            this.duration = request.duration;
            this.inputAssets = request.inputAssets;
            this.jobParams = request.jobParams;
            this.jobType = request.jobType;
            this.model = request.model;
            this.prompt = request.prompt;
            this.resolution = request.resolution;
            this.superResolution = request.superResolution;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The aspect ratio of the original video. A value of adaptive indicates an adaptive aspect ratio. If omitted, the default value of the selected model is used.</p>
         * 
         * <strong>example:</strong>
         * <p>16:9</p>
         */
        public Builder aspectRatio(String aspectRatio) {
            this.putQueryParameter("AspectRatio", aspectRatio);
            this.aspectRatio = aspectRatio;
            return this;
        }

        /**
         * <p>The idempotency token. It can contain up to 128 characters and cannot contain control characters. Reuse the original value when retrying. Even if other parameters change, the same token still returns the job ID of the first submission. Use a new value when creating a new job.</p>
         * 
         * <strong>example:</strong>
         * <p>e82480b0-a497-4c8c-a156-a96f44484ee1</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The duration of the original video, in seconds. The HappyWan series supports 2 to 45 seconds, and the Wan 3.0 series supports 2 to 30 seconds. The specific value range and default value depend on the selected model and generation method.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder duration(Integer duration) {
            this.putQueryParameter("Duration", duration);
            this.duration = duration;
            return this;
        }

        /**
         * <p>The list of input materials. Do not pass this parameter for text_to_video. Pass one first-frame image for image_to_video. Pass one first-frame image and one last-frame image for first_last_frame. Pass 1 to 20 reference materials in total for reference_to_video. The maximum number of each type depends on the model.</p>
         */
        public Builder inputAssets(java.util.List<InputAssets> inputAssets) {
            String inputAssetsShrink = shrink(inputAssets, "InputAssets", "json");
            this.putQueryParameter("InputAssets", inputAssetsShrink);
            this.inputAssets = inputAssets;
            return this;
        }

        /**
         * <p>The generation parameters for the original video. The HappyWan series supports EnableAudio and Watermark. The Wan 3.0 series also supports Seed and PromptExtend.</p>
         */
        public Builder jobParams(JobParams jobParams) {
            String jobParamsShrink = shrink(jobParams, "JobParams", "json");
            this.putQueryParameter("JobParams", jobParamsShrink);
            this.jobParams = jobParams;
            return this;
        }

        /**
         * <p>The generation method for the original video. Provide the corresponding InputAssets materials based on the selected method.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>image_to_video</p>
         */
        public Builder jobType(String jobType) {
            this.putQueryParameter("JobType", jobType);
            this.jobType = jobType;
            return this;
        }

        /**
         * <p>The model used to generate the original video. Valid values: happywan, happywan-prime, wan3.0-video, and wan3.0-video-prime. The available models and their supported generation methods depend on the current environment.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>wan3.0-video-prime</p>
         */
        public Builder model(String model) {
            this.putQueryParameter("Model", model);
            this.model = model;
            return this;
        }

        /**
         * <p>The prompt used to generate the video. It cannot be entirely blank and can contain up to 10,000 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>A blue paper boat drifts slowly on the water surface, with the camera moving steadily forward</p>
         */
        public Builder prompt(String prompt) {
            this.putQueryParameter("Prompt", prompt);
            this.prompt = prompt;
            return this;
        }

        /**
         * <p>The resolution of the original video. Valid values: 480P, 720P, and 1080P. If omitted, the default value for the selected model and generation method is used.</p>
         * 
         * <strong>example:</strong>
         * <p>720P</p>
         */
        public Builder resolution(String resolution) {
            this.putQueryParameter("Resolution", resolution);
            this.resolution = resolution;
            return this;
        }

        /**
         * <p>The parameters for performing super-resolution on the generated video. TargetResolution must be specified.</p>
         * <p>This parameter is required.</p>
         */
        public Builder superResolution(SuperResolution superResolution) {
            String superResolutionShrink = shrink(superResolution, "SuperResolution", "json");
            this.putQueryParameter("SuperResolution", superResolutionShrink);
            this.superResolution = superResolution;
            return this;
        }

        @Override
        public SubmitAiGenerationWithSuperResolutionJobRequest build() {
            return new SubmitAiGenerationWithSuperResolutionJobRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitAiGenerationWithSuperResolutionJobRequest} extends {@link TeaModel}
     *
     * <p>SubmitAiGenerationWithSuperResolutionJobRequest</p>
     */
    public static class InputAssets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Index")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer index;

        @com.aliyun.core.annotation.NameInMap("MediaId")
        @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
        private String mediaId;

        @com.aliyun.core.annotation.NameInMap("Slot")
        @com.aliyun.core.annotation.Validation(required = true)
        private String slot;

        @com.aliyun.core.annotation.NameInMap("UploadRecordId")
        private String uploadRecordId;

        private InputAssets(Builder builder) {
            this.index = builder.index;
            this.mediaId = builder.mediaId;
            this.slot = builder.slot;
            this.uploadRecordId = builder.uploadRecordId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputAssets create() {
            return builder().build();
        }

        /**
         * @return index
         */
        public Integer getIndex() {
            return this.index;
        }

        /**
         * @return mediaId
         */
        public String getMediaId() {
            return this.mediaId;
        }

        /**
         * @return slot
         */
        public String getSlot() {
            return this.slot;
        }

        /**
         * @return uploadRecordId
         */
        public String getUploadRecordId() {
            return this.uploadRecordId;
        }

        public static final class Builder {
            private Integer index; 
            private String mediaId; 
            private String slot; 
            private String uploadRecordId; 

            private Builder() {
            } 

            private Builder(InputAssets model) {
                this.index = model.index;
                this.mediaId = model.mediaId;
                this.slot = model.slot;
                this.uploadRecordId = model.uploadRecordId;
            } 

            /**
             * <p>The serial number of the material, which must be a non-negative integer. Serial numbers under the same Slot cannot be duplicated.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder index(Integer index) {
                this.index = index;
                return this;
            }

            /**
             * <p>The ID of the registered and accessible material. Pass the media asset ID. Do not use a URL instead.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>d4eb4610c6f271f1a20de6e6c4586301</p>
             */
            public Builder mediaId(String mediaId) {
                this.mediaId = mediaId;
                return this;
            }

            /**
             * <p>The purpose of the material. Use first_frame and last_frame for the first and last frames, respectively. Use reference_image, reference_video, and reference_audio for reference images, videos, and audio, respectively.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>first_frame</p>
             */
            public Builder slot(String slot) {
                this.slot = slot;
                return this;
            }

            /**
             * <p>The upload record ID. If specified, it must correspond to the MediaId of this item.</p>
             * 
             * <strong>example:</strong>
             * <p>upl_ed0a64b584be4f97911a252435e4f3aa</p>
             */
            public Builder uploadRecordId(String uploadRecordId) {
                this.uploadRecordId = uploadRecordId;
                return this;
            }

            public InputAssets build() {
                return new InputAssets(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitAiGenerationWithSuperResolutionJobRequest} extends {@link TeaModel}
     *
     * <p>SubmitAiGenerationWithSuperResolutionJobRequest</p>
     */
    public static class JobParams extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableAudio")
        private Boolean enableAudio;

        @com.aliyun.core.annotation.NameInMap("PromptExtend")
        private Boolean promptExtend;

        @com.aliyun.core.annotation.NameInMap("Seed")
        private Long seed;

        @com.aliyun.core.annotation.NameInMap("Watermark")
        private Boolean watermark;

        private JobParams(Builder builder) {
            this.enableAudio = builder.enableAudio;
            this.promptExtend = builder.promptExtend;
            this.seed = builder.seed;
            this.watermark = builder.watermark;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobParams create() {
            return builder().build();
        }

        /**
         * @return enableAudio
         */
        public Boolean getEnableAudio() {
            return this.enableAudio;
        }

        /**
         * @return promptExtend
         */
        public Boolean getPromptExtend() {
            return this.promptExtend;
        }

        /**
         * @return seed
         */
        public Long getSeed() {
            return this.seed;
        }

        /**
         * @return watermark
         */
        public Boolean getWatermark() {
            return this.watermark;
        }

        public static final class Builder {
            private Boolean enableAudio; 
            private Boolean promptExtend; 
            private Long seed; 
            private Boolean watermark; 

            private Builder() {
            } 

            private Builder(JobParams model) {
                this.enableAudio = model.enableAudio;
                this.promptExtend = model.promptExtend;
                this.seed = model.seed;
                this.watermark = model.watermark;
            } 

            /**
             * <p>Specifies whether to generate audio.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableAudio(Boolean enableAudio) {
                this.enableAudio = enableAudio;
                return this;
            }

            /**
             * <p>Specifies whether to automatically expand the prompt. This parameter applies only to the Wan 3.0 series and is enabled by default.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder promptExtend(Boolean promptExtend) {
                this.promptExtend = promptExtend;
                return this;
            }

            /**
             * <p>The random seed. This parameter applies only to the Wan 3.0 series.</p>
             * 
             * <strong>example:</strong>
             * <p>58342031</p>
             */
            public Builder seed(Long seed) {
                this.seed = seed;
                return this;
            }

            /**
             * <p>Specifies whether to add the watermark of the generation model. This setting does not change the watermark rules of the platform.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder watermark(Boolean watermark) {
                this.watermark = watermark;
                return this;
            }

            public JobParams build() {
                return new JobParams(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitAiGenerationWithSuperResolutionJobRequest} extends {@link TeaModel}
     *
     * <p>SubmitAiGenerationWithSuperResolutionJobRequest</p>
     */
    public static class SuperResolution extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlgoType")
        private String algoType;

        @com.aliyun.core.annotation.NameInMap("Strength")
        private String strength;

        @com.aliyun.core.annotation.NameInMap("TargetResolution")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer targetResolution;

        private SuperResolution(Builder builder) {
            this.algoType = builder.algoType;
            this.strength = builder.strength;
            this.targetResolution = builder.targetResolution;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperResolution create() {
            return builder().build();
        }

        /**
         * @return algoType
         */
        public String getAlgoType() {
            return this.algoType;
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

        public static final class Builder {
            private String algoType; 
            private String strength; 
            private Integer targetResolution; 

            private Builder() {
            } 

            private Builder(SuperResolution model) {
                this.algoType = model.algoType;
                this.strength = model.strength;
                this.targetResolution = model.targetResolution;
            } 

            /**
             * <p>The super-resolution algorithm. A value of standard indicates the standard algorithm, and pro indicates the professional enhancement algorithm. Default value: pro.</p>
             * 
             * <strong>example:</strong>
             * <p>pro</p>
             */
            public Builder algoType(String algoType) {
                this.algoType = algoType;
                return this;
            }

            /**
             * <p>The enhancement strength. This parameter is optional only when AlgoType is set to pro. Valid values: low, mid, and high. Default value: mid. Omit this parameter when standard is used.</p>
             * 
             * <strong>example:</strong>
             * <p>mid</p>
             */
            public Builder strength(String strength) {
                this.strength = strength;
                return this;
            }

            /**
             * <p>The number of pixels for the short side of the final video. This parameter is required. Valid values: 720, 1080, 1440, 2160, and 4320. For example, pass 2160 for a 16:9 4K video.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2160</p>
             */
            public Builder targetResolution(Integer targetResolution) {
                this.targetResolution = targetResolution;
                return this;
            }

            public SuperResolution build() {
                return new SuperResolution(this);
            } 

        } 

    }
}
