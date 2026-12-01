// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSummaryResponseBody</p>
 */
public class DescribeSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("DbServerCount")
    private Long dbServerCount;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("ReplicationDetails")
    private ReplicationDetails replicationDetails;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ServerCount")
    private Long serverCount;

    @com.aliyun.core.annotation.NameInMap("SiteCount")
    private Long siteCount;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalSize")
    private Long totalSize;

    private DescribeSummaryResponseBody(Builder builder) {
        this.code = builder.code;
        this.dbServerCount = builder.dbServerCount;
        this.message = builder.message;
        this.replicationDetails = builder.replicationDetails;
        this.requestId = builder.requestId;
        this.serverCount = builder.serverCount;
        this.siteCount = builder.siteCount;
        this.success = builder.success;
        this.totalSize = builder.totalSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSummaryResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return dbServerCount
     */
    public Long getDbServerCount() {
        return this.dbServerCount;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return replicationDetails
     */
    public ReplicationDetails getReplicationDetails() {
        return this.replicationDetails;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return serverCount
     */
    public Long getServerCount() {
        return this.serverCount;
    }

    /**
     * @return siteCount
     */
    public Long getSiteCount() {
        return this.siteCount;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalSize
     */
    public Long getTotalSize() {
        return this.totalSize;
    }

    public static final class Builder {
        private String code; 
        private Long dbServerCount; 
        private String message; 
        private ReplicationDetails replicationDetails; 
        private String requestId; 
        private Long serverCount; 
        private Long siteCount; 
        private Boolean success; 
        private Long totalSize; 

        private Builder() {
        } 

        private Builder(DescribeSummaryResponseBody model) {
            this.code = model.code;
            this.dbServerCount = model.dbServerCount;
            this.message = model.message;
            this.replicationDetails = model.replicationDetails;
            this.requestId = model.requestId;
            this.serverCount = model.serverCount;
            this.siteCount = model.siteCount;
            this.success = model.success;
            this.totalSize = model.totalSize;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The number of database servers.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder dbServerCount(Long dbServerCount) {
            this.dbServerCount = dbServerCount;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The replication status statistics information.</p>
         */
        public Builder replicationDetails(ReplicationDetails replicationDetails) {
            this.replicationDetails = replicationDetails;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DE78056B-E82A-52FD-BF5E-F737D8B63845</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of protected servers.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder serverCount(Long serverCount) {
            this.serverCount = serverCount;
            return this;
        }

        /**
         * <p>The number of sites.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder siteCount(Long siteCount) {
            this.siteCount = siteCount;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of site pairs.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalSize(Long totalSize) {
            this.totalSize = totalSize;
            return this;
        }

        public DescribeSummaryResponseBody build() {
            return new DescribeSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSummaryResponseBody</p>
     */
    public static class CriticalServer extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
        private String connectionStatus;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Rpo")
        private Long rpo;

        @com.aliyun.core.annotation.NameInMap("ServerId")
        private String serverId;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private CriticalServer(Builder builder) {
            this.connectionStatus = builder.connectionStatus;
            this.instanceId = builder.instanceId;
            this.rpo = builder.rpo;
            this.serverId = builder.serverId;
            this.sitePairId = builder.sitePairId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CriticalServer create() {
            return builder().build();
        }

        /**
         * @return connectionStatus
         */
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return rpo
         */
        public Long getRpo() {
            return this.rpo;
        }

        /**
         * @return serverId
         */
        public String getServerId() {
            return this.serverId;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String connectionStatus; 
            private String instanceId; 
            private Long rpo; 
            private String serverId; 
            private String sitePairId; 
            private String status; 

            private Builder() {
            } 

            private Builder(CriticalServer model) {
                this.connectionStatus = model.connectionStatus;
                this.instanceId = model.instanceId;
                this.rpo = model.rpo;
                this.serverId = model.serverId;
                this.sitePairId = model.sitePairId;
                this.status = model.status;
            } 

            /**
             * ConnectionStatus.
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * Rpo.
             */
            public Builder rpo(Long rpo) {
                this.rpo = rpo;
                return this;
            }

            /**
             * ServerId.
             */
            public Builder serverId(String serverId) {
                this.serverId = serverId;
                return this;
            }

            /**
             * SitePairId.
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public CriticalServer build() {
                return new CriticalServer(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSummaryResponseBody</p>
     */
    public static class CriticalServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("criticalServer")
        private java.util.List<CriticalServer> criticalServer;

        private CriticalServers(Builder builder) {
            this.criticalServer = builder.criticalServer;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CriticalServers create() {
            return builder().build();
        }

        /**
         * @return criticalServer
         */
        public java.util.List<CriticalServer> getCriticalServer() {
            return this.criticalServer;
        }

        public static final class Builder {
            private java.util.List<CriticalServer> criticalServer; 

            private Builder() {
            } 

            private Builder(CriticalServers model) {
                this.criticalServer = model.criticalServer;
            } 

            /**
             * criticalServer.
             */
            public Builder criticalServer(java.util.List<CriticalServer> criticalServer) {
                this.criticalServer = criticalServer;
                return this;
            }

            public CriticalServers build() {
                return new CriticalServers(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSummaryResponseBody</p>
     */
    public static class NotApplicableServer extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
        private String connectionStatus;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Rpo")
        private Long rpo;

        @com.aliyun.core.annotation.NameInMap("ServerId")
        private String serverId;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private NotApplicableServer(Builder builder) {
            this.connectionStatus = builder.connectionStatus;
            this.instanceId = builder.instanceId;
            this.rpo = builder.rpo;
            this.serverId = builder.serverId;
            this.sitePairId = builder.sitePairId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NotApplicableServer create() {
            return builder().build();
        }

        /**
         * @return connectionStatus
         */
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return rpo
         */
        public Long getRpo() {
            return this.rpo;
        }

        /**
         * @return serverId
         */
        public String getServerId() {
            return this.serverId;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String connectionStatus; 
            private String instanceId; 
            private Long rpo; 
            private String serverId; 
            private String sitePairId; 
            private String status; 

            private Builder() {
            } 

            private Builder(NotApplicableServer model) {
                this.connectionStatus = model.connectionStatus;
                this.instanceId = model.instanceId;
                this.rpo = model.rpo;
                this.serverId = model.serverId;
                this.sitePairId = model.sitePairId;
                this.status = model.status;
            } 

            /**
             * ConnectionStatus.
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * Rpo.
             */
            public Builder rpo(Long rpo) {
                this.rpo = rpo;
                return this;
            }

            /**
             * ServerId.
             */
            public Builder serverId(String serverId) {
                this.serverId = serverId;
                return this;
            }

            /**
             * SitePairId.
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public NotApplicableServer build() {
                return new NotApplicableServer(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSummaryResponseBody</p>
     */
    public static class NotApplicableServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("notApplicableServer")
        private java.util.List<NotApplicableServer> notApplicableServer;

        private NotApplicableServers(Builder builder) {
            this.notApplicableServer = builder.notApplicableServer;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NotApplicableServers create() {
            return builder().build();
        }

        /**
         * @return notApplicableServer
         */
        public java.util.List<NotApplicableServer> getNotApplicableServer() {
            return this.notApplicableServer;
        }

        public static final class Builder {
            private java.util.List<NotApplicableServer> notApplicableServer; 

            private Builder() {
            } 

            private Builder(NotApplicableServers model) {
                this.notApplicableServer = model.notApplicableServer;
            } 

            /**
             * notApplicableServer.
             */
            public Builder notApplicableServer(java.util.List<NotApplicableServer> notApplicableServer) {
                this.notApplicableServer = notApplicableServer;
                return this;
            }

            public NotApplicableServers build() {
                return new NotApplicableServers(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSummaryResponseBody</p>
     */
    public static class WarningServer extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
        private String connectionStatus;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Rpo")
        private Long rpo;

        @com.aliyun.core.annotation.NameInMap("ServerId")
        private String serverId;

        @com.aliyun.core.annotation.NameInMap("SitePairId")
        private String sitePairId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private WarningServer(Builder builder) {
            this.connectionStatus = builder.connectionStatus;
            this.instanceId = builder.instanceId;
            this.rpo = builder.rpo;
            this.serverId = builder.serverId;
            this.sitePairId = builder.sitePairId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WarningServer create() {
            return builder().build();
        }

        /**
         * @return connectionStatus
         */
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return rpo
         */
        public Long getRpo() {
            return this.rpo;
        }

        /**
         * @return serverId
         */
        public String getServerId() {
            return this.serverId;
        }

        /**
         * @return sitePairId
         */
        public String getSitePairId() {
            return this.sitePairId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String connectionStatus; 
            private String instanceId; 
            private Long rpo; 
            private String serverId; 
            private String sitePairId; 
            private String status; 

            private Builder() {
            } 

            private Builder(WarningServer model) {
                this.connectionStatus = model.connectionStatus;
                this.instanceId = model.instanceId;
                this.rpo = model.rpo;
                this.serverId = model.serverId;
                this.sitePairId = model.sitePairId;
                this.status = model.status;
            } 

            /**
             * ConnectionStatus.
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * Rpo.
             */
            public Builder rpo(Long rpo) {
                this.rpo = rpo;
                return this;
            }

            /**
             * ServerId.
             */
            public Builder serverId(String serverId) {
                this.serverId = serverId;
                return this;
            }

            /**
             * SitePairId.
             */
            public Builder sitePairId(String sitePairId) {
                this.sitePairId = sitePairId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public WarningServer build() {
                return new WarningServer(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSummaryResponseBody</p>
     */
    public static class WarningServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("warningServer")
        private java.util.List<WarningServer> warningServer;

        private WarningServers(Builder builder) {
            this.warningServer = builder.warningServer;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WarningServers create() {
            return builder().build();
        }

        /**
         * @return warningServer
         */
        public java.util.List<WarningServer> getWarningServer() {
            return this.warningServer;
        }

        public static final class Builder {
            private java.util.List<WarningServer> warningServer; 

            private Builder() {
            } 

            private Builder(WarningServers model) {
                this.warningServer = model.warningServer;
            } 

            /**
             * warningServer.
             */
            public Builder warningServer(java.util.List<WarningServer> warningServer) {
                this.warningServer = warningServer;
                return this;
            }

            public WarningServers build() {
                return new WarningServers(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSummaryResponseBody</p>
     */
    public static class ReplicationDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CriticalServers")
        private CriticalServers criticalServers;

        @com.aliyun.core.annotation.NameInMap("NotApplicableServers")
        private NotApplicableServers notApplicableServers;

        @com.aliyun.core.annotation.NameInMap("WarningServers")
        private WarningServers warningServers;

        private ReplicationDetails(Builder builder) {
            this.criticalServers = builder.criticalServers;
            this.notApplicableServers = builder.notApplicableServers;
            this.warningServers = builder.warningServers;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReplicationDetails create() {
            return builder().build();
        }

        /**
         * @return criticalServers
         */
        public CriticalServers getCriticalServers() {
            return this.criticalServers;
        }

        /**
         * @return notApplicableServers
         */
        public NotApplicableServers getNotApplicableServers() {
            return this.notApplicableServers;
        }

        /**
         * @return warningServers
         */
        public WarningServers getWarningServers() {
            return this.warningServers;
        }

        public static final class Builder {
            private CriticalServers criticalServers; 
            private NotApplicableServers notApplicableServers; 
            private WarningServers warningServers; 

            private Builder() {
            } 

            private Builder(ReplicationDetails model) {
                this.criticalServers = model.criticalServers;
                this.notApplicableServers = model.notApplicableServers;
                this.warningServers = model.warningServers;
            } 

            /**
             * CriticalServers.
             */
            public Builder criticalServers(CriticalServers criticalServers) {
                this.criticalServers = criticalServers;
                return this;
            }

            /**
             * NotApplicableServers.
             */
            public Builder notApplicableServers(NotApplicableServers notApplicableServers) {
                this.notApplicableServers = notApplicableServers;
                return this;
            }

            /**
             * WarningServers.
             */
            public Builder warningServers(WarningServers warningServers) {
                this.warningServers = warningServers;
                return this;
            }

            public ReplicationDetails build() {
                return new ReplicationDetails(this);
            } 

        } 

    }
}
