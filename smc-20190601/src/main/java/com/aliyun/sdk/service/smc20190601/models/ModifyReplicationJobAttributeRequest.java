// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.smc20190601.models;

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
 * {@link ModifyReplicationJobAttributeRequest} extends {@link RequestModel}
 *
 * <p>ModifyReplicationJobAttributeRequest</p>
 */
public class ModifyReplicationJobAttributeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContainerNamespace")
    private String containerNamespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContainerRepository")
    private String containerRepository;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContainerTag")
    private String containerTag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataDisk")
    private java.util.List<DataDisk> dataDisk;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Frequency")
    private Integer frequency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageName")
    private String imageName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceRamRole")
    private String instanceRamRole;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceType")
    private String instanceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LaunchParameters")
    private String launchParameters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LaunchTemplateId")
    private String launchTemplateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LaunchTemplateVersion")
    private String launchTemplateVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxNumberOfImageToKeep")
    private Integer maxNumberOfImageToKeep;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NetMode")
    private Integer netMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationParameters")
    private String replicationParameters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduledStartTime")
    private String scheduledStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SystemDiskPart")
    private java.util.List<SystemDiskPart> systemDiskPart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SystemDiskSize")
    private Integer systemDiskSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetType")
    private String targetType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ValidTime")
    private String validTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    private ModifyReplicationJobAttributeRequest(Builder builder) {
        super(builder);
        this.containerNamespace = builder.containerNamespace;
        this.containerRepository = builder.containerRepository;
        this.containerTag = builder.containerTag;
        this.dataDisk = builder.dataDisk;
        this.description = builder.description;
        this.frequency = builder.frequency;
        this.imageName = builder.imageName;
        this.instanceId = builder.instanceId;
        this.instanceRamRole = builder.instanceRamRole;
        this.instanceType = builder.instanceType;
        this.jobId = builder.jobId;
        this.launchParameters = builder.launchParameters;
        this.launchTemplateId = builder.launchTemplateId;
        this.launchTemplateVersion = builder.launchTemplateVersion;
        this.maxNumberOfImageToKeep = builder.maxNumberOfImageToKeep;
        this.name = builder.name;
        this.netMode = builder.netMode;
        this.ownerId = builder.ownerId;
        this.replicationParameters = builder.replicationParameters;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.scheduledStartTime = builder.scheduledStartTime;
        this.systemDiskPart = builder.systemDiskPart;
        this.systemDiskSize = builder.systemDiskSize;
        this.targetType = builder.targetType;
        this.vSwitchId = builder.vSwitchId;
        this.validTime = builder.validTime;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyReplicationJobAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return containerNamespace
     */
    public String getContainerNamespace() {
        return this.containerNamespace;
    }

    /**
     * @return containerRepository
     */
    public String getContainerRepository() {
        return this.containerRepository;
    }

    /**
     * @return containerTag
     */
    public String getContainerTag() {
        return this.containerTag;
    }

    /**
     * @return dataDisk
     */
    public java.util.List<DataDisk> getDataDisk() {
        return this.dataDisk;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return frequency
     */
    public Integer getFrequency() {
        return this.frequency;
    }

    /**
     * @return imageName
     */
    public String getImageName() {
        return this.imageName;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceRamRole
     */
    public String getInstanceRamRole() {
        return this.instanceRamRole;
    }

    /**
     * @return instanceType
     */
    public String getInstanceType() {
        return this.instanceType;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return launchParameters
     */
    public String getLaunchParameters() {
        return this.launchParameters;
    }

    /**
     * @return launchTemplateId
     */
    public String getLaunchTemplateId() {
        return this.launchTemplateId;
    }

    /**
     * @return launchTemplateVersion
     */
    public String getLaunchTemplateVersion() {
        return this.launchTemplateVersion;
    }

    /**
     * @return maxNumberOfImageToKeep
     */
    public Integer getMaxNumberOfImageToKeep() {
        return this.maxNumberOfImageToKeep;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return netMode
     */
    public Integer getNetMode() {
        return this.netMode;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return replicationParameters
     */
    public String getReplicationParameters() {
        return this.replicationParameters;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return scheduledStartTime
     */
    public String getScheduledStartTime() {
        return this.scheduledStartTime;
    }

    /**
     * @return systemDiskPart
     */
    public java.util.List<SystemDiskPart> getSystemDiskPart() {
        return this.systemDiskPart;
    }

    /**
     * @return systemDiskSize
     */
    public Integer getSystemDiskSize() {
        return this.systemDiskSize;
    }

    /**
     * @return targetType
     */
    public String getTargetType() {
        return this.targetType;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return validTime
     */
    public String getValidTime() {
        return this.validTime;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    public static final class Builder extends Request.Builder<ModifyReplicationJobAttributeRequest, Builder> {
        private String containerNamespace; 
        private String containerRepository; 
        private String containerTag; 
        private java.util.List<DataDisk> dataDisk; 
        private String description; 
        private Integer frequency; 
        private String imageName; 
        private String instanceId; 
        private String instanceRamRole; 
        private String instanceType; 
        private String jobId; 
        private String launchParameters; 
        private String launchTemplateId; 
        private String launchTemplateVersion; 
        private Integer maxNumberOfImageToKeep; 
        private String name; 
        private Integer netMode; 
        private Long ownerId; 
        private String replicationParameters; 
        private String resourceOwnerAccount; 
        private String scheduledStartTime; 
        private java.util.List<SystemDiskPart> systemDiskPart; 
        private Integer systemDiskSize; 
        private String targetType; 
        private String vSwitchId; 
        private String validTime; 
        private String vpcId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyReplicationJobAttributeRequest request) {
            super(request);
            this.containerNamespace = request.containerNamespace;
            this.containerRepository = request.containerRepository;
            this.containerTag = request.containerTag;
            this.dataDisk = request.dataDisk;
            this.description = request.description;
            this.frequency = request.frequency;
            this.imageName = request.imageName;
            this.instanceId = request.instanceId;
            this.instanceRamRole = request.instanceRamRole;
            this.instanceType = request.instanceType;
            this.jobId = request.jobId;
            this.launchParameters = request.launchParameters;
            this.launchTemplateId = request.launchTemplateId;
            this.launchTemplateVersion = request.launchTemplateVersion;
            this.maxNumberOfImageToKeep = request.maxNumberOfImageToKeep;
            this.name = request.name;
            this.netMode = request.netMode;
            this.ownerId = request.ownerId;
            this.replicationParameters = request.replicationParameters;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.scheduledStartTime = request.scheduledStartTime;
            this.systemDiskPart = request.systemDiskPart;
            this.systemDiskSize = request.systemDiskSize;
            this.targetType = request.targetType;
            this.vSwitchId = request.vSwitchId;
            this.validTime = request.validTime;
            this.vpcId = request.vpcId;
        } 

        /**
         * <p>The Docker namespace. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>testNamespace</p>
         */
        public Builder containerNamespace(String containerNamespace) {
            this.putQueryParameter("ContainerNamespace", containerNamespace);
            this.containerNamespace = containerNamespace;
            return this;
        }

        /**
         * <p>The Docker image repository. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>testRepository</p>
         */
        public Builder containerRepository(String containerRepository) {
            this.putQueryParameter("ContainerRepository", containerRepository);
            this.containerRepository = containerRepository;
            return this;
        }

        /**
         * <p>The Docker image tag. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>CentOS:v1</p>
         */
        public Builder containerTag(String containerTag) {
            this.putQueryParameter("ContainerTag", containerTag);
            this.containerTag = containerTag;
            return this;
        }

        /**
         * <p>The list of data cloud disks.</p>
         */
        public Builder dataDisk(java.util.List<DataDisk> dataDisk) {
            this.putQueryParameter("DataDisk", dataDisk);
            this.dataDisk = dataDisk;
            return this;
        }

        /**
         * <p>The description of the migration task. The description must be 2 to 128 characters in length and start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>This_is_my_migration_task</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The interval at which the incremental migration task runs. Unit: hours. Valid values: 1 to 168.</p>
         * <p>This parameter is required when the <code>RunOnce</code> parameter is set to false.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder frequency(Integer frequency) {
            this.putQueryParameter("Frequency", frequency);
            this.frequency = frequency;
            return this;
        }

        /**
         * <p>The name of the destination image delivered by the migration task. The name of the destination image must meet the following requirements:</p>
         * <ul>
         * <li>The image name must be unique within the same Alibaba Cloud region.</li>
         * <li>It must be 2 to 128 characters in length, must start with a letter or a Chinese character, and cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, half-width colons (:), underscores (_), and hyphens (-).</li>
         * </ul>
         * <blockquote>
         * <p>If an image with the same name already exists in the current region when the migration task is running, the system automatically appends the migration task ID (JobId) to the image name as a suffix, such as ImageName-JobId.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testAliCloudImageName</p>
         */
        public Builder imageName(String imageName) {
            this.putQueryParameter("ImageName", imageName);
            this.imageName = imageName;
            return this;
        }

        /**
         * <p>The target instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1f1dvfto1sigz5****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The name of the RAM role for the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>SMCAdmin</p>
         */
        public Builder instanceRamRole(String instanceRamRole) {
            this.putQueryParameter("InstanceRamRole", instanceRamRole);
            this.instanceRamRole = instanceRamRole;
            return this;
        }

        /**
         * <p>The instance type of the intermediate instance.</p>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/25620.html">DescribeInstanceTypes</a> operation to query the instance types provided by Elastic Compute Service (ECS) servers.</p>
         * <ul>
         * <li>If you specify this parameter, the system uses this instance type to create the intermediate instance. If the inventory of this instance type is insufficient, the migration task fails to be created.</li>
         * <li>If you do not specify this parameter, the system by default selects an instance type in a specific order to create the intermediate instance. For more information, see <a href="https://help.aliyun.com/document_detail/121707.html">SMC FAQ: What are the instance types of intermediate instances?</a>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ecs.c5.large</p>
         */
        public Builder instanceType(String instanceType) {
            this.putQueryParameter("InstanceType", instanceType);
            this.instanceType = instanceType;
            return this;
        }

        /**
         * <p>The ID of the migration task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>j-bp19vlwm0tyigbmj****</p>
         */
        public Builder jobId(String jobId) {
            this.putQueryParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The LaunchParameters parameter takes effect only when TargetType is set to NewInstance.</p>
         * 
         * <strong>example:</strong>
         * <p>{     &quot;regionId&quot;: &quot;cn-hangzhou&quot;,     &quot;zoneId&quot;: &quot;cn-hangzhou-i&quot;,     &quot;instanceType&quot;: &quot;ecs.c5.large&quot;,     &quot;diskCategory&quot;: &quot;cloud_essd&quot;,     &quot;diskPerformanceLevel&quot;: &quot;PL0&quot;,     &quot;diskEncrypted&quot;: true,     &quot;vpcId&quot;: &quot;vpc-xxx&quot;,     &quot;vSwitchId&quot;: &quot;vsw-xxx&quot;,     &quot;securityGroupId&quot;: &quot;sg-xxx&quot;,     &quot;internetMaxBandwidthOut&quot;: 10,     &quot;ipStrategy&quot;:&quot;auto&quot;,     &quot;autoStart&quot;: true }</p>
         */
        public Builder launchParameters(String launchParameters) {
            this.putQueryParameter("LaunchParameters", launchParameters);
            this.launchParameters = launchParameters;
            return this;
        }

        /**
         * <p>The ID of the instance launch template.</p>
         * 
         * <strong>example:</strong>
         * <p>lt-bp16jovvln1cgaaq****</p>
         */
        public Builder launchTemplateId(String launchTemplateId) {
            this.putQueryParameter("LaunchTemplateId", launchTemplateId);
            this.launchTemplateId = launchTemplateId;
            return this;
        }

        /**
         * <p>The version of the instance launch template.</p>
         * 
         * <strong>example:</strong>
         * <p>Latest</p>
         */
        public Builder launchTemplateVersion(String launchTemplateVersion) {
            this.putQueryParameter("LaunchTemplateVersion", launchTemplateVersion);
            this.launchTemplateVersion = launchTemplateVersion;
            return this;
        }

        /**
         * <p>The maximum number of images retained by default for the incremental migration task. Valid values: 1 to 10.</p>
         * <p>This parameter is required when the <code>RunOnce</code> parameter is set to false.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder maxNumberOfImageToKeep(Integer maxNumberOfImageToKeep) {
            this.putQueryParameter("MaxNumberOfImageToKeep", maxNumberOfImageToKeep);
            this.maxNumberOfImageToKeep = maxNumberOfImageToKeep;
            return this;
        }

        /**
         * <p>The name of the migration task. The name must meet the following requirements:</p>
         * <ul>
         * <li>The task name must be unique.</li>
         * <li>The name must be 2 to 128 characters in length. It must start with a letter or a Chinese character and cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>testMigrationTaskName</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The network mode for data transmission. Valid values:</p>
         * <ul>
         * <li>0: Internet transmission mode. This mode requires that your source server can access the Internet. Migration data is transmitted over the Internet.</li>
         * <li>2: Internal network transmission mode. If you select this mode, you must specify the VSwitchId parameter. The VpcId parameter is optional because the service can query it internally through an API operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder netMode(Integer netMode) {
            this.putQueryParameter("NetMode", netMode);
            this.netMode = netMode;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The parameter information of the replication driver. The parameter information is a JSON-formatted key-value pair with fixed keys. Maximum length: 2,048 characters.</p>
         * <p>A replication driver is a tool used to replicate data from the source server to the intermediate instance. Different replication drivers may support different parameters. The SMT replication driver currently supports the following parameters:</p>
         * <ul>
         * <li>bandwidth_limit: the bandwidth limit for transmission speed.</li>
         * <li>compress_level: the compression ratio for transmission.</li>
         * <li>checksum: specifies whether to enable checksum verification.</li>
         * </ul>
         * <p>For the values of the replication driver, see the <code>SourceServers.ReplicationDriver</code> response parameter in <a href="https://help.aliyun.com/document_detail/2402126.html">DescribeSourceServers</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;bandwidth_limit&quot;:0,&quot;compress_level&quot;:1,&quot;checksum&quot;:true}</p>
         */
        public Builder replicationParameters(String replicationParameters) {
            this.putQueryParameter("ReplicationParameters", replicationParameters);
            this.replicationParameters = replicationParameters;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * <p>The scheduled start time of the migration task. SMC automatically starts the migration task at the specified time.</p>
         * <p>The time must follow the ISO 8601 standard and use UTC. The format is YYYY-MM-DDThh:mm:ssZ. For example, 2018-01-01T12:00:00Z indicates 20:00:00 on January 1, 2018 (UTC+8).</p>
         * <blockquote>
         * <p>If the start time is left empty, SMC does not automatically start the migration task. You must call the <a href="https://help.aliyun.com/document_detail/121823.html">StartReplicationJob</a> operation to start the task.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2019-06-04T13:35:00Z</p>
         */
        public Builder scheduledStartTime(String scheduledStartTime) {
            this.putQueryParameter("ScheduledStartTime", scheduledStartTime);
            this.scheduledStartTime = scheduledStartTime;
            return this;
        }

        /**
         * <p>The partition list of the system cloud disk.</p>
         */
        public Builder systemDiskPart(java.util.List<SystemDiskPart> systemDiskPart) {
            this.putQueryParameter("SystemDiskPart", systemDiskPart);
            this.systemDiskPart = systemDiskPart;
            return this;
        }

        /**
         * <p>The size of the system cloud disk on the target ECS instance. Unit: GiB. Valid values: 20 to 500.</p>
         * <blockquote>
         * <p>The value of this parameter must be greater than the actual used space of the system cloud disk on the source server. For example, if the source system cloud disk is 500 GiB in size and 100 GiB is actually used, the value of this parameter must be greater than 100 GiB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder systemDiskSize(Integer systemDiskSize) {
            this.putQueryParameter("SystemDiskSize", systemDiskSize);
            this.systemDiskSize = systemDiskSize;
            return this;
        }

        /**
         * <p>The target type for migration delivery. This parameter can only be modified before the migration task is started. Valid values:</p>
         * <ul>
         * <li>Image: After the migration succeeds, Server Migration Center (SMC) generates an Alibaba Cloud image for your source server. You can use this image to create an ECS instance to complete the migration to Alibaba Cloud.</li>
         * <li>ContainerImage: After the migration succeeds, SMC generates a container image for your source server. You can use this image in Container Registry.</li>
         * <li>TargetInstance: After the migration succeeds, SMC migrates your migration source directly to the target instance. When you set this parameter to TargetInstance, you must also specify the <code>InstanceId</code> parameter.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>The value of this parameter is not case-sensitive.</li>
         * </ul>
         * </blockquote>
         * <ul>
         * <li>Windows and ARM-based operating systems do not support migration to container images.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Image</p>
         */
        public Builder targetType(String targetType) {
            this.putQueryParameter("TargetType", targetType);
            this.targetType = targetType;
            return this;
        }

        /**
         * <p>The ID of the vSwitch in the specified VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1ddbrxdlrcbim46****</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.putQueryParameter("VSwitchId", vSwitchId);
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The expiration time of the migration task. Valid values: 7 days to 90 days after the migration task is created.</p>
         * <ul>
         * <li>The expiration time can only be modified when the migration task is in the Ready, Running, Stopped, InError, or Waiting state.</li>
         * <li>The expiration time must follow the ISO 8601 standard and use UTC. The format is <code>YYYY-MM-DDThh:mm:ssZ</code>. For example, 2018-01-01T12:00:00Z indicates 20:00:00 on January 1, 2018 (UTC+8).</li>
         * <li>If the expiration time is left empty, the task is valid indefinitely.</li>
         * <li>After the task expires, it is marked as expired and retained for 7 days. The system automatically cleans it up after 7 days.</li>
         * </ul>
         * <p>Default value: 30 days after the migration task is created, which means the default validity period of the migration task is 30 days after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-06-04T13:35:00Z</p>
         */
        public Builder validTime(String validTime) {
            this.putQueryParameter("ValidTime", validTime);
            this.validTime = validTime;
            return this;
        }

        /**
         * <p>The ID of the VPC that is configured with Express Connect or a VPN gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1vwnn14rqpyiczj****</p>
         */
        public Builder vpcId(String vpcId) {
            this.putQueryParameter("VpcId", vpcId);
            this.vpcId = vpcId;
            return this;
        }

        @Override
        public ModifyReplicationJobAttributeRequest build() {
            return new ModifyReplicationJobAttributeRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyReplicationJobAttributeRequest} extends {@link TeaModel}
     *
     * <p>ModifyReplicationJobAttributeRequest</p>
     */
    public static class Part extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Block")
        private Boolean block;

        @com.aliyun.core.annotation.NameInMap("Device")
        private String device;

        @com.aliyun.core.annotation.NameInMap("SizeBytes")
        private Long sizeBytes;

        private Part(Builder builder) {
            this.block = builder.block;
            this.device = builder.device;
            this.sizeBytes = builder.sizeBytes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Part create() {
            return builder().build();
        }

        /**
         * @return block
         */
        public Boolean getBlock() {
            return this.block;
        }

        /**
         * @return device
         */
        public String getDevice() {
            return this.device;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public static final class Builder {
            private Boolean block; 
            private String device; 
            private Long sizeBytes; 

            private Builder() {
            } 

            private Builder(Part model) {
                this.block = model.block;
                this.device = model.device;
                this.sizeBytes = model.sizeBytes;
            } 

            /**
             * <p>Specifies whether to enable block replication for partition N on target data cloud disk N. Valid values:</p>
             * <ul>
             * <li>true</li>
             * <li>false</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder block(Boolean block) {
                this.block = block;
                return this;
            }

            /**
             * <p>The device identifier of partition N on target data cloud disk N.</p>
             * <blockquote>
             * <p>For the actual value of N, refer to the partition device identifier of the migration source.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0_1</p>
             */
            public Builder device(String device) {
                this.device = device;
                return this;
            }

            /**
             * <p>The size of partition N on target data cloud disk N. Unit: bytes. Default value: the size of the corresponding partition on the source data cloud disk.</p>
             * <blockquote>
             * <p>The size of a partition cannot exceed the size of the data cloud disk, and the total size of all partitions on the same data cloud disk cannot exceed the size of the data cloud disk.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>254803968</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            public Part build() {
                return new Part(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyReplicationJobAttributeRequest} extends {@link TeaModel}
     *
     * <p>ModifyReplicationJobAttributeRequest</p>
     */
    public static class DataDisk extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Index")
        private Integer index;

        @com.aliyun.core.annotation.NameInMap("Part")
        private java.util.List<Part> part;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Integer size;

        private DataDisk(Builder builder) {
            this.index = builder.index;
            this.part = builder.part;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataDisk create() {
            return builder().build();
        }

        /**
         * @return index
         */
        public Integer getIndex() {
            return this.index;
        }

        /**
         * @return part
         */
        public java.util.List<Part> getPart() {
            return this.part;
        }

        /**
         * @return size
         */
        public Integer getSize() {
            return this.size;
        }

        public static final class Builder {
            private Integer index; 
            private java.util.List<Part> part; 
            private Integer size; 

            private Builder() {
            } 

            private Builder(DataDisk model) {
                this.index = model.index;
                this.part = model.part;
                this.size = model.size;
            } 

            /**
             * <p>The index of the data cloud disk on the target ECS instance. Valid values: 1 to 16.</p>
             * <p>The initial value is 1.</p>
             * <blockquote>
             * <p>You can only create target data cloud disks for data cloud disks that exist on the source server.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder index(Integer index) {
                this.index = index;
                return this;
            }

            /**
             * <p>The partition list.</p>
             */
            public Builder part(java.util.List<Part> part) {
                this.part = part;
                return this;
            }

            /**
             * <p>The size of the data cloud disk on the target ECS instance. Unit: GiB. Valid values: 20 to 32768.</p>
             * <blockquote>
             * <p>The value of this parameter must be greater than the actual used space of the data cloud disk on the source server. For example, if the source data cloud disk is 500 GiB in size and 100 GiB is actually used, the value of this parameter must be greater than 100 GiB.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder size(Integer size) {
                this.size = size;
                return this;
            }

            public DataDisk build() {
                return new DataDisk(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyReplicationJobAttributeRequest} extends {@link TeaModel}
     *
     * <p>ModifyReplicationJobAttributeRequest</p>
     */
    public static class SystemDiskPart extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Block")
        private Boolean block;

        @com.aliyun.core.annotation.NameInMap("Device")
        private String device;

        @com.aliyun.core.annotation.NameInMap("SizeBytes")
        private Long sizeBytes;

        private SystemDiskPart(Builder builder) {
            this.block = builder.block;
            this.device = builder.device;
            this.sizeBytes = builder.sizeBytes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SystemDiskPart create() {
            return builder().build();
        }

        /**
         * @return block
         */
        public Boolean getBlock() {
            return this.block;
        }

        /**
         * @return device
         */
        public String getDevice() {
            return this.device;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public static final class Builder {
            private Boolean block; 
            private String device; 
            private Long sizeBytes; 

            private Builder() {
            } 

            private Builder(SystemDiskPart model) {
                this.block = model.block;
                this.device = model.device;
                this.sizeBytes = model.sizeBytes;
            } 

            /**
             * <p>Specifies whether to enable block replication for partition N on the target system cloud disk. Valid values:</p>
             * <ul>
             * <li>true</li>
             * <li>false</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder block(Boolean block) {
                this.block = block;
                return this;
            }

            /**
             * <p>The device identifier of partition N on the target system cloud disk.</p>
             * <blockquote>
             * <p>For the actual value of N, refer to the partition device identifier of the migration source.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>0_1</p>
             */
            public Builder device(String device) {
                this.device = device;
                return this;
            }

            /**
             * <p>The size of partition N on the target system cloud disk. Unit: bytes. Default value: the size of the corresponding partition on the source system cloud disk.</p>
             * <blockquote>
             * <p>The size of a partition cannot exceed the size of the system cloud disk, and the total size of all partitions on the system cloud disk cannot exceed the size of the system cloud disk.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>254803968</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            public SystemDiskPart build() {
                return new SystemDiskPart(this);
            } 

        } 

    }
}
