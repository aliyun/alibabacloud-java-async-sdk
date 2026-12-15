// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CacheCluster} extends {@link TeaModel}
 *
 * <p>CacheCluster</p>
 */
public class CacheCluster extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("clusterId")
    private String clusterId;

    @com.aliyun.core.annotation.NameInMap("clusterName")
    private String clusterName;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("createdBy")
    private String createdBy;

    @com.aliyun.core.annotation.NameInMap("deployInstanceVersion")
    private String deployInstanceVersion;

    @com.aliyun.core.annotation.NameInMap("deployOptionsVersion")
    private Long deployOptionsVersion;

    @com.aliyun.core.annotation.NameInMap("instanceVersion")
    private String instanceVersion;

    @com.aliyun.core.annotation.NameInMap("options")
    private java.util.Map<String, String> options;

    @com.aliyun.core.annotation.NameInMap("optionsVersion")
    private Long optionsVersion;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Long updatedAt;

    @com.aliyun.core.annotation.NameInMap("updatedBy")
    private String updatedBy;

    @com.aliyun.core.annotation.NameInMap("vSwitches")
    private java.util.List<VSwitches> vSwitches;

    @com.aliyun.core.annotation.NameInMap("vpcId")
    private String vpcId;

    private CacheCluster(Builder builder) {
        this.clusterId = builder.clusterId;
        this.clusterName = builder.clusterName;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.deployInstanceVersion = builder.deployInstanceVersion;
        this.deployOptionsVersion = builder.deployOptionsVersion;
        this.instanceVersion = builder.instanceVersion;
        this.options = builder.options;
        this.optionsVersion = builder.optionsVersion;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
        this.vSwitches = builder.vSwitches;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CacheCluster create() {
        return builder().build();
    }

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
     * @return clusterName
     */
    public String getClusterName() {
        return this.clusterName;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return createdBy
     */
    public String getCreatedBy() {
        return this.createdBy;
    }

    /**
     * @return deployInstanceVersion
     */
    public String getDeployInstanceVersion() {
        return this.deployInstanceVersion;
    }

    /**
     * @return deployOptionsVersion
     */
    public Long getDeployOptionsVersion() {
        return this.deployOptionsVersion;
    }

    /**
     * @return instanceVersion
     */
    public String getInstanceVersion() {
        return this.instanceVersion;
    }

    /**
     * @return options
     */
    public java.util.Map<String, String> getOptions() {
        return this.options;
    }

    /**
     * @return optionsVersion
     */
    public Long getOptionsVersion() {
        return this.optionsVersion;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return updatedAt
     */
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    /**
     * @return updatedBy
     */
    public String getUpdatedBy() {
        return this.updatedBy;
    }

    /**
     * @return vSwitches
     */
    public java.util.List<VSwitches> getVSwitches() {
        return this.vSwitches;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    public static final class Builder {
        private String clusterId; 
        private String clusterName; 
        private Long createdAt; 
        private String createdBy; 
        private String deployInstanceVersion; 
        private Long deployOptionsVersion; 
        private String instanceVersion; 
        private java.util.Map<String, String> options; 
        private Long optionsVersion; 
        private String status; 
        private Long updatedAt; 
        private String updatedBy; 
        private java.util.List<VSwitches> vSwitches; 
        private String vpcId; 

        private Builder() {
        } 

        private Builder(CacheCluster model) {
            this.clusterId = model.clusterId;
            this.clusterName = model.clusterName;
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.deployInstanceVersion = model.deployInstanceVersion;
            this.deployOptionsVersion = model.deployOptionsVersion;
            this.instanceVersion = model.instanceVersion;
            this.options = model.options;
            this.optionsVersion = model.optionsVersion;
            this.status = model.status;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
            this.vSwitches = model.vSwitches;
            this.vpcId = model.vpcId;
        } 

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dc-wqewqr*****</p>
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The cluster name.</p>
         * 
         * <strong>example:</strong>
         * <p>cluster_name</p>
         */
        public Builder clusterName(String clusterName) {
            this.clusterName = clusterName;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1744970111419</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The name of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::[accountId]:root</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>The deployed instance version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        public Builder deployInstanceVersion(String deployInstanceVersion) {
            this.deployInstanceVersion = deployInstanceVersion;
            return this;
        }

        /**
         * <p>The deployed options version.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder deployOptionsVersion(Long deployOptionsVersion) {
            this.deployOptionsVersion = deployOptionsVersion;
            return this;
        }

        /**
         * <p>The instance version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        public Builder instanceVersion(String instanceVersion) {
            this.instanceVersion = instanceVersion;
            return this;
        }

        /**
         * <p>The cache cluster configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;worker.replicas&quot;:&quot;2&quot;}</p>
         */
        public Builder options(java.util.Map<String, String> options) {
            this.options = options;
            return this;
        }

        /**
         * <p>The options version.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder optionsVersion(Long optionsVersion) {
            this.optionsVersion = optionsVersion;
            return this;
        }

        /**
         * <p>The cache cluster status. Valid values:</p>
         * <ul>
         * <li>NEW: The cluster is created but not started.</li>
         * <li>STARTING: The cluster is starting.</li>
         * <li>START_FAILED: The cluster failed to start.</li>
         * <li>RUNNING: The cluster is running.</li>
         * <li>PENDING_RESTART: The cluster is pending a restart.</li>
         * <li>PENDING_TERMINATE: The cluster is pending termination.</li>
         * <li>TERMINATING: The cluster is being terminated.</li>
         * <li>TERMINATE_FAILED: The cluster failed to terminate.</li>
         * <li>TERMINATED: The cluster is terminated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>1764555848748</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The name of the updater.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::[accountId]:root</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        /**
         * <p>The list of vSwitches.</p>
         */
        public Builder vSwitches(java.util.List<VSwitches> vSwitches) {
            this.vSwitches = vSwitches;
            return this;
        }

        /**
         * <p>VPC ID</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-2ze****</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        public CacheCluster build() {
            return new CacheCluster(this);
        } 

    } 

    /**
     * 
     * {@link CacheCluster} extends {@link TeaModel}
     *
     * <p>CacheCluster</p>
     */
    public static class VSwitches extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("vSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("zone")
        private String zone;

        private VSwitches(Builder builder) {
            this.vSwitchId = builder.vSwitchId;
            this.zone = builder.zone;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VSwitches create() {
            return builder().build();
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return zone
         */
        public String getZone() {
            return this.zone;
        }

        public static final class Builder {
            private String vSwitchId; 
            private String zone; 

            private Builder() {
            } 

            private Builder(VSwitches model) {
                this.vSwitchId = model.vSwitchId;
                this.zone = model.zone;
            } 

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-bp1thxw8sgypzj2j*****</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The zone of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-e</p>
             */
            public Builder zone(String zone) {
                this.zone = zone;
                return this;
            }

            public VSwitches build() {
                return new VSwitches(this);
            } 

        } 

    }
}
