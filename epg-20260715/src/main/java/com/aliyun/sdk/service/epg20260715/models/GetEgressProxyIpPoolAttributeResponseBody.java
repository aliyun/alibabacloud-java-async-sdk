// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.epg20260715.models;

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
 * {@link GetEgressProxyIpPoolAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>GetEgressProxyIpPoolAttributeResponseBody</p>
 */
public class GetEgressProxyIpPoolAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AddressType")
    private String addressType;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EgressProxyGatewayId")
    private String egressProxyGatewayId;

    @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolId")
    private String egressProxyIpPoolId;

    @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolName")
    private String egressProxyIpPoolName;

    @com.aliyun.core.annotation.NameInMap("HashFactor")
    private String hashFactor;

    @com.aliyun.core.annotation.NameInMap("HashHeaderName")
    private String hashHeaderName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Scheduler")
    private String scheduler;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.List<Tags> tags;

    @com.aliyun.core.annotation.NameInMap("ZoneMappings")
    private java.util.List<ZoneMappings> zoneMappings;

    private GetEgressProxyIpPoolAttributeResponseBody(Builder builder) {
        this.addressType = builder.addressType;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.egressProxyGatewayId = builder.egressProxyGatewayId;
        this.egressProxyIpPoolId = builder.egressProxyIpPoolId;
        this.egressProxyIpPoolName = builder.egressProxyIpPoolName;
        this.hashFactor = builder.hashFactor;
        this.hashHeaderName = builder.hashHeaderName;
        this.requestId = builder.requestId;
        this.scheduler = builder.scheduler;
        this.status = builder.status;
        this.tags = builder.tags;
        this.zoneMappings = builder.zoneMappings;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEgressProxyIpPoolAttributeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addressType
     */
    public String getAddressType() {
        return this.addressType;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return egressProxyGatewayId
     */
    public String getEgressProxyGatewayId() {
        return this.egressProxyGatewayId;
    }

    /**
     * @return egressProxyIpPoolId
     */
    public String getEgressProxyIpPoolId() {
        return this.egressProxyIpPoolId;
    }

    /**
     * @return egressProxyIpPoolName
     */
    public String getEgressProxyIpPoolName() {
        return this.egressProxyIpPoolName;
    }

    /**
     * @return hashFactor
     */
    public String getHashFactor() {
        return this.hashFactor;
    }

    /**
     * @return hashHeaderName
     */
    public String getHashHeaderName() {
        return this.hashHeaderName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scheduler
     */
    public String getScheduler() {
        return this.scheduler;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tags
     */
    public java.util.List<Tags> getTags() {
        return this.tags;
    }

    /**
     * @return zoneMappings
     */
    public java.util.List<ZoneMappings> getZoneMappings() {
        return this.zoneMappings;
    }

    public static final class Builder {
        private String addressType; 
        private String createTime; 
        private String description; 
        private String egressProxyGatewayId; 
        private String egressProxyIpPoolId; 
        private String egressProxyIpPoolName; 
        private String hashFactor; 
        private String hashHeaderName; 
        private String requestId; 
        private String scheduler; 
        private String status; 
        private java.util.List<Tags> tags; 
        private java.util.List<ZoneMappings> zoneMappings; 

        private Builder() {
        } 

        private Builder(GetEgressProxyIpPoolAttributeResponseBody model) {
            this.addressType = model.addressType;
            this.createTime = model.createTime;
            this.description = model.description;
            this.egressProxyGatewayId = model.egressProxyGatewayId;
            this.egressProxyIpPoolId = model.egressProxyIpPoolId;
            this.egressProxyIpPoolName = model.egressProxyIpPoolName;
            this.hashFactor = model.hashFactor;
            this.hashHeaderName = model.hashHeaderName;
            this.requestId = model.requestId;
            this.scheduler = model.scheduler;
            this.status = model.status;
            this.tags = model.tags;
            this.zoneMappings = model.zoneMappings;
        } 

        /**
         * <p>The address type of the egress proxy IP pool. Valid values:</p>
         * <ul>
         * <li><p><strong>Intranet</strong>: private IP address. Only private IPv4 addresses (PrivateIpv4Address) within a vSwitch can be added.</p>
         * </li>
         * <li><p><strong>Internet</strong>: public IP address. Only elastic IP addresses (EipAllocationId) can be added.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Intranet</p>
         */
        public Builder addressType(String addressType) {
            this.addressType = addressType;
            return this;
        }

        /**
         * <p>The time when the egress proxy IP pool was created. The time is displayed in UTC in the <code>YYYY-MM-DDThh:mm:ssZ</code> format.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-07-02T02:49:05Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the egress proxy IP pool. The description must be 2 to 256 characters in length and can contain Chinese characters and letters. It can also contain digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The ID of the egress proxy gateway to which the egress proxy IP pool belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>epg-gw80bb6a94f835db****</p>
         */
        public Builder egressProxyGatewayId(String egressProxyGatewayId) {
            this.egressProxyGatewayId = egressProxyGatewayId;
            return this;
        }

        /**
         * <p>The ID of the egress proxy IP pool.</p>
         * 
         * <strong>example:</strong>
         * <p>eppool-gw80d96a96ca0b00****</p>
         */
        public Builder egressProxyIpPoolId(String egressProxyIpPoolId) {
            this.egressProxyIpPoolId = egressProxyIpPoolId;
            return this;
        }

        /**
         * <p>The name of the egress proxy IP pool. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder egressProxyIpPoolName(String egressProxyIpPoolName) {
            this.egressProxyIpPoolName = egressProxyIpPoolName;
            return this;
        }

        /**
         * <p>The hash factor used for consistent hashing scheduling. This parameter is returned only when the Scheduler parameter is set to ConsistentHash. Valid values:</p>
         * <ul>
         * <li><p><strong>SourceIP</strong>: source IP address.</p>
         * </li>
         * <li><p><strong>FiveTuple</strong>: 5-tuple.</p>
         * </li>
         * <li><p><strong>HttpHeader</strong>: HTTP request header.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SourceIP</p>
         */
        public Builder hashFactor(String hashFactor) {
            this.hashFactor = hashFactor;
            return this;
        }

        /**
         * <p>The name of the custom hash request header. This parameter is returned only when the HashFactor parameter is set to HttpHeader.</p>
         * 
         * <strong>example:</strong>
         * <p>X-Forwarded-For</p>
         */
        public Builder hashHeaderName(String hashHeaderName) {
            this.hashHeaderName = hashHeaderName;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A05AB8-D4FC-5B68-B645-5BA513A94F36</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The scheduling algorithm for egress IP addresses, which determines how an egress IP address is selected from the IP pool. Valid values:</p>
         * <ul>
         * <li><p><strong>Random</strong>: random scheduling.</p>
         * </li>
         * <li><p><strong>ConsistentHash</strong>: consistent hashing. If this value is used, the hash factor HashFactor is also returned.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Random</p>
         */
        public Builder scheduler(String scheduler) {
            this.scheduler = scheduler;
            return this;
        }

        /**
         * <p>The status of the egress proxy IP pool. Valid values:</p>
         * <ul>
         * <li><p><strong>Provisioning</strong>: The pool is being created.</p>
         * </li>
         * <li><p><strong>Available</strong>: The pool is available.</p>
         * </li>
         * <li><p><strong>Configuring</strong>: The pool is being reconfigured.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The list of tags.</p>
         */
        public Builder tags(java.util.List<Tags> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The list of zone and vSwitch mappings for the egress proxy IP pool, including the IP addresses in each zone.</p>
         */
        public Builder zoneMappings(java.util.List<ZoneMappings> zoneMappings) {
            this.zoneMappings = zoneMappings;
            return this;
        }

        public GetEgressProxyIpPoolAttributeResponseBody build() {
            return new GetEgressProxyIpPoolAttributeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetEgressProxyIpPoolAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyIpPoolAttributeResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key. The key can be up to 128 characters in length, cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. The value can be up to 256 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testValue</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyIpPoolAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyIpPoolAttributeResponseBody</p>
     */
    public static class IpAddresses extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EipAllocationId")
        private String eipAllocationId;

        @com.aliyun.core.annotation.NameInMap("PrivateIpv4Address")
        private String privateIpv4Address;

        @com.aliyun.core.annotation.NameInMap("PublicIpv4Address")
        private String publicIpv4Address;

        private IpAddresses(Builder builder) {
            this.eipAllocationId = builder.eipAllocationId;
            this.privateIpv4Address = builder.privateIpv4Address;
            this.publicIpv4Address = builder.publicIpv4Address;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IpAddresses create() {
            return builder().build();
        }

        /**
         * @return eipAllocationId
         */
        public String getEipAllocationId() {
            return this.eipAllocationId;
        }

        /**
         * @return privateIpv4Address
         */
        public String getPrivateIpv4Address() {
            return this.privateIpv4Address;
        }

        /**
         * @return publicIpv4Address
         */
        public String getPublicIpv4Address() {
            return this.publicIpv4Address;
        }

        public static final class Builder {
            private String eipAllocationId; 
            private String privateIpv4Address; 
            private String publicIpv4Address; 

            private Builder() {
            } 

            private Builder(IpAddresses model) {
                this.eipAllocationId = model.eipAllocationId;
                this.privateIpv4Address = model.privateIpv4Address;
                this.publicIpv4Address = model.publicIpv4Address;
            } 

            /**
             * <p>The ID of the elastic IP address (EIP) instance. This parameter is returned when the AddressType parameter is set to Internet.</p>
             * 
             * <strong>example:</strong>
             * <p>eip-2zep1zbmxnvoyt1vsj****</p>
             */
            public Builder eipAllocationId(String eipAllocationId) {
                this.eipAllocationId = eipAllocationId;
                return this;
            }

            /**
             * <p>The private IPv4 address. When the AddressType parameter is set to Intranet, this is a private IPv4 address within the vSwitch CIDR block.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.10.1</p>
             */
            public Builder privateIpv4Address(String privateIpv4Address) {
                this.privateIpv4Address = privateIpv4Address;
                return this;
            }

            /**
             * <p>The public IPv4 address. When the AddressType parameter is set to Internet, this is the public IPv4 address that corresponds to the elastic IP address (EIP).</p>
             * 
             * <strong>example:</strong>
             * <p>48.101.2.1</p>
             */
            public Builder publicIpv4Address(String publicIpv4Address) {
                this.publicIpv4Address = publicIpv4Address;
                return this;
            }

            public IpAddresses build() {
                return new IpAddresses(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyIpPoolAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyIpPoolAttributeResponseBody</p>
     */
    public static class ZoneMappings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IpAddresses")
        private java.util.List<IpAddresses> ipAddresses;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private ZoneMappings(Builder builder) {
            this.ipAddresses = builder.ipAddresses;
            this.vSwitchId = builder.vSwitchId;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ZoneMappings create() {
            return builder().build();
        }

        /**
         * @return ipAddresses
         */
        public java.util.List<IpAddresses> getIpAddresses() {
            return this.ipAddresses;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private java.util.List<IpAddresses> ipAddresses; 
            private String vSwitchId; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(ZoneMappings model) {
                this.ipAddresses = model.ipAddresses;
                this.vSwitchId = model.vSwitchId;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The list of IP addresses in the zone.</p>
             */
            public Builder ipAddresses(java.util.List<IpAddresses> ipAddresses) {
                this.ipAddresses = ipAddresses;
                return this;
            }

            /**
             * <p>The ID of the vSwitch that corresponds to the zone. Private IPv4 addresses are allocated from the CIDR block of this vSwitch.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-uf64h3tjn2xsd94mb****</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The zone ID. You can call the DescribeZones operation to query information about zones in a region.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-guangzhou-b</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public ZoneMappings build() {
                return new ZoneMappings(this);
            } 

        } 

    }
}
