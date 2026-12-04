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
 * {@link DescribeResourceUsageResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeResourceUsageResponseBody</p>
 */
public class DescribeResourceUsageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ArchiveBackupSize")
    private Long archiveBackupSize;

    @com.aliyun.core.annotation.NameInMap("BackupDataSize")
    private Long backupDataSize;

    @com.aliyun.core.annotation.NameInMap("BackupEcsSnapshotSize")
    private String backupEcsSnapshotSize;

    @com.aliyun.core.annotation.NameInMap("BackupLogSize")
    private Long backupLogSize;

    @com.aliyun.core.annotation.NameInMap("BackupOssDataSize")
    private Long backupOssDataSize;

    @com.aliyun.core.annotation.NameInMap("BackupOssLogSize")
    private Long backupOssLogSize;

    @com.aliyun.core.annotation.NameInMap("BackupSize")
    private Long backupSize;

    @com.aliyun.core.annotation.NameInMap("ColdBackupSize")
    private Long coldBackupSize;

    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    private String DBInstanceId;

    @com.aliyun.core.annotation.NameInMap("DataSize")
    private Long dataSize;

    @com.aliyun.core.annotation.NameInMap("DiskUsed")
    private Long diskUsed;

    @com.aliyun.core.annotation.NameInMap("Engine")
    private String engine;

    @com.aliyun.core.annotation.NameInMap("LogSize")
    private Long logSize;

    @com.aliyun.core.annotation.NameInMap("PaidBackupSize")
    private Long paidBackupSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SQLSize")
    private Long SQLSize;

    private DescribeResourceUsageResponseBody(Builder builder) {
        this.archiveBackupSize = builder.archiveBackupSize;
        this.backupDataSize = builder.backupDataSize;
        this.backupEcsSnapshotSize = builder.backupEcsSnapshotSize;
        this.backupLogSize = builder.backupLogSize;
        this.backupOssDataSize = builder.backupOssDataSize;
        this.backupOssLogSize = builder.backupOssLogSize;
        this.backupSize = builder.backupSize;
        this.coldBackupSize = builder.coldBackupSize;
        this.DBInstanceId = builder.DBInstanceId;
        this.dataSize = builder.dataSize;
        this.diskUsed = builder.diskUsed;
        this.engine = builder.engine;
        this.logSize = builder.logSize;
        this.paidBackupSize = builder.paidBackupSize;
        this.requestId = builder.requestId;
        this.SQLSize = builder.SQLSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeResourceUsageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return archiveBackupSize
     */
    public Long getArchiveBackupSize() {
        return this.archiveBackupSize;
    }

    /**
     * @return backupDataSize
     */
    public Long getBackupDataSize() {
        return this.backupDataSize;
    }

    /**
     * @return backupEcsSnapshotSize
     */
    public String getBackupEcsSnapshotSize() {
        return this.backupEcsSnapshotSize;
    }

    /**
     * @return backupLogSize
     */
    public Long getBackupLogSize() {
        return this.backupLogSize;
    }

    /**
     * @return backupOssDataSize
     */
    public Long getBackupOssDataSize() {
        return this.backupOssDataSize;
    }

    /**
     * @return backupOssLogSize
     */
    public Long getBackupOssLogSize() {
        return this.backupOssLogSize;
    }

    /**
     * @return backupSize
     */
    public Long getBackupSize() {
        return this.backupSize;
    }

    /**
     * @return coldBackupSize
     */
    public Long getColdBackupSize() {
        return this.coldBackupSize;
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return dataSize
     */
    public Long getDataSize() {
        return this.dataSize;
    }

    /**
     * @return diskUsed
     */
    public Long getDiskUsed() {
        return this.diskUsed;
    }

    /**
     * @return engine
     */
    public String getEngine() {
        return this.engine;
    }

    /**
     * @return logSize
     */
    public Long getLogSize() {
        return this.logSize;
    }

    /**
     * @return paidBackupSize
     */
    public Long getPaidBackupSize() {
        return this.paidBackupSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return SQLSize
     */
    public Long getSQLSize() {
        return this.SQLSize;
    }

    public static final class Builder {
        private Long archiveBackupSize; 
        private Long backupDataSize; 
        private String backupEcsSnapshotSize; 
        private Long backupLogSize; 
        private Long backupOssDataSize; 
        private Long backupOssLogSize; 
        private Long backupSize; 
        private Long coldBackupSize; 
        private String DBInstanceId; 
        private Long dataSize; 
        private Long diskUsed; 
        private String engine; 
        private Long logSize; 
        private Long paidBackupSize; 
        private String requestId; 
        private Long SQLSize; 

        private Builder() {
        } 

        private Builder(DescribeResourceUsageResponseBody model) {
            this.archiveBackupSize = model.archiveBackupSize;
            this.backupDataSize = model.backupDataSize;
            this.backupEcsSnapshotSize = model.backupEcsSnapshotSize;
            this.backupLogSize = model.backupLogSize;
            this.backupOssDataSize = model.backupOssDataSize;
            this.backupOssLogSize = model.backupOssLogSize;
            this.backupSize = model.backupSize;
            this.coldBackupSize = model.coldBackupSize;
            this.DBInstanceId = model.DBInstanceId;
            this.dataSize = model.dataSize;
            this.diskUsed = model.diskUsed;
            this.engine = model.engine;
            this.logSize = model.logSize;
            this.paidBackupSize = model.paidBackupSize;
            this.requestId = model.requestId;
            this.SQLSize = model.SQLSize;
        } 

        /**
         * <p>The storage space occupied by archived backups. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder archiveBackupSize(Long archiveBackupSize) {
            this.archiveBackupSize = archiveBackupSize;
            return this;
        }

        /**
         * <p>The total storage space occupied by data backups, excluding archived backups. Unit: bytes.</p>
         * <blockquote>
         * <p>For <strong>SQL Server</strong> instances, this parameter indicates the total size of physical backups and snapshot backups.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>94324736</p>
         */
        public Builder backupDataSize(Long backupDataSize) {
            this.backupDataSize = backupDataSize;
            return this;
        }

        /**
         * <p>The storage space occupied by snapshot backups for <strong>SQL Server</strong> instances. Unit: bytes. A value of 0 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder backupEcsSnapshotSize(String backupEcsSnapshotSize) {
            this.backupEcsSnapshotSize = backupEcsSnapshotSize;
            return this;
        }

        /**
         * <p>The total storage space occupied by log backups, excluding archived backups. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>45145563</p>
         */
        public Builder backupLogSize(Long backupLogSize) {
            this.backupLogSize = backupLogSize;
            return this;
        }

        /**
         * <p>The size of data files in backup sets stored in OSS. Unit: bytes. A value of 0 indicates that no data is available.</p>
         * <blockquote>
         * <p>For <strong>SQL Server</strong> instances, this parameter indicates the storage space occupied by physical backups.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>8821760</p>
         */
        public Builder backupOssDataSize(Long backupOssDataSize) {
            this.backupOssDataSize = backupOssDataSize;
            return this;
        }

        /**
         * <p>The size of log files in backup sets stored in OSS. Unit: bytes. A value of 0 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>44180999</p>
         */
        public Builder backupOssLogSize(Long backupOssLogSize) {
            this.backupOssLogSize = backupOssLogSize;
            return this;
        }

        /**
         * <p>The storage space occupied by backups, including data backups and log backups. Unit: bytes. A value of -1 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>53002759</p>
         */
        public Builder backupSize(Long backupSize) {
            this.backupSize = backupSize;
            return this;
        }

        /**
         * <p>The storage space occupied by cold backups. Unit: bytes. A value of -1 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>2337275904</p>
         */
        public Builder coldBackupSize(Long coldBackupSize) {
            this.coldBackupSize = coldBackupSize;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-uf6wjk5******</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The storage space occupied by data files. Unit: bytes. A value of -1 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>1292094741</p>
         */
        public Builder dataSize(Long dataSize) {
            this.dataSize = dataSize;
            return this;
        }

        /**
         * <p>The used storage space, which is the sum of DataSize and LogSize. Unit: bytes. A value of -1 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>2337275904</p>
         */
        public Builder diskUsed(Long diskUsed) {
            this.diskUsed = diskUsed;
            return this;
        }

        /**
         * <p>The database engine type.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        /**
         * <p>The storage space occupied by logs. Unit: bytes. A value of -1 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>1045181163</p>
         */
        public Builder logSize(Long logSize) {
            this.logSize = logSize;
            return this;
        }

        /**
         * <p>The storage space occupied by backups that are billed after the free quota is deducted. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder paidBackupSize(Long paidBackupSize) {
            this.paidBackupSize = paidBackupSize;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>F937E173-559C-4498-8D90-38D32342B9E4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The storage space occupied by SQL data. Unit: bytes. A value of -1 indicates that no data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>315052751</p>
         */
        public Builder SQLSize(Long SQLSize) {
            this.SQLSize = SQLSize;
            return this;
        }

        public DescribeResourceUsageResponseBody build() {
            return new DescribeResourceUsageResponseBody(this);
        } 

    } 

}
