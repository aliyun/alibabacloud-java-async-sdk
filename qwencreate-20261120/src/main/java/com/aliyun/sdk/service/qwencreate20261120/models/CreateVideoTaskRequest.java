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
         * <p>The input for video generation. You must provide at least the prompt parameter, the media parameter, or both.</p>
         * <p>This parameter is required.</p>
         */
        public Builder input(Input input) {
            this.putBodyParameter("input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>The identifier of the video generation model. Valid values: <code>c_qwen_video</code>, <code>c_qwen_video_lite</code>, and <code>c_qwen_video_turbo</code>. You must also specify parameters.resolution.</p>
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
             * <p>The purpose of the media. Valid values: <code>first_frame</code> for the first frame image, <code>last_frame</code> for the last frame image, <code>reference_image</code> for the reference image, <code>reference_video</code> for the reference video, and <code>reference_audio</code> for the reference audio.</p>
             * 
             * <strong>example:</strong>
             * <p>first_frame</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The public HTTP or HTTPS URL of the reference media item. The file content must match the media purpose specified by the type parameter.</p>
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
             * <p>The list of reference media. For each item, use the type parameter to specify the media purpose and the url parameter to specify the file address. This parameter can be omitted when using text-only generation.</p>
             */
            public Builder media(java.util.List<Media> media) {
                this.media = media;
                return this;
            }

            /**
             * <p>The description of the desired scenes, actions, or shots to generate. The maximum length is 5,000 characters. This parameter is required if no reference media is provided.</p>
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

        @com.aliyun.core.annotation.NameInMap("brandWatermark")
        private Boolean brandWatermark;

        @com.aliyun.core.annotation.NameInMap("duration")
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("resolution")
        private String resolution;

        private Parameters(Builder builder) {
            this.aiWatermark = builder.aiWatermark;
            this.brandWatermark = builder.brandWatermark;
            this.duration = builder.duration;
            this.resolution = builder.resolution;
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
         * @return resolution
         */
        public String getResolution() {
            return this.resolution;
        }

        public static final class Builder {
            private Boolean aiWatermark; 
            private Boolean brandWatermark; 
            private Integer duration; 
            private String resolution; 

            private Builder() {
            } 

            private Builder(Parameters model) {
                this.aiWatermark = model.aiWatermark;
                this.brandWatermark = model.brandWatermark;
                this.duration = model.duration;
                this.resolution = model.resolution;
            } 

            /**
             * <p>Specifies whether to add an AI watermark to the output video. Set to <code>true</code> to enable, or set to <code>false</code> or omit to disable. This can be enabled simultaneously with brandWatermark.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder aiWatermark(Boolean aiWatermark) {
                this.aiWatermark = aiWatermark;
                return this;
            }

            /**
             * <p>Specifies whether to add a brand watermark to the output video. Set to <code>true</code> to enable, or set to <code>false</code> or omit to disable. This can be enabled simultaneously with aiWatermark.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder brandWatermark(Boolean brandWatermark) {
                this.brandWatermark = brandWatermark;
                return this;
            }

            /**
             * <p>The target video duration in seconds. Default value: 5. You can specify an integer from 2 to 30, or specify <code>-1</code> to let the model determine the duration.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The target video resolution. This parameter is required by the server. <code>c_qwen_video</code> and <code>c_qwen_video_turbo</code> support <code>480P</code>, <code>720P</code>, and <code>1080P</code>. <code>c_qwen_video_lite</code> supports <code>720P</code> and <code>1080P</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>720P</p>
             */
            public Builder resolution(String resolution) {
                this.resolution = resolution;
                return this;
            }

            public Parameters build() {
                return new Parameters(this);
            } 

        } 

    }
}
