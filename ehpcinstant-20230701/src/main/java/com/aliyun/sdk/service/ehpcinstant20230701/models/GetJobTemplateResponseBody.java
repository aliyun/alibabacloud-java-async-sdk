// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>GetJobTemplateResponseBody</p>
 */
public class GetJobTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("JobTemplateConfig")
    private JobTemplateConfig jobTemplateConfig;

    @com.aliyun.core.annotation.NameInMap("JobTemplateDescription")
    private String jobTemplateDescription;

    @com.aliyun.core.annotation.NameInMap("JobTemplateId")
    private String jobTemplateId;

    @com.aliyun.core.annotation.NameInMap("JobTemplateName")
    private String jobTemplateName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("UpdateTime")
    private String updateTime;

    private GetJobTemplateResponseBody(Builder builder) {
        this.createTime = builder.createTime;
        this.jobTemplateConfig = builder.jobTemplateConfig;
        this.jobTemplateDescription = builder.jobTemplateDescription;
        this.jobTemplateId = builder.jobTemplateId;
        this.jobTemplateName = builder.jobTemplateName;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobTemplateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return jobTemplateConfig
     */
    public JobTemplateConfig getJobTemplateConfig() {
        return this.jobTemplateConfig;
    }

    /**
     * @return jobTemplateDescription
     */
    public String getJobTemplateDescription() {
        return this.jobTemplateDescription;
    }

    /**
     * @return jobTemplateId
     */
    public String getJobTemplateId() {
        return this.jobTemplateId;
    }

    /**
     * @return jobTemplateName
     */
    public String getJobTemplateName() {
        return this.jobTemplateName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String createTime; 
        private JobTemplateConfig jobTemplateConfig; 
        private String jobTemplateDescription; 
        private String jobTemplateId; 
        private String jobTemplateName; 
        private String requestId; 
        private String status; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(GetJobTemplateResponseBody model) {
            this.createTime = model.createTime;
            this.jobTemplateConfig = model.jobTemplateConfig;
            this.jobTemplateDescription = model.jobTemplateDescription;
            this.jobTemplateId = model.jobTemplateId;
            this.jobTemplateName = model.jobTemplateName;
            this.requestId = model.requestId;
            this.status = model.status;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The creation time. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-20 11:09:59</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The template configuration.</p>
         */
        public Builder jobTemplateConfig(JobTemplateConfig jobTemplateConfig) {
            this.jobTemplateConfig = jobTemplateConfig;
            return this;
        }

        /**
         * <p>The template description.</p>
         * 
         * <strong>example:</strong>
         * <p>Demo</p>
         */
        public Builder jobTemplateDescription(String jobTemplateDescription) {
            this.jobTemplateDescription = jobTemplateDescription;
            return this;
        }

        /**
         * <p>The ID of the job template.</p>
         * 
         * <strong>example:</strong>
         * <p>jt-xxxx</p>
         */
        public Builder jobTemplateId(String jobTemplateId) {
            this.jobTemplateId = jobTemplateId;
            return this;
        }

        /**
         * <p>The template name.</p>
         * 
         * <strong>example:</strong>
         * <p>my-template</p>
         */
        public Builder jobTemplateName(String jobTemplateName) {
            this.jobTemplateName = jobTemplateName;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The status of the job template.</p>
         * 
         * <strong>example:</strong>
         * <p>Working</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The update time. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-20 11:09:59</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public GetJobTemplateResponseBody build() {
            return new GetJobTemplateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class Network extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableExternalIpAddress")
        private Boolean enableExternalIpAddress;

        @com.aliyun.core.annotation.NameInMap("VpcConnectionId")
        private String vpcConnectionId;

        @com.aliyun.core.annotation.NameInMap("Vswitch")
        private java.util.List<String> vswitch;

        private Network(Builder builder) {
            this.enableExternalIpAddress = builder.enableExternalIpAddress;
            this.vpcConnectionId = builder.vpcConnectionId;
            this.vswitch = builder.vswitch;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Network create() {
            return builder().build();
        }

        /**
         * @return enableExternalIpAddress
         */
        public Boolean getEnableExternalIpAddress() {
            return this.enableExternalIpAddress;
        }

        /**
         * @return vpcConnectionId
         */
        public String getVpcConnectionId() {
            return this.vpcConnectionId;
        }

        /**
         * @return vswitch
         */
        public java.util.List<String> getVswitch() {
            return this.vswitch;
        }

        public static final class Builder {
            private Boolean enableExternalIpAddress; 
            private String vpcConnectionId; 
            private java.util.List<String> vswitch; 

            private Builder() {
            } 

            private Builder(Network model) {
                this.enableExternalIpAddress = model.enableExternalIpAddress;
                this.vpcConnectionId = model.vpcConnectionId;
                this.vswitch = model.vswitch;
            } 

            /**
             * <p>Specifies whether to create a public IP address for the job. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enableExternalIpAddress(Boolean enableExternalIpAddress) {
                this.enableExternalIpAddress = enableExternalIpAddress;
                return this;
            }

            /**
             * <p>The network connectivity ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vc-xxx</p>
             */
            public Builder vpcConnectionId(String vpcConnectionId) {
                this.vpcConnectionId = vpcConnectionId;
                return this;
            }

            /**
             * <p>The vSwitches.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;vsw-xxx&quot;]</p>
             */
            public Builder vswitch(java.util.List<String> vswitch) {
                this.vswitch = vswitch;
                return this;
            }

            public Network build() {
                return new Network(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>TestKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>TestValue</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class DeploymentPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllocationSpec")
        private String allocationSpec;

        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("Network")
        private Network network;

        @com.aliyun.core.annotation.NameInMap("Pool")
        private String pool;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("Tags")
        private java.util.List<Tags> tags;

        private DeploymentPolicy(Builder builder) {
            this.allocationSpec = builder.allocationSpec;
            this.level = builder.level;
            this.network = builder.network;
            this.pool = builder.pool;
            this.priority = builder.priority;
            this.tags = builder.tags;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeploymentPolicy create() {
            return builder().build();
        }

        /**
         * @return allocationSpec
         */
        public String getAllocationSpec() {
            return this.allocationSpec;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return network
         */
        public Network getNetwork() {
            return this.network;
        }

        /**
         * @return pool
         */
        public String getPool() {
            return this.pool;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        public static final class Builder {
            private String allocationSpec; 
            private String level; 
            private Network network; 
            private String pool; 
            private Integer priority; 
            private java.util.List<Tags> tags; 

            private Builder() {
            } 

            private Builder(DeploymentPolicy model) {
                this.allocationSpec = model.allocationSpec;
                this.level = model.level;
                this.network = model.network;
                this.pool = model.pool;
                this.priority = model.priority;
                this.tags = model.tags;
            } 

            /**
             * <p>The resource type.</p>
             * 
             * <strong>example:</strong>
             * <p>Dedicated</p>
             */
            public Builder allocationSpec(String allocationSpec) {
                this.allocationSpec = allocationSpec;
                return this;
            }

            /**
             * <p>The computing power level. This parameter is valid only when the resource type is economy. Valid values:</p>
             * <ul>
             * <li>General: general-purpose.</li>
             * <li>Performance: compute-optimized.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>General</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The network configuration.</p>
             */
            public Builder network(Network network) {
                this.network = network;
                return this;
            }

            /**
             * <p>The job resource pool.</p>
             * 
             * <strong>example:</strong>
             * <p>my-pool</p>
             */
            public Builder pool(String pool) {
                this.pool = pool;
                return this;
            }

            /**
             * <p>The job priority. A larger value indicates a higher scheduling priority for the job.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The tags of the job.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            public DeploymentPolicy build() {
                return new DeploymentPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class FireWallPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FirewallPolicyIds")
        private java.util.List<String> firewallPolicyIds;

        private FireWallPolicy(Builder builder) {
            this.firewallPolicyIds = builder.firewallPolicyIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FireWallPolicy create() {
            return builder().build();
        }

        /**
         * @return firewallPolicyIds
         */
        public java.util.List<String> getFirewallPolicyIds() {
            return this.firewallPolicyIds;
        }

        public static final class Builder {
            private java.util.List<String> firewallPolicyIds; 

            private Builder() {
            } 

            private Builder(FireWallPolicy model) {
                this.firewallPolicyIds = model.firewallPolicyIds;
            } 

            /**
             * <p>The firewall policy IDs.</p>
             */
            public Builder firewallPolicyIds(java.util.List<String> firewallPolicyIds) {
                this.firewallPolicyIds = firewallPolicyIds;
                return this;
            }

            public FireWallPolicy build() {
                return new FireWallPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class SecurityGroup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SecurityGroupIds")
        private java.util.List<String> securityGroupIds;

        private SecurityGroup(Builder builder) {
            this.securityGroupIds = builder.securityGroupIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecurityGroup create() {
            return builder().build();
        }

        /**
         * @return securityGroupIds
         */
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        public static final class Builder {
            private java.util.List<String> securityGroupIds; 

            private Builder() {
            } 

            private Builder(SecurityGroup model) {
                this.securityGroupIds = model.securityGroupIds;
            } 

            /**
             * <p>The security group IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sg-xxx&quot;]</p>
             */
            public Builder securityGroupIds(java.util.List<String> securityGroupIds) {
                this.securityGroupIds = securityGroupIds;
                return this;
            }

            public SecurityGroup build() {
                return new SecurityGroup(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class SecurityPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FireWallPolicy")
        private FireWallPolicy fireWallPolicy;

        @com.aliyun.core.annotation.NameInMap("SecurityGroup")
        private SecurityGroup securityGroup;

        private SecurityPolicy(Builder builder) {
            this.fireWallPolicy = builder.fireWallPolicy;
            this.securityGroup = builder.securityGroup;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecurityPolicy create() {
            return builder().build();
        }

        /**
         * @return fireWallPolicy
         */
        public FireWallPolicy getFireWallPolicy() {
            return this.fireWallPolicy;
        }

        /**
         * @return securityGroup
         */
        public SecurityGroup getSecurityGroup() {
            return this.securityGroup;
        }

        public static final class Builder {
            private FireWallPolicy fireWallPolicy; 
            private SecurityGroup securityGroup; 

            private Builder() {
            } 

            private Builder(SecurityPolicy model) {
                this.fireWallPolicy = model.fireWallPolicy;
                this.securityGroup = model.securityGroup;
            } 

            /**
             * <p>The firewall policy.</p>
             */
            public Builder fireWallPolicy(FireWallPolicy fireWallPolicy) {
                this.fireWallPolicy = fireWallPolicy;
                return this;
            }

            /**
             * <p>The security group.</p>
             */
            public Builder securityGroup(SecurityGroup securityGroup) {
                this.securityGroup = securityGroup;
                return this;
            }

            public SecurityPolicy build() {
                return new SecurityPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class ArraySpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IndexEnd")
        private Integer indexEnd;

        @com.aliyun.core.annotation.NameInMap("IndexStart")
        private Integer indexStart;

        @com.aliyun.core.annotation.NameInMap("IndexStep")
        private Integer indexStep;

        private ArraySpec(Builder builder) {
            this.indexEnd = builder.indexEnd;
            this.indexStart = builder.indexStart;
            this.indexStep = builder.indexStep;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ArraySpec create() {
            return builder().build();
        }

        /**
         * @return indexEnd
         */
        public Integer getIndexEnd() {
            return this.indexEnd;
        }

        /**
         * @return indexStart
         */
        public Integer getIndexStart() {
            return this.indexStart;
        }

        /**
         * @return indexStep
         */
        public Integer getIndexStep() {
            return this.indexStep;
        }

        public static final class Builder {
            private Integer indexEnd; 
            private Integer indexStart; 
            private Integer indexStep; 

            private Builder() {
            } 

            private Builder(ArraySpec model) {
                this.indexEnd = model.indexEnd;
                this.indexStart = model.indexStart;
                this.indexStep = model.indexStep;
            } 

            /**
             * <p>The end index of the array job. Valid values: 0 to 4999. The value must be greater than or equal to IndexStart.</p>
             * 
             * <strong>example:</strong>
             * <p>9</p>
             */
            public Builder indexEnd(Integer indexEnd) {
                this.indexEnd = indexEnd;
                return this;
            }

            /**
             * <p>The start index of the array job. Valid values: 0 to 4999.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder indexStart(Integer indexStart) {
                this.indexStart = indexStart;
                return this;
            }

            /**
             * <p>The step size of the array job index.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder indexStep(Integer indexStep) {
                this.indexStep = indexStep;
                return this;
            }

            public ArraySpec build() {
                return new ArraySpec(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class ExecutorPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArraySpec")
        private ArraySpec arraySpec;

        @com.aliyun.core.annotation.NameInMap("MaxCount")
        private Integer maxCount;

        private ExecutorPolicy(Builder builder) {
            this.arraySpec = builder.arraySpec;
            this.maxCount = builder.maxCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExecutorPolicy create() {
            return builder().build();
        }

        /**
         * @return arraySpec
         */
        public ArraySpec getArraySpec() {
            return this.arraySpec;
        }

        /**
         * @return maxCount
         */
        public Integer getMaxCount() {
            return this.maxCount;
        }

        public static final class Builder {
            private ArraySpec arraySpec; 
            private Integer maxCount; 

            private Builder() {
            } 

            private Builder(ExecutorPolicy model) {
                this.arraySpec = model.arraySpec;
                this.maxCount = model.maxCount;
            } 

            /**
             * <p>The details of the array job.</p>
             */
            public Builder arraySpec(ArraySpec arraySpec) {
                this.arraySpec = arraySpec;
                return this;
            }

            /**
             * <p>The maximum number of nodes for the job execution.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxCount(Integer maxCount) {
                this.maxCount = maxCount;
                return this;
            }

            public ExecutorPolicy build() {
                return new ExecutorPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class Disks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Size")
        private Integer size;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Disks(Builder builder) {
            this.size = builder.size;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Disks create() {
            return builder().build();
        }

        /**
         * @return size
         */
        public Integer getSize() {
            return this.size;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer size; 
            private String type; 

            private Builder() {
            } 

            private Builder(Disks model) {
                this.size = model.size;
                this.type = model.type;
            } 

            /**
             * <p>The cloud disk size. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>40</p>
             */
            public Builder size(Integer size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The cloud disk type.</p>
             * 
             * <strong>example:</strong>
             * <p>System</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Disks build() {
                return new Disks(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class Resource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cores")
        private Float cores;

        @com.aliyun.core.annotation.NameInMap("Disks")
        private java.util.List<Disks> disks;

        @com.aliyun.core.annotation.NameInMap("EnableHT")
        private Boolean enableHT;

        @com.aliyun.core.annotation.NameInMap("HostNamePrefix")
        private String hostNamePrefix;

        @com.aliyun.core.annotation.NameInMap("InstanceTypes")
        private java.util.List<String> instanceTypes;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private Float memory;

        private Resource(Builder builder) {
            this.cores = builder.cores;
            this.disks = builder.disks;
            this.enableHT = builder.enableHT;
            this.hostNamePrefix = builder.hostNamePrefix;
            this.instanceTypes = builder.instanceTypes;
            this.memory = builder.memory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resource create() {
            return builder().build();
        }

        /**
         * @return cores
         */
        public Float getCores() {
            return this.cores;
        }

        /**
         * @return disks
         */
        public java.util.List<Disks> getDisks() {
            return this.disks;
        }

        /**
         * @return enableHT
         */
        public Boolean getEnableHT() {
            return this.enableHT;
        }

        /**
         * @return hostNamePrefix
         */
        public String getHostNamePrefix() {
            return this.hostNamePrefix;
        }

        /**
         * @return instanceTypes
         */
        public java.util.List<String> getInstanceTypes() {
            return this.instanceTypes;
        }

        /**
         * @return memory
         */
        public Float getMemory() {
            return this.memory;
        }

        public static final class Builder {
            private Float cores; 
            private java.util.List<Disks> disks; 
            private Boolean enableHT; 
            private String hostNamePrefix; 
            private java.util.List<String> instanceTypes; 
            private Float memory; 

            private Builder() {
            } 

            private Builder(Resource model) {
                this.cores = model.cores;
                this.disks = model.disks;
                this.enableHT = model.enableHT;
                this.hostNamePrefix = model.hostNamePrefix;
                this.instanceTypes = model.instanceTypes;
                this.memory = model.memory;
            } 

            /**
             * <p>The number of CPU cores in the runtime environment.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder cores(Float cores) {
                this.cores = cores;
                return this;
            }

            /**
             * <p>The cloud disk array.</p>
             */
            public Builder disks(java.util.List<Disks> disks) {
                this.disks = disks;
                return this;
            }

            /**
             * <p>Specifies whether hyper-threading is enabled in the runtime environment.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableHT(Boolean enableHT) {
                this.enableHT = enableHT;
                return this;
            }

            /**
             * <p>The hostname prefix of the runtime environment.</p>
             * 
             * <strong>example:</strong>
             * <p>compute</p>
             */
            public Builder hostNamePrefix(String hostNamePrefix) {
                this.hostNamePrefix = hostNamePrefix;
                return this;
            }

            /**
             * <p>The instance types of the runtime environment.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;ecs.c7.2xlarge&quot;]</p>
             */
            public Builder instanceTypes(java.util.List<String> instanceTypes) {
                this.instanceTypes = instanceTypes;
                return this;
            }

            /**
             * <p>The memory size of the runtime environment. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder memory(Float memory) {
                this.memory = memory;
                return this;
            }

            public Resource build() {
                return new Resource(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class ExitCodeActions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("ExitCode")
        private Long exitCode;

        private ExitCodeActions(Builder builder) {
            this.action = builder.action;
            this.exitCode = builder.exitCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExitCodeActions create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        /**
         * @return exitCode
         */
        public Long getExitCode() {
            return this.exitCode;
        }

        public static final class Builder {
            private String action; 
            private Long exitCode; 

            private Builder() {
            } 

            private Builder(ExitCodeActions model) {
                this.action = model.action;
                this.exitCode = model.exitCode;
            } 

            /**
             * <p>The next action for the task. Valid values:</p>
             * <ul>
             * <li>Retry: Retries the task.</li>
             * <li>Exit: Exits the task.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Retry</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The task exit code. This code is used together with Action to form the job retry rule. Valid values: 0 to 255.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder exitCode(Long exitCode) {
                this.exitCode = exitCode;
                return this;
            }

            public ExitCodeActions build() {
                return new ExitCodeActions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class RetryPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExitCodeActions")
        private java.util.List<ExitCodeActions> exitCodeActions;

        @com.aliyun.core.annotation.NameInMap("RetryCount")
        private Integer retryCount;

        private RetryPolicy(Builder builder) {
            this.exitCodeActions = builder.exitCodeActions;
            this.retryCount = builder.retryCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RetryPolicy create() {
            return builder().build();
        }

        /**
         * @return exitCodeActions
         */
        public java.util.List<ExitCodeActions> getExitCodeActions() {
            return this.exitCodeActions;
        }

        /**
         * @return retryCount
         */
        public Integer getRetryCount() {
            return this.retryCount;
        }

        public static final class Builder {
            private java.util.List<ExitCodeActions> exitCodeActions; 
            private Integer retryCount; 

            private Builder() {
            } 

            private Builder(RetryPolicy model) {
                this.exitCodeActions = model.exitCodeActions;
                this.retryCount = model.retryCount;
            } 

            /**
             * <p>The retry rules.</p>
             */
            public Builder exitCodeActions(java.util.List<ExitCodeActions> exitCodeActions) {
                this.exitCodeActions = exitCodeActions;
                return this;
            }

            /**
             * <p>The number of retries.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder retryCount(Integer retryCount) {
                this.retryCount = retryCount;
                return this;
            }

            public RetryPolicy build() {
                return new RetryPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class EnvironmentVars extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private EnvironmentVars(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EnvironmentVars create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(EnvironmentVars model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The name of the environment variable.</p>
             * 
             * <strong>example:</strong>
             * <p>PATH</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The environment variable value.</p>
             * 
             * <strong>example:</strong>
             * <p>/usr/local/bin</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public EnvironmentVars build() {
                return new EnvironmentVars(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class Container extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppId")
        private String appId;

        @com.aliyun.core.annotation.NameInMap("Arg")
        private java.util.List<String> arg;

        @com.aliyun.core.annotation.NameInMap("Command")
        private java.util.List<String> command;

        @com.aliyun.core.annotation.NameInMap("EnvironmentVars")
        private java.util.List<EnvironmentVars> environmentVars;

        @com.aliyun.core.annotation.NameInMap("GpuDriverVersion")
        private String gpuDriverVersion;

        @com.aliyun.core.annotation.NameInMap("Image")
        private String image;

        @com.aliyun.core.annotation.NameInMap("ImageRegistryOptions")
        private String imageRegistryOptions;

        @com.aliyun.core.annotation.NameInMap("Privileged")
        private Boolean privileged;

        @com.aliyun.core.annotation.NameInMap("WorkingDir")
        private String workingDir;

        private Container(Builder builder) {
            this.appId = builder.appId;
            this.arg = builder.arg;
            this.command = builder.command;
            this.environmentVars = builder.environmentVars;
            this.gpuDriverVersion = builder.gpuDriverVersion;
            this.image = builder.image;
            this.imageRegistryOptions = builder.imageRegistryOptions;
            this.privileged = builder.privileged;
            this.workingDir = builder.workingDir;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Container create() {
            return builder().build();
        }

        /**
         * @return appId
         */
        public String getAppId() {
            return this.appId;
        }

        /**
         * @return arg
         */
        public java.util.List<String> getArg() {
            return this.arg;
        }

        /**
         * @return command
         */
        public java.util.List<String> getCommand() {
            return this.command;
        }

        /**
         * @return environmentVars
         */
        public java.util.List<EnvironmentVars> getEnvironmentVars() {
            return this.environmentVars;
        }

        /**
         * @return gpuDriverVersion
         */
        public String getGpuDriverVersion() {
            return this.gpuDriverVersion;
        }

        /**
         * @return image
         */
        public String getImage() {
            return this.image;
        }

        /**
         * @return imageRegistryOptions
         */
        public String getImageRegistryOptions() {
            return this.imageRegistryOptions;
        }

        /**
         * @return privileged
         */
        public Boolean getPrivileged() {
            return this.privileged;
        }

        /**
         * @return workingDir
         */
        public String getWorkingDir() {
            return this.workingDir;
        }

        public static final class Builder {
            private String appId; 
            private java.util.List<String> arg; 
            private java.util.List<String> command; 
            private java.util.List<EnvironmentVars> environmentVars; 
            private String gpuDriverVersion; 
            private String image; 
            private String imageRegistryOptions; 
            private Boolean privileged; 
            private String workingDir; 

            private Builder() {
            } 

            private Builder(Container model) {
                this.appId = model.appId;
                this.arg = model.arg;
                this.command = model.command;
                this.environmentVars = model.environmentVars;
                this.gpuDriverVersion = model.gpuDriverVersion;
                this.image = model.image;
                this.imageRegistryOptions = model.imageRegistryOptions;
                this.privileged = model.privileged;
                this.workingDir = model.workingDir;
            } 

            /**
             * <p>The ID of the container application.</p>
             * 
             * <strong>example:</strong>
             * <p>ci-vm-32k6LXAi3cOG</p>
             */
            public Builder appId(String appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>The arguments for the startup commands of the container.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;60s&quot;]</p>
             */
            public Builder arg(java.util.List<String> arg) {
                this.arg = arg;
                return this;
            }

            /**
             * <p>The startup commands of the container.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sleep&quot;]</p>
             */
            public Builder command(java.util.List<String> command) {
                this.command = command;
                return this;
            }

            /**
             * <p>The environment variables of the container.</p>
             */
            public Builder environmentVars(java.util.List<EnvironmentVars> environmentVars) {
                this.environmentVars = environmentVars;
                return this;
            }

            /**
             * <p>The GPU driver version.</p>
             * 
             * <strong>example:</strong>
             * <p>tesla=535</p>
             */
            public Builder gpuDriverVersion(String gpuDriverVersion) {
                this.gpuDriverVersion = gpuDriverVersion;
                return this;
            }

            /**
             * <p>The container image.</p>
             * 
             * <strong>example:</strong>
             * <p>registry-vpc.cn-hangzhou.aliyuncs.com/ehpc/hpl:latest</p>
             */
            public Builder image(String image) {
                this.image = image;
                return this;
            }

            /**
             * <p>The list of mount parameters for the self-managed image registry. The parameters are in key-value pair format and passed in JSON.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder imageRegistryOptions(String imageRegistryOptions) {
                this.imageRegistryOptions = imageRegistryOptions;
                return this;
            }

            /**
             * <p>Specifies whether the container runs in privileged mode. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder privileged(Boolean privileged) {
                this.privileged = privileged;
                return this;
            }

            /**
             * <p>The working directory of the container.</p>
             * 
             * <strong>example:</strong>
             * <p>/usr/local/</p>
             */
            public Builder workingDir(String workingDir) {
                this.workingDir = workingDir;
                return this;
            }

            public Container build() {
                return new Container(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class Vm extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppId")
        private String appId;

        @com.aliyun.core.annotation.NameInMap("Image")
        private String image;

        @com.aliyun.core.annotation.NameInMap("Password")
        private String password;

        @com.aliyun.core.annotation.NameInMap("PrologScript")
        private String prologScript;

        @com.aliyun.core.annotation.NameInMap("Script")
        private String script;

        private Vm(Builder builder) {
            this.appId = builder.appId;
            this.image = builder.image;
            this.password = builder.password;
            this.prologScript = builder.prologScript;
            this.script = builder.script;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Vm create() {
            return builder().build();
        }

        /**
         * @return appId
         */
        public String getAppId() {
            return this.appId;
        }

        /**
         * @return image
         */
        public String getImage() {
            return this.image;
        }

        /**
         * @return password
         */
        public String getPassword() {
            return this.password;
        }

        /**
         * @return prologScript
         */
        public String getPrologScript() {
            return this.prologScript;
        }

        /**
         * @return script
         */
        public String getScript() {
            return this.script;
        }

        public static final class Builder {
            private String appId; 
            private String image; 
            private String password; 
            private String prologScript; 
            private String script; 

            private Builder() {
            } 

            private Builder(Vm model) {
                this.appId = model.appId;
                this.image = model.image;
                this.password = model.password;
                this.prologScript = model.prologScript;
                this.script = model.script;
            } 

            /**
             * <p>The ID of the virtual machine application.</p>
             * 
             * <strong>example:</strong>
             * <p>ci-vm-9jc58Pm5Leky</p>
             */
            public Builder appId(String appId) {
                this.appId = appId;
                return this;
            }

            /**
             * <p>The image ID.</p>
             * 
             * <strong>example:</strong>
             * <p>m-xxxx</p>
             */
            public Builder image(String image) {
                this.image = image;
                return this;
            }

            /**
             * <p>The logon password for the virtual machine environment.</p>
             * 
             * <strong>example:</strong>
             * <p>EHPC@1234</p>
             */
            public Builder password(String password) {
                this.password = password;
                return this;
            }

            /**
             * <p>The prolog script. The script must be Base64-encoded.</p>
             * 
             * <strong>example:</strong>
             * <p>ZWNobyBoZWxsbyBlY3Mh</p>
             */
            public Builder prologScript(String prologScript) {
                this.prologScript = prologScript;
                return this;
            }

            /**
             * <p>The job execution script. The script must be Base64-encoded.</p>
             * 
             * <strong>example:</strong>
             * <p>ZWNobyBoZWxsbyBlY3Mh</p>
             */
            public Builder script(String script) {
                this.script = script;
                return this;
            }

            public Vm build() {
                return new Vm(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class TaskExecutor extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Container")
        private Container container;

        @com.aliyun.core.annotation.NameInMap("VM")
        private Vm vm;

        private TaskExecutor(Builder builder) {
            this.container = builder.container;
            this.vm = builder.vm;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskExecutor create() {
            return builder().build();
        }

        /**
         * @return container
         */
        public Container getContainer() {
            return this.container;
        }

        /**
         * @return vm
         */
        public Vm getVm() {
            return this.vm;
        }

        public static final class Builder {
            private Container container; 
            private Vm vm; 

            private Builder() {
            } 

            private Builder(TaskExecutor model) {
                this.container = model.container;
                this.vm = model.vm;
            } 

            /**
             * <p>The container environment.</p>
             */
            public Builder container(Container container) {
                this.container = container;
                return this;
            }

            /**
             * <p>The virtual machine environment.</p>
             */
            public Builder vm(Vm vm) {
                this.vm = vm;
                return this;
            }

            public TaskExecutor build() {
                return new TaskExecutor(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class VolumeMount extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MountOptions")
        private String mountOptions;

        @com.aliyun.core.annotation.NameInMap("MountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("ReadOnly")
        private Boolean readOnly;

        @com.aliyun.core.annotation.NameInMap("VolumeDriver")
        private String volumeDriver;

        private VolumeMount(Builder builder) {
            this.mountOptions = builder.mountOptions;
            this.mountPath = builder.mountPath;
            this.readOnly = builder.readOnly;
            this.volumeDriver = builder.volumeDriver;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VolumeMount create() {
            return builder().build();
        }

        /**
         * @return mountOptions
         */
        public String getMountOptions() {
            return this.mountOptions;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return readOnly
         */
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        /**
         * @return volumeDriver
         */
        public String getVolumeDriver() {
            return this.volumeDriver;
        }

        public static final class Builder {
            private String mountOptions; 
            private String mountPath; 
            private Boolean readOnly; 
            private String volumeDriver; 

            private Builder() {
            } 

            private Builder(VolumeMount model) {
                this.mountOptions = model.mountOptions;
                this.mountPath = model.mountPath;
                this.readOnly = model.readOnly;
                this.volumeDriver = model.volumeDriver;
            } 

            /**
             * <p>The list of mount parameters for the data volume. The parameters are in key-value pair format and passed in JSON.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;server&quot;:&quot;xxxxx-xxxxx.cn-heyuan.nas.aliyuncs.com&quot;,&quot;vers&quot;:&quot;3&quot;,&quot;path&quot;:&quot;/data&quot;,&quot;options&quot;:&quot;nolock,tcp,noresvport&quot;}</p>
             */
            public Builder mountOptions(String mountOptions) {
                this.mountOptions = mountOptions;
                return this;
            }

            /**
             * <p>The directory where the data volume is mounted to the task.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>Specifies whether the data volume is read-only.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder readOnly(Boolean readOnly) {
                this.readOnly = readOnly;
                return this;
            }

            /**
             * <p>The supported data volume type.</p>
             * 
             * <strong>example:</strong>
             * <p>alicloud/nas</p>
             */
            public Builder volumeDriver(String volumeDriver) {
                this.volumeDriver = volumeDriver;
                return this;
            }

            public VolumeMount build() {
                return new VolumeMount(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class TaskSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DatasetIds")
        private java.util.List<String> datasetIds;

        @com.aliyun.core.annotation.NameInMap("Resource")
        private Resource resource;

        @com.aliyun.core.annotation.NameInMap("RetryPolicy")
        private RetryPolicy retryPolicy;

        @com.aliyun.core.annotation.NameInMap("TaskExecutor")
        private java.util.List<TaskExecutor> taskExecutor;

        @com.aliyun.core.annotation.NameInMap("VolumeMount")
        private java.util.List<VolumeMount> volumeMount;

        private TaskSpec(Builder builder) {
            this.datasetIds = builder.datasetIds;
            this.resource = builder.resource;
            this.retryPolicy = builder.retryPolicy;
            this.taskExecutor = builder.taskExecutor;
            this.volumeMount = builder.volumeMount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TaskSpec create() {
            return builder().build();
        }

        /**
         * @return datasetIds
         */
        public java.util.List<String> getDatasetIds() {
            return this.datasetIds;
        }

        /**
         * @return resource
         */
        public Resource getResource() {
            return this.resource;
        }

        /**
         * @return retryPolicy
         */
        public RetryPolicy getRetryPolicy() {
            return this.retryPolicy;
        }

        /**
         * @return taskExecutor
         */
        public java.util.List<TaskExecutor> getTaskExecutor() {
            return this.taskExecutor;
        }

        /**
         * @return volumeMount
         */
        public java.util.List<VolumeMount> getVolumeMount() {
            return this.volumeMount;
        }

        public static final class Builder {
            private java.util.List<String> datasetIds; 
            private Resource resource; 
            private RetryPolicy retryPolicy; 
            private java.util.List<TaskExecutor> taskExecutor; 
            private java.util.List<VolumeMount> volumeMount; 

            private Builder() {
            } 

            private Builder(TaskSpec model) {
                this.datasetIds = model.datasetIds;
                this.resource = model.resource;
                this.retryPolicy = model.retryPolicy;
                this.taskExecutor = model.taskExecutor;
                this.volumeMount = model.volumeMount;
            } 

            /**
             * <p>The list of dataset IDs.</p>
             */
            public Builder datasetIds(java.util.List<String> datasetIds) {
                this.datasetIds = datasetIds;
                return this;
            }

            /**
             * <p>The resource information of the runtime environment.</p>
             */
            public Builder resource(Resource resource) {
                this.resource = resource;
                return this;
            }

            /**
             * <p>The retry policy for the task.</p>
             */
            public Builder retryPolicy(RetryPolicy retryPolicy) {
                this.retryPolicy = retryPolicy;
                return this;
            }

            /**
             * <p>The task execution configuration.</p>
             */
            public Builder taskExecutor(java.util.List<TaskExecutor> taskExecutor) {
                this.taskExecutor = taskExecutor;
                return this;
            }

            /**
             * <p>The list of data volumes mounted to the task. A maximum of 10 volumes can be mounted.</p>
             */
            public Builder volumeMount(java.util.List<VolumeMount> volumeMount) {
                this.volumeMount = volumeMount;
                return this;
            }

            public TaskSpec build() {
                return new TaskSpec(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class Tasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExecutorPolicy")
        private ExecutorPolicy executorPolicy;

        @com.aliyun.core.annotation.NameInMap("TaskName")
        private String taskName;

        @com.aliyun.core.annotation.NameInMap("TaskSpec")
        private TaskSpec taskSpec;

        @com.aliyun.core.annotation.NameInMap("TaskSustainable")
        private Boolean taskSustainable;

        private Tasks(Builder builder) {
            this.executorPolicy = builder.executorPolicy;
            this.taskName = builder.taskName;
            this.taskSpec = builder.taskSpec;
            this.taskSustainable = builder.taskSustainable;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tasks create() {
            return builder().build();
        }

        /**
         * @return executorPolicy
         */
        public ExecutorPolicy getExecutorPolicy() {
            return this.executorPolicy;
        }

        /**
         * @return taskName
         */
        public String getTaskName() {
            return this.taskName;
        }

        /**
         * @return taskSpec
         */
        public TaskSpec getTaskSpec() {
            return this.taskSpec;
        }

        /**
         * @return taskSustainable
         */
        public Boolean getTaskSustainable() {
            return this.taskSustainable;
        }

        public static final class Builder {
            private ExecutorPolicy executorPolicy; 
            private String taskName; 
            private TaskSpec taskSpec; 
            private Boolean taskSustainable; 

            private Builder() {
            } 

            private Builder(Tasks model) {
                this.executorPolicy = model.executorPolicy;
                this.taskName = model.taskName;
                this.taskSpec = model.taskSpec;
                this.taskSustainable = model.taskSustainable;
            } 

            /**
             * <p>The execution policy for the task.</p>
             */
            public Builder executorPolicy(ExecutorPolicy executorPolicy) {
                this.executorPolicy = executorPolicy;
                return this;
            }

            /**
             * <p>The task name.</p>
             * 
             * <strong>example:</strong>
             * <p>task0</p>
             */
            public Builder taskName(String taskName) {
                this.taskName = taskName;
                return this;
            }

            /**
             * <p>The task specifications.</p>
             */
            public Builder taskSpec(TaskSpec taskSpec) {
                this.taskSpec = taskSpec;
                return this;
            }

            /**
             * <p>Specifies whether the job is a long-running job. Valid values:</p>
             * <ul>
             * <li>true: The job is a background service job.</li>
             * <li>false: The job is a batch job.
             * Default value: false.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder taskSustainable(Boolean taskSustainable) {
                this.taskSustainable = taskSustainable;
                return this;
            }

            public Tasks build() {
                return new Tasks(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobTemplateResponseBody</p>
     */
    public static class JobTemplateConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DeploymentPolicy")
        private DeploymentPolicy deploymentPolicy;

        @com.aliyun.core.annotation.NameInMap("JobDescription")
        private String jobDescription;

        @com.aliyun.core.annotation.NameInMap("JobName")
        private String jobName;

        @com.aliyun.core.annotation.NameInMap("JobScheduler")
        private String jobScheduler;

        @com.aliyun.core.annotation.NameInMap("SecurityPolicy")
        private SecurityPolicy securityPolicy;

        @com.aliyun.core.annotation.NameInMap("Tasks")
        private java.util.List<Tasks> tasks;

        private JobTemplateConfig(Builder builder) {
            this.deploymentPolicy = builder.deploymentPolicy;
            this.jobDescription = builder.jobDescription;
            this.jobName = builder.jobName;
            this.jobScheduler = builder.jobScheduler;
            this.securityPolicy = builder.securityPolicy;
            this.tasks = builder.tasks;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobTemplateConfig create() {
            return builder().build();
        }

        /**
         * @return deploymentPolicy
         */
        public DeploymentPolicy getDeploymentPolicy() {
            return this.deploymentPolicy;
        }

        /**
         * @return jobDescription
         */
        public String getJobDescription() {
            return this.jobDescription;
        }

        /**
         * @return jobName
         */
        public String getJobName() {
            return this.jobName;
        }

        /**
         * @return jobScheduler
         */
        public String getJobScheduler() {
            return this.jobScheduler;
        }

        /**
         * @return securityPolicy
         */
        public SecurityPolicy getSecurityPolicy() {
            return this.securityPolicy;
        }

        /**
         * @return tasks
         */
        public java.util.List<Tasks> getTasks() {
            return this.tasks;
        }

        public static final class Builder {
            private DeploymentPolicy deploymentPolicy; 
            private String jobDescription; 
            private String jobName; 
            private String jobScheduler; 
            private SecurityPolicy securityPolicy; 
            private java.util.List<Tasks> tasks; 

            private Builder() {
            } 

            private Builder(JobTemplateConfig model) {
                this.deploymentPolicy = model.deploymentPolicy;
                this.jobDescription = model.jobDescription;
                this.jobName = model.jobName;
                this.jobScheduler = model.jobScheduler;
                this.securityPolicy = model.securityPolicy;
                this.tasks = model.tasks;
            } 

            /**
             * <p>The resource deployment policy.</p>
             */
            public Builder deploymentPolicy(DeploymentPolicy deploymentPolicy) {
                this.deploymentPolicy = deploymentPolicy;
                return this;
            }

            /**
             * <p>The job description.</p>
             * 
             * <strong>example:</strong>
             * <p>Demo</p>
             */
            public Builder jobDescription(String jobDescription) {
                this.jobDescription = jobDescription;
                return this;
            }

            /**
             * <p>The job name.</p>
             * 
             * <strong>example:</strong>
             * <p>test-job</p>
             */
            public Builder jobName(String jobName) {
                this.jobName = jobName;
                return this;
            }

            /**
             * <p>The job scheduler type.</p>
             * 
             * <strong>example:</strong>
             * <p>HPC</p>
             */
            public Builder jobScheduler(String jobScheduler) {
                this.jobScheduler = jobScheduler;
                return this;
            }

            /**
             * <p>The security policy.</p>
             */
            public Builder securityPolicy(SecurityPolicy securityPolicy) {
                this.securityPolicy = securityPolicy;
                return this;
            }

            /**
             * <p>The tasks.</p>
             */
            public Builder tasks(java.util.List<Tasks> tasks) {
                this.tasks = tasks;
                return this;
            }

            public JobTemplateConfig build() {
                return new JobTemplateConfig(this);
            } 

        } 

    }
}
