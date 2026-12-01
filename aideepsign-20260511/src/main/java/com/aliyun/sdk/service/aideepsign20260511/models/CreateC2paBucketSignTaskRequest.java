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
 * {@link CreateC2paBucketSignTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateC2paBucketSignTaskRequest</p>
 */
public class CreateC2paBucketSignTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomAssertions")
    @com.aliyun.core.annotation.Validation(maxLength = 4096)
    private String customAssertions;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SoftwareAgent")
    private String softwareAgent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourcePrefix")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourcePrefix;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String sourceType;

    private CreateC2paBucketSignTaskRequest(Builder builder) {
        super(builder);
        this.bucketName = builder.bucketName;
        this.bucketRegionId = builder.bucketRegionId;
        this.customAssertions = builder.customAssertions;
        this.softwareAgent = builder.softwareAgent;
        this.sourcePrefix = builder.sourcePrefix;
        this.sourceType = builder.sourceType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateC2paBucketSignTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return customAssertions
     */
    public String getCustomAssertions() {
        return this.customAssertions;
    }

    /**
     * @return softwareAgent
     */
    public String getSoftwareAgent() {
        return this.softwareAgent;
    }

    /**
     * @return sourcePrefix
     */
    public String getSourcePrefix() {
        return this.sourcePrefix;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    public static final class Builder extends Request.Builder<CreateC2paBucketSignTaskRequest, Builder> {
        private String bucketName; 
        private String bucketRegionId; 
        private String customAssertions; 
        private String softwareAgent; 
        private String sourcePrefix; 
        private String sourceType; 

        private Builder() {
            super();
        } 

        private Builder(CreateC2paBucketSignTaskRequest request) {
            super(request);
            this.bucketName = request.bucketName;
            this.bucketRegionId = request.bucketRegionId;
            this.customAssertions = request.customAssertions;
            this.softwareAgent = request.softwareAgent;
            this.sourcePrefix = request.sourcePrefix;
            this.sourceType = request.sourceType;
        } 

        /**
         * <p>The name of the OSS bucket. The name must be 3 to 63 characters in length. Before you call this operation, you must authorize the <code>AliyunServiceRoleForAIDeepSign</code> service-linked role to read the source files, and access and write the signing results and reports.</p>
         * <p>This parameter is required.</p>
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
         * <p>The region where the OSS bucket is located. The value can be up to 64 characters in length and must match the actual region of the bucket. Example: <code>cn-hangzhou</code>.</p>
         * <p>This parameter is required.</p>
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
         * <p>The optional list of custom assertions. Pass a JSON array string. The original JSON text can be up to 4,096 UTF-8 bytes in length and contain up to 64 assertions. Each item must and can only contain <code>label</code> and <code>data</code>. <code>data</code> supports any JSON value. Objects and arrays can be nested up to 5 levels deep, and JSON integers must be within the signed 64-bit range. The assertions are written into the manifest of the signature file and can be read and authenticated for integrity by <code>label</code>. Each file in the same batch uses the same set of assertions. The content saved during creation continues to be used after the task is paused and resumed. For detailed formats, limits, and examples, see the supplementary description of request parameters.</p>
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
         * <p>The optional name of the software that generated or processed the content. The value can be up to 128 characters in length. Example: <code>Example Studio 1.0</code>. This software information is written into the content credential of the signature file. Each file in the same batch uses the value saved when the task is created. The original value is retained after the task is paused and resumed.</p>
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
         * <p>The prefix of the objects to be processed. The prefix can be up to 1,023 UTF-8 bytes in length and must be <code>ai-deepsign/</code> or its subdirectory. If the trailing <code>/</code> is missing, the service automatically appends it, and the completed prefix must also meet the length limit. The service recursively processes non-directory objects under this prefix and supports <code>.jpg</code>, <code>.jpeg</code>, <code>.png</code>, <code>.mp4</code>, <code>.flac</code>, <code>.m4a</code>, <code>.mp3</code>, and <code>.wav</code> extensions, which are case-insensitive. Scanning the root directory of the bucket is not allowed, and the prefix cannot overlap with the output prefix <code>ai-deepsign-signed/</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-deepsign/images/</p>
         */
        public Builder sourcePrefix(String sourcePrefix) {
            this.putQueryParameter("SourcePrefix", sourcePrefix);
            this.sourcePrefix = sourcePrefix;
            return this;
        }

        /**
         * <p>The optional content source type. The value can be up to 128 characters in length. It supports 19 short names and their corresponding full HTTP URIs, which are case-sensitive. Examples: <code>digitalCapture</code> and <code>trainedAlgorithmicMedia</code>. The source declaration is written into the content credential of the signature file. Each file in the same batch uses the value saved when the task is created. If this parameter is left empty, no additional declaration is made. The service will deny invalid values during the creation phase. For the complete enumeration and URIs, see the supplementary description of request parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>digitalCapture</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        @Override
        public CreateC2paBucketSignTaskRequest build() {
            return new CreateC2paBucketSignTaskRequest(this);
        } 

    } 

}
