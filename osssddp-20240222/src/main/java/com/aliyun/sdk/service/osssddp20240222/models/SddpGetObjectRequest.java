// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpGetObjectRequest} extends {@link RequestModel}
 *
 * <p>SddpGetObjectRequest</p>
 */
public class SddpGetObjectRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ObjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String objectName;

    private SddpGetObjectRequest(Builder builder) {
        super(builder);
        this.bucketName = builder.bucketName;
        this.bucketRegionId = builder.bucketRegionId;
        this.lang = builder.lang;
        this.objectName = builder.objectName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpGetObjectRequest create() {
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
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return objectName
     */
    public String getObjectName() {
        return this.objectName;
    }

    public static final class Builder extends Request.Builder<SddpGetObjectRequest, Builder> {
        private String bucketName; 
        private String bucketRegionId; 
        private String lang; 
        private String objectName; 

        private Builder() {
            super();
        } 

        private Builder(SddpGetObjectRequest request) {
            super(request);
            this.bucketName = request.bucketName;
            this.bucketRegionId = request.bucketRegionId;
            this.lang = request.lang;
            this.objectName = request.objectName;
        } 

        /**
         * <p>The name of the OSS bucket.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example-archive</p>
         */
        public Builder bucketName(String bucketName) {
            this.putQueryParameter("BucketName", bucketName);
            this.bucketName = bucketName;
            return this;
        }

        /**
         * <p>The ID of the region where the bucket resides. Specify this region when you call the operation.</p>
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
         * <p>The language of the localizable text in the response. Common values include zh_cn for Simplified Chinese and en_us for English.</p>
         * 
         * <strong>example:</strong>
         * <p>zh_cn</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The full name of the object, also known as the object key. The name is case-sensitive and can be up to 4,096 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>reports/2026/summary.pdf</p>
         */
        public Builder objectName(String objectName) {
            this.putQueryParameter("ObjectName", objectName);
            this.objectName = objectName;
            return this;
        }

        @Override
        public SddpGetObjectRequest build() {
            return new SddpGetObjectRequest(this);
        } 

    } 

}
