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
 * {@link ListOssObjectRequest} extends {@link RequestModel}
 *
 * <p>ListOssObjectRequest</p>
 */
public class ListOssObjectRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourcePrefix")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourcePrefix;

    private ListOssObjectRequest(Builder builder) {
        super(builder);
        this.bucketName = builder.bucketName;
        this.bucketRegionId = builder.bucketRegionId;
        this.sourcePrefix = builder.sourcePrefix;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOssObjectRequest create() {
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
     * @return sourcePrefix
     */
    public String getSourcePrefix() {
        return this.sourcePrefix;
    }

    public static final class Builder extends Request.Builder<ListOssObjectRequest, Builder> {
        private String bucketName; 
        private String bucketRegionId; 
        private String sourcePrefix; 

        private Builder() {
            super();
        } 

        private Builder(ListOssObjectRequest request) {
            super(request);
            this.bucketName = request.bucketName;
            this.bucketRegionId = request.bucketRegionId;
            this.sourcePrefix = request.sourcePrefix;
        } 

        /**
         * <p>The name of the user&quot;s OSS bucket. You must authorize the service-linked role AliyunServiceRoleForAIDeepSign to access the bucket in advance.</p>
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
         * <p>The region of the user&quot;s OSS bucket. It must match the actual region of the bucket.</p>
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
         * <p>The prefix of the input directory. Valid values are ai-deepsign/ or its subdirectories. If the trailing slash is omitted, the service appends it before querying. The maximum length after appending is 1,023 UTF-8 bytes.</p>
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

        @Override
        public ListOssObjectRequest build() {
            return new ListOssObjectRequest(this);
        } 

    } 

}
