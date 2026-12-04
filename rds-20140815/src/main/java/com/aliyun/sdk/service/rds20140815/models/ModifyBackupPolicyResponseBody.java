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
 * {@link ModifyBackupPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>ModifyBackupPolicyResponseBody</p>
 */
public class ModifyBackupPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CompressType")
    private String compressType;

    @com.aliyun.core.annotation.NameInMap("DBInstanceID")
    private String DBInstanceID;

    @com.aliyun.core.annotation.NameInMap("EnableBackupLog")
    private String enableBackupLog;

    @com.aliyun.core.annotation.NameInMap("EnableIncrementDataBackup")
    private Boolean enableIncrementDataBackup;

    @com.aliyun.core.annotation.NameInMap("EnablePitrProtection")
    private Boolean enablePitrProtection;

    @com.aliyun.core.annotation.NameInMap("HighSpaceUsageProtection")
    private String highSpaceUsageProtection;

    @com.aliyun.core.annotation.NameInMap("IncBackupInterval")
    private Integer incBackupInterval;

    @com.aliyun.core.annotation.NameInMap("LocalLogRetentionHours")
    private Integer localLogRetentionHours;

    @com.aliyun.core.annotation.NameInMap("LocalLogRetentionSpace")
    private String localLogRetentionSpace;

    @com.aliyun.core.annotation.NameInMap("LogBackupLocalRetentionNumber")
    private Integer logBackupLocalRetentionNumber;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ModifyBackupPolicyResponseBody(Builder builder) {
        this.compressType = builder.compressType;
        this.DBInstanceID = builder.DBInstanceID;
        this.enableBackupLog = builder.enableBackupLog;
        this.enableIncrementDataBackup = builder.enableIncrementDataBackup;
        this.enablePitrProtection = builder.enablePitrProtection;
        this.highSpaceUsageProtection = builder.highSpaceUsageProtection;
        this.incBackupInterval = builder.incBackupInterval;
        this.localLogRetentionHours = builder.localLogRetentionHours;
        this.localLogRetentionSpace = builder.localLogRetentionSpace;
        this.logBackupLocalRetentionNumber = builder.logBackupLocalRetentionNumber;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyBackupPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return compressType
     */
    public String getCompressType() {
        return this.compressType;
    }

    /**
     * @return DBInstanceID
     */
    public String getDBInstanceID() {
        return this.DBInstanceID;
    }

    /**
     * @return enableBackupLog
     */
    public String getEnableBackupLog() {
        return this.enableBackupLog;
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
     * @return logBackupLocalRetentionNumber
     */
    public Integer getLogBackupLocalRetentionNumber() {
        return this.logBackupLocalRetentionNumber;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String compressType; 
        private String DBInstanceID; 
        private String enableBackupLog; 
        private Boolean enableIncrementDataBackup; 
        private Boolean enablePitrProtection; 
        private String highSpaceUsageProtection; 
        private Integer incBackupInterval; 
        private Integer localLogRetentionHours; 
        private String localLogRetentionSpace; 
        private Integer logBackupLocalRetentionNumber; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ModifyBackupPolicyResponseBody model) {
            this.compressType = model.compressType;
            this.DBInstanceID = model.DBInstanceID;
            this.enableBackupLog = model.enableBackupLog;
            this.enableIncrementDataBackup = model.enableIncrementDataBackup;
            this.enablePitrProtection = model.enablePitrProtection;
            this.highSpaceUsageProtection = model.highSpaceUsageProtection;
            this.incBackupInterval = model.incBackupInterval;
            this.localLogRetentionHours = model.localLogRetentionHours;
            this.localLogRetentionSpace = model.localLogRetentionSpace;
            this.logBackupLocalRetentionNumber = model.logBackupLocalRetentionNumber;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The backup compression method. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: no compression.</li>
         * <li><strong>1</strong>: zlib compression.</li>
         * <li><strong>2</strong>: parallel zlib compression.</li>
         * <li><strong>4</strong>: QuickLZ compression. Database and table restoration is enabled.</li>
         * <li><strong>8</strong>: QuickLZ compression for ApsaraDB RDS for MySQL 8.0. Database and table restoration is not supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder compressType(String compressType) {
            this.compressType = compressType;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-uf6wjk5****</p>
         */
        public Builder DBInstanceID(String DBInstanceID) {
            this.DBInstanceID = DBInstanceID;
            return this;
        }

        /**
         * <p>Specifies whether instance log backup is enabled. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: enabled.</li>
         * <li><strong>0</strong>: disabled.</li>
         * </ul>
         * <blockquote>
         * <p>Instance log backup is enabled by default and cannot be disabled for ApsaraDB RDS for SQL Server instances.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder enableBackupLog(String enableBackupLog) {
            this.enableBackupLog = enableBackupLog;
            return this;
        }

        /**
         * <p>Indicates whether incremental backup is enabled.</p>
         */
        public Builder enableIncrementDataBackup(Boolean enableIncrementDataBackup) {
            this.enableIncrementDataBackup = enableIncrementDataBackup;
            return this;
        }

        /**
         * <p>Indicates whether point-in-time recovery (PITR) is enabled for the ApsaraDB RDS for MySQL instance.</p>
         */
        public Builder enablePitrProtection(Boolean enablePitrProtection) {
            this.enablePitrProtection = enablePitrProtection;
            return this;
        }

        /**
         * <p>Indicates whether binary log files are unconditionally deleted when the storage usage of the <strong>ApsaraDB RDS for MySQL</strong> instance exceeds 80% or the remaining storage space is less than 5 GB.</p>
         * 
         * <strong>example:</strong>
         * <p>Disable</p>
         */
        public Builder highSpaceUsageProtection(String highSpaceUsageProtection) {
            this.highSpaceUsageProtection = highSpaceUsageProtection;
            return this;
        }

        /**
         * <p>The high-frequency incremental backup interval. Unit: minutes. Valid values: 60, 120, 240, 360, and 720.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder incBackupInterval(Integer incBackupInterval) {
            this.incBackupInterval = incBackupInterval;
            return this;
        }

        /**
         * <p>The number of hours for which instance log backups are retained locally on the <strong>ApsaraDB RDS for MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>18</p>
         */
        public Builder localLogRetentionHours(Integer localLogRetentionHours) {
            this.localLogRetentionHours = localLogRetentionHours;
            return this;
        }

        /**
         * <p>The maximum loop space usage of the binary log on the <strong>ApsaraDB RDS for MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder localLogRetentionSpace(String localLogRetentionSpace) {
            this.localLogRetentionSpace = localLogRetentionSpace;
            return this;
        }

        /**
         * <p>The number of local binary log files retained on the <strong>ApsaraDB RDS for MySQL</strong> instance.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder logBackupLocalRetentionNumber(Integer logBackupLocalRetentionNumber) {
            this.logBackupLocalRetentionNumber = logBackupLocalRetentionNumber;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>DA147739-AEAD-4417-9089-65E9B1D8240D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ModifyBackupPolicyResponseBody build() {
            return new ModifyBackupPolicyResponseBody(this);
        } 

    } 

}
