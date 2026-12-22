// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeWafSourceIpSegmentResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeWafSourceIpSegmentResponseBody</p>
 */
public class DescribeWafSourceIpSegmentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IpV6s")
    private String ipV6s;

    @com.aliyun.core.annotation.NameInMap("Ips")
    private String ips;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeWafSourceIpSegmentResponseBody(Builder builder) {
        this.ipV6s = builder.ipV6s;
        this.ips = builder.ips;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeWafSourceIpSegmentResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ipV6s
     */
    public String getIpV6s() {
        return this.ipV6s;
    }

    /**
     * @return ips
     */
    public String getIps() {
        return this.ips;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String ipV6s; 
        private String ips; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeWafSourceIpSegmentResponseBody model) {
            this.ipV6s = model.ipV6s;
            this.ips = model.ips;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of CIDR blocks of back-to-origin IP addresses used by IPv6 protection clusters.</p>
         * 
         * <strong>example:</strong>
         * <p>39.XXX.XXX.0/24,……,2408:400a:XXXX:XXXX::/56</p>
         */
        public Builder ipV6s(String ipV6s) {
            this.ipV6s = ipV6s;
            return this;
        }

        /**
         * <p>The list of CIDR blocks of back-to-origin IP addresses used by IPv4 protection clusters.</p>
         * 
         * <strong>example:</strong>
         * <p>47.XXX.XXX.192/26,……,47.XXX.XXX.0/24</p>
         */
        public Builder ips(String ips) {
            this.ips = ips;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>AB2F5E31-EE96-4FD7-9560-45FF****77FF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeWafSourceIpSegmentResponseBody build() {
            return new DescribeWafSourceIpSegmentResponseBody(this);
        } 

    } 

}
