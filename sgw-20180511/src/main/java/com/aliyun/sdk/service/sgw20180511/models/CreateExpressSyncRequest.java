// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link CreateExpressSyncRequest} extends {@link RequestModel}
 *
 * <p>CreateExpressSyncRequest</p>
 */
public class CreateExpressSyncRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketPrefix")
    private String bucketPrefix;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketRegion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bucketRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    private CreateExpressSyncRequest(Builder builder) {
        super(builder);
        this.bucketName = builder.bucketName;
        this.bucketPrefix = builder.bucketPrefix;
        this.bucketRegion = builder.bucketRegion;
        this.description = builder.description;
        this.name = builder.name;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateExpressSyncRequest create() {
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
     * @return bucketPrefix
     */
    public String getBucketPrefix() {
        return this.bucketPrefix;
    }

    /**
     * @return bucketRegion
     */
    public String getBucketRegion() {
        return this.bucketRegion;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    public static final class Builder extends Request.Builder<CreateExpressSyncRequest, Builder> {
        private String bucketName; 
        private String bucketPrefix; 
        private String bucketRegion; 
        private String description; 
        private String name; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateExpressSyncRequest request) {
            super(request);
            this.bucketName = request.bucketName;
            this.bucketPrefix = request.bucketPrefix;
            this.bucketRegion = request.bucketRegion;
            this.description = request.description;
            this.name = request.name;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The name of the bucket. Take note of the following items:</p>
         * <ul>
         * <li><p>A synchronization group can be associated with only one OSS bucket. All changes made to the data in the bucket are synchronized to the local client.</p>
         * </li>
         * <li><p>If you have not created any shares connected to the OSS bucket, create a share between the file gateway and the OSS bucket first.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sgw-test***</p>
         */
        public Builder bucketName(String bucketName) {
            this.putQueryParameter("BucketName", bucketName);
            this.bucketName = bucketName;
            return this;
        }

        /**
         * <p>The subdirectory of the bucket. If you want to synchronize data changes in a specific subdirectory of the bucket, specify the subdirectory.</p>
         * 
         * <strong>example:</strong>
         * <p>test***</p>
         */
        public Builder bucketPrefix(String bucketPrefix) {
            this.putQueryParameter("BucketPrefix", bucketPrefix);
            this.bucketPrefix = bucketPrefix;
            return this;
        }

        /**
         * <p>The region where the OSS bucket resides.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder bucketRegion(String bucketRegion) {
            this.putQueryParameter("BucketRegion", bucketRegion);
            this.bucketRegion = bucketRegion;
            return this;
        }

        /**
         * <p>The description of the express synchronization group. The description can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Synchronization group test</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the express synchronization group. The name must be 1 to 128 characters in length, and can contain letters, Chinese characters, digits, periods (.), underscores (_), and hyphens (-). It must start with a letter or a Chinese character.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alex-tb***</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        @Override
        public CreateExpressSyncRequest build() {
            return new CreateExpressSyncRequest(this);
        } 

    } 

}
