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
 * {@link DescribeSitePairStatisticsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSitePairStatisticsResponseBody</p>
 */
public class DescribeSitePairStatisticsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PrimarySiteGatewayInfo")
    private PrimarySiteGatewayInfo primarySiteGatewayInfo;

    @com.aliyun.core.annotation.NameInMap("PrimarySiteServers")
    private PrimarySiteServers primarySiteServers;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecondarySiteGatewayInfo")
    private SecondarySiteGatewayInfo secondarySiteGatewayInfo;

    @com.aliyun.core.annotation.NameInMap("SecondarySiteServers")
    private SecondarySiteServers secondarySiteServers;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeSitePairStatisticsResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.primarySiteGatewayInfo = builder.primarySiteGatewayInfo;
        this.primarySiteServers = builder.primarySiteServers;
        this.requestId = builder.requestId;
        this.secondarySiteGatewayInfo = builder.secondarySiteGatewayInfo;
        this.secondarySiteServers = builder.secondarySiteServers;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSitePairStatisticsResponseBody create() {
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
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return primarySiteGatewayInfo
     */
    public PrimarySiteGatewayInfo getPrimarySiteGatewayInfo() {
        return this.primarySiteGatewayInfo;
    }

    /**
     * @return primarySiteServers
     */
    public PrimarySiteServers getPrimarySiteServers() {
        return this.primarySiteServers;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return secondarySiteGatewayInfo
     */
    public SecondarySiteGatewayInfo getSecondarySiteGatewayInfo() {
        return this.secondarySiteGatewayInfo;
    }

    /**
     * @return secondarySiteServers
     */
    public SecondarySiteServers getSecondarySiteServers() {
        return this.secondarySiteServers;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private PrimarySiteGatewayInfo primarySiteGatewayInfo; 
        private PrimarySiteServers primarySiteServers; 
        private String requestId; 
        private SecondarySiteGatewayInfo secondarySiteGatewayInfo; 
        private SecondarySiteServers secondarySiteServers; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeSitePairStatisticsResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.primarySiteGatewayInfo = model.primarySiteGatewayInfo;
            this.primarySiteServers = model.primarySiteServers;
            this.requestId = model.requestId;
            this.secondarySiteGatewayInfo = model.secondarySiteGatewayInfo;
            this.secondarySiteServers = model.secondarySiteServers;
            this.success = model.success;
        } 

        /**
         * <p>Status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>Response message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Information about the primary site gateway.</p>
         */
        public Builder primarySiteGatewayInfo(PrimarySiteGatewayInfo primarySiteGatewayInfo) {
            this.primarySiteGatewayInfo = primarySiteGatewayInfo;
            return this;
        }

        /**
         * PrimarySiteServers.
         */
        public Builder primarySiteServers(PrimarySiteServers primarySiteServers) {
            this.primarySiteServers = primarySiteServers;
            return this;
        }

        /**
         * <p>Request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>C0D9AAEE-8A21-5693-BCBD-8548914E4F3B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Information about the secondary site gateway.</p>
         */
        public Builder secondarySiteGatewayInfo(SecondarySiteGatewayInfo secondarySiteGatewayInfo) {
            this.secondarySiteGatewayInfo = secondarySiteGatewayInfo;
            return this;
        }

        /**
         * SecondarySiteServers.
         */
        public Builder secondarySiteServers(SecondarySiteServers secondarySiteServers) {
            this.secondarySiteServers = secondarySiteServers;
            return this;
        }

        /**
         * <p>Indicates whether the request succeeded.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeSitePairStatisticsResponseBody build() {
            return new DescribeSitePairStatisticsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSitePairStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairStatisticsResponseBody</p>
     */
    public static class PrimarySiteGatewayInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("HeartbeatedTime")
        private Long heartbeatedTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private PrimarySiteGatewayInfo(Builder builder) {
            this.gatewayId = builder.gatewayId;
            this.heartbeatedTime = builder.heartbeatedTime;
            this.status = builder.status;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrimarySiteGatewayInfo create() {
            return builder().build();
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return heartbeatedTime
         */
        public Long getHeartbeatedTime() {
            return this.heartbeatedTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String gatewayId; 
            private Long heartbeatedTime; 
            private String status; 
            private String version; 

            private Builder() {
            } 

            private Builder(PrimarySiteGatewayInfo model) {
                this.gatewayId = model.gatewayId;
                this.heartbeatedTime = model.heartbeatedTime;
                this.status = model.status;
                this.version = model.version;
            } 

            /**
             * <p>Gateway ID.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-000bzkmmlwgzptnzsdnh</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>Timestamp of the last gateway heartbeat.</p>
             * 
             * <strong>example:</strong>
             * <p>1642562996</p>
             */
            public Builder heartbeatedTime(Long heartbeatedTime) {
                this.heartbeatedTime = heartbeatedTime;
                return this;
            }

            /**
             * <p>Gateway status.</p>
             * 
             * <strong>example:</strong>
             * <p>connected</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>Gateway version.</p>
             * 
             * <strong>example:</strong>
             * <p>3.7.3</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public PrimarySiteGatewayInfo build() {
                return new PrimarySiteGatewayInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairStatisticsResponseBody</p>
     */
    public static class Server extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentVersion")
        private String agentVersion;

        @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
        private String connectionStatus;

        @com.aliyun.core.annotation.NameInMap("IpAddress")
        private String ipAddress;

        @com.aliyun.core.annotation.NameInMap("ServerId")
        private String serverId;

        private Server(Builder builder) {
            this.agentVersion = builder.agentVersion;
            this.connectionStatus = builder.connectionStatus;
            this.ipAddress = builder.ipAddress;
            this.serverId = builder.serverId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Server create() {
            return builder().build();
        }

        /**
         * @return agentVersion
         */
        public String getAgentVersion() {
            return this.agentVersion;
        }

        /**
         * @return connectionStatus
         */
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        /**
         * @return ipAddress
         */
        public String getIpAddress() {
            return this.ipAddress;
        }

        /**
         * @return serverId
         */
        public String getServerId() {
            return this.serverId;
        }

        public static final class Builder {
            private String agentVersion; 
            private String connectionStatus; 
            private String ipAddress; 
            private String serverId; 

            private Builder() {
            } 

            private Builder(Server model) {
                this.agentVersion = model.agentVersion;
                this.connectionStatus = model.connectionStatus;
                this.ipAddress = model.ipAddress;
                this.serverId = model.serverId;
            } 

            /**
             * AgentVersion.
             */
            public Builder agentVersion(String agentVersion) {
                this.agentVersion = agentVersion;
                return this;
            }

            /**
             * ConnectionStatus.
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * IpAddress.
             */
            public Builder ipAddress(String ipAddress) {
                this.ipAddress = ipAddress;
                return this;
            }

            /**
             * ServerId.
             */
            public Builder serverId(String serverId) {
                this.serverId = serverId;
                return this;
            }

            public Server build() {
                return new Server(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairStatisticsResponseBody</p>
     */
    public static class PrimarySiteServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("server")
        private java.util.List<Server> server;

        private PrimarySiteServers(Builder builder) {
            this.server = builder.server;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrimarySiteServers create() {
            return builder().build();
        }

        /**
         * @return server
         */
        public java.util.List<Server> getServer() {
            return this.server;
        }

        public static final class Builder {
            private java.util.List<Server> server; 

            private Builder() {
            } 

            private Builder(PrimarySiteServers model) {
                this.server = model.server;
            } 

            /**
             * server.
             */
            public Builder server(java.util.List<Server> server) {
                this.server = server;
                return this;
            }

            public PrimarySiteServers build() {
                return new PrimarySiteServers(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairStatisticsResponseBody</p>
     */
    public static class SecondarySiteGatewayInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("HeartbeatedTime")
        private Long heartbeatedTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private SecondarySiteGatewayInfo(Builder builder) {
            this.gatewayId = builder.gatewayId;
            this.heartbeatedTime = builder.heartbeatedTime;
            this.status = builder.status;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecondarySiteGatewayInfo create() {
            return builder().build();
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return heartbeatedTime
         */
        public Long getHeartbeatedTime() {
            return this.heartbeatedTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String gatewayId; 
            private Long heartbeatedTime; 
            private String status; 
            private String version; 

            private Builder() {
            } 

            private Builder(SecondarySiteGatewayInfo model) {
                this.gatewayId = model.gatewayId;
                this.heartbeatedTime = model.heartbeatedTime;
                this.status = model.status;
                this.version = model.version;
            } 

            /**
             * <p>Gateway ID.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-0005qxusucbigzug9wpe</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>Timestamp of the last gateway heartbeat.</p>
             * 
             * <strong>example:</strong>
             * <p>1642562996</p>
             */
            public Builder heartbeatedTime(Long heartbeatedTime) {
                this.heartbeatedTime = heartbeatedTime;
                return this;
            }

            /**
             * <p>Gateway status.</p>
             * 
             * <strong>example:</strong>
             * <p>connected</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>Gateway version.</p>
             * 
             * <strong>example:</strong>
             * <p>3.7.3</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public SecondarySiteGatewayInfo build() {
                return new SecondarySiteGatewayInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairStatisticsResponseBody</p>
     */
    public static class SecondarySiteServersServer extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AgentVersion")
        private String agentVersion;

        @com.aliyun.core.annotation.NameInMap("ConnectionStatus")
        private String connectionStatus;

        @com.aliyun.core.annotation.NameInMap("IpAddress")
        private String ipAddress;

        @com.aliyun.core.annotation.NameInMap("ServerId")
        private String serverId;

        private SecondarySiteServersServer(Builder builder) {
            this.agentVersion = builder.agentVersion;
            this.connectionStatus = builder.connectionStatus;
            this.ipAddress = builder.ipAddress;
            this.serverId = builder.serverId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecondarySiteServersServer create() {
            return builder().build();
        }

        /**
         * @return agentVersion
         */
        public String getAgentVersion() {
            return this.agentVersion;
        }

        /**
         * @return connectionStatus
         */
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        /**
         * @return ipAddress
         */
        public String getIpAddress() {
            return this.ipAddress;
        }

        /**
         * @return serverId
         */
        public String getServerId() {
            return this.serverId;
        }

        public static final class Builder {
            private String agentVersion; 
            private String connectionStatus; 
            private String ipAddress; 
            private String serverId; 

            private Builder() {
            } 

            private Builder(SecondarySiteServersServer model) {
                this.agentVersion = model.agentVersion;
                this.connectionStatus = model.connectionStatus;
                this.ipAddress = model.ipAddress;
                this.serverId = model.serverId;
            } 

            /**
             * AgentVersion.
             */
            public Builder agentVersion(String agentVersion) {
                this.agentVersion = agentVersion;
                return this;
            }

            /**
             * ConnectionStatus.
             */
            public Builder connectionStatus(String connectionStatus) {
                this.connectionStatus = connectionStatus;
                return this;
            }

            /**
             * IpAddress.
             */
            public Builder ipAddress(String ipAddress) {
                this.ipAddress = ipAddress;
                return this;
            }

            /**
             * ServerId.
             */
            public Builder serverId(String serverId) {
                this.serverId = serverId;
                return this;
            }

            public SecondarySiteServersServer build() {
                return new SecondarySiteServersServer(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSitePairStatisticsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSitePairStatisticsResponseBody</p>
     */
    public static class SecondarySiteServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("server")
        private java.util.List<SecondarySiteServersServer> server;

        private SecondarySiteServers(Builder builder) {
            this.server = builder.server;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SecondarySiteServers create() {
            return builder().build();
        }

        /**
         * @return server
         */
        public java.util.List<SecondarySiteServersServer> getServer() {
            return this.server;
        }

        public static final class Builder {
            private java.util.List<SecondarySiteServersServer> server; 

            private Builder() {
            } 

            private Builder(SecondarySiteServers model) {
                this.server = model.server;
            } 

            /**
             * server.
             */
            public Builder server(java.util.List<SecondarySiteServersServer> server) {
                this.server = server;
                return this;
            }

            public SecondarySiteServers build() {
                return new SecondarySiteServers(this);
            } 

        } 

    }
}
