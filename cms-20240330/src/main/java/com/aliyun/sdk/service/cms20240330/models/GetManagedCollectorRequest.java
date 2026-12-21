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
 * {@link GetManagedCollectorRequest} extends {@link RequestModel}
 *
 * <p>GetManagedCollectorRequest</p>
 */
public class GetManagedCollectorRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("collectorId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String collectorId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("includeConfig")
    private Boolean includeConfig;

    private GetManagedCollectorRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.collectorId = builder.collectorId;
        this.includeConfig = builder.includeConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetManagedCollectorRequest create() {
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
     * @return collectorId
     */
    public String getCollectorId() {
        return this.collectorId;
    }

    /**
     * @return includeConfig
     */
    public Boolean getIncludeConfig() {
        return this.includeConfig;
    }

    public static final class Builder extends Request.Builder<GetManagedCollectorRequest, Builder> {
        private String workspace; 
        private String collectorId; 
        private Boolean includeConfig; 

        private Builder() {
            super();
        } 

        private Builder(GetManagedCollectorRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.collectorId = request.collectorId;
            this.includeConfig = request.includeConfig;
        } 

        /**
         * <p>The name of the workspace. The workspace must exist in the current account and the requested region. Set this parameter to default to use the default workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The instance identity of the managed Collector. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        public Builder collectorId(String collectorId) {
            this.putPathParameter("collectorId", collectorId);
            this.collectorId = collectorId;
            return this;
        }

        /**
         * <p>Specifies whether to return the effective native YAML configuration. If set to true, the collector.configYaml field is returned. Default value: false, which indicates that the configuration body is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeConfig(Boolean includeConfig) {
            this.putQueryParameter("includeConfig", includeConfig);
            this.includeConfig = includeConfig;
            return this;
        }

        @Override
        public GetManagedCollectorRequest build() {
            return new GetManagedCollectorRequest(this);
        } 

    } 

}
