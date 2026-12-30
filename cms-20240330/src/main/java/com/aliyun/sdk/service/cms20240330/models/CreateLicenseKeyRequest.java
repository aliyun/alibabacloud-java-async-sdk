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
 * {@link CreateLicenseKeyRequest} extends {@link RequestModel}
 *
 * <p>CreateLicenseKeyRequest</p>
 */
public class CreateLicenseKeyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(maxLength = 256)
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("keyName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 32, minLength = 1)
    private String keyName;

    private CreateLicenseKeyRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.regionId = builder.regionId;
        this.description = builder.description;
        this.keyName = builder.keyName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLicenseKeyRequest create() {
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return keyName
     */
    public String getKeyName() {
        return this.keyName;
    }

    public static final class Builder extends Request.Builder<CreateLicenseKeyRequest, Builder> {
        private String workspace; 
        private String regionId; 
        private String description; 
        private String keyName; 

        private Builder() {
            super();
        } 

        private Builder(CreateLicenseKeyRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.regionId = request.regionId;
            this.description = request.description;
            this.keyName = request.keyName;
        } 

        /**
         * <p>The name of the workspace to which the collection credential belongs.</p>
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
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The purpose description of the collection credential. The description can be up to 256 characters in length. The server removes leading and trailing whitespace. A blank description is treated as not provided.</p>
         * 
         * <strong>example:</strong>
         * <p>Application collection credential</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the collection credential. The name is case-sensitive and must be 1 to 32 characters in length. It can contain only letters, digits, underscores (_), and hyphens (-). Only system_initial indicates the initial system credential. initial and default can be used as regular names.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>prod01</p>
         */
        public Builder keyName(String keyName) {
            this.putBodyParameter("keyName", keyName);
            this.keyName = keyName;
            return this;
        }

        @Override
        public CreateLicenseKeyRequest build() {
            return new CreateLicenseKeyRequest(this);
        } 

    } 

}
