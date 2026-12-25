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
 * {@link CreateStorageBundleRequest} extends {@link RequestModel}
 *
 * <p>CreateStorageBundleRequest</p>
 */
public class CreateStorageBundleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackendBucketRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String backendBucketRegionId;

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

    private CreateStorageBundleRequest(Builder builder) {
        super(builder);
        this.backendBucketRegionId = builder.backendBucketRegionId;
        this.description = builder.description;
        this.name = builder.name;
        this.securityToken = builder.securityToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateStorageBundleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return backendBucketRegionId
     */
    public String getBackendBucketRegionId() {
        return this.backendBucketRegionId;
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

    public static final class Builder extends Request.Builder<CreateStorageBundleRequest, Builder> {
        private String backendBucketRegionId; 
        private String description; 
        private String name; 
        private String securityToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateStorageBundleRequest request) {
            super(request);
            this.backendBucketRegionId = request.backendBucketRegionId;
            this.description = request.description;
            this.name = request.name;
            this.securityToken = request.securityToken;
        } 

        /**
         * <p>The region where the gateway cluster resides. You can call the DescribeRegions operation to obtain valid region IDs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder backendBucketRegionId(String backendBucketRegionId) {
            this.putQueryParameter("BackendBucketRegionId", backendBucketRegionId);
            this.backendBucketRegionId = backendBucketRegionId;
            return this;
        }

        /**
         * <p>The description of the gateway cluster. The description can be up to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>For testing</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the gateway cluster. The name must be 1 to 60 characters in length, and can contain letters, Chinese characters, digits, periods (.), underscores (_), and hyphens (-). It must start with a letter or a Chinese character.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alex-123***</p>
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
        public CreateStorageBundleRequest build() {
            return new CreateStorageBundleRequest(this);
        } 

    } 

}
