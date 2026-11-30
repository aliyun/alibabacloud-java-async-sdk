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
 * {@link CreateViralReplicaTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateViralReplicaTaskRequest</p>
 */
public class CreateViralReplicaTaskRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("input")
    @com.aliyun.core.annotation.Validation(required = true)
    private Input input;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("parameters")
    @com.aliyun.core.annotation.Validation(required = true)
    private Parameters parameters;

    private CreateViralReplicaTaskRequest(Builder builder) {
        super(builder);
        this.input = builder.input;
        this.parameters = builder.parameters;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateViralReplicaTaskRequest create() {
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
     * @return parameters
     */
    public Parameters getParameters() {
        return this.parameters;
    }

    public static final class Builder extends Request.Builder<CreateViralReplicaTaskRequest, Builder> {
        private Input input; 
        private Parameters parameters; 

        private Builder() {
            super();
        } 

        private Builder(CreateViralReplicaTaskRequest request) {
            super(request);
            this.input = request.input;
            this.parameters = request.parameters;
        } 

        /**
         * <p>The input materials and customization requirements for the replication task. You must provide a main reference video and product images. You can also add character materials, brand logos, other reference images, and text descriptions.</p>
         * <p>This parameter is required.</p>
         */
        public Builder input(Input input) {
            this.putBodyParameter("input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>The output requirements for the replicated video. You must specify the resolution, aspect ratio, language, and subtitle toggle. You can also specify the target duration.</p>
         * <p>This parameter is required.</p>
         */
        public Builder parameters(Parameters parameters) {
            this.putBodyParameter("parameters", parameters);
            this.parameters = parameters;
            return this;
        }

        @Override
        public CreateViralReplicaTaskRequest build() {
            return new CreateViralReplicaTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateViralReplicaTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateViralReplicaTaskRequest</p>
     */
    public static class LogoImage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("url")
        @com.aliyun.core.annotation.Validation(required = true)
        private String url;

        private LogoImage(Builder builder) {
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LogoImage create() {
            return builder().build();
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String url; 

            private Builder() {
            } 

            private Builder(LogoImage model) {
                this.url = model.url;
            } 

            /**
             * <p>The public HTTP or HTTPS URL of the brand logo image. The file size must not exceed 20 MiB.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/logo.png">https://example.com/logo.png</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public LogoImage build() {
                return new LogoImage(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateViralReplicaTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateViralReplicaTaskRequest</p>
     */
    public static class OtherImage extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("url")
        @com.aliyun.core.annotation.Validation(required = true)
        private String url;

        private OtherImage(Builder builder) {
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OtherImage create() {
            return builder().build();
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String url; 

            private Builder() {
            } 

            private Builder(OtherImage model) {
                this.url = model.url;
            } 

            /**
             * <p>The public HTTP or HTTPS URL of the other reference image. The file size must not exceed 20 MiB.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/scene.jpg">https://example.com/scene.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public OtherImage build() {
                return new OtherImage(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateViralReplicaTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateViralReplicaTaskRequest</p>
     */
    public static class ProductImages extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("url")
        @com.aliyun.core.annotation.Validation(required = true)
        private String url;

        private ProductImages(Builder builder) {
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProductImages create() {
            return builder().build();
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String url; 

            private Builder() {
            } 

            private Builder(ProductImages model) {
                this.url = model.url;
            } 

            /**
             * <p>The public HTTP or HTTPS URL of the product image. The size of a single image must not exceed 20 MiB.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/product.jpg">https://example.com/product.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public ProductImages build() {
                return new ProductImages(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateViralReplicaTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateViralReplicaTaskRequest</p>
     */
    public static class RoleMaterials extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        @com.aliyun.core.annotation.NameInMap("url")
        @com.aliyun.core.annotation.Validation(required = true)
        private String url;

        private RoleMaterials(Builder builder) {
            this.type = builder.type;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RoleMaterials create() {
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

            private Builder(RoleMaterials model) {
                this.type = model.type;
                this.url = model.url;
            } 

            /**
             * <p>The type of the character reference material. image indicates an image, and video indicates a video.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>image</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The public HTTP or HTTPS URL of the character reference material. The size of an image must not exceed 20 MiB. The size of a video must not exceed 200 MiB, and its duration must not exceed 15 seconds.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/role.jpg">https://example.com/role.jpg</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public RoleMaterials build() {
                return new RoleMaterials(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateViralReplicaTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateViralReplicaTaskRequest</p>
     */
    public static class Input extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("logoImage")
        private LogoImage logoImage;

        @com.aliyun.core.annotation.NameInMap("otherImage")
        private OtherImage otherImage;

        @com.aliyun.core.annotation.NameInMap("productImages")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<ProductImages> productImages;

        @com.aliyun.core.annotation.NameInMap("prompt")
        private String prompt;

        @com.aliyun.core.annotation.NameInMap("roleMaterials")
        private java.util.List<RoleMaterials> roleMaterials;

        @com.aliyun.core.annotation.NameInMap("videoUrl")
        @com.aliyun.core.annotation.Validation(required = true)
        private String videoUrl;

        private Input(Builder builder) {
            this.logoImage = builder.logoImage;
            this.otherImage = builder.otherImage;
            this.productImages = builder.productImages;
            this.prompt = builder.prompt;
            this.roleMaterials = builder.roleMaterials;
            this.videoUrl = builder.videoUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Input create() {
            return builder().build();
        }

        /**
         * @return logoImage
         */
        public LogoImage getLogoImage() {
            return this.logoImage;
        }

        /**
         * @return otherImage
         */
        public OtherImage getOtherImage() {
            return this.otherImage;
        }

        /**
         * @return productImages
         */
        public java.util.List<ProductImages> getProductImages() {
            return this.productImages;
        }

        /**
         * @return prompt
         */
        public String getPrompt() {
            return this.prompt;
        }

        /**
         * @return roleMaterials
         */
        public java.util.List<RoleMaterials> getRoleMaterials() {
            return this.roleMaterials;
        }

        /**
         * @return videoUrl
         */
        public String getVideoUrl() {
            return this.videoUrl;
        }

        public static final class Builder {
            private LogoImage logoImage; 
            private OtherImage otherImage; 
            private java.util.List<ProductImages> productImages; 
            private String prompt; 
            private java.util.List<RoleMaterials> roleMaterials; 
            private String videoUrl; 

            private Builder() {
            } 

            private Builder(Input model) {
                this.logoImage = model.logoImage;
                this.otherImage = model.otherImage;
                this.productImages = model.productImages;
                this.prompt = model.prompt;
                this.roleMaterials = model.roleMaterials;
                this.videoUrl = model.videoUrl;
            } 

            /**
             * <p>The optional brand logo image, provided through the url.</p>
             */
            public Builder logoImage(LogoImage logoImage) {
                this.logoImage = logoImage;
                return this;
            }

            /**
             * <p>The optional other reference image, such as a scene image, provided through the url.</p>
             */
            public Builder otherImage(OtherImage otherImage) {
                this.otherImage = otherImage;
                return this;
            }

            /**
             * <p>The list of product images to be displayed in the replicated video. This parameter is required. You can specify 1 to 5 images. For each item, provide the url of the image.</p>
             * <p>This parameter is required.</p>
             */
            public Builder productImages(java.util.List<ProductImages> productImages) {
                this.productImages = productImages;
                return this;
            }

            /**
             * <p>The supplementary requirements for the replicated video, such as the product features to be highlighted. This parameter is optional and can contain up to 1,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Showcase the provided product</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The optional list of character reference materials. You can specify up to 3 items in total, including at most 1 video. The remaining items can be images.</p>
             */
            public Builder roleMaterials(java.util.List<RoleMaterials> roleMaterials) {
                this.roleMaterials = roleMaterials;
                return this;
            }

            /**
             * <p>The public HTTP or HTTPS URL of the main reference video used to guide the replication. The duration must be greater than 0 and no more than 60 seconds. The file size must not exceed 200 MiB.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://example.com/reference.mp4">https://example.com/reference.mp4</a></p>
             */
            public Builder videoUrl(String videoUrl) {
                this.videoUrl = videoUrl;
                return this;
            }

            public Input build() {
                return new Input(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateViralReplicaTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateViralReplicaTaskRequest</p>
     */
    public static class Parameters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("aiWatermark")
        private Boolean aiWatermark;

        @com.aliyun.core.annotation.NameInMap("brandWatermark")
        private Boolean brandWatermark;

        @com.aliyun.core.annotation.NameInMap("duration")
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("language")
        @com.aliyun.core.annotation.Validation(required = true)
        private String language;

        @com.aliyun.core.annotation.NameInMap("resolution")
        @com.aliyun.core.annotation.Validation(required = true)
        private String resolution;

        @com.aliyun.core.annotation.NameInMap("size")
        @com.aliyun.core.annotation.Validation(required = true)
        private String size;

        @com.aliyun.core.annotation.NameInMap("subtitle")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean subtitle;

        private Parameters(Builder builder) {
            this.aiWatermark = builder.aiWatermark;
            this.brandWatermark = builder.brandWatermark;
            this.duration = builder.duration;
            this.language = builder.language;
            this.resolution = builder.resolution;
            this.size = builder.size;
            this.subtitle = builder.subtitle;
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
         * @return language
         */
        public String getLanguage() {
            return this.language;
        }

        /**
         * @return resolution
         */
        public String getResolution() {
            return this.resolution;
        }

        /**
         * @return size
         */
        public String getSize() {
            return this.size;
        }

        /**
         * @return subtitle
         */
        public Boolean getSubtitle() {
            return this.subtitle;
        }

        public static final class Builder {
            private Boolean aiWatermark; 
            private Boolean brandWatermark; 
            private Integer duration; 
            private String language; 
            private String resolution; 
            private String size; 
            private Boolean subtitle; 

            private Builder() {
            } 

            private Builder(Parameters model) {
                this.aiWatermark = model.aiWatermark;
                this.brandWatermark = model.brandWatermark;
                this.duration = model.duration;
                this.language = model.language;
                this.resolution = model.resolution;
                this.size = model.size;
                this.subtitle = model.subtitle;
            } 

            /**
             * <p>Specifies whether to add an AI watermark to the output video. Set to true to enable this feature, or set to false or omit this parameter to disable it. This feature can be enabled simultaneously with brandWatermark.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder aiWatermark(Boolean aiWatermark) {
                this.aiWatermark = aiWatermark;
                return this;
            }

            /**
             * <p>Specifies whether to add a brand watermark to the output video. Set to true to enable this feature, or set to false or omit this parameter to disable it. This feature can be enabled simultaneously with aiWatermark.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder brandWatermark(Boolean brandWatermark) {
                this.brandWatermark = brandWatermark;
                return this;
            }

            /**
             * <p>The target video duration in seconds. Valid values: integers from 1 to 60. If this parameter is omitted, the duration of the main reference video is rounded up to the nearest whole second.</p>
             * 
             * <strong>example:</strong>
             * <p>15</p>
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The language or dialect used in the replicated video. Valid values: zh-CN, yue, dongbei, chongqing, en, ja, ko, es, pt, id, taiwan, shaanxi, sichuan, shanghai, fr, and ar.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>zh-CN</p>
             */
            public Builder language(String language) {
                this.language = language;
                return this;
            }

            /**
             * <p>The resolution of the output video. Valid values: 720P and 1080P.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>720P</p>
             */
            public Builder resolution(String resolution) {
                this.resolution = resolution;
                return this;
            }

            /**
             * <p>The aspect ratio of the output video. Valid values: 9:16, 16:9, 3:4, 4:3, and 1:1.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>9:16</p>
             */
            public Builder size(String size) {
                this.size = size;
                return this;
            }

            /**
             * <p>Specifies whether to generate subtitles. Pass a JSON boolean value. true indicates that subtitles are generated, and false indicates that subtitles are not generated.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder subtitle(Boolean subtitle) {
                this.subtitle = subtitle;
                return this;
            }

            public Parameters build() {
                return new Parameters(this);
            } 

        } 

    }
}
