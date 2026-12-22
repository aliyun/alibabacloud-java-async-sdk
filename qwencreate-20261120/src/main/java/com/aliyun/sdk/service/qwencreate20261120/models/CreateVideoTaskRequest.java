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
 * {@link CreateVideoTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateVideoTaskRequest</p>
 */
public class CreateVideoTaskRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("input")
    @com.aliyun.core.annotation.Validation(required = true)
    private Input input;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("model")
    @com.aliyun.core.annotation.Validation(required = true)
    private String model;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("parameters")
    private Parameters parameters;

    private CreateVideoTaskRequest(Builder builder) {
        super(builder);
        this.input = builder.input;
        this.model = builder.model;
        this.parameters = builder.parameters;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVideoTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return input
     */
    public Input getInput() {
        return this.input;
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return parameters
     */
    public Parameters getParameters() {
        return this.parameters;
    }

    public static final class Builder extends Request.Builder<CreateVideoTaskRequest, Builder> {
        private Input input; 
        private String model; 
        private Parameters parameters; 

        private Builder() {
            super();
        } 

        private Builder(CreateVideoTaskRequest request) {
            super(request);
            this.input = request.input;
            this.model = request.model;
            this.parameters = request.parameters;
        } 

        /**
         * <p>The video generation input. You must provide at least one of the text prompt (prompt) or the reference media (media). You can also provide both.</p>
         * <p>This parameter is required.</p>
         */
        public Builder input(Input input) {
            this.putBodyParameter("input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>The required model name. Valid values: c_qwen_video, c_qwen_video_lite, c_qwen_video_turbo, c_qwen_video_1.0, and c_qwen_video_turbo_1.0.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c_qwen_video</p>
         */
        public Builder model(String model) {
            this.putBodyParameter("model", model);
            this.model = model;
            return this;
        }

        /**
         * <p>The optional video generation parameters used to set the target duration and the resolution supported by the model.</p>
         */
        public Builder parameters(Parameters parameters) {
            this.putBodyParameter("parameters", parameters);
            this.parameters = parameters;
            return this;
        }

        @Override
        public CreateVideoTaskRequest build() {
            return new CreateVideoTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateVideoTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateVideoTaskRequest</p>
     */
    public static class Media extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        private Media(Builder builder) {
            this.type = builder.type;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Media create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String type; 
            private String url; 

            private Builder() {
            } 

            private Builder(Media model) {
                this.type = model.type;
                this.url = model.url;
            } 

            /**
             * <p>The purpose of the media. Valid values: first_frame (first frame image), last_frame (last frame image), reference_image (reference image), reference_video (reference video), and reference_audio (reference audio).</p>
             * 
             * <strong>example:</strong>
             * <p>first_frame</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The public HTTP or HTTPS URL of the reference media. The file content must match the media purpose specified by type.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/product.jpg">https://example.com/product.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Media build() {
                return new Media(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateVideoTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateVideoTaskRequest</p>
     */
    public static class Input extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("media")
        private java.util.List<Media> media;

        @com.aliyun.core.annotation.NameInMap("prompt")
        private String prompt;

        private Input(Builder builder) {
            this.media = builder.media;
            this.prompt = builder.prompt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Input create() {
            return builder().build();
        }

        /**
         * @return media
         */
        public java.util.List<Media> getMedia() {
            return this.media;
        }

        /**
         * @return prompt
         */
        public String getPrompt() {
            return this.prompt;
        }

        public static final class Builder {
            private java.util.List<Media> media; 
            private String prompt; 

            private Builder() {
            } 

            private Builder(Input model) {
                this.media = model.media;
                this.prompt = model.prompt;
            } 

            /**
             * <p>The list of reference media. For each item, use type to specify the media purpose and url to specify the file address. This parameter can be omitted when using text-only generation.</p>
             */
            public Builder media(java.util.List<Media> media) {
                this.media = media;
                return this;
            }

            /**
             * <p>The description of the desired scene, action, or camera shot to generate. This parameter is required when no reference media is provided.</p>
             * 
             * <strong>example:</strong>
             * <p>Showcase product appearance</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            public Input build() {
                return new Input(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateVideoTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateVideoTaskRequest</p>
     */
    public static class Parameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("aiWatermark")
        private Boolean aiWatermark;

        @com.aliyun.core.annotation.NameInMap("audio")
        private Boolean audio;

        @com.aliyun.core.annotation.NameInMap("brandWatermark")
        private Boolean brandWatermark;

        @com.aliyun.core.annotation.NameInMap("duration")
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("outputFormat")
        private String outputFormat;

        @com.aliyun.core.annotation.NameInMap("ratio")
        private String ratio;

        @com.aliyun.core.annotation.NameInMap("referenceTaskType")
        private String referenceTaskType;

        @com.aliyun.core.annotation.NameInMap("resolution")
        private String resolution;

        @com.aliyun.core.annotation.NameInMap("returnLastFrame")
        private Boolean returnLastFrame;

        @com.aliyun.core.annotation.NameInMap("seed")
        private Integer seed;

        private Parameters(Builder builder) {
            this.aiWatermark = builder.aiWatermark;
            this.audio = builder.audio;
            this.brandWatermark = builder.brandWatermark;
            this.duration = builder.duration;
            this.outputFormat = builder.outputFormat;
            this.ratio = builder.ratio;
            this.referenceTaskType = builder.referenceTaskType;
            this.resolution = builder.resolution;
            this.returnLastFrame = builder.returnLastFrame;
            this.seed = builder.seed;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameters create() {
            return builder().build();
        }

        /**
         * @return aiWatermark
         */
        public Boolean getAiWatermark() {
            return this.aiWatermark;
        }

        /**
         * @return audio
         */
        public Boolean getAudio() {
            return this.audio;
        }

        /**
         * @return brandWatermark
         */
        public Boolean getBrandWatermark() {
            return this.brandWatermark;
        }

        /**
         * @return duration
         */
        public Integer getDuration() {
            return this.duration;
        }

        /**
         * @return outputFormat
         */
        public String getOutputFormat() {
            return this.outputFormat;
        }

        /**
         * @return ratio
         */
        public String getRatio() {
            return this.ratio;
        }

        /**
         * @return referenceTaskType
         */
        public String getReferenceTaskType() {
            return this.referenceTaskType;
        }

        /**
         * @return resolution
         */
        public String getResolution() {
            return this.resolution;
        }

        /**
         * @return returnLastFrame
         */
        public Boolean getReturnLastFrame() {
            return this.returnLastFrame;
        }

        /**
         * @return seed
         */
        public Integer getSeed() {
            return this.seed;
        }

        public static final class Builder {
            private Boolean aiWatermark; 
            private Boolean audio; 
            private Boolean brandWatermark; 
            private Integer duration; 
            private String outputFormat; 
            private String ratio; 
            private String referenceTaskType; 
            private String resolution; 
            private Boolean returnLastFrame; 
            private Integer seed; 

            private Builder() {
            } 

            private Builder(Parameters model) {
                this.aiWatermark = model.aiWatermark;
                this.audio = model.audio;
                this.brandWatermark = model.brandWatermark;
                this.duration = model.duration;
                this.outputFormat = model.outputFormat;
                this.ratio = model.ratio;
                this.referenceTaskType = model.referenceTaskType;
                this.resolution = model.resolution;
                this.returnLastFrame = model.returnLastFrame;
                this.seed = model.seed;
            } 

            /**
             * <p>Specifies whether to add an AI watermark to the output video. Set this parameter to true to enable the feature, or set it to false or leave it empty to disable the feature. This feature can be enabled simultaneously with brandWatermark.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder aiWatermark(Boolean aiWatermark) {
                this.aiWatermark = aiWatermark;
                return this;
            }

            /**
             * <p>Specifies whether to generate audio. Default value: true. A value of true indicates that audio is generated, and a value of false indicates that audio is not generated.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder audio(Boolean audio) {
                this.audio = audio;
                return this;
            }

            /**
             * <p>Specifies whether to add a brand watermark to the output video. Set this parameter to true to enable the feature, or set it to false or leave it empty to disable the feature. This feature can be enabled simultaneously with aiWatermark.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder brandWatermark(Boolean brandWatermark) {
                this.brandWatermark = brandWatermark;
                return this;
            }

            /**
             * <p>The video duration in seconds. For c_qwen_video, c_qwen_video_lite, and c_qwen_video_turbo, valid values are integers from 2 to 30, and the default value is 5. For c_qwen_video_1.0 and c_qwen_video_turbo_1.0, valid values are integers from 2 to 45, and the default value is -1. For all models, you can set this parameter to -1 to enable smart duration.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The video output format. Valid values: mp4 and mov. This parameter is supported only by c_qwen_video_1.0 and c_qwen_video_turbo_1.0.</p>
             * 
             * <strong>example:</strong>
             * <p>mp4</p>
             */
            public Builder outputFormat(String outputFormat) {
                this.outputFormat = outputFormat;
                return this;
            }

            /**
             * <p>The video aspect ratio. Valid values: adaptive, 16:9, 9:16, 4:3, 3:4, and 1:1. c_qwen_video_1.0 and c_qwen_video_turbo_1.0 also support 21:9.</p>
             * 
             * <strong>example:</strong>
             * <p>16:9</p>
             */
            public Builder ratio(String ratio) {
                this.ratio = ratio;
                return this;
            }

            /**
             * <p>The reference task type. Valid values: auto (default), reference (reference generation), edit (editing), and extend (extension). This parameter is supported only by c_qwen_video_1.0 and c_qwen_video_turbo_1.0.</p>
             * 
             * <strong>example:</strong>
             * <p>auto</p>
             */
            public Builder referenceTaskType(String referenceTaskType) {
                this.referenceTaskType = referenceTaskType;
                return this;
            }

            /**
             * <p>The output resolution. Default value: 1080P. c_qwen_video_lite supports 720P and 1080P. Other models support 480P, 720P, and 1080P.</p>
             * 
             * <strong>example:</strong>
             * <p>720P</p>
             */
            public Builder resolution(String resolution) {
                this.resolution = resolution;
                return this;
            }

            /**
             * <p>Specifies whether to return the last frame image. Default value: false. This parameter is supported only by c_qwen_video_1.0 and c_qwen_video_turbo_1.0.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder returnLastFrame(Boolean returnLastFrame) {
                this.returnLastFrame = returnLastFrame;
                return this;
            }

            /**
             * <p>The random seed. Valid values are integers from 0 to 2147483647.</p>
             * 
             * <strong>example:</strong>
             * <p>42</p>
             */
            public Builder seed(Integer seed) {
                this.seed = seed;
                return this;
            }

            public Parameters build() {
                return new Parameters(this);
            } 

        } 

    }
}
