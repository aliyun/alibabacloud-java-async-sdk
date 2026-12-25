// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link DisableProjectExtensionRequest} extends {@link RequestModel}
 *
 * <p>DisableProjectExtensionRequest</p>
 */
public class DisableProjectExtensionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExtensionCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String extensionCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true, minimum = 1)
    private Long projectId;

    private DisableProjectExtensionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.extensionCode = builder.extensionCode;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DisableProjectExtensionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return extensionCode
     */
    public String getExtensionCode() {
        return this.extensionCode;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<DisableProjectExtensionRequest, Builder> {
        private String regionId; 
        private String extensionCode; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(DisableProjectExtensionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.extensionCode = request.extensionCode;
            this.projectId = request.projectId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The unique code of the extension. You can obtain the code of a custom extension from PagingInfo.Extensions returned by ListExtensions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a12bc3456789426e9f013ab456789def</p>
         */
        public Builder extensionCode(String extensionCode) {
            this.putBodyParameter("ExtensionCode", extensionCode);
            this.extensionCode = extensionCode;
            return this;
        }

        /**
         * <p>The ID of the target workspace. The value must be a positive integer. You can view the ID in the workspace list of the DataWorks console.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder projectId(Long projectId) {
            this.putBodyParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public DisableProjectExtensionRequest build() {
            return new DisableProjectExtensionRequest(this);
        } 

    } 

}
