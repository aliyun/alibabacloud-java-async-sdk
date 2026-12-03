// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link ListSatelliteMachinesResponseBody} extends {@link TeaModel}
 *
 * <p>ListSatelliteMachinesResponseBody</p>
 */
public class ListSatelliteMachinesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("machines")
    private java.util.List<Machines> machines;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListSatelliteMachinesResponseBody(Builder builder) {
        this.machines = builder.machines;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSatelliteMachinesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return machines
     */
    public java.util.List<Machines> getMachines() {
        return this.machines;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private java.util.List<Machines> machines; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListSatelliteMachinesResponseBody model) {
            this.machines = model.machines;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.total = model.total;
        } 

        /**
         * <p>The list of machines bound to the environment agent. Currently, an environment agent can be bound to at most one machine.</p>
         */
        public Builder machines(java.util.List<Machines> machines) {
            this.machines = machines;
            return this;
        }

        /**
         * <p>The maximum number of entries per page used for this query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. An empty string indicates that no more results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>example-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of bound machines.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListSatelliteMachinesResponseBody build() {
            return new ListSatelliteMachinesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSatelliteMachinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteMachinesResponseBody</p>
     */
    public static class Machines extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("boundAt")
        private String boundAt;

        @com.aliyun.core.annotation.NameInMap("capabilities")
        private java.util.List<java.util.Map<String, ?>> capabilities;

        @com.aliyun.core.annotation.NameInMap("lastSeenTime")
        private String lastSeenTime;

        @com.aliyun.core.annotation.NameInMap("machineId")
        private String machineId;

        @com.aliyun.core.annotation.NameInMap("machineInfo")
        private java.util.Map<String, String> machineInfo;

        @com.aliyun.core.annotation.NameInMap("offlineReason")
        private String offlineReason;

        @com.aliyun.core.annotation.NameInMap("online")
        private Boolean online;

        private Machines(Builder builder) {
            this.boundAt = builder.boundAt;
            this.capabilities = builder.capabilities;
            this.lastSeenTime = builder.lastSeenTime;
            this.machineId = builder.machineId;
            this.machineInfo = builder.machineInfo;
            this.offlineReason = builder.offlineReason;
            this.online = builder.online;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Machines create() {
            return builder().build();
        }

        /**
         * @return boundAt
         */
        public String getBoundAt() {
            return this.boundAt;
        }

        /**
         * @return capabilities
         */
        public java.util.List<java.util.Map<String, ?>> getCapabilities() {
            return this.capabilities;
        }

        /**
         * @return lastSeenTime
         */
        public String getLastSeenTime() {
            return this.lastSeenTime;
        }

        /**
         * @return machineId
         */
        public String getMachineId() {
            return this.machineId;
        }

        /**
         * @return machineInfo
         */
        public java.util.Map<String, String> getMachineInfo() {
            return this.machineInfo;
        }

        /**
         * @return offlineReason
         */
        public String getOfflineReason() {
            return this.offlineReason;
        }

        /**
         * @return online
         */
        public Boolean getOnline() {
            return this.online;
        }

        public static final class Builder {
            private String boundAt; 
            private java.util.List<java.util.Map<String, ?>> capabilities; 
            private String lastSeenTime; 
            private String machineId; 
            private java.util.Map<String, String> machineInfo; 
            private String offlineReason; 
            private Boolean online; 

            private Builder() {
            } 

            private Builder(Machines model) {
                this.boundAt = model.boundAt;
                this.capabilities = model.capabilities;
                this.lastSeenTime = model.lastSeenTime;
                this.machineId = model.machineId;
                this.machineInfo = model.machineInfo;
                this.offlineReason = model.offlineReason;
                this.online = model.online;
            } 

            /**
             * <p>The time when the machine was bound to the environment agent. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:00:00Z</p>
             */
            public Builder boundAt(String boundAt) {
                this.boundAt = boundAt;
                return this;
            }

            /**
             * <p>The list of capabilities reported by the machine. This is an empty array if no capabilities are reported.</p>
             */
            public Builder capabilities(java.util.List<java.util.Map<String, ?>> capabilities) {
                this.capabilities = capabilities;
                return this;
            }

            /**
             * <p>The time when the machine was last online. The time is in ISO 8601 format (UTC) and accurate to seconds. This is an empty string if the machine has never reported status.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:05:00Z</p>
             */
            public Builder lastSeenTime(String lastSeenTime) {
                this.lastSeenTime = lastSeenTime;
                return this;
            }

            /**
             * <p>The machine ID.</p>
             * 
             * <strong>example:</strong>
             * <p>c-0123456789abcdef</p>
             */
            public Builder machineId(String machineId) {
                this.machineId = machineId;
                return this;
            }

            /**
             * <p>The basic information reported by the machine, such as the hostname, IP address, and operating system. This is an empty object if the machine has not reported any information.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;hostname&quot;:&quot;prod-host-01&quot;,&quot;os&quot;:&quot;linux&quot;,&quot;arch&quot;:&quot;amd64&quot;}</p>
             */
            public Builder machineInfo(java.util.Map<String, String> machineInfo) {
                this.machineInfo = machineInfo;
                return this;
            }

            /**
             * <p>The reason why the machine is offline. Valid values: NEVER_REPORTED (the machine has never reported status), DISCONNECTED (the connection is disconnected), and HEARTBEAT_TIMEOUT (the heartbeat timed out). This is an empty string when the machine is online.</p>
             * 
             * <strong>example:</strong>
             * <p>HEARTBEAT_TIMEOUT</p>
             */
            public Builder offlineReason(String offlineReason) {
                this.offlineReason = offlineReason;
                return this;
            }

            /**
             * <p>Indicates whether the machine is currently online.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder online(Boolean online) {
                this.online = online;
                return this;
            }

            public Machines build() {
                return new Machines(this);
            } 

        } 

    }
}
