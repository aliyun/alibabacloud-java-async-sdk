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
 * {@link ImageRemovalProAsyncRequest} extends {@link RequestModel}
 *
 * <p>ImageRemovalProAsyncRequest</p>
 */
public class ImageRemovalProAsyncRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageUrl")
    @com.aliyun.core.annotation.Validation(required = true)
    private String imageUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Prompt")
    @com.aliyun.core.annotation.Validation(maxLength = 200)
    private String prompt;

    private ImageRemovalProAsyncRequest(Builder builder) {
        super(builder);
        this.bizId = builder.bizId;
        this.imageUrl = builder.imageUrl;
        this.mode = builder.mode;
        this.prompt = builder.prompt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ImageRemovalProAsyncRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return imageUrl
     */
    public String getImageUrl() {
        return this.imageUrl;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    public static final class Builder extends Request.Builder<ImageRemovalProAsyncRequest, Builder> {
        private String bizId; 
        private String imageUrl; 
        private String mode; 
        private String prompt; 

        private Builder() {
            super();
        } 

        private Builder(ImageRemovalProAsyncRequest request) {
            super(request);
            this.bizId = request.bizId;
            this.imageUrl = request.imageUrl;
            this.mode = request.mode;
            this.prompt = request.prompt;
        } 

        /**
         * <p>The business order ID of the caller. It is recorded upon acceptance and returned as is when querying the asynchronous task result.</p>
         * 
         * <strong>example:</strong>
         * <p>order-20260928-001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The URL of the original image. The image must be in JPG, JPEG, PNG, BMP, or WEBP format. The resolution must be between 256×256 and 3000×3000 pixels, and the file size must be less than or equal to 10 MB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://ae01.alicdn.com/kf/S342f0070dc9f4be09a6cbed34e90dc8fs.jpg">https://ae01.alicdn.com/kf/S342f0070dc9f4be09a6cbed34e90dc8fs.jpg</a></p>
         */
        public Builder imageUrl(String imageUrl) {
            this.putQueryParameter("ImageUrl", imageUrl);
            this.imageUrl = imageUrl;
            return this;
        }

        /**
         * <p>The erasure mode. Valid values: lite and plus. The lite value uses the original intelligent erasure pipeline, and the plus value uses Vidu 2.5. If this parameter is not passed, is null, or is an empty string, the default value is lite.</p>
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
         * <p>The content in the image that needs to be protected. The maximum length is 200 characters. This parameter takes effect only in plus mode. You do not need to enter a complete erasure prompt. If this parameter is not passed, is null, or is an empty string, no user protection requirements are added.</p>
         * 
         * <strong>example:</strong>
         * <p>Protect the size ruler and size code, and protect all non-brand logo text on the product</p>
         */
        public Builder prompt(String prompt) {
            this.putQueryParameter("Prompt", prompt);
            this.prompt = prompt;
            return this;
        }

        @Override
        public ImageRemovalProAsyncRequest build() {
            return new ImageRemovalProAsyncRequest(this);
        } 

    } 

}
