// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link ModifyBackupPolicyRequest} extends {@link RequestModel}
 *
 * <p>ModifyBackupPolicyRequest</p>
 */
public class ModifyBackupPolicyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdvancedDataPolicies")
    private java.util.List<AdvancedDataPolicies> advancedDataPolicies;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdvancedLogPolicies")
    private java.util.List<AdvancedLogPolicies> advancedLogPolicies;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ArchiveBackupKeepCount")
    private Integer archiveBackupKeepCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ArchiveBackupKeepPolicy")
    private String archiveBackupKeepPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ArchiveBackupRetentionPeriod")
    private String archiveBackupRetentionPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupInterval")
    private String backupInterval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupLog")
    private String backupLog;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupMethod")
    private String backupMethod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupPolicyMode")
    private String backupPolicyMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupPriority")
    private Integer backupPriority;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackupRetentionPeriod")
    private String backupRetentionPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Category")
    private String category;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CompressType")
    private String compressType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisablePublicAccess")
    private Boolean disablePublicAccess;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableAdvancedBackupPolicy")
    private Integer enableAdvancedBackupPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableBackupLog")
    private String enableBackupLog;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableImmutableBackup")
    private Boolean enableImmutableBackup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableIncrementDataBackup")
    private Boolean enableIncrementDataBackup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnablePitrProtection")
    private Boolean enablePitrProtection;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HighFrequencyBackupRetentionPeriod")
    private Integer highFrequencyBackupRetentionPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HighSpaceUsageProtection")
    private String highSpaceUsageProtection;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncBackupInterval")
    private Integer incBackupInterval;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncrementBackupRetentionPeriod")
    private Integer incrementBackupRetentionPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LocalLogRetentionHours")
    private String localLogRetentionHours;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LocalLogRetentionSpace")
    private String localLogRetentionSpace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LogBackupFrequency")
    private String logBackupFrequency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LogBackupLocalRetentionNumber")
    private Integer logBackupLocalRetentionNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LogBackupRetentionPeriod")
    private String logBackupRetentionPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerAccount")
    private String ownerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PreferredBackupPeriod")
    private String preferredBackupPeriod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PreferredBackupTime")
    private String preferredBackupTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReleasedKeepPolicy")
    private String releasedKeepPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    private ModifyBackupPolicyRequest(Builder builder) {
        super(builder);
        this.advancedDataPolicies = builder.advancedDataPolicies;
        this.advancedLogPolicies = builder.advancedLogPolicies;
        this.archiveBackupKeepCount = builder.archiveBackupKeepCount;
        this.archiveBackupKeepPolicy = builder.archiveBackupKeepPolicy;
        this.archiveBackupRetentionPeriod = builder.archiveBackupRetentionPeriod;
        this.backupInterval = builder.backupInterval;
        this.backupLog = builder.backupLog;
        this.backupMethod = builder.backupMethod;
        this.backupPolicyMode = builder.backupPolicyMode;
        this.backupPriority = builder.backupPriority;
        this.backupRetentionPeriod = builder.backupRetentionPeriod;
        this.category = builder.category;
        this.compressType = builder.compressType;
        this.DBInstanceId = builder.DBInstanceId;
        this.disablePublicAccess = builder.disablePublicAccess;
        this.enableAdvancedBackupPolicy = builder.enableAdvancedBackupPolicy;
        this.enableBackupLog = builder.enableBackupLog;
        this.enableImmutableBackup = builder.enableImmutableBackup;
        this.enableIncrementDataBackup = builder.enableIncrementDataBackup;
        this.enablePitrProtection = builder.enablePitrProtection;
        this.highFrequencyBackupRetentionPeriod = builder.highFrequencyBackupRetentionPeriod;
        this.highSpaceUsageProtection = builder.highSpaceUsageProtection;
        this.incBackupInterval = builder.incBackupInterval;
        this.incrementBackupRetentionPeriod = builder.incrementBackupRetentionPeriod;
        this.localLogRetentionHours = builder.localLogRetentionHours;
        this.localLogRetentionSpace = builder.localLogRetentionSpace;
        this.logBackupFrequency = builder.logBackupFrequency;
        this.logBackupLocalRetentionNumber = builder.logBackupLocalRetentionNumber;
        this.logBackupRetentionPeriod = builder.logBackupRetentionPeriod;
        this.ownerAccount = builder.ownerAccount;
        this.ownerId = builder.ownerId;
        this.preferredBackupPeriod = builder.preferredBackupPeriod;
        this.preferredBackupTime = builder.preferredBackupTime;
        this.releasedKeepPolicy = builder.releasedKeepPolicy;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyBackupPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return advancedDataPolicies
     */
    public java.util.List<AdvancedDataPolicies> getAdvancedDataPolicies() {
        return this.advancedDataPolicies;
    }

    /**
     * @return advancedLogPolicies
     */
    public java.util.List<AdvancedLogPolicies> getAdvancedLogPolicies() {
        return this.advancedLogPolicies;
    }

    /**
     * @return archiveBackupKeepCount
     */
    public Integer getArchiveBackupKeepCount() {
        return this.archiveBackupKeepCount;
    }

    /**
     * @return archiveBackupKeepPolicy
     */
    public String getArchiveBackupKeepPolicy() {
        return this.archiveBackupKeepPolicy;
    }

    /**
     * @return archiveBackupRetentionPeriod
     */
    public String getArchiveBackupRetentionPeriod() {
        return this.archiveBackupRetentionPeriod;
    }

    /**
     * @return backupInterval
     */
    public String getBackupInterval() {
        return this.backupInterval;
    }

    /**
     * @return backupLog
     */
    public String getBackupLog() {
        return this.backupLog;
    }

    /**
     * @return backupMethod
     */
    public String getBackupMethod() {
        return this.backupMethod;
    }

    /**
     * @return backupPolicyMode
     */
    public String getBackupPolicyMode() {
        return this.backupPolicyMode;
    }

    /**
     * @return backupPriority
     */
    public Integer getBackupPriority() {
        return this.backupPriority;
    }

    /**
     * @return backupRetentionPeriod
     */
    public String getBackupRetentionPeriod() {
        return this.backupRetentionPeriod;
    }

    /**
     * @return category
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * @return compressType
     */
    public String getCompressType() {
        return this.compressType;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return disablePublicAccess
     */
    public Boolean getDisablePublicAccess() {
        return this.disablePublicAccess;
    }

    /**
     * @return enableAdvancedBackupPolicy
     */
    public Integer getEnableAdvancedBackupPolicy() {
        return this.enableAdvancedBackupPolicy;
    }

    /**
     * @return enableBackupLog
     */
    public String getEnableBackupLog() {
        return this.enableBackupLog;
    }

    /**
     * @return enableImmutableBackup
     */
    public Boolean getEnableImmutableBackup() {
        return this.enableImmutableBackup;
    }

    /**
     * @return enableIncrementDataBackup
     */
    public Boolean getEnableIncrementDataBackup() {
        return this.enableIncrementDataBackup;
    }

    /**
     * @return enablePitrProtection
     */
    public Boolean getEnablePitrProtection() {
        return this.enablePitrProtection;
    }

    /**
     * @return highFrequencyBackupRetentionPeriod
     */
    public Integer getHighFrequencyBackupRetentionPeriod() {
        return this.highFrequencyBackupRetentionPeriod;
    }

    /**
     * @return highSpaceUsageProtection
     */
    public String getHighSpaceUsageProtection() {
        return this.highSpaceUsageProtection;
    }

    /**
     * @return incBackupInterval
     */
    public Integer getIncBackupInterval() {
        return this.incBackupInterval;
    }

    /**
     * @return incrementBackupRetentionPeriod
     */
    public Integer getIncrementBackupRetentionPeriod() {
        return this.incrementBackupRetentionPeriod;
    }

    /**
     * @return localLogRetentionHours
     */
    public String getLocalLogRetentionHours() {
        return this.localLogRetentionHours;
    }

    /**
     * @return localLogRetentionSpace
     */
    public String getLocalLogRetentionSpace() {
        return this.localLogRetentionSpace;
    }

    /**
     * @return logBackupFrequency
     */
    public String getLogBackupFrequency() {
        return this.logBackupFrequency;
    }

    /**
     * @return logBackupLocalRetentionNumber
     */
    public Integer getLogBackupLocalRetentionNumber() {
        return this.logBackupLocalRetentionNumber;
    }

    /**
     * @return logBackupRetentionPeriod
     */
    public String getLogBackupRetentionPeriod() {
        return this.logBackupRetentionPeriod;
    }

    /**
     * @return ownerAccount
     */
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return preferredBackupPeriod
     */
    public String getPreferredBackupPeriod() {
        return this.preferredBackupPeriod;
    }

    /**
     * @return preferredBackupTime
     */
    public String getPreferredBackupTime() {
        return this.preferredBackupTime;
    }

    /**
     * @return releasedKeepPolicy
     */
    public String getReleasedKeepPolicy() {
        return this.releasedKeepPolicy;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public static final class Builder extends Request.Builder<ModifyBackupPolicyRequest, Builder> {
        private java.util.List<AdvancedDataPolicies> advancedDataPolicies; 
        private java.util.List<AdvancedLogPolicies> advancedLogPolicies; 
        private Integer archiveBackupKeepCount; 
        private String archiveBackupKeepPolicy; 
        private String archiveBackupRetentionPeriod; 
        private String backupInterval; 
        private String backupLog; 
        private String backupMethod; 
        private String backupPolicyMode; 
        private Integer backupPriority; 
        private String backupRetentionPeriod; 
        private String category; 
        private String compressType; 
        private String DBInstanceId; 
        private Boolean disablePublicAccess; 
        private Integer enableAdvancedBackupPolicy; 
        private String enableBackupLog; 
        private Boolean enableImmutableBackup; 
        private Boolean enableIncrementDataBackup; 
        private Boolean enablePitrProtection; 
        private Integer highFrequencyBackupRetentionPeriod; 
        private String highSpaceUsageProtection; 
        private Integer incBackupInterval; 
        private Integer incrementBackupRetentionPeriod; 
        private String localLogRetentionHours; 
        private String localLogRetentionSpace; 
        private String logBackupFrequency; 
        private Integer logBackupLocalRetentionNumber; 
        private String logBackupRetentionPeriod; 
        private String ownerAccount; 
        private Long ownerId; 
        private String preferredBackupPeriod; 
        private String preferredBackupTime; 
        private String releasedKeepPolicy; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyBackupPolicyRequest request) {
            super(request);
            this.advancedDataPolicies = request.advancedDataPolicies;
            this.advancedLogPolicies = request.advancedLogPolicies;
            this.archiveBackupKeepCount = request.archiveBackupKeepCount;
            this.archiveBackupKeepPolicy = request.archiveBackupKeepPolicy;
            this.archiveBackupRetentionPeriod = request.archiveBackupRetentionPeriod;
            this.backupInterval = request.backupInterval;
            this.backupLog = request.backupLog;
            this.backupMethod = request.backupMethod;
            this.backupPolicyMode = request.backupPolicyMode;
            this.backupPriority = request.backupPriority;
            this.backupRetentionPeriod = request.backupRetentionPeriod;
            this.category = request.category;
            this.compressType = request.compressType;
            this.DBInstanceId = request.DBInstanceId;
            this.disablePublicAccess = request.disablePublicAccess;
            this.enableAdvancedBackupPolicy = request.enableAdvancedBackupPolicy;
            this.enableBackupLog = request.enableBackupLog;
            this.enableImmutableBackup = request.enableImmutableBackup;
            this.enableIncrementDataBackup = request.enableIncrementDataBackup;
            this.enablePitrProtection = request.enablePitrProtection;
            this.highFrequencyBackupRetentionPeriod = request.highFrequencyBackupRetentionPeriod;
            this.highSpaceUsageProtection = request.highSpaceUsageProtection;
            this.incBackupInterval = request.incBackupInterval;
            this.incrementBackupRetentionPeriod = request.incrementBackupRetentionPeriod;
            this.localLogRetentionHours = request.localLogRetentionHours;
            this.localLogRetentionSpace = request.localLogRetentionSpace;
            this.logBackupFrequency = request.logBackupFrequency;
            this.logBackupLocalRetentionNumber = request.logBackupLocalRetentionNumber;
            this.logBackupRetentionPeriod = request.logBackupRetentionPeriod;
            this.ownerAccount = request.ownerAccount;
            this.ownerId = request.ownerId;
            this.preferredBackupPeriod = request.preferredBackupPeriod;
            this.preferredBackupTime = request.preferredBackupTime;
            this.releasedKeepPolicy = request.releasedKeepPolicy;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
        } 

        /**
         * <p>The list of advanced data backup policies.</p>
         */
        public Builder advancedDataPolicies(java.util.List<AdvancedDataPolicies> advancedDataPolicies) {
            this.putQueryParameter("AdvancedDataPolicies", advancedDataPolicies);
            this.advancedDataPolicies = advancedDataPolicies;
            return this;
        }

        /**
         * <p>The list of advanced log backup policies.</p>
         */
        public Builder advancedLogPolicies(java.util.List<AdvancedLogPolicies> advancedLogPolicies) {
            this.putQueryParameter("AdvancedLogPolicies", advancedLogPolicies);
            this.advancedLogPolicies = advancedLogPolicies;
            return this;
        }

        /**
         * <p>The number of archive backups to retain. Default value: <strong>1</strong>. Valid values:</p>
         * <ul>
         * <li>If <strong>ArchiveBackupKeepPolicy</strong> is set to <strong>ByMonth</strong>, valid values are <strong>1</strong> to <strong>31</strong>.</li>
         * <li>If <strong>ArchiveBackupKeepPolicy</strong> is set to <strong>ByWeek</strong>, valid values are <strong>1</strong> to <strong>7</strong>.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>If <strong>ArchiveBackupKeepPolicy</strong> is set to <strong>KeepAll</strong>, you do not need to specify this parameter.</li>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder archiveBackupKeepCount(Integer archiveBackupKeepCount) {
            this.putQueryParameter("ArchiveBackupKeepCount", archiveBackupKeepCount);
            this.archiveBackupKeepCount = archiveBackupKeepCount;
            return this;
        }

        /**
         * <p>The retention period of archive backups. The number of backups that can be retained within this period is determined by <strong>ArchiveBackupKeepCount</strong>. Default value: <strong>0</strong>. Valid values:</p>
         * <ul>
         * <li><strong>ByMonth</strong>: month</li>
         * <li><strong>ByWeek</strong>: week</li>
         * <li><strong>KeepAll</strong>: all</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ByMonth</p>
         */
        public Builder archiveBackupKeepPolicy(String archiveBackupKeepPolicy) {
            this.putQueryParameter("ArchiveBackupKeepPolicy", archiveBackupKeepPolicy);
            this.archiveBackupKeepPolicy = archiveBackupKeepPolicy;
            return this;
        }

        /**
         * <p>The number of days for which archive backups are retained. Default value: <strong>0</strong>, which indicates that archive backup is disabled. Valid values: <strong>30</strong> to <strong>1095</strong>.</p>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        public Builder archiveBackupRetentionPeriod(String archiveBackupRetentionPeriod) {
            this.putQueryParameter("ArchiveBackupRetentionPeriod", archiveBackupRetentionPeriod);
            this.archiveBackupRetentionPeriod = archiveBackupRetentionPeriod;
            return this;
        }

        /**
         * <p>The snapshot backup frequency. Valid values:</p>
         * <ul>
         * <li><strong>15</strong>: 15 minutes.</li>
         * <li><strong>30</strong>: 30 minutes.</li>
         * <li><strong>60</strong>: 60 minutes.</li>
         * <li><strong>120</strong>: 120 minutes.</li>
         * <li><strong>180</strong>: 180 minutes.</li>
         * <li><strong>240</strong>: 240 minutes.</li>
         * <li><strong>360</strong>: 360 minutes.</li>
         * <li><strong>480</strong>: 480 minutes.</li>
         * <li><strong>720</strong>: 720 minutes.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter and the <strong>PreferredBackupPeriod</strong> parameter determine the backup policy together.</li>
         * <li>The ApsaraDB RDS for MySQL instance must be a cloud disk instance of the High-availability Edition or Cluster Edition running MySQL 5.7 or 8.0.</li>
         * <li>The ApsaraDB RDS for PostgreSQL instance must be a cloud disk instance.</li>
         * <li><a href="https://help.aliyun.com/document_detail/211143.html">Snapshot backup</a> must be <strong>enabled</strong> for the ApsaraDB RDS for SQL Server instance.</li>
         * <li>This parameter does not take effect when <strong>Category</strong> is set to <strong>Flash</strong>.</li>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder backupInterval(String backupInterval) {
            this.putQueryParameter("BackupInterval", backupInterval);
            this.backupInterval = backupInterval;
            return this;
        }

        /**
         * <p>Specifies whether to enable log backup. Valid values:</p>
         * <ul>
         * <li><strong>Enable</strong>: enables log backup.</li>
         * <li><strong>Disabled</strong>: disables log backup.</li>
         * </ul>
         * <p><strong>For ApsaraDB RDS for SQL Server instances</strong>, log backup is enabled by default and cannot be disabled. However, you can modify the log backup frequency as follows:</p>
         * <ul>
         * <li><strong>Every 5 minutes</strong>: Set BackupLog to Enable and leave LogBackupFrequency empty. For more information, see <a href="https://help.aliyun.com/document_detail/2861729.html">5-minute log backup</a>. <strong>This configuration is not supported when the secondary instance is prioritized for backup (BackupPriority is set to 1). Otherwise, an error is reported.</strong></li>
         * <li><strong>Every 30 minutes</strong>: Leave BackupLog empty and set LogBackupFrequency to LogInterval.</li>
         * <li><strong>Consistent with data backup</strong>: Leave both BackupLog and LogBackupFrequency empty.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>. It is used to enable or disable log backup.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        public Builder backupLog(String backupLog) {
            this.putQueryParameter("BackupLog", backupLog);
            this.backupLog = backupLog;
            return this;
        }

        /**
         * <p>The backup method for <strong>ApsaraDB RDS for SQL Server instances that use cloud disks</strong>. Valid values:</p>
         * <ul>
         * <li><strong>Physical</strong> (default): physical backup.</li>
         * <li><strong>Snapshot</strong>: snapshot backup.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Physical</p>
         */
        public Builder backupMethod(String backupMethod) {
            this.putQueryParameter("BackupMethod", backupMethod);
            this.backupMethod = backupMethod;
            return this;
        }

        /**
         * <p>The backup type. Valid values:</p>
         * <ul>
         * <li><strong>DataBackupPolicy</strong>: data backup</li>
         * <li><strong>LogBackupPolicy</strong>: log backup</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DataBackupPolicy</p>
         */
        public Builder backupPolicyMode(String backupPolicyMode) {
            this.putQueryParameter("BackupPolicyMode", backupPolicyMode);
            this.backupPolicyMode = backupPolicyMode;
            return this;
        }

        /**
         * <p>The setting for <a href="https://help.aliyun.com/document_detail/95717.html">secondary instance backup</a> of <strong>ApsaraDB RDS for SQL Server Cluster Edition</strong> instances. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: prioritizes the secondary instance.</li>
         * <li><strong>2</strong>: forces the primary instance.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter takes effect only when <strong>BackupMethod</strong> is set to <strong>Physical</strong>. If <strong>BackupMethod</strong> is set to <strong>Snapshot</strong>, ApsaraDB RDS for SQL Server Cluster Edition instances forcibly perform backups on the primary instance.</li>
         * <li>After you set <strong>BackupPriority</strong> to <strong>1</strong> to prioritize the secondary instance, the <strong>5-minute log backup</strong> policy (BackupLog is set to Enable and LogBackupFrequency is left empty) is not supported. Otherwise, an error is reported. Set the log backup frequency to every 30 minutes or consistent with data backup.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder backupPriority(Integer backupPriority) {
            this.putQueryParameter("BackupPriority", backupPriority);
            this.backupPriority = backupPriority;
            return this;
        }

        /**
         * <p>The number of days for which data backups are retained. Valid values: <strong>7</strong> to <strong>730</strong>.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is required when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder backupRetentionPeriod(String backupRetentionPeriod) {
            this.putQueryParameter("BackupRetentionPeriod", backupRetentionPeriod);
            this.backupRetentionPeriod = backupRetentionPeriod;
            return this;
        }

        /**
         * <p>Specifies whether to enable backup within seconds. Valid values:</p>
         * <ul>
         * <li><strong>Flash</strong>: enables backup within seconds.</li>
         * <li><strong>Standard</strong>: disables backup within seconds.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        public Builder category(String category) {
            this.putQueryParameter("Category", category);
            this.category = category;
            return this;
        }

        /**
         * <p>The backup compression method. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: no compression.</li>
         * <li><strong>1</strong>: zlib compression. The format is tar.gz.</li>
         * <li><strong>2</strong>: parallel zlib compression.</li>
         * <li><strong>4</strong>: QuickLZ compression. The format is xb.gz. This method is supported only for ApsaraDB RDS for MySQL 5.6 and 5.7, and ApsaraDB RDS for PostgreSQL. You can use this compression method for <a href="https://help.aliyun.com/document_detail/103175.html">restoration of individual databases and tables</a>.</li>
         * <li><strong>8</strong>: QuickLZ compression. The format is xb.gz. This method is supported only for ApsaraDB RDS for MySQL 8.0. Restoration of individual databases and tables is not supported.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder compressType(String compressType) {
            this.putQueryParameter("CompressType", compressType);
            this.compressType = compressType;
            return this;
        }

        /**
         * <p>Instance ID of the instance. You can call the DescribeDBInstances operation to query instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-uf6wjk5****</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>Specifies whether to disable the public download URL for backups. Valid values:</p>
         * <ul>
         * <li>True: yes.</li>
         * <li>False: no.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder disablePublicAccess(Boolean disablePublicAccess) {
            this.putQueryParameter("DisablePublicAccess", disablePublicAccess);
            this.disablePublicAccess = disablePublicAccess;
            return this;
        }

        /**
         * <p>Specifies whether to enable the advanced backup policy. If you set this parameter to 1, both the advanced data backup policy and the advanced log backup policy are configured.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder enableAdvancedBackupPolicy(Integer enableAdvancedBackupPolicy) {
            this.putQueryParameter("EnableAdvancedBackupPolicy", enableAdvancedBackupPolicy);
            this.enableAdvancedBackupPolicy = enableAdvancedBackupPolicy;
            return this;
        }

        /**
         * <p>Specifies whether to enable instance log backup for <strong>ApsaraDB RDS for MySQL</strong>, <strong>ApsaraDB RDS for PostgreSQL</strong>, and <strong>ApsaraDB RDS for MariaDB</strong> instances. Valid values:</p>
         * <ul>
         * <li><strong>True</strong> or <strong>1</strong>: enables instance log backup.</li>
         * <li><strong>False</strong> or <strong>0</strong>: shutdown.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>Instance log backup is enabled by default and cannot be shut down for <strong>ApsaraDB RDS for SQL Server</strong> instances. Therefore, you do not need to configure this parameter for ApsaraDB RDS for SQL Server instances.</li>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. It is used to enable or disable instance log backup.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder enableBackupLog(String enableBackupLog) {
            this.putQueryParameter("EnableBackupLog", enableBackupLog);
            this.enableBackupLog = enableBackupLog;
            return this;
        }

        /**
         * <ul>
         * <li><strong>Specifies whether to enable the immutable backup feature</strong><ul>
         * <li><strong>Valid values</strong>: Only <code>true</code> is supported. If you pass other values, an error is reported. <strong>If you do not pass this parameter, the feature remains disabled</strong>.</li>
         * <li><strong>Limits</strong>: This parameter is supported only for ApsaraDB RDS for PostgreSQL and takes effect only when <code>EnableAdvancedBackupPolicy</code> is set to 1.</li>
         * <li><strong>⚠️ Important</strong>: After this feature is enabled, it <strong>cannot be disabled</strong>. Carefully evaluate the impact on your business before you proceed.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableImmutableBackup(Boolean enableImmutableBackup) {
            this.putQueryParameter("EnableImmutableBackup", enableImmutableBackup);
            this.enableImmutableBackup = enableImmutableBackup;
            return this;
        }

        /**
         * <p>Specifies whether to enable incremental backup for <strong>ApsaraDB RDS for SQL Server instances that use cloud disks</strong> and <strong>ApsaraDB RDS for MySQL instances that use local SSDs</strong>. Valid values:</p>
         * <ul>
         * <li><strong>False</strong> (default): disables incremental backup.</li>
         * <li><strong>True</strong>: enables incremental backup.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder enableIncrementDataBackup(Boolean enableIncrementDataBackup) {
            this.putQueryParameter("EnableIncrementDataBackup", enableIncrementDataBackup);
            this.enableIncrementDataBackup = enableIncrementDataBackup;
            return this;
        }

        /**
         * <p>Specifies whether to enable point-in-time recovery (PITR) for <strong>ApsaraDB RDS for MySQL</strong> instances. Valid values:</p>
         * <ul>
         * <li><strong>True</strong>: enables PITR.</li>
         * <li><strong>False</strong>: disables PITR.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong> and <strong>BackupLog</strong> is set to <strong>Enable</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/2666046.html">Configure a point-in-time recovery policy</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder enablePitrProtection(Boolean enablePitrProtection) {
            this.putQueryParameter("EnablePitrProtection", enablePitrProtection);
            this.enablePitrProtection = enablePitrProtection;
            return this;
        }

        /**
         * <p>The retention period of high-frequency backups. This parameter takes effect only when the sparse retention policy is enabled for ApsaraDB RDS for MySQL instances that use cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder highFrequencyBackupRetentionPeriod(Integer highFrequencyBackupRetentionPeriod) {
            this.putQueryParameter("HighFrequencyBackupRetentionPeriod", highFrequencyBackupRetentionPeriod);
            this.highFrequencyBackupRetentionPeriod = highFrequencyBackupRetentionPeriod;
            return this;
        }

        /**
         * <p>Specifies whether to unconditionally delete binary log files when the storage usage of an <strong>ApsaraDB RDS for MySQL</strong> instance exceeds 80% or the remaining storage is less than 5 GB. Valid values: <strong>Enable</strong> and <strong>Disable</strong>. By default, this parameter is not modified.</p>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. In this case, this parameter is required.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        public Builder highSpaceUsageProtection(String highSpaceUsageProtection) {
            this.putQueryParameter("HighSpaceUsageProtection", highSpaceUsageProtection);
            this.highSpaceUsageProtection = highSpaceUsageProtection;
            return this;
        }

        /**
         * <p>The high-frequency incremental backup frequency for <strong>ApsaraDB RDS for MySQL instances that use local SSDs</strong>. Valid values:</p>
         * <ul>
         * <li><strong>60</strong>: 60 minutes.</li>
         * <li><strong>120</strong>: 120 minutes.</li>
         * <li><strong>240</strong>: 240 minutes.</li>
         * <li><strong>360</strong>: 360 minutes.</li>
         * <li><strong>720</strong>: 720 minutes.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>EnableIncrementDataBackup</strong> is set to <strong>True</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder incBackupInterval(Integer incBackupInterval) {
            this.putQueryParameter("IncBackupInterval", incBackupInterval);
            this.incBackupInterval = incBackupInterval;
            return this;
        }

        /**
         * <p>The retention period of incremental backups. This parameter takes effect only when the sparse retention policy is enabled for ApsaraDB RDS for MySQL instances that use local SSDs.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder incrementBackupRetentionPeriod(Integer incrementBackupRetentionPeriod) {
            this.putQueryParameter("IncrementBackupRetentionPeriod", incrementBackupRetentionPeriod);
            this.incrementBackupRetentionPeriod = incrementBackupRetentionPeriod;
            return this;
        }

        /**
         * <p>The number of hours for which instance log backups are retained for <strong>ApsaraDB RDS for MySQL</strong> instances. Valid values: <strong>0</strong> to <strong>168</strong> (7 × 24). A value of 0 indicates that instance log backups are not retained.</p>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. In this case, this parameter is required.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>18</p>
         */
        public Builder localLogRetentionHours(String localLogRetentionHours) {
            this.putQueryParameter("LocalLogRetentionHours", localLogRetentionHours);
            this.localLogRetentionHours = localLogRetentionHours;
            return this;
        }

        /**
         * <p>The maximum usage of the local log circular space for <strong>ApsaraDB RDS for MySQL</strong> instances. If the usage exceeds this value, the earliest binary log files are deleted until the usage drops below this value. Valid values: <strong>0</strong> to <strong>50</strong>. By default, this parameter is not modified.</p>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>. In this case, this parameter is required.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder localLogRetentionSpace(String localLogRetentionSpace) {
            this.putQueryParameter("LocalLogRetentionSpace", localLogRetentionSpace);
            this.localLogRetentionSpace = localLogRetentionSpace;
            return this;
        }

        /**
         * <p>The log backup frequency for <strong>ApsaraDB RDS for SQL Server</strong> instances. Valid values:</p>
         * <ul>
         * <li><strong>LogInterval</strong>: every 30 minutes.</li>
         * <li><strong>Empty</strong> (no value required): every 5 minutes or consistent with data backup.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>LogInterval</p>
         */
        public Builder logBackupFrequency(String logBackupFrequency) {
            this.putQueryParameter("LogBackupFrequency", logBackupFrequency);
            this.logBackupFrequency = logBackupFrequency;
            return this;
        }

        /**
         * <p>The number of local binary log files to retain. Default value: <strong>60</strong>. Valid values: <strong>6</strong> to <strong>100</strong>.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>LogBackupPolicy</strong>.</li>
         * <li>If the instance is an ApsaraDB RDS for MySQL instance, you can set this parameter to -1, which indicates that the number of local binary log files to retain is not limited.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder logBackupLocalRetentionNumber(Integer logBackupLocalRetentionNumber) {
            this.putQueryParameter("LogBackupLocalRetentionNumber", logBackupLocalRetentionNumber);
            this.logBackupLocalRetentionNumber = logBackupLocalRetentionNumber;
            return this;
        }

        /**
         * <p>The number of days for which log backups are retained. Valid values: <strong>7</strong> to <strong>730</strong>. The value cannot be greater than the number of days for which data backups are retained.</p>
         * <blockquote>
         * <ul>
         * <li>When log backup is enabled, you can specify the number of days for which log backup files are retained. This parameter is supported only for ApsaraDB RDS for MySQL and ApsaraDB RDS for PostgreSQL instances.</li>
         * <li>This parameter takes effect when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong> or <strong>LogBackupPolicy</strong>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder logBackupRetentionPeriod(String logBackupRetentionPeriod) {
            this.putQueryParameter("LogBackupRetentionPeriod", logBackupRetentionPeriod);
            this.logBackupRetentionPeriod = logBackupRetentionPeriod;
            return this;
        }

        /**
         * OwnerAccount.
         */
        public Builder ownerAccount(String ownerAccount) {
            this.putQueryParameter("OwnerAccount", ownerAccount);
            this.ownerAccount = ownerAccount;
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
         * <p>The backup cycle. You must specify at least two days. Separate multiple values with commas (,). Valid values:</p>
         * <ul>
         * <li><strong>Monday</strong>: Monday</li>
         * <li><strong>Tuesday</strong>: Tuesday</li>
         * <li><strong>Wednesday</strong>: Wednesday</li>
         * <li><strong>Thursday</strong>: Thursday</li>
         * <li><strong>Friday</strong>: Friday</li>
         * <li><strong>Saturday</strong>: Saturday</li>
         * <li><strong>Sunday</strong>: Sunday</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter and the <strong>BackupInterval</strong> parameter determine the backup policy together. For example, if this parameter is set to Saturday and Sunday, and the <strong>BackupInterval</strong> parameter is set to 30 minutes, a backup is executed every 30 minutes on Saturdays and Sundays.</li>
         * <li>This parameter is required when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Monday</p>
         */
        public Builder preferredBackupPeriod(String preferredBackupPeriod) {
            this.putQueryParameter("PreferredBackupPeriod", preferredBackupPeriod);
            this.preferredBackupPeriod = preferredBackupPeriod;
            return this;
        }

        /**
         * <p>The time when the backup task is executed. Format: <i>HH:mm</i>Z-<i>HH:mm</i>Z (UTC time).</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is required when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>00:00Z-01:00Z</p>
         */
        public Builder preferredBackupTime(String preferredBackupTime) {
            this.putQueryParameter("PreferredBackupTime", preferredBackupTime);
            this.preferredBackupTime = preferredBackupTime;
            return this;
        }

        /**
         * <p>The archive backup data retention policy for deleted <strong>ApsaraDB RDS for MySQL</strong> instances. Valid values:</p>
         * <ul>
         * <li><strong>None</strong>: does not retain backups.</li>
         * <li><strong>Lastest</strong>: retains the last backup.</li>
         * <li><strong>All</strong>: retains all backups.</li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>This parameter takes effect only when <strong>BackupPolicyMode</strong> is set to <strong>DataBackupPolicy</strong>.</li>
         * <li>For an RDS MySQL cloud disk instance purchased on or after February 1, 2024, the default value of ReleasedKeepPolicy is <strong>Lastest</strong>. For an instance with Premium Local SSDs, the default value is <strong>None</strong>. For feature details, see <a href="https://help.aliyun.com/document_detail/2836955.html">Backups of deleted instances</a>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder releasedKeepPolicy(String releasedKeepPolicy) {
            this.putQueryParameter("ReleasedKeepPolicy", releasedKeepPolicy);
            this.releasedKeepPolicy = releasedKeepPolicy;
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
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        @Override
        public ModifyBackupPolicyRequest build() {
            return new ModifyBackupPolicyRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyBackupPolicyRequest} extends {@link TeaModel}
     *
     * <p>ModifyBackupPolicyRequest</p>
     */
    public static class AdvancedDataPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionType")
        private String actionType;

        @com.aliyun.core.annotation.NameInMap("BakType")
        private String bakType;

        @com.aliyun.core.annotation.NameInMap("DestRegion")
        private String destRegion;

        @com.aliyun.core.annotation.NameInMap("DestType")
        private String destType;

        @com.aliyun.core.annotation.NameInMap("FilterKey")
        private String filterKey;

        @com.aliyun.core.annotation.NameInMap("FilterType")
        private String filterType;

        @com.aliyun.core.annotation.NameInMap("FilterValue")
        private String filterValue;

        @com.aliyun.core.annotation.NameInMap("OnlyPreserveOneEachDay")
        private Boolean onlyPreserveOneEachDay;

        @com.aliyun.core.annotation.NameInMap("OnlyPreserveOneEachHour")
        private Boolean onlyPreserveOneEachHour;

        @com.aliyun.core.annotation.NameInMap("RetentionType")
        private String retentionType;

        @com.aliyun.core.annotation.NameInMap("RetentionValue")
        private Integer retentionValue;

        @com.aliyun.core.annotation.NameInMap("SrcRegion")
        private String srcRegion;

        @com.aliyun.core.annotation.NameInMap("SrcType")
        private String srcType;

        @com.aliyun.core.annotation.NameInMap("StrategyId")
        private String strategyId;

        private AdvancedDataPolicies(Builder builder) {
            this.actionType = builder.actionType;
            this.bakType = builder.bakType;
            this.destRegion = builder.destRegion;
            this.destType = builder.destType;
            this.filterKey = builder.filterKey;
            this.filterType = builder.filterType;
            this.filterValue = builder.filterValue;
            this.onlyPreserveOneEachDay = builder.onlyPreserveOneEachDay;
            this.onlyPreserveOneEachHour = builder.onlyPreserveOneEachHour;
            this.retentionType = builder.retentionType;
            this.retentionValue = builder.retentionValue;
            this.srcRegion = builder.srcRegion;
            this.srcType = builder.srcType;
            this.strategyId = builder.strategyId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdvancedDataPolicies create() {
            return builder().build();
        }

        /**
         * @return actionType
         */
        public String getActionType() {
            return this.actionType;
        }

        /**
         * @return bakType
         */
        public String getBakType() {
            return this.bakType;
        }

        /**
         * @return destRegion
         */
        public String getDestRegion() {
            return this.destRegion;
        }

        /**
         * @return destType
         */
        public String getDestType() {
            return this.destType;
        }

        /**
         * @return filterKey
         */
        public String getFilterKey() {
            return this.filterKey;
        }

        /**
         * @return filterType
         */
        public String getFilterType() {
            return this.filterType;
        }

        /**
         * @return filterValue
         */
        public String getFilterValue() {
            return this.filterValue;
        }

        /**
         * @return onlyPreserveOneEachDay
         */
        public Boolean getOnlyPreserveOneEachDay() {
            return this.onlyPreserveOneEachDay;
        }

        /**
         * @return onlyPreserveOneEachHour
         */
        public Boolean getOnlyPreserveOneEachHour() {
            return this.onlyPreserveOneEachHour;
        }

        /**
         * @return retentionType
         */
        public String getRetentionType() {
            return this.retentionType;
        }

        /**
         * @return retentionValue
         */
        public Integer getRetentionValue() {
            return this.retentionValue;
        }

        /**
         * @return srcRegion
         */
        public String getSrcRegion() {
            return this.srcRegion;
        }

        /**
         * @return srcType
         */
        public String getSrcType() {
            return this.srcType;
        }

        /**
         * @return strategyId
         */
        public String getStrategyId() {
            return this.strategyId;
        }

        public static final class Builder {
            private String actionType; 
            private String bakType; 
            private String destRegion; 
            private String destType; 
            private String filterKey; 
            private String filterType; 
            private String filterValue; 
            private Boolean onlyPreserveOneEachDay; 
            private Boolean onlyPreserveOneEachHour; 
            private String retentionType; 
            private Integer retentionValue; 
            private String srcRegion; 
            private String srcType; 
            private String strategyId; 

            private Builder() {
            } 

            private Builder(AdvancedDataPolicies model) {
                this.actionType = model.actionType;
                this.bakType = model.bakType;
                this.destRegion = model.destRegion;
                this.destType = model.destType;
                this.filterKey = model.filterKey;
                this.filterType = model.filterType;
                this.filterValue = model.filterValue;
                this.onlyPreserveOneEachDay = model.onlyPreserveOneEachDay;
                this.onlyPreserveOneEachHour = model.onlyPreserveOneEachHour;
                this.retentionType = model.retentionType;
                this.retentionValue = model.retentionValue;
                this.srcRegion = model.srcRegion;
                this.srcType = model.srcType;
                this.strategyId = model.strategyId;
            } 

            /**
             * <p>The operation on this sub-policy. Valid values:</p>
             * <ul>
             * <li>CREATE: creates a sub-policy.</li>
             * <li>UPDATE: updates a sub-policy.</li>
             * <li>DELETE: deletes a sub-policy.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>delete/update</p>
             */
            public Builder actionType(String actionType) {
                this.actionType = actionType;
                return this;
            }

            /**
             * <p>The backup type. Valid values:</p>
             * <ul>
             * <li>F: full backup.</li>
             * <li>L: log backup. This value takes effect only for ApsaraDB RDS for SQL Server.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>F</p>
             */
            public Builder bakType(String bakType) {
                this.bakType = bakType;
                return this;
            }

            /**
             * <p>The region ID of the destination region for data backup.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-northeast-1</p>
             */
            public Builder destRegion(String destRegion) {
                this.destRegion = destRegion;
                return this;
            }

            /**
             * <p>The type of the destination storage pool. Valid values:</p>
             * <ul>
             * <li>level1: level-1 storage.</li>
             * <li>level2Cross: cross-region backup.</li>
             * <li>level2: same-region backup.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>level1</p>
             */
            public Builder destType(String destType) {
                this.destType = destType;
                return this;
            }

            /**
             * <p>The filter option. Valid values:</p>
             * <ul>
             * <li>backupInterval: fixed interval.</li>
             * <li>dayOfWeek: fixed day of the week.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>dayOfWeek</p>
             */
            public Builder filterKey(String filterKey) {
                this.filterKey = filterKey;
                return this;
            }

            /**
             * <p>The filter type. Valid value: crontab, which indicates periodic backup.</p>
             * 
             * <strong>example:</strong>
             * <p>crontab</p>
             */
            public Builder filterType(String filterType) {
                this.filterType = filterType;
                return this;
            }

            /**
             * <p>The filter condition value for data backup. If the filter option is crontab, enter a cron expression.</p>
             * <ul>
             * <li>If FilterKey is set to backupInterval, this value specifies the backup interval in minutes.</li>
             * <li>If FilterKey is set to dayOfWeek, this value specifies the day of the week for backup.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0 2 * * 1-5</p>
             */
            public Builder filterValue(String filterValue) {
                this.filterValue = filterValue;
                return this;
            }

            /**
             * <p>Specifies whether to retain only one data backup per day.</p>
             */
            public Builder onlyPreserveOneEachDay(Boolean onlyPreserveOneEachDay) {
                this.onlyPreserveOneEachDay = onlyPreserveOneEachDay;
                return this;
            }

            /**
             * <p>Specifies whether to retain only one data backup per hour.</p>
             */
            public Builder onlyPreserveOneEachHour(Boolean onlyPreserveOneEachHour) {
                this.onlyPreserveOneEachHour = onlyPreserveOneEachHour;
                return this;
            }

            /**
             * <p>The retention type. Valid values:</p>
             * <ul>
             * <li>delay: fixed retention period.</li>
             * <li>never: long-term retention (LTR).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>delay</p>
             */
            public Builder retentionType(String retentionType) {
                this.retentionType = retentionType;
                return this;
            }

            /**
             * <p>The number of days for which data backups are retained. This parameter takes effect only when RetentionType is set to delay.</p>
             * 
             * <strong>example:</strong>
             * <p>365</p>
             */
            public Builder retentionValue(Integer retentionValue) {
                this.retentionValue = retentionValue;
                return this;
            }

            /**
             * <p>The region ID of the source region for data backup.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder srcRegion(String srcRegion) {
                this.srcRegion = srcRegion;
                return this;
            }

            /**
             * <p>The type of the source storage pool.</p>
             * 
             * <strong>example:</strong>
             * <p>db</p>
             */
            public Builder srcType(String srcType) {
                this.srcType = srcType;
                return this;
            }

            /**
             * <p>The ID of the sub-backup policy.</p>
             * 
             * <strong>example:</strong>
             * <p>cb875ec7f9809b284f02b88a229061ce</p>
             */
            public Builder strategyId(String strategyId) {
                this.strategyId = strategyId;
                return this;
            }

            public AdvancedDataPolicies build() {
                return new AdvancedDataPolicies(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyBackupPolicyRequest} extends {@link TeaModel}
     *
     * <p>ModifyBackupPolicyRequest</p>
     */
    public static class AdvancedLogPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionType")
        private String actionType;

        @com.aliyun.core.annotation.NameInMap("DestRegion")
        private String destRegion;

        @com.aliyun.core.annotation.NameInMap("DestType")
        private String destType;

        @com.aliyun.core.annotation.NameInMap("EnableLogBackup")
        private Integer enableLogBackup;

        @com.aliyun.core.annotation.NameInMap("FilterKey")
        private String filterKey;

        @com.aliyun.core.annotation.NameInMap("FilterValue")
        private String filterValue;

        @com.aliyun.core.annotation.NameInMap("LogRetentionType")
        private String logRetentionType;

        @com.aliyun.core.annotation.NameInMap("LogRetentionValue")
        private Integer logRetentionValue;

        @com.aliyun.core.annotation.NameInMap("SrcRegion")
        private String srcRegion;

        @com.aliyun.core.annotation.NameInMap("SrcType")
        private String srcType;

        @com.aliyun.core.annotation.NameInMap("StrategyId")
        private String strategyId;

        private AdvancedLogPolicies(Builder builder) {
            this.actionType = builder.actionType;
            this.destRegion = builder.destRegion;
            this.destType = builder.destType;
            this.enableLogBackup = builder.enableLogBackup;
            this.filterKey = builder.filterKey;
            this.filterValue = builder.filterValue;
            this.logRetentionType = builder.logRetentionType;
            this.logRetentionValue = builder.logRetentionValue;
            this.srcRegion = builder.srcRegion;
            this.srcType = builder.srcType;
            this.strategyId = builder.strategyId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdvancedLogPolicies create() {
            return builder().build();
        }

        /**
         * @return actionType
         */
        public String getActionType() {
            return this.actionType;
        }

        /**
         * @return destRegion
         */
        public String getDestRegion() {
            return this.destRegion;
        }

        /**
         * @return destType
         */
        public String getDestType() {
            return this.destType;
        }

        /**
         * @return enableLogBackup
         */
        public Integer getEnableLogBackup() {
            return this.enableLogBackup;
        }

        /**
         * @return filterKey
         */
        public String getFilterKey() {
            return this.filterKey;
        }

        /**
         * @return filterValue
         */
        public String getFilterValue() {
            return this.filterValue;
        }

        /**
         * @return logRetentionType
         */
        public String getLogRetentionType() {
            return this.logRetentionType;
        }

        /**
         * @return logRetentionValue
         */
        public Integer getLogRetentionValue() {
            return this.logRetentionValue;
        }

        /**
         * @return srcRegion
         */
        public String getSrcRegion() {
            return this.srcRegion;
        }

        /**
         * @return srcType
         */
        public String getSrcType() {
            return this.srcType;
        }

        /**
         * @return strategyId
         */
        public String getStrategyId() {
            return this.strategyId;
        }

        public static final class Builder {
            private String actionType; 
            private String destRegion; 
            private String destType; 
            private Integer enableLogBackup; 
            private String filterKey; 
            private String filterValue; 
            private String logRetentionType; 
            private Integer logRetentionValue; 
            private String srcRegion; 
            private String srcType; 
            private String strategyId; 

            private Builder() {
            } 

            private Builder(AdvancedLogPolicies model) {
                this.actionType = model.actionType;
                this.destRegion = model.destRegion;
                this.destType = model.destType;
                this.enableLogBackup = model.enableLogBackup;
                this.filterKey = model.filterKey;
                this.filterValue = model.filterValue;
                this.logRetentionType = model.logRetentionType;
                this.logRetentionValue = model.logRetentionValue;
                this.srcRegion = model.srcRegion;
                this.srcType = model.srcType;
                this.strategyId = model.strategyId;
            } 

            /**
             * <p>The operation on this sub-policy. Valid values:</p>
             * <ul>
             * <li>CREATE: creates a sub-policy.</li>
             * <li>UPDATE: updates a sub-policy.</li>
             * <li>DELETE: deletes a sub-policy.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>update</p>
             */
            public Builder actionType(String actionType) {
                this.actionType = actionType;
                return this;
            }

            /**
             * <p>The region ID of the destination region for log backup.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-northeast-1</p>
             */
            public Builder destRegion(String destRegion) {
                this.destRegion = destRegion;
                return this;
            }

            /**
             * <p>The type of the destination storage pool. Valid values:</p>
             * <ul>
             * <li>level1: level-1 storage.</li>
             * <li>level2Cross: cross-region backup.</li>
             * <li>level2: same-region backup.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>level1</p>
             */
            public Builder destType(String destType) {
                this.destType = destType;
                return this;
            }

            /**
             * <p>The flag that indicates whether log backup is enabled. Pass an integer.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder enableLogBackup(Integer enableLogBackup) {
                this.enableLogBackup = enableLogBackup;
                return this;
            }

            /**
             * <p>The filter option. Valid values:</p>
             * <ul>
             * <li>backupInterval: fixed interval.</li>
             * <li>dayOfWeek: fixed day of the week.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>dayOfWeek</p>
             */
            public Builder filterKey(String filterKey) {
                this.filterKey = filterKey;
                return this;
            }

            /**
             * <p>The filter condition value for log backup. If the filter option is crontab, enter a cron expression.</p>
             * <ul>
             * <li>If FilterKey is set to backupInterval, this value specifies the backup interval in minutes.</li>
             * <li>If FilterKey is set to dayOfWeek, this value specifies the day of the week for backup.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0 2 * * 1-5</p>
             */
            public Builder filterValue(String filterValue) {
                this.filterValue = filterValue;
                return this;
            }

            /**
             * <p>The log retention type. Valid values:</p>
             * <ul>
             * <li>delay: fixed retention period.</li>
             * <li>never: long-term retention (LTR).</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>delay</p>
             */
            public Builder logRetentionType(String logRetentionType) {
                this.logRetentionType = logRetentionType;
                return this;
            }

            /**
             * <p>The number of days for which logs are retained. This parameter takes effect only when LogRetentionType is set to delay.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder logRetentionValue(Integer logRetentionValue) {
                this.logRetentionValue = logRetentionValue;
                return this;
            }

            /**
             * <p>The region ID of the source region for log backup.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder srcRegion(String srcRegion) {
                this.srcRegion = srcRegion;
                return this;
            }

            /**
             * <p>The type of the source storage pool.</p>
             * 
             * <strong>example:</strong>
             * <p>db</p>
             */
            public Builder srcType(String srcType) {
                this.srcType = srcType;
                return this;
            }

            /**
             * <p>The ID of the sub-backup policy.</p>
             * 
             * <strong>example:</strong>
             * <p>cb875ec7f9809b284f02b88a229061ce</p>
             */
            public Builder strategyId(String strategyId) {
                this.strategyId = strategyId;
                return this;
            }

            public AdvancedLogPolicies build() {
                return new AdvancedLogPolicies(this);
            } 

        } 

    }
}
