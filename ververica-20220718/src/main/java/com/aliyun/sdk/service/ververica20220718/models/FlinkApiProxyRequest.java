// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link FlinkApiProxyRequest} extends {@link RequestModel}
 *
 * <p>FlinkApiProxyRequest</p>
 */
public class FlinkApiProxyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("flinkApiPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String flinkApiPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resourceType;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private FlinkApiProxyRequest(Builder builder) {
        super(builder);
        this.flinkApiPath = builder.flinkApiPath;
        this.namespace = builder.namespace;
        this.resourceId = builder.resourceId;
        this.resourceType = builder.resourceType;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FlinkApiProxyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return flinkApiPath
     */
    public String getFlinkApiPath() {
        return this.flinkApiPath;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return resourceId
     */
    public String getResourceId() {
        return this.resourceId;
    }

    /**
     * @return resourceType
     */
    public String getResourceType() {
        return this.resourceType;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<FlinkApiProxyRequest, Builder> {
        private String flinkApiPath; 
        private String namespace; 
        private String resourceId; 
        private String resourceType; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(FlinkApiProxyRequest request) {
            super(request);
            this.flinkApiPath = request.flinkApiPath;
            this.namespace = request.namespace;
            this.resourceId = request.resourceId;
            this.resourceType = request.resourceType;
            this.workspace = request.workspace;
        } 

        /**
         * <p>The path of the Flink REST API. For example, you can use /jobs/jobid/config to obtain the configuration information of the job corresponding to the job ID. For more information, see the <a href="https://nightlies.apache.org/flink/flink-docs-release-1.19/zh/docs/ops/rest_api/">Flink community REST API documentation</a>.</p>
         * <p>This parameter is required.</p>
         */
        public Builder flinkApiPath(String flinkApiPath) {
            this.putQueryParameter("flinkApiPath", flinkApiPath);
            this.flinkApiPath = flinkApiPath;
            return this;
        }

        /**
         * <p>The name of the namespace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        public Builder namespace(String namespace) {
            this.putQueryParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The ID of the resource. If the resource type is jobs, use the job ID. If the resource type is sessionclusters, use the name of the session cluster.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5a27a3aa-c5b9-4dc1-8c86-be57d2d6****</p>
         */
        public Builder resourceId(String resourceId) {
            this.putQueryParameter("resourceId", resourceId);
            this.resourceId = resourceId;
            return this;
        }

        /**
         * <p>The type of the resource. Valid values:</p>
         * <ul>
         * <li>
         * jobs
         * </li>
         * <li>
         * sessionclusters
         * </li>
         * </ul>
         * 
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>jobs</p>
         */
        public Builder resourceType(String resourceType) {
            this.putQueryParameter("resourceType", resourceType);
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a14bd5d90a****</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public FlinkApiProxyRequest build() {
            return new FlinkApiProxyRequest(this);
        } 

    } 

}
