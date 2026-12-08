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
         * <p>Specifies whether to allow overwriting when the target object already exists. Default value: false. If the default value is used and the target object exists, the creation is rejected. If you set this parameter to true, existing objects can be overwritten, which supports in-place signing where the target object key can be the same as the source object key.</p>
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
         * <p>xxx</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The optional custom C2PA assertions. The value is a JSON array string. You can specify up to 64 assertions, and each assertion cannot exceed 4,096 bytes.</p>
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
         * <p>The file type. Valid values: image, video, and audio. For audio files, watermarks are always processed through the EAS pipeline, the capacity is always 32 bits (auto_len is invalid), and the file name extension of the signed output is always .wav.</p>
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
         * <p>The URL of the file to be processed. You must specify either this parameter or ObjectKey. Images, videos, and audio files are supported. Only HTTP and HTTPS protocols are supported. The source file name extension is verified based on the intersection of the C2PA signing capabilities and the watermark level capabilities. For images, only .jpg, .jpeg, and .png are supported. For videos, only .mp4 is supported, and the video duration cannot exceed 10 minutes and the file size cannot exceed 100 MB. For audio files, only .flac, .m4a, .mp3, and .wav are supported.</p>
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
         * <p>The reserved parameter. It is used to pass extended parameters such as subkeys. Example: subkey:xxx. A subkey is used to isolate different customers under the same primary key and cannot contain commas.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder reserved(String reserved) {
            this.putQueryParameter("Reserved", reserved);
            this.reserved = reserved;
            return this;
        }

        /**
         * <p>The optional name of the software that generated the content. It is used for C2PA tracing. The current version does not support writing to the DigiCert manifest.</p>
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
         * <p>The optional content source type. It is used for C2PA tracing. The current version does not support writing to the DigiCert manifest.</p>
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
         * <p>The optional name of the user&quot;s OSS bucket to which the signing result is written. If this parameter is left empty, the result is written to an internal bucket of the service and returned through SignedFileUrl.</p>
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
         * <p>The optional full object key of the signed output written to the user&quot;s bucket. This parameter must be provided together with TargetBucketName. The value must start with ai-deepsign-signed/ and must be a full object name including the file name extension, not a directory prefix. The server does not append the _signed suffix or a trailing slash.</p>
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
         * <p>The watermark content. The service internally maps the content to an integer watermark ID and restores the original content when the watermark is extracted.</p>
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
