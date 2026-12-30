// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DeleteLicenseKeyRequest} extends {@link RequestModel}
 *
 * <p>DeleteLicenseKeyRequest</p>
 */
public class DeleteLicenseKeyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("keyName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 32, minLength = 1)
    private String keyName;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    private DeleteLicenseKeyRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.keyName = builder.keyName;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteLicenseKeyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return keyName
     */
    public String getKeyName() {
        return this.keyName;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<DeleteLicenseKeyRequest, Builder> {
        private String workspace; 
        private String keyName; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteLicenseKeyRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.keyName = request.keyName;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The name of the workspace to which the credential belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example-workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The name of the credential. The name is case-sensitive. It must be 1 to 32 characters in length and can contain only letters, digits, underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>prod01</p>
         */
        public Builder keyName(String keyName) {
            this.putPathParameter("keyName", keyName);
            this.keyName = keyName;
            return this;
        }

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public DeleteLicenseKeyRequest build() {
            return new DeleteLicenseKeyRequest(this);
        } 

    } 

}
