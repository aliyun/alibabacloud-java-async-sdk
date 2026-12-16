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
 * {@link CreateComputeResourceRequest} extends {@link RequestModel}
 *
 * <p>CreateComputeResourceRequest</p>
 */
public class CreateComputeResourceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConnectionProperties")
    @com.aliyun.core.annotation.Validation(required = true)
    private String connectionProperties;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConnectionPropertiesMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String connectionPropertiesMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private CreateComputeResourceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.connectionProperties = builder.connectionProperties;
        this.connectionPropertiesMode = builder.connectionPropertiesMode;
        this.description = builder.description;
        this.name = builder.name;
        this.projectId = builder.projectId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateComputeResourceRequest create() {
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
     * @return connectionProperties
     */
    public String getConnectionProperties() {
        return this.connectionProperties;
    }

    /**
     * @return connectionPropertiesMode
     */
    public String getConnectionPropertiesMode() {
        return this.connectionPropertiesMode;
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
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<CreateComputeResourceRequest, Builder> {
        private String regionId; 
        private String connectionProperties; 
        private String connectionPropertiesMode; 
        private String description; 
        private String name; 
        private Long projectId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(CreateComputeResourceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.connectionProperties = request.connectionProperties;
            this.connectionPropertiesMode = request.connectionPropertiesMode;
            this.description = request.description;
            this.name = request.name;
            this.projectId = request.projectId;
            this.type = request.type;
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
         * <p>The JSON string for connection configurations. JSON properties use lower camel case and correspond to the Type and ConnectionPropertiesMode parameters. The required envType property specifies the development environment Dev or the production environment Prod. Specify a valid instance or project identifier that the calling identity has permissions to access. The backend reads the configurations of the instance or project.</p>
         * <p>When using the Hologres instance mode in Alibaba Cloud public cloud, you must also specify regionId, instanceId, database, and authType. For example, if you use the same account, you can use Executor for the development environment and PrimaryAccount for the production environment. If you select SubAccount for the production environment, you must also specify authIdentity. If you enable securityProtocol=authTypeSsl, you must specify sslMode=require.</p>
         * <p>When using the MaxCompute URL mode, specify project, regionId, endpointMode, and authType. For StarRocks, the instance mode uses regionId, instanceId, and instanceType, while the URL mode uses the connection endpoint. For the complete list of fields, refer to the configuration requirements of the corresponding compute engine.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;envType&quot;: &quot;Prod&quot;,
         *   &quot;regionId&quot;: &quot;cn-beijing&quot;,
         *   &quot;instanceId&quot;: &quot;hgprecn-cn-x0r3oun4k001&quot;,
         *   &quot;database&quot;: &quot;testdb&quot;,
         *   &quot;authType&quot;: &quot;PrimaryAccount&quot;,
         *   &quot;securityProtocol&quot;: &quot;authTypeNone&quot;
         * }</p>
         */
        public Builder connectionProperties(String connectionProperties) {
            this.putQueryParameter("ConnectionProperties", connectionProperties);
            this.connectionProperties = connectionProperties;
            return this;
        }

        /**
         * <p>The connection configuration mode of the compute resource. Select a mode based on the Type parameter. Common combinations in Alibaba Cloud public cloud are InstanceMode for hologres, UrlMode for odps, and InstanceMode or UrlMode for starrocks. After selecting a mode, configure the ConnectionProperties parameter accordingly.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>InstanceMode</p>
         */
        public Builder connectionPropertiesMode(String connectionPropertiesMode) {
            this.putQueryParameter("ConnectionPropertiesMode", connectionPropertiesMode);
            this.connectionPropertiesMode = connectionPropertiesMode;
            return this;
        }

        /**
         * <p>The description of the compute resource. The description can be up to 3,000 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_holo_cs</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The name of the compute resource. The name can contain letters, digits, and underscores (_), and cannot start with a digit or an underscore. It can be up to 255 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_holo_cs</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the DataWorks workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The type of the compute engine to bind. Common valid values include hologres for Hologres, odps for MaxCompute, and starrocks for StarRocks. The Type parameter determines the available ConnectionPropertiesMode and the corresponding connection properties.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>hologres</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public CreateComputeResourceRequest build() {
            return new CreateComputeResourceRequest(this);
        } 

    } 

}
