// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link GetFileStorageCredentialWithEnvRequest} extends {@link RequestModel}
 *
 * <p>GetFileStorageCredentialWithEnvRequest</p>
 */
public class GetFileStorageCredentialWithEnvRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Env")
    private String env;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private Long projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Purpose")
    private String purpose;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseVpcEndpoint")
    private Boolean useVpcEndpoint;

    private GetFileStorageCredentialWithEnvRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.env = builder.env;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
        this.purpose = builder.purpose;
        this.useVpcEndpoint = builder.useVpcEndpoint;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFileStorageCredentialWithEnvRequest create() {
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
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return purpose
     */
    public String getPurpose() {
        return this.purpose;
    }

    /**
     * @return useVpcEndpoint
     */
    public Boolean getUseVpcEndpoint() {
        return this.useVpcEndpoint;
    }

    public static final class Builder extends Request.Builder<GetFileStorageCredentialWithEnvRequest, Builder> {
        private String regionId; 
        private String env; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 
        private String purpose; 
        private Boolean useVpcEndpoint; 

        private Builder() {
            super();
        } 

        private Builder(GetFileStorageCredentialWithEnvRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.env = request.env;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
            this.purpose = request.purpose;
            this.useVpcEndpoint = request.useVpcEndpoint;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The environment identifier. Valid values: DEV and PROD. If this parameter is not specified, the default environment logic of the project is used.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        public Builder env(String env) {
            this.putQueryParameter("Env", env);
            this.env = env;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operator user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>The project ID. This parameter is required when the temporary authorization is used to create a resource file.</p>
         * 
         * <strong>example:</strong>
         * <p>1030131021</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The purpose of the authorization. Valid values: RESOURCE (used to create a resource file), COMPUTE_SOURCE_SETTING (used to store compute source configurations), and NONE (no specific purpose). Default value: NONE.</p>
         * 
         * <strong>example:</strong>
         * <p>RESOURCE</p>
         */
        public Builder purpose(String purpose) {
            this.putQueryParameter("Purpose", purpose);
            this.purpose = purpose;
            return this;
        }

        /**
         * <p>Specifies whether to use the internal endpoint. Default value: false.</p>
         */
        public Builder useVpcEndpoint(Boolean useVpcEndpoint) {
            this.putQueryParameter("UseVpcEndpoint", useVpcEndpoint);
            this.useVpcEndpoint = useVpcEndpoint;
            return this;
        }

        @Override
        public GetFileStorageCredentialWithEnvRequest build() {
            return new GetFileStorageCredentialWithEnvRequest(this);
        } 

    } 

}
