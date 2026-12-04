// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link DedicatedIpNonePoolListResponseBody} extends {@link TeaModel}
 *
 * <p>DedicatedIpNonePoolListResponseBody</p>
 */
public class DedicatedIpNonePoolListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Ips")
    private java.util.List<Ips> ips;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DedicatedIpNonePoolListResponseBody(Builder builder) {
        this.ips = builder.ips;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DedicatedIpNonePoolListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ips
     */
    public java.util.List<Ips> getIps() {
        return this.ips;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Ips> ips; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DedicatedIpNonePoolListResponseBody model) {
            this.ips = model.ips;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The information about the IP addresses that are not added to the IP pool.</p>
         */
        public Builder ips(java.util.List<Ips> ips) {
            this.ips = ips;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>53A4BD94-03B9-5D53-B8D7-19F200908C81</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DedicatedIpNonePoolListResponseBody build() {
            return new DedicatedIpNonePoolListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DedicatedIpNonePoolListResponseBody} extends {@link TeaModel}
     *
     * <p>DedicatedIpNonePoolListResponseBody</p>
     */
    public static class Ips extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private Ips(Builder builder) {
            this.id = builder.id;
            this.ip = builder.ip;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ips create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String id; 
            private String ip; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(Ips model) {
                this.id = model.id;
                this.ip = model.ip;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The instance ID of the purchased instance.</p>
             * 
             * <strong>example:</strong>
             * <p>dmipsg15cdc5517xxxxxx696b25f47xxx8627f</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>172.20.2.246</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-southeast-1a</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public Ips build() {
                return new Ips(this);
            } 

        } 

    }
}
