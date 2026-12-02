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
 * {@link CreateReplicationJobRequest} extends {@link RequestModel}
 *
 * <p>CreateReplicationJobRequest</p>
 */
public class CreateReplicationJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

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
    @com.aliyun.core.annotation.NameInMap("Disks")
    private Disks disks;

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
    @com.aliyun.core.annotation.NameInMap("JobType")
    private Integer jobType;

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
    @com.aliyun.core.annotation.NameInMap("LicenseType")
    private String licenseType;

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
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReplicationParameters")
    private String replicationParameters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RunOnce")
    private Boolean runOnce;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScheduledStartTime")
    private String scheduledStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SystemDiskPart")
    private java.util.List<SystemDiskPart> systemDiskPart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SystemDiskSize")
    private Integer systemDiskSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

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

    private CreateReplicationJobRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.containerNamespace = builder.containerNamespace;
        this.containerRepository = builder.containerRepository;
        this.containerTag = builder.containerTag;
        this.dataDisk = builder.dataDisk;
        this.description = builder.description;
        this.disks = builder.disks;
        this.frequency = builder.frequency;
        this.imageName = builder.imageName;
        this.instanceId = builder.instanceId;
        this.instanceRamRole = builder.instanceRamRole;
        this.instanceType = builder.instanceType;
        this.jobType = builder.jobType;
        this.launchParameters = builder.launchParameters;
        this.launchTemplateId = builder.launchTemplateId;
        this.launchTemplateVersion = builder.launchTemplateVersion;
        this.licenseType = builder.licenseType;
        this.maxNumberOfImageToKeep = builder.maxNumberOfImageToKeep;
        this.name = builder.name;
        this.netMode = builder.netMode;
        this.ownerId = builder.ownerId;
        this.regionId = builder.regionId;
        this.replicationParameters = builder.replicationParameters;
        this.resourceGroupId = builder.resourceGroupId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.runOnce = builder.runOnce;
        this.scheduledStartTime = builder.scheduledStartTime;
        this.sourceId = builder.sourceId;
        this.systemDiskPart = builder.systemDiskPart;
        this.systemDiskSize = builder.systemDiskSize;
        this.tag = builder.tag;
        this.targetType = builder.targetType;
        this.vSwitchId = builder.vSwitchId;
        this.validTime = builder.validTime;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateReplicationJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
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
     * @return disks
     */
    public Disks getDisks() {
        return this.disks;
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
     * @return jobType
     */
    public Integer getJobType() {
        return this.jobType;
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
     * @return licenseType
     */
    public String getLicenseType() {
        return this.licenseType;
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
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return replicationParameters
     */
    public String getReplicationParameters() {
        return this.replicationParameters;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return runOnce
     */
    public Boolean getRunOnce() {
        return this.runOnce;
    }

    /**
     * @return scheduledStartTime
     */
    public String getScheduledStartTime() {
        return this.scheduledStartTime;
    }

    /**
     * @return sourceId
     */
    public String getSourceId() {
        return this.sourceId;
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
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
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

    public static final class Builder extends Request.Builder<CreateReplicationJobRequest, Builder> {
        private String clientToken; 
        private String containerNamespace; 
        private String containerRepository; 
        private String containerTag; 
        private java.util.List<DataDisk> dataDisk; 
        private String description; 
        private Disks disks; 
        private Integer frequency; 
        private String imageName; 
        private String instanceId; 
        private String instanceRamRole; 
        private String instanceType; 
        private Integer jobType; 
        private String launchParameters; 
        private String launchTemplateId; 
        private String launchTemplateVersion; 
        private String licenseType; 
        private Integer maxNumberOfImageToKeep; 
        private String name; 
        private Integer netMode; 
        private Long ownerId; 
        private String regionId; 
        private String replicationParameters; 
        private String resourceGroupId; 
        private String resourceOwnerAccount; 
        private Boolean runOnce; 
        private String scheduledStartTime; 
        private String sourceId; 
        private java.util.List<SystemDiskPart> systemDiskPart; 
        private Integer systemDiskSize; 
        private java.util.List<Tag> tag; 
        private String targetType; 
        private String vSwitchId; 
        private String validTime; 
        private String vpcId; 

        private Builder() {
            super();
        } 

        private Builder(CreateReplicationJobRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.containerNamespace = request.containerNamespace;
            this.containerRepository = request.containerRepository;
            this.containerTag = request.containerTag;
            this.dataDisk = request.dataDisk;
            this.description = request.description;
            this.disks = request.disks;
            this.frequency = request.frequency;
            this.imageName = request.imageName;
            this.instanceId = request.instanceId;
            this.instanceRamRole = request.instanceRamRole;
            this.instanceType = request.instanceType;
            this.jobType = request.jobType;
            this.launchParameters = request.launchParameters;
            this.launchTemplateId = request.launchTemplateId;
            this.launchTemplateVersion = request.launchTemplateVersion;
            this.licenseType = request.licenseType;
            this.maxNumberOfImageToKeep = request.maxNumberOfImageToKeep;
            this.name = request.name;
            this.netMode = request.netMode;
            this.ownerId = request.ownerId;
            this.regionId = request.regionId;
            this.replicationParameters = request.replicationParameters;
            this.resourceGroupId = request.resourceGroupId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.runOnce = request.runOnce;
            this.scheduledStartTime = request.scheduledStartTime;
            this.sourceId = request.sourceId;
            this.systemDiskPart = request.systemDiskPart;
            this.systemDiskSize = request.systemDiskSize;
            this.tag = request.tag;
            this.targetType = request.targetType;
            this.vSwitchId = request.vSwitchId;
            this.validTime = request.validTime;
            this.vpcId = request.vpcId;
        } 

        /**
         * <p>Ensures the idempotence of the request. You can generate a parameter value of up to 64 ASCII characters from the client and assign the value to ClientToken to ensure the idempotence of retried requests. For more information, see <a href="https://help.aliyun.com/document_detail/25693.html">How to ensure idempotence</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-426655440000</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The namespace of Docker. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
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
         * <p>The image repository of Docker. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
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
         * <p>The image tag of Docker. For more information about Docker container images, see <a href="https://help.aliyun.com/document_detail/60744.html">Container Registry</a>.</p>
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
         * <p>The list of data cloud disk information.</p>
         */
        public Builder dataDisk(java.util.List<DataDisk> dataDisk) {
            this.putQueryParameter("DataDisk", dataDisk);
            this.dataDisk = dataDisk;
            return this;
        }

        /**
         * <p>The description of the migration task.</p>
         * <p>The description must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>This_is_a_migration_task</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The disk information.</p>
         */
        public Builder disks(Disks disks) {
            this.putQueryParameter("Disks", disks);
            this.disks = disks;
            return this;
        }

        /**
         * <p>The time interval at which the incremental migration task runs. Unit: hours. Valid values: 1 to 168.</p>
         * <p>This parameter is required when the RunOnce parameter is set to false.</p>
         * <p>Default value: none.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder frequency(Integer frequency) {
            this.putQueryParameter("Frequency", frequency);
            this.frequency = frequency;
            return this;
        }

        /**
         * <p>The name of the destination Alibaba Cloud image delivered by the migration task. The name of the destination image must meet the following requirements:</p>
         * <ul>
         * <li>The image name must be unique within the same Alibaba Cloud region.</li>
         * <li>The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</li>
         * </ul>
         * <blockquote>
         * <p>During the execution of the migration task, if an image with the same name already exists in the current region, the system automatically appends the migration task ID (JobId) to the image name as a suffix. Example: ImageName_j-2zexxxxxxxxxxxxx.</p>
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
         * <p>The ID of the target instance.</p>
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
         * <p>The name of the instance RAM role.</p>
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
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/25620.html">DescribeInstanceTypes</a> operation to query the instance types provided by ECS servers.</p>
         * <ul>
         * <li>If you specify this parameter, the system uses this instance type to create the intermediate instance. If the inventory of this instance type is insufficient, the creation of the migration task fails.</li>
         * <li>If you do not specify this parameter, the system selects an instance type in a specific order to create the intermediate instance by default. For more information, see <a href="https://help.aliyun.com/document_detail/121707.html">What are the instance types of intermediate instances?</a> in the SMC FAQ.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ecs.c6.large</p>
         */
        public Builder instanceType(String instanceType) {
            this.putQueryParameter("InstanceType", instanceType);
            this.instanceType = instanceType;
            return this;
        }

        /**
         * <p>The type of the migration task. Valid values:</p>
         * <ul>
         * <li>0: server migration.</li>
         * <li>1: operating system migration.</li>
         * <li>2: cross-zone migration.</li>
         * <li>3: VMware agentless migration.</li>
         * <li>8: scale-in migration.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder jobType(Integer jobType) {
            this.putQueryParameter("JobType", jobType);
            this.jobType = jobType;
            return this;
        }

        /**
         * <p>The launch parameters. This parameter is required when TargetType is set to NewInstance.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample parameter configuration: {     &quot;regionId&quot;: &quot;cn-hangzhou&quot;,     &quot;zoneId&quot;: &quot;cn-hangzhou-i&quot;,     &quot;instanceType&quot;: &quot;ecs.c5.large&quot;,     &quot;diskCategory&quot;: &quot;cloud_essd&quot;,     &quot;diskPerformanceLevel&quot;: &quot;PL0&quot;,     &quot;diskEncrypted&quot;: true,     &quot;vpcId&quot;: &quot;vpc-xxx&quot;,     &quot;vSwitchId&quot;: &quot;vsw-xxx&quot;,     &quot;securityGroupId&quot;: &quot;sg-xxx&quot;,     &quot;internetMaxBandwidthOut&quot;: 10,     &quot;ipStrategy&quot;:&quot;auto&quot;,     &quot;autoStart&quot;: true }</p>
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
         * <p>1</p>
         */
        public Builder launchTemplateVersion(String launchTemplateVersion) {
            this.putQueryParameter("LaunchTemplateVersion", launchTemplateVersion);
            this.launchTemplateVersion = launchTemplateVersion;
            return this;
        }

        /**
         * <p>The license type. Valid values:</p>
         * <ul>
         * <li>Empty value: no license.</li>
         * <li>BYOL: Bring Your Own License.</li>
         * </ul>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/121707.html">SMC FAQ</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>BYOL</p>
         */
        public Builder licenseType(String licenseType) {
            this.putQueryParameter("LicenseType", licenseType);
            this.licenseType = licenseType;
            return this;
        }

        /**
         * <p>The maximum number of images retained by default for the incremental migration task. Valid values: 1 to 10.</p>
         * <p>This parameter is required when the RunOnce parameter is set to false.</p>
         * <p>Default value: none.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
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
         * <li>The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It cannot start with <code>http://</code> or <code>https://</code>. It can contain digits, colons (:), underscores (_), and hyphens (-).</li>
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
         * <li>0: Internet transmission mode. In this mode, your source server must be able to access the Internet, and the migration data is transmitted over the Internet.</li>
         * <li>2: Internal network transmission mode. If you select this mode, you must set the VSwitchId parameter. The VpcId parameter is optional because the service can query it internally through an API operation.</li>
         * </ul>
         * <p>Default value: 0.</p>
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
         * <p>The ID of the destination Alibaba Cloud region to which the migration source is migrated.</p>
         * <p>For example, if you want to migrate the source server to Hangzhou, the corresponding Alibaba Cloud region ID is <code>cn-hangzhou</code>. You can call the <a href="https://help.aliyun.com/document_detail/25609.html">DescribeRegions</a> operation to query the latest list of Alibaba Cloud regions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The parameter information of the replication driver. The parameter information is in the JSON format and consists of fixed key-value pairs. Maximum length: 2,048 characters.</p>
         * <p>A replication driver is a tool used to replicate data from the source server to the intermediate instance. Different replication drivers may support different parameters. The SMT replication driver currently supports the following parameters:</p>
         * <ul>
         * <li>bandwidth_limit: the bandwidth limit for the transmission speed.</li>
         * <li>compress_level: the compression ratio for the transmission.</li>
         * <li>checksum: specifies whether to enable checksum verification.</li>
         * </ul>
         * <p>For the valid values of the replication driver, see the SourceServers.ReplicationDriver response parameter in <a href="https://help.aliyun.com/document_detail/121818.html">DescribeSourceServers</a>.</p>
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
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmw3ty5y7****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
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
         * <p>Specifies whether to create a one-time migration task or an incremental migration task. Valid values:</p>
         * <ul>
         * <li><p>true: one-time migration task. After the task is created, it is executed only once. This is the default value.</p>
         * </li>
         * <li><p>false: incremental migration task. After the task is created, it is automatically executed on a periodic basis based on the value of the Frequency parameter. You can use an incremental migration task to synchronize incremental data from the source server to Alibaba Cloud without interrupting your business, and generate a full data image of the source server at the time the task runs.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>You can specify this parameter only when you create a migration task. After the parameter is specified, it cannot be changed.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder runOnce(Boolean runOnce) {
            this.putQueryParameter("RunOnce", runOnce);
            this.runOnce = runOnce;
            return this;
        }

        /**
         * <p>The execution time of the migration task. The value of this parameter must meet the following requirements:</p>
         * <ul>
         * <li>The time must follow the ISO 8601 standard and use the UTC+0 time zone. The format is YYYY-MM-DDThh:mm:ssZ. For example, 2018-01-01T12:00:00Z specifies 20:00:00 on January 1, 2018 (UTC+8).</li>
         * <li>The time must be later than the current time and within 30 days.</li>
         * </ul>
         * <blockquote>
         * <p>If this parameter is left empty, SMC does not start the migration task. You must call the <a href="https://help.aliyun.com/document_detail/121823.html">StartReplicationJob</a> operation to start the task.</p>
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
         * <p>The ID of the migration source.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>s-bp1e2fsl57knvuug****</p>
         */
        public Builder sourceId(String sourceId) {
            this.putQueryParameter("SourceId", sourceId);
            this.sourceId = sourceId;
            return this;
        }

        /**
         * <p>The partition information of the system cloud disk.</p>
         */
        public Builder systemDiskPart(java.util.List<SystemDiskPart> systemDiskPart) {
            this.putQueryParameter("SystemDiskPart", systemDiskPart);
            this.systemDiskPart = systemDiskPart;
            return this;
        }

        /**
         * <p>The size of the system cloud disk of the target ECS server. Unit: GiB. Valid values: 20 to 2048.</p>
         * <blockquote>
         * <p>The value of this parameter must be greater than the actual used space of the system cloud disk on the migration source. For example, if the size of the source system cloud disk is 500 GiB and the actual used space is 100 GiB, the value of this parameter must be greater than 100 GiB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder systemDiskSize(Integer systemDiskSize) {
            this.putQueryParameter("SystemDiskSize", systemDiskSize);
            this.systemDiskSize = systemDiskSize;
            return this;
        }

        /**
         * <p>The list of tags.</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>The type of the migration target delivered by the migration task. Valid values:</p>
         * <ul>
         * <li>Image: After the migration succeeds, Server Migration Center (SMC) generates an Alibaba Cloud image for your migration source.</li>
         * <li>ContainerImage: After the migration succeeds, SMC generates a Docker container image for your migration source.</li>
         * <li>TargetInstance: After the migration succeeds, SMC migrates your migration source directly to the target instance. When you specify the value for this parameter, you must also specify the InstanceId parameter.</li>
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
         * <p>This parameter is required when you migrate data over a VPC internal network.</p>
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
         * <li>The expiration time must follow the ISO 8601 standard and use the UTC+0 time zone. The format is YYYY-MM-DDThh:mm:ssZ. For example, 2018-01-01T12:00:00Z specifies 20:00:00 on January 1, 2018 (UTC+8).</li>
         * <li>If the expiration time is left empty, the task is valid indefinitely.</li>
         * <li>After a task expires, it is marked as Expired and retained for 7 days. The system automatically cleans up the task after 7 days.</li>
         * </ul>
         * <p>Default value: 30 days after the migration task is created. This indicates that the default validity period of the migration task is 30 days after creation.</p>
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
         * <p>The ID of the virtual private cloud (VPC) that is configured with Express Connect or a VPN gateway.</p>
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
        public CreateReplicationJobRequest build() {
            return new CreateReplicationJobRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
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
             * <p>Specifies whether to enable block replication for partition N on data cloud disk N. Valid values:</p>
             * <ul>
             * <li>true</li>
             * <li>false</li>
             * </ul>
             * <p>Default value: true.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder block(Boolean block) {
                this.block = block;
                return this;
            }

            /**
             * <p>The device identifier of partition N on destination data cloud disk N. For the actual value of N, refer to the partition device identifier of the migration source.</p>
             * <blockquote>
             * <p>When DataDisk.N.Part.N.SizeBytes is not empty, this parameter cannot be empty.</p>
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
             * <p>The size of partition N on destination data cloud disk N. Unit: bytes. Default value: the size of the source data cloud disk partition.</p>
             * <blockquote>
             * <ul>
             * <li>The size of a partition cannot exceed the size of the data cloud disk, and the sum of the sizes of all partitions on the same data cloud disk cannot exceed the size of the data cloud disk.</li>
             * </ul>
             * </blockquote>
             * <ul>
             * <li>When DataDisk.N.Part.N.Device is not empty, this parameter cannot be empty.</li>
             * </ul>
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
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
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
             * <p>The sequence number of the data cloud disk of the target ECS server. The initial value is 1. Valid values: 1 to 16.</p>
             * <blockquote>
             * <p>You can only create target data cloud disks for the data cloud disks that exist on the migration source.</p>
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
             * <p>The list of partitions.</p>
             */
            public Builder part(java.util.List<Part> part) {
                this.part = part;
                return this;
            }

            /**
             * <p>The size of the data cloud disk of the target ECS server. Unit: GiB. Valid values: 20 to 32768.</p>
             * <blockquote>
             * <p>The value of this parameter must be greater than the actual used space of the data cloud disk on the migration source. For example, if the size of the source data cloud disk is 500 GiB and the actual used space is 100 GiB, the value of this parameter must be greater than 100 GiB.</p>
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
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
     */
    public static class DataPart extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Block")
        private Boolean block;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("SizeBytes")
        private Long sizeBytes;

        private DataPart(Builder builder) {
            this.block = builder.block;
            this.path = builder.path;
            this.sizeBytes = builder.sizeBytes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataPart create() {
            return builder().build();
        }

        /**
         * @return block
         */
        public Boolean getBlock() {
            return this.block;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public static final class Builder {
            private Boolean block; 
            private String path; 
            private Long sizeBytes; 

            private Builder() {
            } 

            private Builder(DataPart model) {
                this.block = model.block;
                this.path = model.path;
                this.sizeBytes = model.sizeBytes;
            } 

            /**
             * <p>Specifies whether to enable block replication for the data cloud disk partition. Valid values:</p>
             * <ul>
             * <li>true: enables block replication for the data cloud disk partition.</li>
             * <li>false: disables block replication for the data cloud disk partition.</li>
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
             * <p>The path of the data cloud disk partition.</p>
             * 
             * <strong>example:</strong>
             * <p>/home/date</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The size of the data cloud disk partition. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>21474836480</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            public DataPart build() {
                return new DataPart(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DiskId")
        private String diskId;

        @com.aliyun.core.annotation.NameInMap("LVM")
        private Boolean LVM;

        @com.aliyun.core.annotation.NameInMap("Part")
        private java.util.List<DataPart> part;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Integer size;

        private Data(Builder builder) {
            this.diskId = builder.diskId;
            this.LVM = builder.LVM;
            this.part = builder.part;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return diskId
         */
        public String getDiskId() {
            return this.diskId;
        }

        /**
         * @return LVM
         */
        public Boolean getLVM() {
            return this.LVM;
        }

        /**
         * @return part
         */
        public java.util.List<DataPart> getPart() {
            return this.part;
        }

        /**
         * @return size
         */
        public Integer getSize() {
            return this.size;
        }

        public static final class Builder {
            private String diskId; 
            private Boolean LVM; 
            private java.util.List<DataPart> part; 
            private Integer size; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.diskId = model.diskId;
                this.LVM = model.LVM;
                this.part = model.part;
                this.size = model.size;
            } 

            /**
             * <p>The ID of the data cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>d-2ze8hyowhdgd6ou2m5z6</p>
             */
            public Builder diskId(String diskId) {
                this.diskId = diskId;
                return this;
            }

            /**
             * <p>Specifies whether to use LVM for the data cloud disk. Valid values:</p>
             * <ul>
             * <li><p>true: uses LVM.</p>
             * </li>
             * <li><p>false: does not use LVM.</p>
             * </li>
             * </ul>
             */
            public Builder LVM(Boolean LVM) {
                this.LVM = LVM;
                return this;
            }

            /**
             * <p>The partition information of the data cloud disk.</p>
             */
            public Builder part(java.util.List<DataPart> part) {
                this.part = part;
                return this;
            }

            /**
             * <p>The size of the data cloud disk on the migration source. Unit: GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder size(Integer size) {
                this.size = size;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
     */
    public static class SystemPart extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Block")
        private Boolean block;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("SizeBytes")
        private Long sizeBytes;

        private SystemPart(Builder builder) {
            this.block = builder.block;
            this.path = builder.path;
            this.sizeBytes = builder.sizeBytes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SystemPart create() {
            return builder().build();
        }

        /**
         * @return block
         */
        public Boolean getBlock() {
            return this.block;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return sizeBytes
         */
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public static final class Builder {
            private Boolean block; 
            private String path; 
            private Long sizeBytes; 

            private Builder() {
            } 

            private Builder(SystemPart model) {
                this.block = model.block;
                this.path = model.path;
                this.sizeBytes = model.sizeBytes;
            } 

            /**
             * <p>Specifies whether to enable block replication for the system cloud disk partition.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder block(Boolean block) {
                this.block = block;
                return this;
            }

            /**
             * <p>The path of the system cloud disk partition.</p>
             * 
             * <strong>example:</strong>
             * <p>/boot</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The size of the system cloud disk partition. Unit: bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>254803968</p>
             */
            public Builder sizeBytes(Long sizeBytes) {
                this.sizeBytes = sizeBytes;
                return this;
            }

            public SystemPart build() {
                return new SystemPart(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
     */
    public static class System extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LVM")
        private Boolean LVM;

        @com.aliyun.core.annotation.NameInMap("Part")
        private java.util.List<SystemPart> part;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Integer size;

        private System(Builder builder) {
            this.LVM = builder.LVM;
            this.part = builder.part;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static System create() {
            return builder().build();
        }

        /**
         * @return LVM
         */
        public Boolean getLVM() {
            return this.LVM;
        }

        /**
         * @return part
         */
        public java.util.List<SystemPart> getPart() {
            return this.part;
        }

        /**
         * @return size
         */
        public Integer getSize() {
            return this.size;
        }

        public static final class Builder {
            private Boolean LVM; 
            private java.util.List<SystemPart> part; 
            private Integer size; 

            private Builder() {
            } 

            private Builder(System model) {
                this.LVM = model.LVM;
                this.part = model.part;
                this.size = model.size;
            } 

            /**
             * <p>Specifies whether to use Logical Volume Manager (LVM). Valid values:</p>
             * <ul>
             * <li><p>true: uses LVM.</p>
             * </li>
             * <li><p>false: does not use LVM.</p>
             * </li>
             * </ul>
             * <p>LVM is not supported in the following scenarios:</p>
             * <ul>
             * <li>The migration source runs a Windows operating system.</li>
             * <li>The system cloud disk does not have a boot partition.</li>
             * </ul>
             * <p>If LVM is enabled, this feature does not take effect in the following scenarios:</p>
             * <ul>
             * <li><p>The migration source does not support lvm2 or the lvm2 package is not installed.</p>
             * </li>
             * <li><p>The migration source runs a Debian operating system with a kernel version of 3.x or earlier, and a disk mounted with the XFS file system.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder LVM(Boolean LVM) {
                this.LVM = LVM;
                return this;
            }

            /**
             * <p>The partition information of the system cloud disk.</p>
             */
            public Builder part(java.util.List<SystemPart> part) {
                this.part = part;
                return this;
            }

            /**
             * <p>The size of the system cloud disk on the migration source. Unit: GiB. Valid values: 20 to 32768.</p>
             * <blockquote>
             * <p>The value of this parameter must be greater than the actual used space of the system cloud disk on the source server. For example, if the size of the source system cloud disk is 500 GiB and the actual used space is 100 GiB, the value of this parameter must be greater than 100 GiB.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder size(Integer size) {
                this.size = size;
                return this;
            }

            public System build() {
                return new System(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
     */
    public static class Disks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<Data> data;

        @com.aliyun.core.annotation.NameInMap("System")
        private System system;

        private Disks(Builder builder) {
            this.data = builder.data;
            this.system = builder.system;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Disks create() {
            return builder().build();
        }

        /**
         * @return data
         */
        public java.util.List<Data> getData() {
            return this.data;
        }

        /**
         * @return system
         */
        public System getSystem() {
            return this.system;
        }

        public static final class Builder {
            private java.util.List<Data> data; 
            private System system; 

            private Builder() {
            } 

            private Builder(Disks model) {
                this.data = model.data;
                this.system = model.system;
            } 

            /**
             * <p>The partition information of the data cloud disk.</p>
             */
            public Builder data(java.util.List<Data> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The system cloud disk information.</p>
             */
            public Builder system(System system) {
                this.system = system;
                return this;
            }

            public Disks build() {
                return new Disks(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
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
             * <p>Specifies whether to enable block replication for system cloud disk partition N. Valid values:</p>
             * <ul>
             * <li>true</li>
             * <li>false</li>
             * </ul>
             * <p>Default value: true.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder block(Boolean block) {
                this.block = block;
                return this;
            }

            /**
             * <p>The device identifier of destination system cloud disk partition N. For the actual value of N, refer to the partition device identifier of the migration source.</p>
             * <blockquote>
             * <p>When SystemDiskPart.N.SizeBytes is not empty, this parameter cannot be empty.</p>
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
             * <p>The size of system cloud disk partition N. Unit: bytes. Default value: the size of the source system cloud disk partition.</p>
             * <blockquote>
             * <ul>
             * <li>The size of a partition cannot exceed the size of the system cloud disk, and the sum of the sizes of all partitions on the system cloud disk cannot exceed the size of the system cloud disk.</li>
             * </ul>
             * </blockquote>
             * <ul>
             * <li>When SystemDiskPart.N.Device is not empty, this parameter cannot be empty.</li>
             * </ul>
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
    /**
     * 
     * {@link CreateReplicationJobRequest} extends {@link TeaModel}
     *
     * <p>CreateReplicationJobRequest</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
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

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key of the migration task. Valid values of N: 1 to 20.</p>
             * <p>Once specified, this value cannot be an empty string. It can be up to 128 characters in length and cannot start with <code>aliyun</code>, <code>acs:</code>, <code>http://</code>, or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>TestKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value of the migration task. Valid values of N: 1 to 20.</p>
             * <p>Once specified, this value can be an empty string. It can be up to 128 characters in length and cannot start with <code>aliyun</code>, <code>acs:</code>, <code>http://</code>, or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>TestValue</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
}
