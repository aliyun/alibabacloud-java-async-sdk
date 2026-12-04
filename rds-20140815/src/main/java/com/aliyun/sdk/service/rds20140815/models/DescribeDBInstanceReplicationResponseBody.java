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
 * {@link DescribeDBInstanceReplicationResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDBInstanceReplicationResponseBody</p>
 */
public class DescribeDBInstanceReplicationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExternalReplication")
    private String externalReplication;

    @com.aliyun.core.annotation.NameInMap("GtidExecuted")
    private String gtidExecuted;

    @com.aliyun.core.annotation.NameInMap("ImportStatus")
    private String importStatus;

    @com.aliyun.core.annotation.NameInMap("ReplicationDelay")
    private String replicationDelay;

    @com.aliyun.core.annotation.NameInMap("ReplicationErrorMessage")
    private String replicationErrorMessage;

    @com.aliyun.core.annotation.NameInMap("ReplicationIp")
    private String replicationIp;

    @com.aliyun.core.annotation.NameInMap("ReplicationPort")
    private String replicationPort;

    @com.aliyun.core.annotation.NameInMap("ReplicationSource")
    private String replicationSource;

    @com.aliyun.core.annotation.NameInMap("ReplicationState")
    private String replicationState;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SlaveStatusList")
    private java.util.List<SlaveStatusList> slaveStatusList;

    private DescribeDBInstanceReplicationResponseBody(Builder builder) {
        this.externalReplication = builder.externalReplication;
        this.gtidExecuted = builder.gtidExecuted;
        this.importStatus = builder.importStatus;
        this.replicationDelay = builder.replicationDelay;
        this.replicationErrorMessage = builder.replicationErrorMessage;
        this.replicationIp = builder.replicationIp;
        this.replicationPort = builder.replicationPort;
        this.replicationSource = builder.replicationSource;
        this.replicationState = builder.replicationState;
        this.requestId = builder.requestId;
        this.slaveStatusList = builder.slaveStatusList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDBInstanceReplicationResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return externalReplication
     */
    public String getExternalReplication() {
        return this.externalReplication;
    }

    /**
     * @return gtidExecuted
     */
    public String getGtidExecuted() {
        return this.gtidExecuted;
    }

    /**
     * @return importStatus
     */
    public String getImportStatus() {
        return this.importStatus;
    }

    /**
     * @return replicationDelay
     */
    public String getReplicationDelay() {
        return this.replicationDelay;
    }

    /**
     * @return replicationErrorMessage
     */
    public String getReplicationErrorMessage() {
        return this.replicationErrorMessage;
    }

    /**
     * @return replicationIp
     */
    public String getReplicationIp() {
        return this.replicationIp;
    }

    /**
     * @return replicationPort
     */
    public String getReplicationPort() {
        return this.replicationPort;
    }

    /**
     * @return replicationSource
     */
    public String getReplicationSource() {
        return this.replicationSource;
    }

    /**
     * @return replicationState
     */
    public String getReplicationState() {
        return this.replicationState;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return slaveStatusList
     */
    public java.util.List<SlaveStatusList> getSlaveStatusList() {
        return this.slaveStatusList;
    }

    public static final class Builder {
        private String externalReplication; 
        private String gtidExecuted; 
        private String importStatus; 
        private String replicationDelay; 
        private String replicationErrorMessage; 
        private String replicationIp; 
        private String replicationPort; 
        private String replicationSource; 
        private String replicationState; 
        private String requestId; 
        private java.util.List<SlaveStatusList> slaveStatusList; 

        private Builder() {
        } 

        private Builder(DescribeDBInstanceReplicationResponseBody model) {
            this.externalReplication = model.externalReplication;
            this.gtidExecuted = model.gtidExecuted;
            this.importStatus = model.importStatus;
            this.replicationDelay = model.replicationDelay;
            this.replicationErrorMessage = model.replicationErrorMessage;
            this.replicationIp = model.replicationIp;
            this.replicationPort = model.replicationPort;
            this.replicationSource = model.replicationSource;
            this.replicationState = model.replicationState;
            this.requestId = model.requestId;
            this.slaveStatusList = model.slaveStatusList;
        } 

        /**
         * <p>Indicates whether the native replication mode is enabled. Valid values:</p>
         * <ul>
         * <li><strong>ON</strong>: Enabled.</li>
         * <li><strong>OFF</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        public Builder externalReplication(String externalReplication) {
            this.externalReplication = externalReplication;
            return this;
        }

        /**
         * <p>The executed global transaction identifier (GTID).</p>
         * 
         * <strong>example:</strong>
         * <p>bd2a34b9-8b8d-11ef-8917-00163e1298b9:1-20567</p>
         */
        public Builder gtidExecuted(String gtidExecuted) {
            this.gtidExecuted = gtidExecuted;
            return this;
        }

        /**
         * <p>The import status, which indicates whether the full data is successfully imported.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        public Builder importStatus(String importStatus) {
            this.importStatus = importStatus;
            return this;
        }

        /**
         * <p>The current replication delay, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder replicationDelay(String replicationDelay) {
            this.replicationDelay = replicationDelay;
            return this;
        }

        /**
         * <p>The replication error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Got fatal error 1236 from master when reading data from binary log...</p>
         */
        public Builder replicationErrorMessage(String replicationErrorMessage) {
            this.replicationErrorMessage = replicationErrorMessage;
            return this;
        }

        /**
         * <p>The IP address of the replication endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.10.x</p>
         */
        public Builder replicationIp(String replicationIp) {
            this.replicationIp = replicationIp;
            return this;
        }

        /**
         * <p>The port of the replication endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        public Builder replicationPort(String replicationPort) {
            this.replicationPort = replicationPort;
            return this;
        }

        /**
         * <p>The replication source for native replication.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.XX.XX</p>
         */
        public Builder replicationSource(String replicationSource) {
            this.replicationSource = replicationSource;
            return this;
        }

        /**
         * <p>The current replication state. Valid values:</p>
         * <ul>
         * <li><strong>Running</strong>: Running.</li>
         * <li><strong>Connecting</strong>: Connecting.</li>
         * <li><strong>Stopped</strong>: Stopped.</li>
         * <li><strong>Error</strong>: Error.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Stopped</p>
         */
        public Builder replicationState(String replicationState) {
            this.replicationState = replicationState;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>847BA085-B377-4BFA-8267-F82345ECE1D2</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The replication status information returned by the SHOW SLAVE STATUS statement for the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;SlaveIoRunning&quot;: &quot;Yes&quot;, &quot;SlaveSqlRunning&quot;: &quot;Yes&quot;, &quot;SecondsBehindMaster&quot;: 0, &quot;SlaveIoState&quot;: &quot;Waiting for master to send event&quot;, &quot;SlaveSqlRunningState&quot;: &quot;Slave has read all relay log; waiting for more updates&quot;, &quot;ExecutedGtidSet&quot;: &quot;bd2a34b9-8b8d-11ef-8917-00163e1298b9:1-20567&quot;, &quot;MasterHost&quot;: &quot;192.168.10.100&quot;, &quot;MasterUser&quot;: &quot;repl_user&quot;, &quot;MasterUuid&quot;: &quot;bd2a34b9-8b8d-11ef-8917-00163e1298b9&quot;, &quot;LastErrno&quot;: 0, &quot;LastSqlErrno&quot;: 0, &quot;LastIoErrno&quot;: 0, &quot;LastSqlError&quot;: &quot;&quot;, &quot;LastIoError&quot;: &quot;&quot;, &quot;ChannelName&quot;: &quot;my_test_channel&quot;, &quot;ReplicateDoDb&quot;: &quot;test_db,test_db_1&quot;, &quot;ReplicateIgnoreDb&quot;: &quot;information_schema,performance_schema&quot;, &quot;ReplicateDoTable&quot;: &quot;test_table,test_table_1&quot;, &quot;ReplicateIgnoreTable&quot;: &quot;temp_table,temp_table_1&quot;, &quot;ReplicateWildDoTable&quot;: &quot;test_table.%&quot;, &quot;ReplicateWildIgnoreTable&quot;: &quot;temp_table.%&quot;}]</p>
         */
        public Builder slaveStatusList(java.util.List<SlaveStatusList> slaveStatusList) {
            this.slaveStatusList = slaveStatusList;
            return this;
        }

        public DescribeDBInstanceReplicationResponseBody build() {
            return new DescribeDBInstanceReplicationResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDBInstanceReplicationResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDBInstanceReplicationResponseBody</p>
     */
    public static class SlaveStatusList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChannelName")
        private String channelName;

        @com.aliyun.core.annotation.NameInMap("ExecutedGtidSet")
        private String executedGtidSet;

        @com.aliyun.core.annotation.NameInMap("LastErrno")
        private Integer lastErrno;

        @com.aliyun.core.annotation.NameInMap("LastIoErrno")
        private Integer lastIoErrno;

        @com.aliyun.core.annotation.NameInMap("LastIoError")
        private String lastIoError;

        @com.aliyun.core.annotation.NameInMap("LastSqlErrno")
        private Integer lastSqlErrno;

        @com.aliyun.core.annotation.NameInMap("LastSqlError")
        private String lastSqlError;

        @com.aliyun.core.annotation.NameInMap("MasterHost")
        private String masterHost;

        @com.aliyun.core.annotation.NameInMap("MasterUser")
        private String masterUser;

        @com.aliyun.core.annotation.NameInMap("MasterUuid")
        private String masterUuid;

        @com.aliyun.core.annotation.NameInMap("ReplicateDoDb")
        private String replicateDoDb;

        @com.aliyun.core.annotation.NameInMap("ReplicateDoTable")
        private String replicateDoTable;

        @com.aliyun.core.annotation.NameInMap("ReplicateIgnoreDb")
        private String replicateIgnoreDb;

        @com.aliyun.core.annotation.NameInMap("ReplicateIgnoreTable")
        private String replicateIgnoreTable;

        @com.aliyun.core.annotation.NameInMap("ReplicateWildDoTable")
        private String replicateWildDoTable;

        @com.aliyun.core.annotation.NameInMap("ReplicateWildIgnoreTable")
        private String replicateWildIgnoreTable;

        @com.aliyun.core.annotation.NameInMap("SecondsBehindMaster")
        private Integer secondsBehindMaster;

        @com.aliyun.core.annotation.NameInMap("SlaveIoRunning")
        private String slaveIoRunning;

        @com.aliyun.core.annotation.NameInMap("SlaveIoState")
        private String slaveIoState;

        @com.aliyun.core.annotation.NameInMap("SlaveSqlRunning")
        private String slaveSqlRunning;

        @com.aliyun.core.annotation.NameInMap("SlaveSqlRunningState")
        private String slaveSqlRunningState;

        private SlaveStatusList(Builder builder) {
            this.channelName = builder.channelName;
            this.executedGtidSet = builder.executedGtidSet;
            this.lastErrno = builder.lastErrno;
            this.lastIoErrno = builder.lastIoErrno;
            this.lastIoError = builder.lastIoError;
            this.lastSqlErrno = builder.lastSqlErrno;
            this.lastSqlError = builder.lastSqlError;
            this.masterHost = builder.masterHost;
            this.masterUser = builder.masterUser;
            this.masterUuid = builder.masterUuid;
            this.replicateDoDb = builder.replicateDoDb;
            this.replicateDoTable = builder.replicateDoTable;
            this.replicateIgnoreDb = builder.replicateIgnoreDb;
            this.replicateIgnoreTable = builder.replicateIgnoreTable;
            this.replicateWildDoTable = builder.replicateWildDoTable;
            this.replicateWildIgnoreTable = builder.replicateWildIgnoreTable;
            this.secondsBehindMaster = builder.secondsBehindMaster;
            this.slaveIoRunning = builder.slaveIoRunning;
            this.slaveIoState = builder.slaveIoState;
            this.slaveSqlRunning = builder.slaveSqlRunning;
            this.slaveSqlRunningState = builder.slaveSqlRunningState;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SlaveStatusList create() {
            return builder().build();
        }

        /**
         * @return channelName
         */
        public String getChannelName() {
            return this.channelName;
        }

        /**
         * @return executedGtidSet
         */
        public String getExecutedGtidSet() {
            return this.executedGtidSet;
        }

        /**
         * @return lastErrno
         */
        public Integer getLastErrno() {
            return this.lastErrno;
        }

        /**
         * @return lastIoErrno
         */
        public Integer getLastIoErrno() {
            return this.lastIoErrno;
        }

        /**
         * @return lastIoError
         */
        public String getLastIoError() {
            return this.lastIoError;
        }

        /**
         * @return lastSqlErrno
         */
        public Integer getLastSqlErrno() {
            return this.lastSqlErrno;
        }

        /**
         * @return lastSqlError
         */
        public String getLastSqlError() {
            return this.lastSqlError;
        }

        /**
         * @return masterHost
         */
        public String getMasterHost() {
            return this.masterHost;
        }

        /**
         * @return masterUser
         */
        public String getMasterUser() {
            return this.masterUser;
        }

        /**
         * @return masterUuid
         */
        public String getMasterUuid() {
            return this.masterUuid;
        }

        /**
         * @return replicateDoDb
         */
        public String getReplicateDoDb() {
            return this.replicateDoDb;
        }

        /**
         * @return replicateDoTable
         */
        public String getReplicateDoTable() {
            return this.replicateDoTable;
        }

        /**
         * @return replicateIgnoreDb
         */
        public String getReplicateIgnoreDb() {
            return this.replicateIgnoreDb;
        }

        /**
         * @return replicateIgnoreTable
         */
        public String getReplicateIgnoreTable() {
            return this.replicateIgnoreTable;
        }

        /**
         * @return replicateWildDoTable
         */
        public String getReplicateWildDoTable() {
            return this.replicateWildDoTable;
        }

        /**
         * @return replicateWildIgnoreTable
         */
        public String getReplicateWildIgnoreTable() {
            return this.replicateWildIgnoreTable;
        }

        /**
         * @return secondsBehindMaster
         */
        public Integer getSecondsBehindMaster() {
            return this.secondsBehindMaster;
        }

        /**
         * @return slaveIoRunning
         */
        public String getSlaveIoRunning() {
            return this.slaveIoRunning;
        }

        /**
         * @return slaveIoState
         */
        public String getSlaveIoState() {
            return this.slaveIoState;
        }

        /**
         * @return slaveSqlRunning
         */
        public String getSlaveSqlRunning() {
            return this.slaveSqlRunning;
        }

        /**
         * @return slaveSqlRunningState
         */
        public String getSlaveSqlRunningState() {
            return this.slaveSqlRunningState;
        }

        public static final class Builder {
            private String channelName; 
            private String executedGtidSet; 
            private Integer lastErrno; 
            private Integer lastIoErrno; 
            private String lastIoError; 
            private Integer lastSqlErrno; 
            private String lastSqlError; 
            private String masterHost; 
            private String masterUser; 
            private String masterUuid; 
            private String replicateDoDb; 
            private String replicateDoTable; 
            private String replicateIgnoreDb; 
            private String replicateIgnoreTable; 
            private String replicateWildDoTable; 
            private String replicateWildIgnoreTable; 
            private Integer secondsBehindMaster; 
            private String slaveIoRunning; 
            private String slaveIoState; 
            private String slaveSqlRunning; 
            private String slaveSqlRunningState; 

            private Builder() {
            } 

            private Builder(SlaveStatusList model) {
                this.channelName = model.channelName;
                this.executedGtidSet = model.executedGtidSet;
                this.lastErrno = model.lastErrno;
                this.lastIoErrno = model.lastIoErrno;
                this.lastIoError = model.lastIoError;
                this.lastSqlErrno = model.lastSqlErrno;
                this.lastSqlError = model.lastSqlError;
                this.masterHost = model.masterHost;
                this.masterUser = model.masterUser;
                this.masterUuid = model.masterUuid;
                this.replicateDoDb = model.replicateDoDb;
                this.replicateDoTable = model.replicateDoTable;
                this.replicateIgnoreDb = model.replicateIgnoreDb;
                this.replicateIgnoreTable = model.replicateIgnoreTable;
                this.replicateWildDoTable = model.replicateWildDoTable;
                this.replicateWildIgnoreTable = model.replicateWildIgnoreTable;
                this.secondsBehindMaster = model.secondsBehindMaster;
                this.slaveIoRunning = model.slaveIoRunning;
                this.slaveIoState = model.slaveIoState;
                this.slaveSqlRunning = model.slaveSqlRunning;
                this.slaveSqlRunningState = model.slaveSqlRunningState;
            } 

            /**
             * <p>The name of the replication channel.</p>
             * 
             * <strong>example:</strong>
             * <p>my_test_channel</p>
             */
            public Builder channelName(String channelName) {
                this.channelName = channelName;
                return this;
            }

            /**
             * <p>The set of executed GTIDs.</p>
             * 
             * <strong>example:</strong>
             * <p>bd2a34b9-8b8d-11ef-8917-00163e1298b9:1-20567</p>
             */
            public Builder executedGtidSet(String executedGtidSet) {
                this.executedGtidSet = executedGtidSet;
                return this;
            }

            /**
             * <p>The last error code.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lastErrno(Integer lastErrno) {
                this.lastErrno = lastErrno;
                return this;
            }

            /**
             * <p>The last error code of the I/O thread.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lastIoErrno(Integer lastIoErrno) {
                this.lastIoErrno = lastIoErrno;
                return this;
            }

            /**
             * <p>The last error message of the I/O thread.</p>
             * 
             * <strong>example:</strong>
             * <p>error connecting to master &quot;<a href="mailto:user@192.0.2.1">user@192.0.2.1</a>:3306&quot; - retry-time: 60  retries: 5</p>
             */
            public Builder lastIoError(String lastIoError) {
                this.lastIoError = lastIoError;
                return this;
            }

            /**
             * <p>The last error code of the SQL thread.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder lastSqlErrno(Integer lastSqlErrno) {
                this.lastSqlErrno = lastSqlErrno;
                return this;
            }

            /**
             * <p>The last error message of the SQL thread.</p>
             * 
             * <strong>example:</strong>
             * <p>Coordinator stopped because there were error(s) in the worker(s). The most recent failure being: Worker 1 failed executing transaction &quot;00000000-0000-0000-0000-000000000000:1&quot; at source log mysql-bin.000001, end_log_pos 12345. See error log and/or performance_schema.replication_applier_status_by_worker table for more details about this failure or others, if any.</p>
             */
            public Builder lastSqlError(String lastSqlError) {
                this.lastSqlError = lastSqlError;
                return this;
            }

            /**
             * <p>The address of the primary instance.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.10.100</p>
             */
            public Builder masterHost(String masterHost) {
                this.masterHost = masterHost;
                return this;
            }

            /**
             * <p>The account of the primary instance.</p>
             * 
             * <strong>example:</strong>
             * <p>repl_user</p>
             */
            public Builder masterUser(String masterUser) {
                this.masterUser = masterUser;
                return this;
            }

            /**
             * <p>The UUID of the primary instance.</p>
             * 
             * <strong>example:</strong>
             * <p>bd2a34b9-8b8d-11ef-8917-00163e1298b9</p>
             */
            public Builder masterUuid(String masterUuid) {
                this.masterUuid = masterUuid;
                return this;
            }

            /**
             * <p>The databases included in replication.</p>
             * 
             * <strong>example:</strong>
             * <p>test_db,test_db_1</p>
             */
            public Builder replicateDoDb(String replicateDoDb) {
                this.replicateDoDb = replicateDoDb;
                return this;
            }

            /**
             * <p>The tables included in replication.</p>
             * 
             * <strong>example:</strong>
             * <p>test_table,test_table_1</p>
             */
            public Builder replicateDoTable(String replicateDoTable) {
                this.replicateDoTable = replicateDoTable;
                return this;
            }

            /**
             * <p>The databases ignored in replication.</p>
             * 
             * <strong>example:</strong>
             * <p>information_schema,performance_schema</p>
             */
            public Builder replicateIgnoreDb(String replicateIgnoreDb) {
                this.replicateIgnoreDb = replicateIgnoreDb;
                return this;
            }

            /**
             * <p>The tables ignored in replication.</p>
             * 
             * <strong>example:</strong>
             * <p>temp_table,temp_table_1</p>
             */
            public Builder replicateIgnoreTable(String replicateIgnoreTable) {
                this.replicateIgnoreTable = replicateIgnoreTable;
                return this;
            }

            /**
             * <p>The tables included in replication. Wildcards are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>test_table.%</p>
             */
            public Builder replicateWildDoTable(String replicateWildDoTable) {
                this.replicateWildDoTable = replicateWildDoTable;
                return this;
            }

            /**
             * <p>The tables ignored in replication. Wildcards are supported.</p>
             * 
             * <strong>example:</strong>
             * <p>temp_table.%</p>
             */
            public Builder replicateWildIgnoreTable(String replicateWildIgnoreTable) {
                this.replicateWildIgnoreTable = replicateWildIgnoreTable;
                return this;
            }

            /**
             * <p>The data delay, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder secondsBehindMaster(Integer secondsBehindMaster) {
                this.secondsBehindMaster = secondsBehindMaster;
                return this;
            }

            /**
             * <p>The running status of the replication I/O thread.</p>
             * 
             * <strong>example:</strong>
             * <p>Yes</p>
             */
            public Builder slaveIoRunning(String slaveIoRunning) {
                this.slaveIoRunning = slaveIoRunning;
                return this;
            }

            /**
             * <p>The state of the replication I/O thread.</p>
             * 
             * <strong>example:</strong>
             * <p>Waiting for master to send event</p>
             */
            public Builder slaveIoState(String slaveIoState) {
                this.slaveIoState = slaveIoState;
                return this;
            }

            /**
             * <p>The running status of the replication SQL thread.</p>
             * 
             * <strong>example:</strong>
             * <p>Yes</p>
             */
            public Builder slaveSqlRunning(String slaveSqlRunning) {
                this.slaveSqlRunning = slaveSqlRunning;
                return this;
            }

            /**
             * <p>The running status of the replication SQL thread.</p>
             * 
             * <strong>example:</strong>
             * <p>Slave has read all relay log; waiting for more updates</p>
             */
            public Builder slaveSqlRunningState(String slaveSqlRunningState) {
                this.slaveSqlRunningState = slaveSqlRunningState;
                return this;
            }

            public SlaveStatusList build() {
                return new SlaveStatusList(this);
            } 

        } 

    }
}
