// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link DescribeOfficeSiteIpv6InfoResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeOfficeSiteIpv6InfoResponseBody</p>
 */
public class DescribeOfficeSiteIpv6InfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Ipv6Info")
    private Ipv6Info ipv6Info;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeOfficeSiteIpv6InfoResponseBody(Builder builder) {
        this.ipv6Info = builder.ipv6Info;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeOfficeSiteIpv6InfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ipv6Info
     */
    public Ipv6Info getIpv6Info() {
        return this.ipv6Info;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Ipv6Info ipv6Info; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeOfficeSiteIpv6InfoResponseBody model) {
            this.ipv6Info = model.ipv6Info;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The IPv6 gateway and Internet bandwidth configurations of the office network.</p>
         */
        public Builder ipv6Info(Ipv6Info ipv6Info) {
            this.ipv6Info = ipv6Info;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeOfficeSiteIpv6InfoResponseBody build() {
            return new DescribeOfficeSiteIpv6InfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeOfficeSiteIpv6InfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeOfficeSiteIpv6InfoResponseBody</p>
     */
    public static class Ipv6Info extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bandwidth")
        private Integer bandwidth;

        @com.aliyun.core.annotation.NameInMap("InternetChargeType")
        private String internetChargeType;

        @com.aliyun.core.annotation.NameInMap("Ipv6GatewayId")
        private String ipv6GatewayId;

        private Ipv6Info(Builder builder) {
            this.bandwidth = builder.bandwidth;
            this.internetChargeType = builder.internetChargeType;
            this.ipv6GatewayId = builder.ipv6GatewayId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ipv6Info create() {
            return builder().build();
        }

        /**
         * @return bandwidth
         */
        public Integer getBandwidth() {
            return this.bandwidth;
        }

        /**
         * @return internetChargeType
         */
        public String getInternetChargeType() {
            return this.internetChargeType;
        }

        /**
         * @return ipv6GatewayId
         */
        public String getIpv6GatewayId() {
            return this.ipv6GatewayId;
        }

        public static final class Builder {
            private Integer bandwidth; 
            private String internetChargeType; 
            private String ipv6GatewayId; 

            private Builder() {
            } 

            private Builder(Ipv6Info model) {
                this.bandwidth = model.bandwidth;
                this.internetChargeType = model.internetChargeType;
                this.ipv6GatewayId = model.ipv6GatewayId;
            } 

            /**
             * <p>The IPv6 Internet bandwidth configured for the office network.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder bandwidth(Integer bandwidth) {
                this.bandwidth = bandwidth;
                return this;
            }

            /**
             * <p>The billing method for the IPv6 Internet bandwidth.</p>
             * 
             * <strong>example:</strong>
             * <p>PayByBandwidth</p>
             */
            public Builder internetChargeType(String internetChargeType) {
                this.internetChargeType = internetChargeType;
                return this;
            }

            /**
             * <p>The ID of the IPv6 gateway associated with the office network.</p>
             * 
             * <strong>example:</strong>
             * <p>ipv6gw-hp3rwmtmfhgis****</p>
             */
            public Builder ipv6GatewayId(String ipv6GatewayId) {
                this.ipv6GatewayId = ipv6GatewayId;
                return this;
            }

            public Ipv6Info build() {
                return new Ipv6Info(this);
            } 

        } 

    }
}
