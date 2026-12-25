// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link ModifyNodePoolNodeConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyNodePoolNodeConfigRequest</p>
 */
public class ModifyNodePoolNodeConfigRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("NodepoolId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nodepoolId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("containerd_config")
    private ContainerdConfig containerdConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("kubelet_config")
    private KubeletConfig kubeletConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("node_names")
    private java.util.List<String> nodeNames;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("os_config")
    private OsConfig osConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("rolling_policy")
    private RollingPolicy rollingPolicy;

    private ModifyNodePoolNodeConfigRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.nodepoolId = builder.nodepoolId;
        this.containerdConfig = builder.containerdConfig;
        this.kubeletConfig = builder.kubeletConfig;
        this.nodeNames = builder.nodeNames;
        this.osConfig = builder.osConfig;
        this.rollingPolicy = builder.rollingPolicy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyNodePoolNodeConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return nodepoolId
     */
    public String getNodepoolId() {
        return this.nodepoolId;
    }

    /**
     * @return containerdConfig
     */
    public ContainerdConfig getContainerdConfig() {
        return this.containerdConfig;
    }

    /**
     * @return kubeletConfig
     */
    public KubeletConfig getKubeletConfig() {
        return this.kubeletConfig;
    }

    /**
     * @return nodeNames
     */
    public java.util.List<String> getNodeNames() {
        return this.nodeNames;
    }

    /**
     * @return osConfig
     */
    public OsConfig getOsConfig() {
        return this.osConfig;
    }

    /**
     * @return rollingPolicy
     */
    public RollingPolicy getRollingPolicy() {
        return this.rollingPolicy;
    }

    public static final class Builder extends Request.Builder<ModifyNodePoolNodeConfigRequest, Builder> {
        private String clusterId; 
        private String nodepoolId; 
        private ContainerdConfig containerdConfig; 
        private KubeletConfig kubeletConfig; 
        private java.util.List<String> nodeNames; 
        private OsConfig osConfig; 
        private RollingPolicy rollingPolicy; 

        private Builder() {
            super();
        } 

        private Builder(ModifyNodePoolNodeConfigRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.nodepoolId = request.nodepoolId;
            this.containerdConfig = request.containerdConfig;
            this.kubeletConfig = request.kubeletConfig;
            this.nodeNames = request.nodeNames;
            this.osConfig = request.osConfig;
            this.rollingPolicy = request.rollingPolicy;
        } 

        /**
         * <p>The ID of the cluster.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c23421cfa74454bc8b37163fd19af****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putPathParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The ID of the node pool.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>np8d8c9c2cd0f64e89884f82a5fbcd****</p>
         */
        public Builder nodepoolId(String nodepoolId) {
            this.putPathParameter("NodepoolId", nodepoolId);
            this.nodepoolId = nodepoolId;
            return this;
        }

        /**
         * <p>The containerd runtime configuration.</p>
         */
        public Builder containerdConfig(ContainerdConfig containerdConfig) {
            this.putBodyParameter("containerd_config", containerdConfig);
            this.containerdConfig = containerdConfig;
            return this;
        }

        /**
         * <p>The kubelet parameter settings.</p>
         */
        public Builder kubeletConfig(KubeletConfig kubeletConfig) {
            this.putBodyParameter("kubelet_config", kubeletConfig);
            this.kubeletConfig = kubeletConfig;
            return this;
        }

        /**
         * <p>The list of specified nodes to upgrade.</p>
         */
        public Builder nodeNames(java.util.List<String> nodeNames) {
            this.putBodyParameter("node_names", nodeNames);
            this.nodeNames = nodeNames;
            return this;
        }

        /**
         * <p>The operating system parameter settings.</p>
         */
        public Builder osConfig(OsConfig osConfig) {
            this.putBodyParameter("os_config", osConfig);
            this.osConfig = osConfig;
            return this;
        }

        /**
         * <p>The rolling update configuration.</p>
         */
        public Builder rollingPolicy(RollingPolicy rollingPolicy) {
            this.putBodyParameter("rolling_policy", rollingPolicy);
            this.rollingPolicy = rollingPolicy;
            return this;
        }

        @Override
        public ModifyNodePoolNodeConfigRequest build() {
            return new ModifyNodePoolNodeConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyNodePoolNodeConfigRequest} extends {@link TeaModel}
     *
     * <p>ModifyNodePoolNodeConfigRequest</p>
     */
    public static class OsConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("hugepage")
        private Hugepage hugepage;

        @com.aliyun.core.annotation.NameInMap("sysctl")
        private java.util.Map<String, ?> sysctl;

        private OsConfig(Builder builder) {
            this.hugepage = builder.hugepage;
            this.sysctl = builder.sysctl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OsConfig create() {
            return builder().build();
        }

        /**
         * @return hugepage
         */
        public Hugepage getHugepage() {
            return this.hugepage;
        }

        /**
         * @return sysctl
         */
        public java.util.Map<String, ?> getSysctl() {
            return this.sysctl;
        }

        public static final class Builder {
            private Hugepage hugepage; 
            private java.util.Map<String, ?> sysctl; 

            private Builder() {
            } 

            private Builder(OsConfig model) {
                this.hugepage = model.hugepage;
                this.sysctl = model.sysctl;
            } 

            /**
             * <p>The hugepage configuration.</p>
             */
            public Builder hugepage(Hugepage hugepage) {
                this.hugepage = hugepage;
                return this;
            }

            /**
             * <p>The custom sysctl parameter settings.</p>
             */
            public Builder sysctl(java.util.Map<String, ?> sysctl) {
                this.sysctl = sysctl;
                return this;
            }

            public OsConfig build() {
                return new OsConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyNodePoolNodeConfigRequest} extends {@link TeaModel}
     *
     * <p>ModifyNodePoolNodeConfigRequest</p>
     */
    public static class RollingPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("max_failed_nodes")
        private Long maxFailedNodes;

        @com.aliyun.core.annotation.NameInMap("max_parallelism")
        private Long maxParallelism;

        private RollingPolicy(Builder builder) {
            this.maxFailedNodes = builder.maxFailedNodes;
            this.maxParallelism = builder.maxParallelism;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RollingPolicy create() {
            return builder().build();
        }

        /**
         * @return maxFailedNodes
         */
        public Long getMaxFailedNodes() {
            return this.maxFailedNodes;
        }

        /**
         * @return maxParallelism
         */
        public Long getMaxParallelism() {
            return this.maxParallelism;
        }

        public static final class Builder {
            private Long maxFailedNodes; 
            private Long maxParallelism; 

            private Builder() {
            } 

            private Builder(RollingPolicy model) {
                this.maxFailedNodes = model.maxFailedNodes;
                this.maxParallelism = model.maxParallelism;
            } 

            /**
             * <p>The maximum number of nodes that are allowed to fail during a rolling update. Default value: 0. A value of 0 indicates that the task fails if any node fails. A value greater than 0 indicates that the task fails and stops if the cumulative number of failed nodes exceeds this value.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder maxFailedNodes(Long maxFailedNodes) {
                this.maxFailedNodes = maxFailedNodes;
                return this;
            }

            /**
             * <p>Node updates in the node pool are performed in batches. This parameter specifies the maximum number of nodes that can be updated in parallel in each batch.</p>
             * <p>Valid values: 1 to 10.</p>
             * <p>Default value: 10.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder maxParallelism(Long maxParallelism) {
                this.maxParallelism = maxParallelism;
                return this;
            }

            public RollingPolicy build() {
                return new RollingPolicy(this);
            } 

        } 

    }
}
