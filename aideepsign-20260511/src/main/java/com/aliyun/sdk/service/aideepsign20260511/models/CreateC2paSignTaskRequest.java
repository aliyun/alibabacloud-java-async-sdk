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
 * {@link CreateC2paSignTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateC2paSignTaskRequest</p>
 */
public class CreateC2paSignTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllowOverwrite")
    private Boolean allowOverwrite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketName")
    private String bucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketRegionId")
    private String bucketRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CawgCredentialId")
    private String cawgCredentialId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomAssertions")
    @com.aliyun.core.annotation.Validation(maxLength = 4096)
    private String customAssertions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileUrl")
    private String fileUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IngredientFileUrl")
    @com.aliyun.core.annotation.Validation(maxLength = 4096)
    private String ingredientFileUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ObjectKey")
    private String objectKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SoftwareAgent")
    private String softwareAgent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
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

    private CreateC2paSignTaskRequest(Builder builder) {
        super(builder);
        this.allowOverwrite = builder.allowOverwrite;
        this.bucketName = builder.bucketName;
        this.bucketRegionId = builder.bucketRegionId;
        this.cawgCredentialId = builder.cawgCredentialId;
        this.customAssertions = builder.customAssertions;
        this.fileUrl = builder.fileUrl;
        this.ingredientFileUrl = builder.ingredientFileUrl;
        this.objectKey = builder.objectKey;
        this.softwareAgent = builder.softwareAgent;
        this.sourceType = builder.sourceType;
        this.targetBucketName = builder.targetBucketName;
        this.targetBucketRegion = builder.targetBucketRegion;
        this.targetObjectKey = builder.targetObjectKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateC2paSignTaskRequest create() {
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
     * @return bucketName
     */
    public String getBucketName() {
        return this.bucketName;
    }

    /**
     * @return bucketRegionId
     */
    public String getBucketRegionId() {
        return this.bucketRegionId;
    }

    /**
     * @return cawgCredentialId
     */
    public String getCawgCredentialId() {
        return this.cawgCredentialId;
    }

    /**
     * @return customAssertions
     */
    public String getCustomAssertions() {
        return this.customAssertions;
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
     * @return objectKey
     */
    public String getObjectKey() {
        return this.objectKey;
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

    public static final class Builder extends Request.Builder<CreateC2paSignTaskRequest, Builder> {
        private Boolean allowOverwrite; 
        private String bucketName; 
        private String bucketRegionId; 
        private String cawgCredentialId; 
        private String customAssertions; 
        private String fileUrl; 
        private String ingredientFileUrl; 
        private String objectKey; 
        private String softwareAgent; 
        private String sourceType; 
        private String targetBucketName; 
        private String targetBucketRegion; 
        private String targetObjectKey; 

        private Builder() {
            super();
        } 

        private Builder(CreateC2paSignTaskRequest request) {
            super(request);
            this.allowOverwrite = request.allowOverwrite;
            this.bucketName = request.bucketName;
            this.bucketRegionId = request.bucketRegionId;
            this.cawgCredentialId = request.cawgCredentialId;
            this.customAssertions = request.customAssertions;
            this.fileUrl = request.fileUrl;
            this.ingredientFileUrl = request.ingredientFileUrl;
            this.objectKey = request.objectKey;
            this.softwareAgent = request.softwareAgent;
            this.sourceType = request.sourceType;
            this.targetBucketName = request.targetBucketName;
            this.targetBucketRegion = request.targetBucketRegion;
            this.targetObjectKey = request.targetObjectKey;
        } 

        /**
         * <p>Specifies whether to allow overwriting when the target object already exists. This parameter is optional. The default value is false, which means the creation is rejected if the target object already exists. Set this parameter to true to allow overwriting existing objects, which supports in-place signing where the target object key can be the same as the source.</p>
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
         * <p>The name of the user&quot;s OSS bucket where the source file is located. This parameter, together with BucketRegionId and ObjectKey, forms the bucket source. Either this parameter or FileUrl is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        public Builder bucketName(String bucketName) {
            this.putQueryParameter("BucketName", bucketName);
            this.bucketName = bucketName;
            return this;
        }

        /**
         * <p>The region ID of the user&quot;s OSS bucket where the source file is located. This parameter, together with BucketName and ObjectKey, forms the bucket source. Either this parameter or FileUrl is required. Example: cn-hangzhou.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder bucketRegionId(String bucketRegionId) {
            this.putQueryParameter("BucketRegionId", bucketRegionId);
            this.bucketRegionId = bucketRegionId;
            return this;
        }

        /**
         * <p>The ID of the certificate credential that the current account is authorized to use. This parameter is optional. When this parameter is specified, CAWG identity signing is enabled. If this parameter is left empty, standard C2PA signing is used.</p>
         * 
         * <strong>example:</strong>
         * <p>CAWG-DEMO</p>
         */
        public Builder cawgCredentialId(String cawgCredentialId) {
            this.putQueryParameter("CawgCredentialId", cawgCredentialId);
            this.cawgCredentialId = cawgCredentialId;
            return this;
        }

        /**
         * <p>The list of custom assertions. This parameter is optional. Pass a JSON array character string. The original JSON text can be up to 4,096 UTF-8 bytes in length and contain up to 64 assertions. Each item must and can only contain label and data. data supports any JSON value. Objects and arrays can be nested up to 5 levels deep. JSON integers must be within the signed 64-bit range. The assertions are written into the manifest of the signature file and can be read and authenticated for integrity by label. For detailed formats, limits, and examples, refer to the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;label&quot;:&quot;com.example.internal&quot;,&quot;data&quot;:{&quot;meta_id&quot;:&quot;emp001&quot;,&quot;generation&quot;:{&quot;modelVersion&quot;:&quot;2.1&quot;,&quot;count&quot;:3},&quot;tags&quot;:[&quot;AI-generated&quot;,&quot;E-commerce&quot;],&quot;enabled&quot;:true,&quot;optional&quot;:null}}]</p>
         */
        public Builder customAssertions(String customAssertions) {
            this.putQueryParameter("CustomAssertions", customAssertions);
            this.customAssertions = customAssertions;
            return this;
        }

        /**
         * <p>The absolute HTTP or HTTPS URL of signature file to be signed. The URL can be up to 4,096 characters in length and cannot contain URL user info. The URL path must end with a .jpg, .jpeg, .png, .mp4, .flac, .m4a, .mp3, or .wav file name. Signature file extension is case-insensitive. The URL query is not used for file name identification. The source URL must be accessible by the service and directly return an HTTP 200 status code. Redirection is not supported. The size of a single file cannot exceed 800 MiB.</p>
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
         * <p>The complete HTTP or HTTPS URL of the ingredient that the service can directly download. This parameter is optional. If this parameter is omitted, left empty, or if the ingredient download fails or exceeds the size limit, the signing continues as if no external ingredient was provided.</p>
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
         * <p>The object key of the source file in the user&quot;s OSS bucket. This parameter, together with BucketRegionId and BucketName, forms the bucket source. Either this parameter or FileUrl is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-deepsign/example.png</p>
         */
        public Builder objectKey(String objectKey) {
            this.putQueryParameter("ObjectKey", objectKey);
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>The name of the software that generated or processed the content. This parameter is optional. The value can be up to 128 characters in length, such as Example Studio 1.0. This software information is written into the content credentials of the signature file and is independent of SourceType and CustomAssertions.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Qwen ImageGen</p>
         */
        public Builder softwareAgent(String softwareAgent) {
            this.putQueryParameter("SoftwareAgent", softwareAgent);
            this.softwareAgent = softwareAgent;
            return this;
        }

        /**
         * <p>The content source type. This parameter is optional. The value can be up to 128 characters in length. It supports 19 short names and their corresponding complete HTTP URIs, and is case-sensitive. Examples include digitalCapture and trainedAlgorithmicMedia. The source declaration is written into the content credentials of the signature file. If this parameter is not specified, no additional source type is declared. The service denies invalid values during the creation phase. For the complete enumeration and URIs, refer to the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>trainedAlgorithmicMedia</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The name of the user&quot;s OSS bucket to which the signing result is written. This parameter is optional. If this parameter is empty, the result is written to an internal bucket of the service and returned through SignedFileUrl.</p>
         * 
         * <strong>example:</strong>
         * <p>example-target-bucket</p>
         */
        public Builder targetBucketName(String targetBucketName) {
            this.putQueryParameter("TargetBucketName", targetBucketName);
            this.targetBucketName = targetBucketName;
            return this;
        }

        /**
         * <p>The region ID of the target user&quot;s OSS bucket to which the signing result is written. This parameter is optional. If this parameter is empty, the source BucketRegionId is reused for same-region writes. For cross-region writes, this parameter must be explicitly specified.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder targetBucketRegion(String targetBucketRegion) {
            this.putQueryParameter("TargetBucketRegion", targetBucketRegion);
            this.targetBucketRegion = targetBucketRegion;
            return this;
        }

        /**
         * <p>The complete object key of the signing artifact written to the user&quot;s bucket. This parameter is optional and must be provided together with TargetBucketName. It must start with ai-deepsign-signed/ and be a complete object name with an extension, not a directory prefix. The server does not append the _signed suffix or a trailing slash.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-deepsign-signed/2026/photo.png</p>
         */
        public Builder targetObjectKey(String targetObjectKey) {
            this.putQueryParameter("TargetObjectKey", targetObjectKey);
            this.targetObjectKey = targetObjectKey;
            return this;
        }

        @Override
        public CreateC2paSignTaskRequest build() {
            return new CreateC2paSignTaskRequest(this);
        } 

    } 

}
