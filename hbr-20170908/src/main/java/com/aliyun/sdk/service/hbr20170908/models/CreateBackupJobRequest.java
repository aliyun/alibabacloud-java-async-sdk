// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link CreateBackupJobRequest} extends {@link RequestModel}
 *
 * <p>CreateBackupJobRequest</p>
 */
public class CreateBackupJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupType")
    private String backupType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContainerClusterId")
    private String containerClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContainerResources")
    private String containerResources;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountRoleName")
    private String crossAccountRoleName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountType")
    private String crossAccountType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossAccountUserId")
    private Long crossAccountUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Detail")
    private java.util.Map<String, ?> detail;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Exclude")
    private String exclude;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Include")
    private String include;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InitiatedByAck")
    private Boolean initiatedByAck;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobName")
    private String jobName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Options")
    private String options;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Retention")
    private Long retention;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SpeedLimit")
    private String speedLimit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VaultId")
    private String vaultId;

    private CreateBackupJobRequest(Builder builder) {
        super(builder);
        this.backupType = builder.backupType;
        this.clusterId = builder.clusterId;
        this.containerClusterId = builder.containerClusterId;
        this.containerResources = builder.containerResources;
        this.crossAccountRoleName = builder.crossAccountRoleName;
        this.crossAccountType = builder.crossAccountType;
        this.crossAccountUserId = builder.crossAccountUserId;
        this.detail = builder.detail;
        this.exclude = builder.exclude;
        this.include = builder.include;
        this.initiatedByAck = builder.initiatedByAck;
        this.instanceId = builder.instanceId;
        this.jobName = builder.jobName;
        this.options = builder.options;
        this.retention = builder.retention;
        this.sourceType = builder.sourceType;
        this.speedLimit = builder.speedLimit;
        this.vaultId = builder.vaultId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateBackupJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return backupType
     */
    public String getBackupType() {
        return this.backupType;
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return containerClusterId
     */
    public String getContainerClusterId() {
        return this.containerClusterId;
    }

    /**
     * @return containerResources
     */
    public String getContainerResources() {
        return this.containerResources;
    }

    /**
     * @return crossAccountRoleName
     */
    public String getCrossAccountRoleName() {
        return this.crossAccountRoleName;
    }

    /**
     * @return crossAccountType
     */
    public String getCrossAccountType() {
        return this.crossAccountType;
    }

    /**
     * @return crossAccountUserId
     */
    public Long getCrossAccountUserId() {
        return this.crossAccountUserId;
    }

    /**
     * @return detail
     */
    public java.util.Map<String, ?> getDetail() {
        return this.detail;
    }

    /**
     * @return exclude
     */
    public String getExclude() {
        return this.exclude;
    }

    /**
     * @return include
     */
    public String getInclude() {
        return this.include;
    }

    /**
     * @return initiatedByAck
     */
    public Boolean getInitiatedByAck() {
        return this.initiatedByAck;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return jobName
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * @return options
     */
    public String getOptions() {
        return this.options;
    }

    /**
     * @return retention
     */
    public Long getRetention() {
        return this.retention;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return speedLimit
     */
    public String getSpeedLimit() {
        return this.speedLimit;
    }

    /**
     * @return vaultId
     */
    public String getVaultId() {
        return this.vaultId;
    }

    public static final class Builder extends Request.Builder<CreateBackupJobRequest, Builder> {
        private String backupType; 
        private String clusterId; 
        private String containerClusterId; 
        private String containerResources; 
        private String crossAccountRoleName; 
        private String crossAccountType; 
        private Long crossAccountUserId; 
        private java.util.Map<String, ?> detail; 
        private String exclude; 
        private String include; 
        private Boolean initiatedByAck; 
        private String instanceId; 
        private String jobName; 
        private String options; 
        private Long retention; 
        private String sourceType; 
        private String speedLimit; 
        private String vaultId; 

        private Builder() {
            super();
        } 

        private Builder(CreateBackupJobRequest request) {
            super(request);
            this.backupType = request.backupType;
            this.clusterId = request.clusterId;
            this.containerClusterId = request.containerClusterId;
            this.containerResources = request.containerResources;
            this.crossAccountRoleName = request.crossAccountRoleName;
            this.crossAccountType = request.crossAccountType;
            this.crossAccountUserId = request.crossAccountUserId;
            this.detail = request.detail;
            this.exclude = request.exclude;
            this.include = request.include;
            this.initiatedByAck = request.initiatedByAck;
            this.instanceId = request.instanceId;
            this.jobName = request.jobName;
            this.options = request.options;
            this.retention = request.retention;
            this.sourceType = request.sourceType;
            this.speedLimit = request.speedLimit;
            this.vaultId = request.vaultId;
        } 

        /**
         * <p>The backup type. This parameter is required when SourceType is set to UDM_ECS. Valid values:</p>
         * <ul>
         * <li><strong>COMPLETE</strong>: full backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETE</p>
         */
        public Builder backupType(String backupType) {
            this.putQueryParameter("BackupType", backupType);
            this.backupType = backupType;
            return this;
        }

        /**
         * <p>Not required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>Not required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder containerClusterId(String containerClusterId) {
            this.putQueryParameter("ContainerClusterId", containerClusterId);
            this.containerClusterId = containerClusterId;
            return this;
        }

        /**
         * <p>Not required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder containerResources(String containerResources) {
            this.putQueryParameter("ContainerResources", containerResources);
            this.containerResources = containerResources;
            return this;
        }

        /**
         * <p>The name of the RAM role created in the original account for the cross-account backup managed by the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>BackupRole</p>
         */
        public Builder crossAccountRoleName(String crossAccountRoleName) {
            this.putQueryParameter("CrossAccountRoleName", crossAccountRoleName);
            this.crossAccountRoleName = crossAccountRoleName;
            return this;
        }

        /**
         * <p>The cross-account backup type. Valid values: </p>
         * <ul>
         * <li>SELF_ACCOUNT: backup within the current account.</li>
         * <li>CROSS_ACCOUNT: cross-account backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SELF_ACCOUNT</p>
         */
        public Builder crossAccountType(String crossAccountType) {
            this.putQueryParameter("CrossAccountType", crossAccountType);
            this.crossAccountType = crossAccountType;
            return this;
        }

        /**
         * <p>The ID of the original account for the cross-account backup managed by the current account.</p>
         * 
         * <strong>example:</strong>
         * <p>158975xxxxxx4625</p>
         */
        public Builder crossAccountUserId(Long crossAccountUserId) {
            this.putQueryParameter("CrossAccountUserId", crossAccountUserId);
            this.crossAccountUserId = crossAccountUserId;
            return this;
        }

        /**
         * <p>The details of the backup job. This parameter is required when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>.
         * The value is a JSON character string.</p>
         * <ul>
         * <li>doCopy: Specifies whether to enable cross-region replication.</li>
         * <li>destinationRegionId: The destination region for cross-region replication.</li>
         * <li>destinationRetention: The retention period of copy backup points for cross-region replication.</li>
         * <li>diskIdList: The IDs of the cloud disks to be backed up. If this parameter is left empty, all cloud disks are backed up.</li>
         * <li>snapshotGroup: Specifies whether to use a consistent snapshot group. This takes effect only when all cloud disks of the instance are ESSDs.</li>
         * <li>appConsistent: Specifies whether to enable application consistency. This parameter must be used together with the preScriptPath and postScriptPath parameters.</li>
         * <li>preScriptPath: The path of the pre-freeze script.</li>
         * <li>postScriptPath: The path of the post-thaw script.</li>
         * <li>enableWriters: This parameter is required only when <strong>AppConsistent</strong> is set to <strong>true</strong>. Specifies whether to configure the Settings for application-consistent snapshots. Default value: true.<ul>
         * <li>true: creates an application-consistent snapshot.</li>
         * <li>false: creates a file system-consistent snapshot.</li>
         * </ul>
         * </li>
         * <li>enableFsFreeze: This parameter is required only when <strong>AppConsistent</strong> is set to <strong>true</strong>. Specifies whether to use the FsFreeze mechanism of Linux to ensure read consistency of the file system before an application-consistent snapshot is created. Default value: true.</li>
         * <li>timeoutSeconds: This parameter is required only when <strong>AppConsistent</strong> is set to <strong>true</strong>. The I/O freeze timeout period. Default value: 30. Unit: seconds.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;doCopy&quot;: false,
         *     &quot;destinationRegionId&quot;: &quot;&quot;,
         *     &quot;destinationRetention&quot;: null,
         *     &quot;diskIdList&quot;: [],
         *     &quot;snapshotGroup&quot;: false,
         *     &quot;appConsistent&quot;: false,
         *     &quot;enableWriters&quot;: true,
         *     &quot;preScriptPath&quot;: &quot;&quot;,
         *     &quot;postScriptPath&quot;: &quot;&quot;,
         *     &quot;enableFsFreeze&quot;: true,
         *     &quot;timeoutInSeconds&quot;: 60
         * }</p>
         */
        public Builder detail(java.util.Map<String, ?> detail) {
            String detailShrink = shrink(detail, "Detail", "json");
            this.putQueryParameter("Detail", detailShrink);
            this.detail = detail;
            return this;
        }

        /**
         * <p>The paths to be excluded from the backup. All files in the specified paths are not backed up. This parameter does not take effect when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>. The value can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/var&quot;, &quot;/proc&quot;]</p>
         */
        public Builder exclude(String exclude) {
            this.putQueryParameter("Exclude", exclude);
            this.exclude = exclude;
            return this;
        }

        /**
         * <p>The paths to be backed up. All files in the specified paths are backed up. This parameter does not take effect when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>. The value can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/home/alice/<em>.pdf&quot;, &quot;/home/bob/</em>.txt&quot;]</p>
         */
        public Builder include(String include) {
            this.putQueryParameter("Include", include);
            this.include = include;
            return this;
        }

        /**
         * <p>Set this parameter to false or leave it empty.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder initiatedByAck(Boolean initiatedByAck) {
            this.putQueryParameter("InitiatedByAck", initiatedByAck);
            this.initiatedByAck = initiatedByAck;
            return this;
        }

        /**
         * <p>The ECS instance ID. This parameter is required when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1xxxxxxxxxxxxxxysm</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The name of the backup job.</p>
         * 
         * <strong>example:</strong>
         * <p>k8s-backup-infra-20220131150046-hbr</p>
         */
        public Builder jobName(String jobName) {
            this.putQueryParameter("JobName", jobName);
            this.jobName = jobName;
            return this;
        }

        /**
         * <p>Not required.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder options(String options) {
            this.putQueryParameter("Options", options);
            this.options = options;
            return this;
        }

        /**
         * <p>The retention period of the backup. Unit: days. Valid values: 1 to 364635, which is approximately 999 years. A value of -1 indicates that the backup never expires. If you set this parameter to 0 or other invalid values, the request is rejected and a BadRequest error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        public Builder retention(Long retention) {
            this.putQueryParameter("Retention", retention);
            this.retention = retention;
            return this;
        }

        /**
         * <p>The type of the data source. Valid values:</p>
         * <ul>
         * <li><strong>UDM_ECS</strong>: full backup of an ECS instance.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>UDM_ECS</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The throttling for backup traffic. This parameter does not take effect when <strong>SourceType</strong> is set to <strong>UDM_ECS</strong>. The format is <code>{start}|{end}|{bandwidth}</code>. Separate multiple throttling configurations with vertical bars (|). The time periods of different configurations cannot overlap.</p>
         * <ul>
         * <li><strong>start</strong>: The start hour.</li>
         * <li><strong>end</strong>: The end hour.</li>
         * <li><strong>bandwidth</strong>: The bandwidth limit. Unit: KB/s.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0|24|1024</p>
         */
        public Builder speedLimit(String speedLimit) {
            this.putQueryParameter("SpeedLimit", speedLimit);
            this.speedLimit = speedLimit;
            return this;
        }

        /**
         * <p>The ID of the backup vault.
         * This parameter is not required when SourceType is set to UDM_ECS.</p>
         * 
         * <strong>example:</strong>
         * <p>v-000xxxxxxxxxxxxxxy1v</p>
         */
        public Builder vaultId(String vaultId) {
            this.putQueryParameter("VaultId", vaultId);
            this.vaultId = vaultId;
            return this;
        }

        @Override
        public CreateBackupJobRequest build() {
            return new CreateBackupJobRequest(this);
        } 

    } 

}
