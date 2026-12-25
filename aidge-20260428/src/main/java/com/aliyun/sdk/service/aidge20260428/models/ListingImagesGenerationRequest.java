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
 * {@link ListingImagesGenerationRequest} extends {@link RequestModel}
 *
 * <p>ListingImagesGenerationRequest</p>
 */
public class ListingImagesGenerationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FirstImageWhiteBackground")
    private Boolean firstImageWhiteBackground;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageUrl")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> imageUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductDescription")
    private String productDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductTitle")
    @com.aliyun.core.annotation.Validation(required = true)
    private String productTitle;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ratio")
    private String ratio;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReferenceImageUrl")
    private java.util.List<String> referenceImageUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequestedImageCount")
    private Integer requestedImageCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resolution")
    private String resolution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SuiteType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String suiteType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetLanguage")
    @com.aliyun.core.annotation.Validation(required = true)
    private String targetLanguage;

    private ListingImagesGenerationRequest(Builder builder) {
        super(builder);
        this.firstImageWhiteBackground = builder.firstImageWhiteBackground;
        this.imageUrl = builder.imageUrl;
        this.mode = builder.mode;
        this.productDescription = builder.productDescription;
        this.productTitle = builder.productTitle;
        this.ratio = builder.ratio;
        this.referenceImageUrl = builder.referenceImageUrl;
        this.requestedImageCount = builder.requestedImageCount;
        this.resolution = builder.resolution;
        this.suiteType = builder.suiteType;
        this.targetLanguage = builder.targetLanguage;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListingImagesGenerationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return firstImageWhiteBackground
     */
    public Boolean getFirstImageWhiteBackground() {
        return this.firstImageWhiteBackground;
    }

    /**
     * @return imageUrl
     */
    public java.util.List<String> getImageUrl() {
        return this.imageUrl;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return productDescription
     */
    public String getProductDescription() {
        return this.productDescription;
    }

    /**
     * @return productTitle
     */
    public String getProductTitle() {
        return this.productTitle;
    }

    /**
     * @return ratio
     */
    public String getRatio() {
        return this.ratio;
    }

    /**
     * @return referenceImageUrl
     */
    public java.util.List<String> getReferenceImageUrl() {
        return this.referenceImageUrl;
    }

    /**
     * @return requestedImageCount
     */
    public Integer getRequestedImageCount() {
        return this.requestedImageCount;
    }

    /**
     * @return resolution
     */
    public String getResolution() {
        return this.resolution;
    }

    /**
     * @return suiteType
     */
    public String getSuiteType() {
        return this.suiteType;
    }

    /**
     * @return targetLanguage
     */
    public String getTargetLanguage() {
        return this.targetLanguage;
    }

    public static final class Builder extends Request.Builder<ListingImagesGenerationRequest, Builder> {
        private Boolean firstImageWhiteBackground; 
        private java.util.List<String> imageUrl; 
        private String mode; 
        private String productDescription; 
        private String productTitle; 
        private String ratio; 
        private java.util.List<String> referenceImageUrl; 
        private Integer requestedImageCount; 
        private String resolution; 
        private String suiteType; 
        private String targetLanguage; 

        private Builder() {
            super();
        } 

        private Builder(ListingImagesGenerationRequest request) {
            super(request);
            this.firstImageWhiteBackground = request.firstImageWhiteBackground;
            this.imageUrl = request.imageUrl;
            this.mode = request.mode;
            this.productDescription = request.productDescription;
            this.productTitle = request.productTitle;
            this.ratio = request.ratio;
            this.referenceImageUrl = request.referenceImageUrl;
            this.requestedImageCount = request.requestedImageCount;
            this.resolution = request.resolution;
            this.suiteType = request.suiteType;
            this.targetLanguage = request.targetLanguage;
        } 

        /**
         * <p>Specifies whether the first image has a white background. This parameter takes effect only when the suite type is mainImage and no reference images are provided. If set to true, the first image is generated with a white background. If reference images are provided, this parameter does not take effect. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder firstImageWhiteBackground(Boolean firstImageWhiteBackground) {
            this.putQueryParameter("FirstImageWhiteBackground", firstImageWhiteBackground);
            this.firstImageWhiteBackground = firstImageWhiteBackground;
            return this;
        }

        /**
         * <p>The product image URLs. Supports multiple specifications or angles for the same product. The lite mode supports up to 2 images, and the plus mode supports up to 5 images. We recommend using white-background images. The URLs must be publicly accessible over HTTP or HTTPS. Supported formats: JPG, JPEG, PNG, BMP, and WEBP. Resolution: 256 to 2,049 pixels per side. Maximum file size: 10 MB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="https://example.com/product.png%22%5D">https://example.com/product.png&quot;]</a></p>
         */
        public Builder imageUrl(java.util.List<String> imageUrl) {
            String imageUrlShrink = shrink(imageUrl, "ImageUrl", "json");
            this.putQueryParameter("ImageUrl", imageUrlShrink);
            this.imageUrl = imageUrl;
            return this;
        }

        /**
         * <p>The generation mode. Valid values:</p>
         * <ul>
         * <li>plus: The only supported value.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>lite</p>
         */
        public Builder mode(String mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
            return this;
        }

        /**
         * <p>The product description. The length is 1 to 2,000 characters. It can include materials, specifications, usage, and actual selling points, which are used to generate the suite content.</p>
         * 
         * <strong>example:</strong>
         * <p>Ergonomic office chair with adjustable lumbar support</p>
         */
        public Builder productDescription(String productDescription) {
            this.putQueryParameter("ProductDescription", productDescription);
            this.productDescription = productDescription;
            return this;
        }

        /**
         * <p>The product title. The length is 1 to 200 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Ergonomic Office Chair</p>
         */
        public Builder productTitle(String productTitle) {
            this.putQueryParameter("ProductTitle", productTitle);
            this.productTitle = productTitle;
            return this;
        }

        /**
         * <p>The aspect ratio. Valid values: 1:1, 2:3, 3:2, 3:4, 4:3, 9:16, and 16:9. This parameter takes effect only for main images and detail images. Both A+ types use fixed sizes, so this parameter does not take effect for A+ images. Default value: 1:1.</p>
         * 
         * <strong>example:</strong>
         * <p>1:1</p>
         */
        public Builder ratio(String ratio) {
            this.putQueryParameter("Ratio", ratio);
            this.ratio = ratio;
            return this;
        }

        /**
         * <p>The layout reference images for each page. If specified, the number of images must equal RequestedImageCount, and the images correspond to each page in array order. Currently, this parameter references the structural layout, while the overall style is provided by separate style text. Upload as many images as you need to generate. Maximum number of images: 8.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="https://example.com/reference.png%22%5D">https://example.com/reference.png&quot;]</a></p>
         */
        public Builder referenceImageUrl(java.util.List<String> referenceImageUrl) {
            String referenceImageUrlShrink = shrink(referenceImageUrl, "ReferenceImageUrl", "json");
            this.putQueryParameter("ReferenceImageUrl", referenceImageUrlShrink);
            this.referenceImageUrl = referenceImageUrl;
            return this;
        }

        /**
         * <p>The number of images to generate. When no reference images are provided, the valid values are integers from 4 to 8. Default value: 6.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder requestedImageCount(Integer requestedImageCount) {
            this.putQueryParameter("RequestedImageCount", requestedImageCount);
            this.requestedImageCount = requestedImageCount;
            return this;
        }

        /**
         * <p>The resolution. Valid values:</p>
         * <ul>
         * <li>1K: 1K resolution.</li>
         * <li>2K: 2K resolution.
         * This parameter is required for non-A+ suites. It does not take effect when SuiteType is set to aplus or aplusProWeb.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1K</p>
         */
        public Builder resolution(String resolution) {
            this.putQueryParameter("Resolution", resolution);
            this.resolution = resolution;
            return this;
        }

        /**
         * <p>The suite image type. Valid values:</p>
         * <ul>
         * <li>mainImage: Main image.</li>
         * <li>detailImage: Detail image.</li>
         * <li>aplus: Standard A+ image.</li>
         * <li>aplusProWeb: Premium A+ image for web.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mainImage</p>
         */
        public Builder suiteType(String suiteType) {
            this.putQueryParameter("SuiteType", suiteType);
            this.suiteType = suiteType;
            return this;
        }

        /**
         * <p>The target language code. Valid values:</p>
         * <ul>
         * <li>zh: Chinese.</li>
         * <li>en: English.</li>
         * <li>de: German.</li>
         * <li>fr: French.</li>
         * <li>ru: Russian.</li>
         * <li>it: Italian.</li>
         * <li>es: Spanish.</li>
         * <li>ko: Korean.</li>
         * <li>th: Thai.</li>
         * <li>pt: Portuguese.</li>
         * <li>ms: Malay.</li>
         * <li>nl: Dutch.</li>
         * <li>pl: Polish.</li>
         * <li>sv: Swedish.</li>
         * <li>tr: Turkish.</li>
         * <li>ja: Japanese.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder targetLanguage(String targetLanguage) {
            this.putQueryParameter("TargetLanguage", targetLanguage);
            this.targetLanguage = targetLanguage;
            return this;
        }

        @Override
        public ListingImagesGenerationRequest build() {
            return new ListingImagesGenerationRequest(this);
        } 

    } 

}
