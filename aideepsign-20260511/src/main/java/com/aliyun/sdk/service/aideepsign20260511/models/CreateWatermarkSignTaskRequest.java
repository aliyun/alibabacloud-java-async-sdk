// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aideepsign20260511.models;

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
 * {@link CreateWatermarkSignTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateWatermarkSignTaskRequest</p>
 */
public class CreateWatermarkSignTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllowOverwrite")
    private Boolean allowOverwrite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomAssertions")
    private String customAssertions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fileType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileUrl")
    private String fileUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IngredientFileUrl")
    @com.aliyun.core.annotation.Validation(maxLength = 4096)
    private String ingredientFileUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Level")
    @com.aliyun.core.annotation.Validation(required = true)
    private String level;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reserved")
    private String reserved;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SoftwareAgent")
    private String softwareAgent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    private String sourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetBucketName")
    private String targetBucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetBucketRegion")
    private String targetBucketRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetObjectKey")
    private String targetObjectKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WatermarkContent")
    @com.aliyun.core.annotation.Validation(required = true)
    private String watermarkContent;

    private CreateWatermarkSignTaskRequest(Builder builder) {
        super(builder);
        this.allowOverwrite = builder.allowOverwrite;
        this.clientToken = builder.clientToken;
        this.customAssertions = builder.customAssertions;
        this.fileType = builder.fileType;
        this.fileUrl = builder.fileUrl;
        this.ingredientFileUrl = builder.ingredientFileUrl;
        this.level = builder.level;
        this.reserved = builder.reserved;
        this.softwareAgent = builder.softwareAgent;
        this.sourceType = builder.sourceType;
        this.targetBucketName = builder.targetBucketName;
        this.targetBucketRegion = builder.targetBucketRegion;
        this.targetObjectKey = builder.targetObjectKey;
        this.watermarkContent = builder.watermarkContent;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateWatermarkSignTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allowOverwrite
     */
    public Boolean getAllowOverwrite() {
        return this.allowOverwrite;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return customAssertions
     */
    public String getCustomAssertions() {
        return this.customAssertions;
    }

    /**
     * @return fileType
     */
    public String getFileType() {
        return this.fileType;
    }

    /**
     * @return fileUrl
     */
    public String getFileUrl() {
        return this.fileUrl;
    }

    /**
     * @return ingredientFileUrl
     */
    public String getIngredientFileUrl() {
        return this.ingredientFileUrl;
    }

    /**
     * @return level
     */
    public String getLevel() {
        return this.level;
    }

    /**
     * @return reserved
     */
    public String getReserved() {
        return this.reserved;
    }

    /**
     * @return softwareAgent
     */
    public String getSoftwareAgent() {
        return this.softwareAgent;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return targetBucketName
     */
    public String getTargetBucketName() {
        return this.targetBucketName;
    }

    /**
     * @return targetBucketRegion
     */
    public String getTargetBucketRegion() {
        return this.targetBucketRegion;
    }

    /**
     * @return targetObjectKey
     */
    public String getTargetObjectKey() {
        return this.targetObjectKey;
    }

    /**
     * @return watermarkContent
     */
    public String getWatermarkContent() {
        return this.watermarkContent;
    }

    public static final class Builder extends Request.Builder<CreateWatermarkSignTaskRequest, Builder> {
        private Boolean allowOverwrite; 
        private String clientToken; 
        private String customAssertions; 
        private String fileType; 
        private String fileUrl; 
        private String ingredientFileUrl; 
        private String level; 
        private String reserved; 
        private String softwareAgent; 
        private String sourceType; 
        private String targetBucketName; 
        private String targetBucketRegion; 
        private String targetObjectKey; 
        private String watermarkContent; 

        private Builder() {
            super();
        } 

        private Builder(CreateWatermarkSignTaskRequest request) {
            super(request);
            this.allowOverwrite = request.allowOverwrite;
            this.clientToken = request.clientToken;
            this.customAssertions = request.customAssertions;
            this.fileType = request.fileType;
            this.fileUrl = request.fileUrl;
            this.ingredientFileUrl = request.ingredientFileUrl;
            this.level = request.level;
            this.reserved = request.reserved;
            this.softwareAgent = request.softwareAgent;
            this.sourceType = request.sourceType;
            this.targetBucketName = request.targetBucketName;
            this.targetBucketRegion = request.targetBucketRegion;
            this.targetObjectKey = request.targetObjectKey;
            this.watermarkContent = request.watermarkContent;
        } 

        /**
         * <p>Optional. Specifies whether to allow overwriting when the target object already exists. Default value: false. If set to false, the creation is rejected when the target object exists. If set to true, existing objects can be overwritten, which supports in-place signing where the target object key can be the same as the source.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder allowOverwrite(Boolean allowOverwrite) {
            this.putQueryParameter("AllowOverwrite", allowOverwrite);
            this.allowOverwrite = allowOverwrite;
            return this;
        }

        /**
         * <p>The idempotency parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>12xxx33</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Optional. The custom C2PA assertions in the JSON array string format. You can specify up to 64 assertions, and each assertion cannot exceed 4,096 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;label&quot;:&quot;com.xxx.internal&quot;,&quot;data&quot;:{&quot;meta_id&quot;:&quot;emp001&quot;,&quot;generation&quot;:{&quot;modelVersion&quot;:&quot;2.1&quot;,&quot;count&quot;:3},&quot;tags&quot;:[&quot;AI-generated&quot;,&quot;E-commerce&quot;],&quot;enabled&quot;:true,&quot;optional&quot;:null}}]</p>
         */
        public Builder customAssertions(String customAssertions) {
            this.putQueryParameter("CustomAssertions", customAssertions);
            this.customAssertions = customAssertions;
            return this;
        }

        /**
         * <p>The file type. Valid values:</p>
         * <ul>
         * <li>image: Image.</li>
         * <li>video: Video.</li>
         * <li>audio: Audio.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>video</p>
         */
        public Builder fileType(String fileType) {
            this.putQueryParameter("FileType", fileType);
            this.fileType = fileType;
            return this;
        }

        /**
         * <p>The URL of the file to be processed. The file can be an image, video, or audio file. Only HTTP and HTTPS protocols are supported. The source file extension is validated based on the intersection of C2PA signing capabilities and watermark level capabilities. For images, only .jpg, .jpeg, and .png are supported. For videos, only .mp4 is supported, with a duration of up to 10 minutes and a size of up to 100 MB. For audio, only .flac, .m4a, .mp3, and .wav are supported.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
         */
        public Builder fileUrl(String fileUrl) {
            this.putQueryParameter("FileUrl", fileUrl);
            this.fileUrl = fileUrl;
            return this;
        }

        /**
         * <p>Optional. The complete HTTP or HTTPS URL of the external C2PA ingredient that the service can directly download. If this parameter is omitted, left empty, or if the ingredient download fails or exceeds the size limit, the signing process continues without the external ingredient.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/images/photo.png?token=xxx">https://example.com/images/photo.png?token=xxx</a></p>
         */
        public Builder ingredientFileUrl(String ingredientFileUrl) {
            this.putQueryParameter("IngredientFileUrl", ingredientFileUrl);
            this.ingredientFileUrl = ingredientFileUrl;
            return this;
        }

        /**
         * <p>The watermark embedding strength. Valid values: 0 to 3. Default value: 2. A higher strength indicates better robustness but lower visual quality.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;2&quot;</p>
         */
        public Builder level(String level) {
            this.putQueryParameter("Level", level);
            this.level = level;
            return this;
        }

        /**
         * <p>The extended parameters in the &quot;key:value&quot; string format. Supported keys:</p>
         * <ul>
         * <li>embed_frame_step (integer ≥ 1): The frame sampling interval. A value of N indicates that a watermark is embedded in one out of every N frames. Default value: 1, which means watermarks are embedded in all frames.</li>
         * </ul>
         * <p>Precautions:</p>
         * <ol>
         * <li>embed_frame_step is valid only for videos. If it is passed for non-video files, an InvalidParam error is returned.</li>
         * <li>Unknown keys are ignored. If the key-value format is invalid, an InvalidParam error is returned. This parameter is not required for extraction.</li>
         * </ol>
         * 
         * <strong>example:</strong>
         * <p>&quot;embed_frame_step:2&quot;</p>
         */
        public Builder reserved(String reserved) {
            this.putQueryParameter("Reserved", reserved);
            this.reserved = reserved;
            return this;
        }

        /**
         * <p>Optional. The name of the software that generated the content, used for C2PA tracing.</p>
         * 
         * <strong>example:</strong>
         * <p>Adobe Photoshop 25.0</p>
         */
        public Builder softwareAgent(String softwareAgent) {
            this.putQueryParameter("SoftwareAgent", softwareAgent);
            this.softwareAgent = softwareAgent;
            return this;
        }

        /**
         * <p>Optional. The content source type for C2PA tracing. Maximum length: 128 characters. It supports 19 short names and their corresponding complete HTTP URIs, and is case-sensitive. Examples: digitalCapture and trainedAlgorithmicMedia. The source declaration is written into the content credentials of the signature file. If this parameter is not specified, no additional declaration is made. The service will deny invalid values during the creation phase. For the complete enumeration and URIs, refer to the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>digitalCapture</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>Optional. The name of the user&quot;s OSS bucket to which the signing result is written. If this parameter is left empty, the result is written to an internal bucket of the service and returned through SignedFileUrl.</p>
         * 
         * <strong>example:</strong>
         * <p>test-bucket</p>
         */
        public Builder targetBucketName(String targetBucketName) {
            this.putQueryParameter("TargetBucketName", targetBucketName);
            this.targetBucketName = targetBucketName;
            return this;
        }

        /**
         * <p>The region ID of the user&quot;s OSS bucket. This parameter is required when TargetBucketName is not empty. Example: cn-hangzhou.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder targetBucketRegion(String targetBucketRegion) {
            this.putQueryParameter("TargetBucketRegion", targetBucketRegion);
            this.targetBucketRegion = targetBucketRegion;
            return this;
        }

        /**
         * <p>Optional. The complete object key of the signing result written to the user&quot;s bucket. This parameter must be provided together with TargetBucketName. It must start with ai-deepsign-signed/ and be a complete object name with an extension, not a directory prefix. The server does not append the _signed suffix or a trailing slash.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-deepsign-signed/2026/photo.png</p>
         */
        public Builder targetObjectKey(String targetObjectKey) {
            this.putQueryParameter("TargetObjectKey", targetObjectKey);
            this.targetObjectKey = targetObjectKey;
            return this;
        }

        /**
         * <p>The watermark content.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>wm-e2e-85970647</p>
         */
        public Builder watermarkContent(String watermarkContent) {
            this.putQueryParameter("WatermarkContent", watermarkContent);
            this.watermarkContent = watermarkContent;
            return this;
        }

        @Override
        public CreateWatermarkSignTaskRequest build() {
            return new CreateWatermarkSignTaskRequest(this);
        } 

    } 

}
