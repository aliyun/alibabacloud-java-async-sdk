// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link Machine} extends {@link TeaModel}
 *
 * <p>Machine</p>
 */
public class Machine extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("host-id")
    private String hostId;

    @com.aliyun.core.annotation.NameInMap("ip")
    private String ip;

    @com.aliyun.core.annotation.NameInMap("lastHeartbeatTime")
    private Long lastHeartbeatTime;

    @com.aliyun.core.annotation.NameInMap("machine-uniqueid")
    private String machineUniqueid;

    @com.aliyun.core.annotation.NameInMap("userdefined-id")
    private String userdefinedId;

    private Machine(Builder builder) {
        this.hostId = builder.hostId;
        this.ip = builder.ip;
        this.lastHeartbeatTime = builder.lastHeartbeatTime;
        this.machineUniqueid = builder.machineUniqueid;
        this.userdefinedId = builder.userdefinedId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Machine create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return hostId
     */
    public String getHostId() {
        return this.hostId;
    }

    /**
     * @return ip
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * @return lastHeartbeatTime
     */
    public Long getLastHeartbeatTime() {
        return this.lastHeartbeatTime;
    }

    /**
     * @return machineUniqueid
     */
    public String getMachineUniqueid() {
        return this.machineUniqueid;
    }

    /**
     * @return userdefinedId
     */
    public String getUserdefinedId() {
        return this.userdefinedId;
    }

    public static final class Builder {
        private String hostId; 
        private String ip; 
        private Long lastHeartbeatTime; 
        private String machineUniqueid; 
        private String userdefinedId; 

        private Builder() {
        } 

        private Builder(Machine model) {
            this.hostId = model.hostId;
            this.ip = model.ip;
            this.lastHeartbeatTime = model.lastHeartbeatTime;
            this.machineUniqueid = model.machineUniqueid;
            this.userdefinedId = model.userdefinedId;
        } 

        /**
         * <p>The host ID of the machine.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder hostId(String hostId) {
            this.hostId = hostId;
            return this;
        }

        /**
         * <p>The IP address of the machine.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.xx.x</p>
         */
        public Builder ip(String ip) {
            this.ip = ip;
            return this;
        }

        /**
         * <p>The last heartbeat time. This value is a UNIX timestamp representing the number of seconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1447182247</p>
         */
        public Builder lastHeartbeatTime(Long lastHeartbeatTime) {
            this.lastHeartbeatTime = lastHeartbeatTime;
            return this;
        }

        /**
         * <p>The unique identifier of the machine.</p>
         * 
         * <strong>example:</strong>
         * <p>3B70F4F1-80F7-46C4-A6C1-100****EE647</p>
         */
        public Builder machineUniqueid(String machineUniqueid) {
            this.machineUniqueid = machineUniqueid;
            return this;
        }

        /**
         * <p>The custom identifier of the machine. This parameter is valid only when the machine group identifier type is set to custom identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
         */
        public Builder userdefinedId(String userdefinedId) {
            this.userdefinedId = userdefinedId;
            return this;
        }

        public Machine build() {
            return new Machine(this);
        } 

    } 

}
