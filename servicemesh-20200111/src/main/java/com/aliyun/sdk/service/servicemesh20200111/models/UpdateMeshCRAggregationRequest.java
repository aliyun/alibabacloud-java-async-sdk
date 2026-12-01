// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.servicemesh20200111.models;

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
 * {@link UpdateMeshCRAggregationRequest} extends {@link RequestModel}
 *
 * <p>UpdateMeshCRAggregationRequest</p>
 */
public class UpdateMeshCRAggregationRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CPULimit")
    private String CPULimit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CPURequirement")
    private String CPURequirement;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MemoryLimit")
    private String memoryLimit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MemoryRequirement")
    private String memoryRequirement;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ServiceMeshId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceMeshId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UsePublicApiServer")
    private Boolean usePublicApiServer;

    private UpdateMeshCRAggregationRequest(Builder builder) {
        super(builder);
        this.CPULimit = builder.CPULimit;
        this.CPURequirement = builder.CPURequirement;
        this.enabled = builder.enabled;
        this.memoryLimit = builder.memoryLimit;
        this.memoryRequirement = builder.memoryRequirement;
        this.serviceMeshId = builder.serviceMeshId;
        this.usePublicApiServer = builder.usePublicApiServer;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMeshCRAggregationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return CPULimit
     */
    public String getCPULimit() {
        return this.CPULimit;
    }

    /**
     * @return CPURequirement
     */
    public String getCPURequirement() {
        return this.CPURequirement;
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return memoryLimit
     */
    public String getMemoryLimit() {
        return this.memoryLimit;
    }

    /**
     * @return memoryRequirement
     */
    public String getMemoryRequirement() {
        return this.memoryRequirement;
    }

    /**
     * @return serviceMeshId
     */
    public String getServiceMeshId() {
        return this.serviceMeshId;
    }

    /**
     * @return usePublicApiServer
     */
    public Boolean getUsePublicApiServer() {
        return this.usePublicApiServer;
    }

    public static final class Builder extends Request.Builder<UpdateMeshCRAggregationRequest, Builder> {
        private String CPULimit; 
        private String CPURequirement; 
        private Boolean enabled; 
        private String memoryLimit; 
        private String memoryRequirement; 
        private String serviceMeshId; 
        private Boolean usePublicApiServer; 

        private Builder() {
            super();
        } 

        private Builder(UpdateMeshCRAggregationRequest request) {
            super(request);
            this.CPULimit = request.CPULimit;
            this.CPURequirement = request.CPURequirement;
            this.enabled = request.enabled;
            this.memoryLimit = request.memoryLimit;
            this.memoryRequirement = request.memoryRequirement;
            this.serviceMeshId = request.serviceMeshId;
            this.usePublicApiServer = request.usePublicApiServer;
        } 

        /**
         * <p>When KubeAPI-based access to Istio resources is enabled, a component is installed in the data plane cluster. This parameter specifies the CPU resource limit for the component. Use the standard Kubernetes format for CPU resources.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder CPULimit(String CPULimit) {
            this.putBodyParameter("CPULimit", CPULimit);
            this.CPULimit = CPULimit;
            return this;
        }

        /**
         * <p>When KubeAPI-based access to Istio resources is enabled, a component is installed in the data plane cluster. This parameter specifies the CPU resource request for the component. Use the standard Kubernetes format for CPU resources.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder CPURequirement(String CPURequirement) {
            this.putBodyParameter("CPURequirement", CPURequirement);
            this.CPURequirement = CPURequirement;
            return this;
        }

        /**
         * <p>Specifies whether the data plane can access Istio resources in ASM using the KubeAPI. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: Enable the feature.</p>
         * </li>
         * <li><p><code>false</code>: Disable the feature.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putBodyParameter("Enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>When KubeAPI-based access to Istio resources is enabled, a component is installed in the data plane cluster. This parameter specifies the memory resource limit for the component. Use the standard Kubernetes format for memory resources. 1 Mi is equivalent to 1024 KiB.</p>
         * 
         * <strong>example:</strong>
         * <p>500Mi</p>
         */
        public Builder memoryLimit(String memoryLimit) {
            this.putBodyParameter("MemoryLimit", memoryLimit);
            this.memoryLimit = memoryLimit;
            return this;
        }

        /**
         * <p>When KubeAPI-based access to Istio resources is enabled, a component is installed in the data plane cluster. This parameter specifies the memory resource request for the component. Use the standard Kubernetes format for memory resources. 1 Mi is equivalent to 1024 KiB.</p>
         * 
         * <strong>example:</strong>
         * <p>500Mi</p>
         */
        public Builder memoryRequirement(String memoryRequirement) {
            this.putBodyParameter("MemoryRequirement", memoryRequirement);
            this.memoryRequirement = memoryRequirement;
            return this;
        }

        /**
         * <p>The ID of the ASM instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c08ba3fd1e6484b0f8cc1ad8fe10d****</p>
         */
        public Builder serviceMeshId(String serviceMeshId) {
            this.putBodyParameter("ServiceMeshId", serviceMeshId);
            this.serviceMeshId = serviceMeshId;
            return this;
        }

        /**
         * <p>Specifies whether the data plane uses the public endpoint of the ASM API server to access Istio resources. This parameter applies only when KubeAPI-based access is enabled. Valid values:</p>
         * <ul>
         * <li><p><code>true</code>: The data plane uses the public endpoint of the ASM API server to access Istio resources.</p>
         * </li>
         * <li><p><code>false</code>: The data plane uses the private endpoint of the ASM API server to access Istio resources.</p>
         * </li>
         * </ul>
         * <p>The default value is <code>false</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder usePublicApiServer(Boolean usePublicApiServer) {
            this.putBodyParameter("UsePublicApiServer", usePublicApiServer);
            this.usePublicApiServer = usePublicApiServer;
            return this;
        }

        @Override
        public UpdateMeshCRAggregationRequest build() {
            return new UpdateMeshCRAggregationRequest(this);
        } 

    } 

}
