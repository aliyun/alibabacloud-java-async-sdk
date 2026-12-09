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
 * {@link DescribeBackupPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeBackupPolicyResponseBody</p>
 */
public class DescribeBackupPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AdvancedBackupPolicyEnabled")
    private Boolean advancedBackupPolicyEnabled;

    @com.aliyun.core.annotation.NameInMap("AdvancedDataPolicies")
    private AdvancedDataPolicies advancedDataPolicies;

    @com.aliyun.core.annotation.NameInMap("AdvancedLogPolicies")
    private AdvancedLogPolicies advancedLogPolicies;

    @com.aliyun.core.annotation.NameInMap("ArchiveBackupKeepCount")
    private String archiveBackupKeepCount;

    @com.aliyun.core.annotation.NameInMap("ArchiveBackupKeepPolicy")
    private String archiveBackupKeepPolicy;

    @com.aliyun.core.annotation.NameInMap("ArchiveBackupRetentionPeriod")
    private String archiveBackupRetentionPeriod;

    @com.aliyun.core.annotation.NameInMap("BackupInterval")
    private String backupInterval;

    @com.aliyun.core.annotation.NameInMap("BackupLog")
    private String backupLog;

    @com.aliyun.core.annotation.NameInMap("BackupMethod")
    private String backupMethod;

    @com.aliyun.core.annotation.NameInMap("BackupPriority")
    private Integer backupPriority;

    @com.aliyun.core.annotation.NameInMap("BackupRetentionPeriod")
    private Integer backupRetentionPeriod;

    @com.aliyun.core.annotation.NameInMap("Category")
    private String category;

    @com.aliyun.core.annotation.NameInMap("CompressType")
    private String compressType;

    @com.aliyun.core.annotation.NameInMap("DisablePublicAccess")
    private Boolean disablePublicAccess;

    @com.aliyun.core.annotation.NameInMap("EnableBackupLog")
    private String enableBackupLog;

    @com.aliyun.core.annotation.NameInMap("EnableImmutableBackup")
    private Boolean enableImmutableBackup;

    @com.aliyun.core.annotation.NameInMap("EnableIncrementDataBackup")
    private Boolean enableIncrementDataBackup;

    @com.aliyun.core.annotation.NameInMap("EnablePitrProtection")
    private Boolean enablePitrProtection;

    @com.aliyun.core.annotation.NameInMap("HighFrequencyBackupRetentionPeriod")
    private Integer highFrequencyBackupRetentionPeriod;

    @com.aliyun.core.annotation.NameInMap("HighSpaceUsageProtection")
    private String highSpaceUsageProtection;

    @com.aliyun.core.annotation.NameInMap("IncBackupInterval")
    private Integer incBackupInterval;

    @com.aliyun.core.annotation.NameInMap("IncrementBackupRetentionPeriod")
    private Integer incrementBackupRetentionPeriod;

    @com.aliyun.core.annotation.NameInMap("LocalLogRetentionHours")
    private Integer localLogRetentionHours;

    @com.aliyun.core.annotation.NameInMap("LocalLogRetentionSpace")
    private String localLogRetentionSpace;

    @com.aliyun.core.annotation.NameInMap("LogBackupFrequency")
    private String logBackupFrequency;

    @com.aliyun.core.annotation.NameInMap("LogBackupLocalRetentionNumber")
    private Integer logBackupLocalRetentionNumber;

    @com.aliyun.core.annotation.NameInMap("LogBackupRetentionPeriod")
    private Integer logBackupRetentionPeriod;

    @com.aliyun.core.annotation.NameInMap("PitrRetentionPeriod")
    private Integer pitrRetentionPeriod;

    @com.aliyun.core.annotation.NameInMap("PreferredBackupPeriod")
    private String preferredBackupPeriod;

    @com.aliyun.core.annotation.NameInMap("PreferredBackupTime")
    private String preferredBackupTime;

    @com.aliyun.core.annotation.NameInMap("PreferredNextBackupTime")
    private String preferredNextBackupTime;

    @com.aliyun.core.annotation.NameInMap("ReleasedKeepPolicy")
    private String releasedKeepPolicy;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SupportModifyBackupPriority")
    private Boolean supportModifyBackupPriority;

    @com.aliyun.core.annotation.NameInMap("SupportReleasedKeep")
    private Integer supportReleasedKeep;

    @com.aliyun.core.annotation.NameInMap("SupportVolumeShadowCopy")
    private Integer supportVolumeShadowCopy;

    @com.aliyun.core.annotation.NameInMap("SupportsHighFrequencyBackup")
    private Long supportsHighFrequencyBackup;

    private DescribeBackupPolicyResponseBody(Builder builder) {
        this.advancedBackupPolicyEnabled = builder.advancedBackupPolicyEnabled;
        this.advancedDataPolicies = builder.advancedDataPolicies;
        this.advancedLogPolicies = builder.advancedLogPolicies;
        this.archiveBackupKeepCount = builder.archiveBackupKeepCount;
        this.archiveBackupKeepPolicy = builder.archiveBackupKeepPolicy;
        this.archiveBackupRetentionPeriod = builder.archiveBackupRetentionPeriod;
        this.backupInterval = builder.backupInterval;
        this.backupLog = builder.backupLog;
        this.backupMethod = builder.backupMethod;
        this.backupPriority = builder.backupPriority;
        this.backupRetentionPeriod = builder.backupRetentionPeriod;
        this.category = builder.category;
        this.compressType = builder.compressType;
        this.disablePublicAccess = builder.disablePublicAccess;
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
        this.pitrRetentionPeriod = builder.pitrRetentionPeriod;
        this.preferredBackupPeriod = builder.preferredBackupPeriod;
        this.preferredBackupTime = builder.preferredBackupTime;
        this.preferredNextBackupTime = builder.preferredNextBackupTime;
        this.releasedKeepPolicy = builder.releasedKeepPolicy;
        this.requestId = builder.requestId;
        this.supportModifyBackupPriority = builder.supportModifyBackupPriority;
        this.supportReleasedKeep = builder.supportReleasedKeep;
        this.supportVolumeShadowCopy = builder.supportVolumeShadowCopy;
        this.supportsHighFrequencyBackup = builder.supportsHighFrequencyBackup;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeBackupPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return advancedBackupPolicyEnabled
     */
    public Boolean getAdvancedBackupPolicyEnabled() {
        return this.advancedBackupPolicyEnabled;
    }

    /**
     * @return advancedDataPolicies
     */
    public AdvancedDataPolicies getAdvancedDataPolicies() {
        return this.advancedDataPolicies;
    }

    /**
     * @return advancedLogPolicies
     */
    public AdvancedLogPolicies getAdvancedLogPolicies() {
        return this.advancedLogPolicies;
    }

    /**
     * @return archiveBackupKeepCount
     */
    public String getArchiveBackupKeepCount() {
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
     * @return backupPriority
     */
    public Integer getBackupPriority() {
        return this.backupPriority;
    }

    /**
     * @return backupRetentionPeriod
     */
    public Integer getBackupRetentionPeriod() {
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
     * @return disablePublicAccess
     */
    public Boolean getDisablePublicAccess() {
        return this.disablePublicAccess;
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
    public Integer getLocalLogRetentionHours() {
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
    public Integer getLogBackupRetentionPeriod() {
        return this.logBackupRetentionPeriod;
    }

    /**
     * @return pitrRetentionPeriod
     */
    public Integer getPitrRetentionPeriod() {
        return this.pitrRetentionPeriod;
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
     * @return preferredNextBackupTime
     */
    public String getPreferredNextBackupTime() {
        return this.preferredNextBackupTime;
    }

    /**
     * @return releasedKeepPolicy
     */
    public String getReleasedKeepPolicy() {
        return this.releasedKeepPolicy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return supportModifyBackupPriority
     */
    public Boolean getSupportModifyBackupPriority() {
        return this.supportModifyBackupPriority;
    }

    /**
     * @return supportReleasedKeep
     */
    public Integer getSupportReleasedKeep() {
        return this.supportReleasedKeep;
    }

    /**
     * @return supportVolumeShadowCopy
     */
    public Integer getSupportVolumeShadowCopy() {
        return this.supportVolumeShadowCopy;
    }

    /**
     * @return supportsHighFrequencyBackup
     */
    public Long getSupportsHighFrequencyBackup() {
        return this.supportsHighFrequencyBackup;
    }

    public static final class Builder {
        private Boolean advancedBackupPolicyEnabled; 
        private AdvancedDataPolicies advancedDataPolicies; 
        private AdvancedLogPolicies advancedLogPolicies; 
        private String archiveBackupKeepCount; 
        private String archiveBackupKeepPolicy; 
        private String archiveBackupRetentionPeriod; 
        private String backupInterval; 
        private String backupLog; 
        private String backupMethod; 
        private Integer backupPriority; 
        private Integer backupRetentionPeriod; 
        private String category; 
        private String compressType; 
        private Boolean disablePublicAccess; 
        private String enableBackupLog; 
        private Boolean enableImmutableBackup; 
        private Boolean enableIncrementDataBackup; 
        private Boolean enablePitrProtection; 
        private Integer highFrequencyBackupRetentionPeriod; 
        private String highSpaceUsageProtection; 
        private Integer incBackupInterval; 
        private Integer incrementBackupRetentionPeriod; 
        private Integer localLogRetentionHours; 
        private String localLogRetentionSpace; 
        private String logBackupFrequency; 
        private Integer logBackupLocalRetentionNumber; 
        private Integer logBackupRetentionPeriod; 
        private Integer pitrRetentionPeriod; 
        private String preferredBackupPeriod; 
        private String preferredBackupTime; 
        private String preferredNextBackupTime; 
        private String releasedKeepPolicy; 
        private String requestId; 
        private Boolean supportModifyBackupPriority; 
        private Integer supportReleasedKeep; 
        private Integer supportVolumeShadowCopy; 
        private Long supportsHighFrequencyBackup; 

        private Builder() {
        } 

        private Builder(DescribeBackupPolicyResponseBody model) {
            this.advancedBackupPolicyEnabled = model.advancedBackupPolicyEnabled;
            this.advancedDataPolicies = model.advancedDataPolicies;
            this.advancedLogPolicies = model.advancedLogPolicies;
            this.archiveBackupKeepCount = model.archiveBackupKeepCount;
            this.archiveBackupKeepPolicy = model.archiveBackupKeepPolicy;
            this.archiveBackupRetentionPeriod = model.archiveBackupRetentionPeriod;
            this.backupInterval = model.backupInterval;
            this.backupLog = model.backupLog;
            this.backupMethod = model.backupMethod;
            this.backupPriority = model.backupPriority;
            this.backupRetentionPeriod = model.backupRetentionPeriod;
            this.category = model.category;
            this.compressType = model.compressType;
            this.disablePublicAccess = model.disablePublicAccess;
            this.enableBackupLog = model.enableBackupLog;
            this.enableImmutableBackup = model.enableImmutableBackup;
            this.enableIncrementDataBackup = model.enableIncrementDataBackup;
            this.enablePitrProtection = model.enablePitrProtection;
            this.highFrequencyBackupRetentionPeriod = model.highFrequencyBackupRetentionPeriod;
            this.highSpaceUsageProtection = model.highSpaceUsageProtection;
            this.incBackupInterval = model.incBackupInterval;
            this.incrementBackupRetentionPeriod = model.incrementBackupRetentionPeriod;
            this.localLogRetentionHours = model.localLogRetentionHours;
            this.localLogRetentionSpace = model.localLogRetentionSpace;
            this.logBackupFrequency = model.logBackupFrequency;
            this.logBackupLocalRetentionNumber = model.logBackupLocalRetentionNumber;
            this.logBackupRetentionPeriod = model.logBackupRetentionPeriod;
            this.pitrRetentionPeriod = model.pitrRetentionPeriod;
            this.preferredBackupPeriod = model.preferredBackupPeriod;
            this.preferredBackupTime = model.preferredBackupTime;
            this.preferredNextBackupTime = model.preferredNextBackupTime;
            this.releasedKeepPolicy = model.releasedKeepPolicy;
            this.requestId = model.requestId;
            this.supportModifyBackupPriority = model.supportModifyBackupPriority;
            this.supportReleasedKeep = model.supportReleasedKeep;
            this.supportVolumeShadowCopy = model.supportVolumeShadowCopy;
            this.supportsHighFrequencyBackup = model.supportsHighFrequencyBackup;
        } 

        /**
         * <p>Indicates whether the advanced backup policy is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder advancedBackupPolicyEnabled(Boolean advancedBackupPolicyEnabled) {
            this.advancedBackupPolicyEnabled = advancedBackupPolicyEnabled;
            return this;
        }

        /**
         * AdvancedDataPolicies.
         */
        public Builder advancedDataPolicies(AdvancedDataPolicies advancedDataPolicies) {
            this.advancedDataPolicies = advancedDataPolicies;
            return this;
        }

        /**
         * AdvancedLogPolicies.
         */
        public Builder advancedLogPolicies(AdvancedLogPolicies advancedLogPolicies) {
            this.advancedLogPolicies = advancedLogPolicies;
            return this;
        }

        /**
         * <p>The number of archived backups retained for a <strong>MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder archiveBackupKeepCount(String archiveBackupKeepCount) {
            this.archiveBackupKeepCount = archiveBackupKeepCount;
            return this;
        }

        /**
         * <p>The retention period of archived backups for a <strong>MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>ByMonth</p>
         */
        public Builder archiveBackupKeepPolicy(String archiveBackupKeepPolicy) {
            this.archiveBackupKeepPolicy = archiveBackupKeepPolicy;
            return this;
        }

        /**
         * <p>The number of days for which archived backups are retained for a <strong>MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        public Builder archiveBackupRetentionPeriod(String archiveBackupRetentionPeriod) {
            this.archiveBackupRetentionPeriod = archiveBackupRetentionPeriod;
            return this;
        }

        /**
         * <p>The backup interval. Unit: minutes.</p>
         * <ul>
         * <li>For a MySQL instance: the <a href="https://help.aliyun.com/document_detail/98818.html">snapshot backup frequency</a>, not the snapshot backup cycle.</li>
         * <li>For an SQL Server instance: the log backup frequency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder backupInterval(String backupInterval) {
            this.backupInterval = backupInterval;
            return this;
        }

        /**
         * <p>Indicates whether log backup is enabled. Valid values:</p>
         * <ul>
         * <li><strong>Enable</strong>: yes</li>
         * <li><strong>Disabled</strong>: no</li>
         * </ul>
         * <p><strong>For an SQL Server instance:</strong></p>
         * <ul>
         * <li><strong>Enable</strong> is returned only when instance log backup frequency is <strong>every 5 minutes</strong>.</li>
         * <li><strong>Disabled</strong> is returned when instance log backup frequency is <strong>every 30 minutes</strong> or <strong>the same as the data backup frequency</strong>. <strong>Refer to the BackupInterval value for accurate information</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        public Builder backupLog(String backupLog) {
            this.backupLog = backupLog;
            return this;
        }

        /**
         * <p>The backup method for an <strong>SQL Server instance with cloud disks</strong>. Valid values:</p>
         * <ul>
         * <li><strong>Physical</strong>: physical backup</li>
         * <li><strong>Snapshot</strong>: snapshot backup</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Physical</p>
         */
        public Builder backupMethod(String backupMethod) {
            this.backupMethod = backupMethod;
            return this;
        }

        /**
         * <p>The secondary instance backup setting for an <strong>SQL Server Enterprise Edition</strong> instance. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: prefer secondary instance</li>
         * <li><strong>2</strong>: force primary instance</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when SupportModifyBackupPriority is True.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder backupPriority(Integer backupPriority) {
            this.backupPriority = backupPriority;
            return this;
        }

        /**
         * <p>The number of days for which data backups are retained.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder backupRetentionPeriod(Integer backupRetentionPeriod) {
            this.backupRetentionPeriod = backupRetentionPeriod;
            return this;
        }

        /**
         * <p>Indicates whether backup within seconds is enabled for <strong>MySQL</strong> and <strong>PostgreSQL</strong> instances. Valid values:</p>
         * <ul>
         * <li><strong>Flash</strong>: enabled</li>
         * <li><strong>Standard</strong>: disabled</li>
         * </ul>
         * <blockquote>
         * <p>This parameter takes effect only when the <strong>BackupPolicyMode</strong> parameter is set to <strong>DataBackupPolicy</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * <p>The backup compression method. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: no compression</li>
         * <li><strong>1</strong>: zlib compression</li>
         * <li><strong>2</strong>: parallel zlib compression</li>
         * <li><strong>4</strong>: quicklz compression with database and table restoration enabled</li>
         * <li><strong>8</strong>: quicklz compression without database and table restoration supported</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder compressType(String compressType) {
            this.compressType = compressType;
            return this;
        }

        /**
         * <p>Indicates whether the public download URL for backups is disabled. Valid values:</p>
         * <ul>
         * <li><p>True: yes</p>
         * </li>
         * <li><p>False: no</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder disablePublicAccess(Boolean disablePublicAccess) {
            this.disablePublicAccess = disablePublicAccess;
            return this;
        }

        /**
         * <p>Indicates whether log backup is enabled. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: enabled</li>
         * <li><strong>0</strong>: disabled</li>
         * </ul>
         * <p><strong>For an SQL Server instance:</strong></p>
         * <ul>
         * <li><strong>1</strong> is returned only when instance log backup frequency is <strong>every 5 minutes</strong>.</li>
         * <li><strong>0</strong> is returned when instance log backup frequency is <strong>every 30 minutes</strong> or <strong>the same as the data backup frequency</strong>. <strong>Refer to the BackupInterval value for accurate information</strong>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder enableBackupLog(String enableBackupLog) {
            this.enableBackupLog = enableBackupLog;
            return this;
        }

        /**
         * <p>Indicates whether immutable backup is enabled. This parameter takes effect only when Engine is set to PostgreSQL.</p>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder enableImmutableBackup(Boolean enableImmutableBackup) {
            this.enableImmutableBackup = enableImmutableBackup;
            return this;
        }

        /**
         * <p>Indicates whether incremental backup is enabled for an <strong>SQL Server</strong> instance. Valid values:</p>
         * <ul>
         * <li><strong>True</strong>: yes</li>
         * <li><strong>False</strong>: no</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder enableIncrementDataBackup(Boolean enableIncrementDataBackup) {
            this.enableIncrementDataBackup = enableIncrementDataBackup;
            return this;
        }

        /**
         * <p>Indicates whether point-in-time recovery (PITR) is enabled for a <strong>MySQL</strong> instance. PITR is an upgraded version of log backup. Valid values:</p>
         * <ul>
         * <li><strong>True</strong>: yes</li>
         * <li><strong>False</strong>: no</li>
         * </ul>
         * <blockquote>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/2666046.html">Configure a point-in-time recovery policy</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder enablePitrProtection(Boolean enablePitrProtection) {
            this.enablePitrProtection = enablePitrProtection;
            return this;
        }

        /**
         * <p>The retention period for high-frequency backups. This parameter takes effect only when the Engine is MySQL and the sparse retention policy is enabled for a MySQL instance with cloud disks.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder highFrequencyBackupRetentionPeriod(Integer highFrequencyBackupRetentionPeriod) {
            this.highFrequencyBackupRetentionPeriod = highFrequencyBackupRetentionPeriod;
            return this;
        }

        /**
         * <p>Indicates whether binary logs are forcibly deleted when the storage usage of a <strong>MySQL</strong> instance exceeds 80% or the remaining storage is less than 5 GB. Valid values:</p>
         * <ul>
         * <li><strong>Disable</strong>: do not delete</li>
         * <li><strong>Enable</strong>: delete</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enable</p>
         */
        public Builder highSpaceUsageProtection(String highSpaceUsageProtection) {
            this.highSpaceUsageProtection = highSpaceUsageProtection;
            return this;
        }

        /**
         * <p>The interval for high-frequency incremental backups. Unit: minutes. Valid values: 60, 120, 240, 360, and 720.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder incBackupInterval(Integer incBackupInterval) {
            this.incBackupInterval = incBackupInterval;
            return this;
        }

        /**
         * <p>The retention period for incremental backups. This parameter takes effect only when the Engine is MySQL and the sparse retention policy is enabled for a MySQL instance with local disks.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder incrementBackupRetentionPeriod(Integer incrementBackupRetentionPeriod) {
            this.incrementBackupRetentionPeriod = incrementBackupRetentionPeriod;
            return this;
        }

        /**
         * <p>The number of hours for which local log backups are retained for a <strong>MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder localLogRetentionHours(Integer localLogRetentionHours) {
            this.localLogRetentionHours = localLogRetentionHours;
            return this;
        }

        /**
         * <p>The maximum storage usage of local binary logs for a <strong>MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder localLogRetentionSpace(String localLogRetentionSpace) {
            this.localLogRetentionSpace = localLogRetentionSpace;
            return this;
        }

        /**
         * <p>The log backup frequency for an <strong>SQL Server</strong> instance. Valid values:</p>
         * <ul>
         * <li><strong>LogInterval</strong>: every 30 minutes</li>
         * <li>Default: the same as the data backup cycle specified by <strong>PreferredBackupPeriod</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>LogInterval</p>
         */
        public Builder logBackupFrequency(String logBackupFrequency) {
            this.logBackupFrequency = logBackupFrequency;
            return this;
        }

        /**
         * <p>The number of local binary logs retained for a <strong>MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder logBackupLocalRetentionNumber(Integer logBackupLocalRetentionNumber) {
            this.logBackupLocalRetentionNumber = logBackupLocalRetentionNumber;
            return this;
        }

        /**
         * <p>The number of days for which log backups are retained.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder logBackupRetentionPeriod(Integer logBackupRetentionPeriod) {
            this.logBackupRetentionPeriod = logBackupRetentionPeriod;
            return this;
        }

        /**
         * <p>The number of days for which point-in-time recovery is available for a <strong>MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder pitrRetentionPeriod(Integer pitrRetentionPeriod) {
            this.pitrRetentionPeriod = pitrRetentionPeriod;
            return this;
        }

        /**
         * <p>The data backup cycle. Separate multiple values with commas (,). Valid values:</p>
         * <ul>
         * <li><strong>Monday</strong>: Monday</li>
         * <li><strong>Tuesday</strong>: Tuesday</li>
         * <li><strong>Wednesday</strong>: Wednesday</li>
         * <li><strong>Thursday</strong>: Thursday</li>
         * <li><strong>Friday</strong>: Friday</li>
         * <li><strong>Saturday</strong>: Saturday</li>
         * <li><strong>Sunday</strong>: Sunday</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Monday,Wednesday,Friday,Sunday</p>
         */
        public Builder preferredBackupPeriod(String preferredBackupPeriod) {
            this.preferredBackupPeriod = preferredBackupPeriod;
            return this;
        }

        /**
         * <p>The data backup time. Format: <i>HH:mm</i>Z-<i>HH:mm</i>Z (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>15:00Z-16:00Z</p>
         */
        public Builder preferredBackupTime(String preferredBackupTime) {
            this.preferredBackupTime = preferredBackupTime;
            return this;
        }

        /**
         * <p>The next backup time. Format: <i>yyyy-MM-dd</i>T<i>HH:mm</i>Z (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2018-01-19T15:15Z</p>
         */
        public Builder preferredNextBackupTime(String preferredNextBackupTime) {
            this.preferredNextBackupTime = preferredNextBackupTime;
            return this;
        }

        /**
         * <p>The data retention policy for archived backups of a deleted <strong>MySQL</strong> instance. Valid values:</p>
         * <ul>
         * <li><strong>None</strong>: do not retain</li>
         * <li><strong>Lastest</strong>: retain the last one</li>
         * <li><strong>All</strong>: retain all</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder releasedKeepPolicy(String releasedKeepPolicy) {
            this.releasedKeepPolicy = releasedKeepPolicy;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>B87E2AB3-B7C9-4394-9160-7F639F732031</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the secondary instance backup option can be modified for an <strong>SQL Server</strong> instance. Valid values:</p>
         * <ul>
         * <li><strong>True</strong>: yes</li>
         * <li><strong>False</strong>: no</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder supportModifyBackupPriority(Boolean supportModifyBackupPriority) {
            this.supportModifyBackupPriority = supportModifyBackupPriority;
            return this;
        }

        /**
         * <p>The reserved parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder supportReleasedKeep(Integer supportReleasedKeep) {
            this.supportReleasedKeep = supportReleasedKeep;
            return this;
        }

        /**
         * <p>Indicates whether snapshot backup is supported for an <strong>SQL Server</strong> instance. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: yes</li>
         * <li><strong>0</strong>: no</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder supportVolumeShadowCopy(Integer supportVolumeShadowCopy) {
            this.supportVolumeShadowCopy = supportVolumeShadowCopy;
            return this;
        }

        /**
         * <p>Indicates whether the <a href="https://help.aliyun.com/document_detail/95717.html">5-minute log backup feature</a> is supported for an <strong>SQL Server</strong> instance. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: not supported</li>
         * <li><strong>1</strong>: supported</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder supportsHighFrequencyBackup(Long supportsHighFrequencyBackup) {
            this.supportsHighFrequencyBackup = supportsHighFrequencyBackup;
            return this;
        }

        public DescribeBackupPolicyResponseBody build() {
            return new DescribeBackupPolicyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeBackupPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBackupPolicyResponseBody</p>
     */
    public static class AdvancedDataPolicy extends TeaModel {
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

        private AdvancedDataPolicy(Builder builder) {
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

        public static AdvancedDataPolicy create() {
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

            private Builder(AdvancedDataPolicy model) {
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
             * ActionType.
             */
            public Builder actionType(String actionType) {
                this.actionType = actionType;
                return this;
            }

            /**
             * BakType.
             */
            public Builder bakType(String bakType) {
                this.bakType = bakType;
                return this;
            }

            /**
             * DestRegion.
             */
            public Builder destRegion(String destRegion) {
                this.destRegion = destRegion;
                return this;
            }

            /**
             * DestType.
             */
            public Builder destType(String destType) {
                this.destType = destType;
                return this;
            }

            /**
             * FilterKey.
             */
            public Builder filterKey(String filterKey) {
                this.filterKey = filterKey;
                return this;
            }

            /**
             * FilterType.
             */
            public Builder filterType(String filterType) {
                this.filterType = filterType;
                return this;
            }

            /**
             * FilterValue.
             */
            public Builder filterValue(String filterValue) {
                this.filterValue = filterValue;
                return this;
            }

            /**
             * OnlyPreserveOneEachDay.
             */
            public Builder onlyPreserveOneEachDay(Boolean onlyPreserveOneEachDay) {
                this.onlyPreserveOneEachDay = onlyPreserveOneEachDay;
                return this;
            }

            /**
             * OnlyPreserveOneEachHour.
             */
            public Builder onlyPreserveOneEachHour(Boolean onlyPreserveOneEachHour) {
                this.onlyPreserveOneEachHour = onlyPreserveOneEachHour;
                return this;
            }

            /**
             * RetentionType.
             */
            public Builder retentionType(String retentionType) {
                this.retentionType = retentionType;
                return this;
            }

            /**
             * RetentionValue.
             */
            public Builder retentionValue(Integer retentionValue) {
                this.retentionValue = retentionValue;
                return this;
            }

            /**
             * SrcRegion.
             */
            public Builder srcRegion(String srcRegion) {
                this.srcRegion = srcRegion;
                return this;
            }

            /**
             * SrcType.
             */
            public Builder srcType(String srcType) {
                this.srcType = srcType;
                return this;
            }

            /**
             * StrategyId.
             */
            public Builder strategyId(String strategyId) {
                this.strategyId = strategyId;
                return this;
            }

            public AdvancedDataPolicy build() {
                return new AdvancedDataPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeBackupPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBackupPolicyResponseBody</p>
     */
    public static class AdvancedDataPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdvancedDataPolicy")
        private java.util.List<AdvancedDataPolicy> advancedDataPolicy;

        private AdvancedDataPolicies(Builder builder) {
            this.advancedDataPolicy = builder.advancedDataPolicy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdvancedDataPolicies create() {
            return builder().build();
        }

        /**
         * @return advancedDataPolicy
         */
        public java.util.List<AdvancedDataPolicy> getAdvancedDataPolicy() {
            return this.advancedDataPolicy;
        }

        public static final class Builder {
            private java.util.List<AdvancedDataPolicy> advancedDataPolicy; 

            private Builder() {
            } 

            private Builder(AdvancedDataPolicies model) {
                this.advancedDataPolicy = model.advancedDataPolicy;
            } 

            /**
             * AdvancedDataPolicy.
             */
            public Builder advancedDataPolicy(java.util.List<AdvancedDataPolicy> advancedDataPolicy) {
                this.advancedDataPolicy = advancedDataPolicy;
                return this;
            }

            public AdvancedDataPolicies build() {
                return new AdvancedDataPolicies(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeBackupPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBackupPolicyResponseBody</p>
     */
    public static class AdvancedLogPolicy extends TeaModel {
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

        private AdvancedLogPolicy(Builder builder) {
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

        public static AdvancedLogPolicy create() {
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

            private Builder(AdvancedLogPolicy model) {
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
             * ActionType.
             */
            public Builder actionType(String actionType) {
                this.actionType = actionType;
                return this;
            }

            /**
             * DestRegion.
             */
            public Builder destRegion(String destRegion) {
                this.destRegion = destRegion;
                return this;
            }

            /**
             * DestType.
             */
            public Builder destType(String destType) {
                this.destType = destType;
                return this;
            }

            /**
             * EnableLogBackup.
             */
            public Builder enableLogBackup(Integer enableLogBackup) {
                this.enableLogBackup = enableLogBackup;
                return this;
            }

            /**
             * FilterKey.
             */
            public Builder filterKey(String filterKey) {
                this.filterKey = filterKey;
                return this;
            }

            /**
             * FilterValue.
             */
            public Builder filterValue(String filterValue) {
                this.filterValue = filterValue;
                return this;
            }

            /**
             * LogRetentionType.
             */
            public Builder logRetentionType(String logRetentionType) {
                this.logRetentionType = logRetentionType;
                return this;
            }

            /**
             * LogRetentionValue.
             */
            public Builder logRetentionValue(Integer logRetentionValue) {
                this.logRetentionValue = logRetentionValue;
                return this;
            }

            /**
             * SrcRegion.
             */
            public Builder srcRegion(String srcRegion) {
                this.srcRegion = srcRegion;
                return this;
            }

            /**
             * SrcType.
             */
            public Builder srcType(String srcType) {
                this.srcType = srcType;
                return this;
            }

            /**
             * StrategyId.
             */
            public Builder strategyId(String strategyId) {
                this.strategyId = strategyId;
                return this;
            }

            public AdvancedLogPolicy build() {
                return new AdvancedLogPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeBackupPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBackupPolicyResponseBody</p>
     */
    public static class AdvancedLogPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdvancedLogPolicy")
        private java.util.List<AdvancedLogPolicy> advancedLogPolicy;

        private AdvancedLogPolicies(Builder builder) {
            this.advancedLogPolicy = builder.advancedLogPolicy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdvancedLogPolicies create() {
            return builder().build();
        }

        /**
         * @return advancedLogPolicy
         */
        public java.util.List<AdvancedLogPolicy> getAdvancedLogPolicy() {
            return this.advancedLogPolicy;
        }

        public static final class Builder {
            private java.util.List<AdvancedLogPolicy> advancedLogPolicy; 

            private Builder() {
            } 

            private Builder(AdvancedLogPolicies model) {
                this.advancedLogPolicy = model.advancedLogPolicy;
            } 

            /**
             * AdvancedLogPolicy.
             */
            public Builder advancedLogPolicy(java.util.List<AdvancedLogPolicy> advancedLogPolicy) {
                this.advancedLogPolicy = advancedLogPolicy;
                return this;
            }

            public AdvancedLogPolicies build() {
                return new AdvancedLogPolicies(this);
            } 

        } 

    }
}
