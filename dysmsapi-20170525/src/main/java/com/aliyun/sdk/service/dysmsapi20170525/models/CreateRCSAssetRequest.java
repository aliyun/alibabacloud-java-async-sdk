// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link CreateRCSAssetRequest} extends {@link RequestModel}
 *
 * <p>CreateRCSAssetRequest</p>
 */
public class CreateRCSAssetRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetFileOssKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String assetFileOssKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetFileType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long assetFileType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ThumbnailFileOssKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String thumbnailFileOssKey;

    private CreateRCSAssetRequest(Builder builder) {
        super(builder);
        this.assetFileOssKey = builder.assetFileOssKey;
        this.assetFileType = builder.assetFileType;
        this.signName = builder.signName;
        this.thumbnailFileOssKey = builder.thumbnailFileOssKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateRCSAssetRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetFileOssKey
     */
    public String getAssetFileOssKey() {
        return this.assetFileOssKey;
    }

    /**
     * @return assetFileType
     */
    public Long getAssetFileType() {
        return this.assetFileType;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return thumbnailFileOssKey
     */
    public String getThumbnailFileOssKey() {
        return this.thumbnailFileOssKey;
    }

    public static final class Builder extends Request.Builder<CreateRCSAssetRequest, Builder> {
        private String assetFileOssKey; 
        private Long assetFileType; 
        private String signName; 
        private String thumbnailFileOssKey; 

        private Builder() {
            super();
        } 

        private Builder(CreateRCSAssetRequest request) {
            super(request);
            this.assetFileOssKey = request.assetFileOssKey;
            this.assetFileType = request.assetFileType;
            this.signName = request.signName;
            this.thumbnailFileOssKey = request.thumbnailFileOssKey;
        } 

        /**
         * <p>The OSS key of the asset file. After you obtain the OSS configurations by calling the GetOSSInfoForUploadFile operation and upload the file directly to OSS, pass the returned ossKey value. This parameter is required and can be up to 512 characters in length.</p>
         * <p>For more information about how to upload a file to OSS and obtain the AssetFileOssKey, see <a href="https://www.alibabacloud.com/help/en/sms/upload-files-through-oss">Upload files to OSS</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>media/image_20260101.jpg</p>
         */
        public Builder assetFileOssKey(String assetFileOssKey) {
            this.putQueryParameter("AssetFileOssKey", assetFileOssKey);
            this.assetFileOssKey = assetFileOssKey;
            return this;
        }

        /**
         * <p>The type of the asset file. This parameter is required. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Image. Supported formats include JPG, JPEG, PNG, BMP, and GIF. The maximum size is 20 MB.</li>
         * <li><strong>2</strong>: Audio. Supported formats include AMR, MP3, M4A, and AAC. The maximum size is 20 MB.</li>
         * <li><strong>3</strong>: Video. Supported formats include 3GP, MP4, and WEBM. The maximum size is 20 MB.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder assetFileType(Long assetFileType) {
            this.putQueryParameter("AssetFileType", assetFileType);
            this.assetFileType = assetFileType;
            return this;
        }

        /**
         * <p>The signature name. This parameter is required and can be up to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The OSS key of the thumbnail file. This parameter is optional for images, but required for audio and video files. Supported formats include JPG, JPEG, PNG, and BMP. The maximum size is 64 KB. The value can be up to 512 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>media/thumb_20260101.jpg</p>
         */
        public Builder thumbnailFileOssKey(String thumbnailFileOssKey) {
            this.putQueryParameter("ThumbnailFileOssKey", thumbnailFileOssKey);
            this.thumbnailFileOssKey = thumbnailFileOssKey;
            return this;
        }

        @Override
        public CreateRCSAssetRequest build() {
            return new CreateRCSAssetRequest(this);
        } 

    } 

}
