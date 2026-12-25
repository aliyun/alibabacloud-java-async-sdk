// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aidge20260428.models;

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
 * {@link ProductVideoGenerationRequest} extends {@link RequestModel}
 *
 * <p>ProductVideoGenerationRequest</p>
 */
public class ProductVideoGenerationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("aspect_ratio")
    private String aspectRatio;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("audio_mode")
    private String audioMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("duration")
    private Long duration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("model")
    private String model;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("product_images")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> productImages;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("product_title")
    @com.aliyun.core.annotation.Validation(required = true)
    private String productTitle;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resolution")
    private String resolution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("script")
    private String script;

    private ProductVideoGenerationRequest(Builder builder) {
        super(builder);
        this.aspectRatio = builder.aspectRatio;
        this.audioMode = builder.audioMode;
        this.duration = builder.duration;
        this.model = builder.model;
        this.productImages = builder.productImages;
        this.productTitle = builder.productTitle;
        this.resolution = builder.resolution;
        this.script = builder.script;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ProductVideoGenerationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aspectRatio
     */
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    /**
     * @return audioMode
     */
    public String getAudioMode() {
        return this.audioMode;
    }

    /**
     * @return duration
     */
    public Long getDuration() {
        return this.duration;
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return productImages
     */
    public java.util.List<String> getProductImages() {
        return this.productImages;
    }

    /**
     * @return productTitle
     */
    public String getProductTitle() {
        return this.productTitle;
    }

    /**
     * @return resolution
     */
    public String getResolution() {
        return this.resolution;
    }

    /**
     * @return script
     */
    public String getScript() {
        return this.script;
    }

    public static final class Builder extends Request.Builder<ProductVideoGenerationRequest, Builder> {
        private String aspectRatio; 
        private String audioMode; 
        private Long duration; 
        private String model; 
        private java.util.List<String> productImages; 
        private String productTitle; 
        private String resolution; 
        private String script; 

        private Builder() {
            super();
        } 

        private Builder(ProductVideoGenerationRequest request) {
            super(request);
            this.aspectRatio = request.aspectRatio;
            this.audioMode = request.audioMode;
            this.duration = request.duration;
            this.model = request.model;
            this.productImages = request.productImages;
            this.productTitle = request.productTitle;
            this.resolution = request.resolution;
            this.script = request.script;
        } 

        /**
         * aspect_ratio.
         */
        public Builder aspectRatio(String aspectRatio) {
            this.putQueryParameter("aspect_ratio", aspectRatio);
            this.aspectRatio = aspectRatio;
            return this;
        }

        /**
         * audio_mode.
         */
        public Builder audioMode(String audioMode) {
            this.putQueryParameter("audio_mode", audioMode);
            this.audioMode = audioMode;
            return this;
        }

        /**
         * duration.
         */
        public Builder duration(Long duration) {
            this.putQueryParameter("duration", duration);
            this.duration = duration;
            return this;
        }

        /**
         * model.
         */
        public Builder model(String model) {
            this.putQueryParameter("model", model);
            this.model = model;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder productImages(java.util.List<String> productImages) {
            String productImagesShrink = shrink(productImages, "product_images", "json");
            this.putQueryParameter("product_images", productImagesShrink);
            this.productImages = productImages;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>白色简约陶瓷马克杯</p>
         */
        public Builder productTitle(String productTitle) {
            this.putQueryParameter("product_title", productTitle);
            this.productTitle = productTitle;
            return this;
        }

        /**
         * resolution.
         */
        public Builder resolution(String resolution) {
            this.putQueryParameter("resolution", resolution);
            this.resolution = resolution;
            return this;
        }

        /**
         * script.
         */
        public Builder script(String script) {
            this.putQueryParameter("script", script);
            this.script = script;
            return this;
        }

        @Override
        public ProductVideoGenerationRequest build() {
            return new ProductVideoGenerationRequest(this);
        } 

    } 

}
