// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vpc20160428.models;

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
 * {@link DescribeVpnGatewayResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeVpnGatewayResponseBody</p>
 */
public class DescribeVpnGatewayResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AutoPropagate")
    private Boolean autoPropagate;

    @com.aliyun.core.annotation.NameInMap("BusinessStatus")
    private String businessStatus;

    @com.aliyun.core.annotation.NameInMap("ChargeType")
    private String chargeType;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private Long createTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("DisasterRecoveryInternetIp")
    private String disasterRecoveryInternetIp;

    @com.aliyun.core.annotation.NameInMap("DisasterRecoveryVSwitchId")
    private String disasterRecoveryVSwitchId;

    @com.aliyun.core.annotation.NameInMap("EnableBgp")
    private Boolean enableBgp;

    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.NameInMap("EniInstanceIds")
    private EniInstanceIds eniInstanceIds;

    @com.aliyun.core.annotation.NameInMap("GatewayType")
    private String gatewayType;

    @com.aliyun.core.annotation.NameInMap("InternetIp")
    private String internetIp;

    @com.aliyun.core.annotation.NameInMap("IpsecVpn")
    private String ipsecVpn;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("NetworkType")
    private String networkType;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ReservationData")
    private ReservationData reservationData;

    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("Spec")
    private String spec;

    @com.aliyun.core.annotation.NameInMap("SslMaxConnections")
    private Long sslMaxConnections;

    @com.aliyun.core.annotation.NameInMap("SslVpn")
    private String sslVpn;

    @com.aliyun.core.annotation.NameInMap("SslVpnInternetIp")
    private String sslVpnInternetIp;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Tag")
    private String tag;

    @com.aliyun.core.annotation.NameInMap("Tags")
    private Tags tags;

    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("VpnGatewayId")
    private String vpnGatewayId;

    @com.aliyun.core.annotation.NameInMap("VpnType")
    private String vpnType;

    private DescribeVpnGatewayResponseBody(Builder builder) {
        this.autoPropagate = builder.autoPropagate;
        this.businessStatus = builder.businessStatus;
        this.chargeType = builder.chargeType;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.disasterRecoveryInternetIp = builder.disasterRecoveryInternetIp;
        this.disasterRecoveryVSwitchId = builder.disasterRecoveryVSwitchId;
        this.enableBgp = builder.enableBgp;
        this.endTime = builder.endTime;
        this.eniInstanceIds = builder.eniInstanceIds;
        this.gatewayType = builder.gatewayType;
        this.internetIp = builder.internetIp;
        this.ipsecVpn = builder.ipsecVpn;
        this.name = builder.name;
        this.networkType = builder.networkType;
        this.requestId = builder.requestId;
        this.reservationData = builder.reservationData;
        this.resourceGroupId = builder.resourceGroupId;
        this.spec = builder.spec;
        this.sslMaxConnections = builder.sslMaxConnections;
        this.sslVpn = builder.sslVpn;
        this.sslVpnInternetIp = builder.sslVpnInternetIp;
        this.status = builder.status;
        this.tag = builder.tag;
        this.tags = builder.tags;
        this.vSwitchId = builder.vSwitchId;
        this.vpcId = builder.vpcId;
        this.vpnGatewayId = builder.vpnGatewayId;
        this.vpnType = builder.vpnType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeVpnGatewayResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoPropagate
     */
    public Boolean getAutoPropagate() {
        return this.autoPropagate;
    }

    /**
     * @return businessStatus
     */
    public String getBusinessStatus() {
        return this.businessStatus;
    }

    /**
     * @return chargeType
     */
    public String getChargeType() {
        return this.chargeType;
    }

    /**
     * @return createTime
     */
    public Long getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return disasterRecoveryInternetIp
     */
    public String getDisasterRecoveryInternetIp() {
        return this.disasterRecoveryInternetIp;
    }

    /**
     * @return disasterRecoveryVSwitchId
     */
    public String getDisasterRecoveryVSwitchId() {
        return this.disasterRecoveryVSwitchId;
    }

    /**
     * @return enableBgp
     */
    public Boolean getEnableBgp() {
        return this.enableBgp;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return eniInstanceIds
     */
    public EniInstanceIds getEniInstanceIds() {
        return this.eniInstanceIds;
    }

    /**
     * @return gatewayType
     */
    public String getGatewayType() {
        return this.gatewayType;
    }

    /**
     * @return internetIp
     */
    public String getInternetIp() {
        return this.internetIp;
    }

    /**
     * @return ipsecVpn
     */
    public String getIpsecVpn() {
        return this.ipsecVpn;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return networkType
     */
    public String getNetworkType() {
        return this.networkType;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return reservationData
     */
    public ReservationData getReservationData() {
        return this.reservationData;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return spec
     */
    public String getSpec() {
        return this.spec;
    }

    /**
     * @return sslMaxConnections
     */
    public Long getSslMaxConnections() {
        return this.sslMaxConnections;
    }

    /**
     * @return sslVpn
     */
    public String getSslVpn() {
        return this.sslVpn;
    }

    /**
     * @return sslVpnInternetIp
     */
    public String getSslVpnInternetIp() {
        return this.sslVpnInternetIp;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tag
     */
    public String getTag() {
        return this.tag;
    }

    /**
     * @return tags
     */
    public Tags getTags() {
        return this.tags;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return vpnGatewayId
     */
    public String getVpnGatewayId() {
        return this.vpnGatewayId;
    }

    /**
     * @return vpnType
     */
    public String getVpnType() {
        return this.vpnType;
    }

    public static final class Builder {
        private Boolean autoPropagate; 
        private String businessStatus; 
        private String chargeType; 
        private Long createTime; 
        private String description; 
        private String disasterRecoveryInternetIp; 
        private String disasterRecoveryVSwitchId; 
        private Boolean enableBgp; 
        private Long endTime; 
        private EniInstanceIds eniInstanceIds; 
        private String gatewayType; 
        private String internetIp; 
        private String ipsecVpn; 
        private String name; 
        private String networkType; 
        private String requestId; 
        private ReservationData reservationData; 
        private String resourceGroupId; 
        private String spec; 
        private Long sslMaxConnections; 
        private String sslVpn; 
        private String sslVpnInternetIp; 
        private String status; 
        private String tag; 
        private Tags tags; 
        private String vSwitchId; 
        private String vpcId; 
        private String vpnGatewayId; 
        private String vpnType; 

        private Builder() {
        } 

        private Builder(DescribeVpnGatewayResponseBody model) {
            this.autoPropagate = model.autoPropagate;
            this.businessStatus = model.businessStatus;
            this.chargeType = model.chargeType;
            this.createTime = model.createTime;
            this.description = model.description;
            this.disasterRecoveryInternetIp = model.disasterRecoveryInternetIp;
            this.disasterRecoveryVSwitchId = model.disasterRecoveryVSwitchId;
            this.enableBgp = model.enableBgp;
            this.endTime = model.endTime;
            this.eniInstanceIds = model.eniInstanceIds;
            this.gatewayType = model.gatewayType;
            this.internetIp = model.internetIp;
            this.ipsecVpn = model.ipsecVpn;
            this.name = model.name;
            this.networkType = model.networkType;
            this.requestId = model.requestId;
            this.reservationData = model.reservationData;
            this.resourceGroupId = model.resourceGroupId;
            this.spec = model.spec;
            this.sslMaxConnections = model.sslMaxConnections;
            this.sslVpn = model.sslVpn;
            this.sslVpnInternetIp = model.sslVpnInternetIp;
            this.status = model.status;
            this.tag = model.tag;
            this.tags = model.tags;
            this.vSwitchId = model.vSwitchId;
            this.vpcId = model.vpcId;
            this.vpnGatewayId = model.vpnGatewayId;
            this.vpnType = model.vpnType;
        } 

        /**
         * <p>Specifies whether the automatic propagation feature for routing is enabled for the VPN gateway. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enabled.</p>
         * </li>
         * <li><p><strong>false</strong>: disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoPropagate(Boolean autoPropagate) {
            this.autoPropagate = autoPropagate;
            return this;
        }

        /**
         * <p>The payment status of the VPN gateway. Valid values:</p>
         * <ul>
         * <li><p><strong>Normal</strong>: normal.</p>
         * </li>
         * <li><p><strong>FinancialLocked</strong>: locked due to overdue payment.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        public Builder businessStatus(String businessStatus) {
            this.businessStatus = businessStatus;
            return this;
        }

        /**
         * <p>The billing method. Valid values:</p>
         * <p>&lt;props=&quot;intl&quot;&gt;<strong>POSTPAY</strong>: pay-as-you-go billing method.</p>
         * <p>&lt;props=&quot;partner&quot;&gt;<strong>POSTPAY</strong>: pay-as-you-go billing method.</p>
         * <p>&lt;props=&quot;china&quot;&gt;<strong>Prepay</strong>: subscription.</p>
         * 
         * <strong>example:</strong>
         * <p>Example value for the China site: Prepay. Example value for the international site: POSTPAY</p>
         */
        public Builder chargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }

        /**
         * <p>The timestamp of when the VPN gateway was created. Unit: milliseconds.</p>
         * <p>The timestamp follows the UNIX time format, which indicates the number of milliseconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1495382400000</p>
         */
        public Builder createTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the VPN gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>vpngatewaydescription</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The second IP address assigned by the system to the VPN gateway for creating IPsec-VPN connections.</p>
         * <p>This parameter is returned only for VPN gateways that support dual-tunnel IPsec-VPN connections.</p>
         * 
         * <strong>example:</strong>
         * <p>47.91.XX.XX</p>
         */
        public Builder disasterRecoveryInternetIp(String disasterRecoveryInternetIp) {
            this.disasterRecoveryInternetIp = disasterRecoveryInternetIp;
            return this;
        }

        /**
         * <p>The ID of the second vSwitch associated with the VPN gateway.</p>
         * <p>This parameter is returned only for VPN gateways that support dual-tunnel IPsec-VPN connections.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-p0w95ql6tmr2ludkt****</p>
         */
        public Builder disasterRecoveryVSwitchId(String disasterRecoveryVSwitchId) {
            this.disasterRecoveryVSwitchId = disasterRecoveryVSwitchId;
            return this;
        }

        /**
         * <p>The enabling status of the BGP feature for the VPN gateway. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enabled.</p>
         * </li>
         * <li><p><strong>false</strong>: disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableBgp(Boolean enableBgp) {
            this.enableBgp = enableBgp;
            return this;
        }

        /**
         * <p>The timestamp of when the VPN gateway expires. Unit: milliseconds.</p>
         * <p>The timestamp follows the UNIX time format, which indicates the number of milliseconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1544666102000</p>
         */
        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * EniInstanceIds.
         */
        public Builder eniInstanceIds(EniInstanceIds eniInstanceIds) {
            this.eniInstanceIds = eniInstanceIds;
            return this;
        }

        /**
         * <p>The type of the VPN gateway. Valid values:</p>
         * <ul>
         * <li><strong>Traditional</strong>: traditional VPN gateway, which supports both IPsec and SSL features.</li>
         * <li><strong>Enhanced.SiteToSite</strong>: enhanced site-to-cloud VPN gateway, which supports only the IPsec feature.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enhanced.SiteToSite</p>
         */
        public Builder gatewayType(String gatewayType) {
            this.gatewayType = gatewayType;
            return this;
        }

        /**
         * <ul>
         * <li><p>If the VPN gateway supports single-tunnel IPsec-VPN connections, this parameter indicates the IP address of the VPN gateway, which can be used to create IPsec-VPN or SSL-VPN connections.</p>
         * </li>
         * <li><p>If the VPN gateway supports dual-tunnel IPsec-VPN connections, this parameter indicates the first IP address used to create IPsec-VPN connections. It cannot be used to create SSL-VPN connections.</p>
         * <p>  If the VPN gateway supports dual-tunnel IPsec-VPN connections, the system assigns two IPsec addresses to the VPN gateway for creating dual-tunnel IPsec-VPN connections.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>47.22.XX.XX</p>
         */
        public Builder internetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }

        /**
         * <p>Specifies whether the IPsec-VPN feature is enabled. Valid values:</p>
         * <ul>
         * <li><p><strong>enable</strong>: enabled.</p>
         * </li>
         * <li><p><strong>disable</strong>: disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        public Builder ipsecVpn(String ipsecVpn) {
            this.ipsecVpn = ipsecVpn;
            return this;
        }

        /**
         * <p>The name of the VPN gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>vpngatewayname</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The network type of the VPN gateway. Valid values:</p>
         * <ul>
         * <li><strong>public</strong>: Internet-public VPN gateway.</li>
         * <li><strong>private</strong>: internal-public VPN gateway.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        public Builder networkType(String networkType) {
            this.networkType = networkType;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>27E4E088-8DE0-4672-BF5C-0A412389DB9E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The data of orders that have not taken effect.</p>
         * <blockquote>
         * <p>This parameter is returned only when <strong>IncludeReservationData</strong> is set to <strong>true</strong>.</p>
         * </blockquote>
         */
        public Builder reservationData(ReservationData reservationData) {
            this.reservationData = reservationData;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the VPN gateway belongs.</p>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/158855.html">ListResourceGroups</a> operation to query resource group information.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmzs372yg****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The bandwidth specification of the VPN gateway. Unit: Mbit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder spec(String spec) {
            this.spec = spec;
            return this;
        }

        /**
         * <p>The maximum number of concurrent SSL-VPN connections.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder sslMaxConnections(Long sslMaxConnections) {
            this.sslMaxConnections = sslMaxConnections;
            return this;
        }

        /**
         * <p>The enabling status of the SSL-VPN feature. Valid values:</p>
         * <ul>
         * <li><p><strong>enable</strong>: enabled.</p>
         * </li>
         * <li><p><strong>disable</strong>: disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        public Builder sslVpn(String sslVpn) {
            this.sslVpn = sslVpn;
            return this;
        }

        /**
         * <p>The IP address of the SSL-VPN connection.</p>
         * <p>This parameter is returned only when the SSL-VPN feature is enabled for a VPN gateway instance of the public network type that supports creating dual-tunnel pattern IPsec-VPN connections.</p>
         * 
         * <strong>example:</strong>
         * <p>47.74.XX.XX</p>
         */
        public Builder sslVpnInternetIp(String sslVpnInternetIp) {
            this.sslVpnInternetIp = sslVpnInternetIp;
            return this;
        }

        /**
         * <p>The status of the VPN gateway. Valid values:</p>
         * <ul>
         * <li><p><strong>init</strong>: initializing.</p>
         * </li>
         * <li><p><strong>provisioning</strong>: preparing.</p>
         * </li>
         * <li><p><strong>active</strong>: running.</p>
         * </li>
         * <li><p><strong>updating</strong>: updating.</p>
         * </li>
         * <li><p><strong>deleting</strong>: deleting.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>init</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The system-generated labels of the VPN gateway.</p>
         * <ul>
         * <li><strong>VpnEnableBgp</strong>: specifies whether the VPN gateway supports the BGP feature.<ul>
         * <li><strong>true</strong>: supported.</li>
         * <li><strong>false</strong>: not supported.</li>
         * </ul>
         * </li>
         * <li><strong>VisuallySsl</strong>: specifies whether the VPN gateway supports viewing the connection information of SSL clients.<ul>
         * <li><strong>true</strong>: supported.</li>
         * <li><strong>false</strong>: not supported.</li>
         * </ul>
         * </li>
         * <li><strong>PbrPriority</strong>: specifies whether the VPN gateway supports configuring policy priority for policy-based routing.<ul>
         * <li><strong>true</strong>: supported.</li>
         * <li><strong>false</strong>: not supported.</li>
         * </ul>
         * </li>
         * <li><strong>VpnNewImage</strong>: specifies whether the VPN gateway is a new-type VPN gateway.<ul>
         * <li><strong>true</strong>: yes.</li>
         * <li><strong>false</strong>: no.</li>
         * </ul>
         * </li>
         * <li><strong>description</strong>: the description of the VPN gateway, for internal system use only.</li>
         * <li><strong>VpnVersion</strong>: the version number of the VPN gateway.</li>
         * <li><strong>IDaaSNewVersion</strong>: specifies whether the VPN gateway supports attaching an EIAM 2.0 instance.<ul>
         * <li><strong>true</strong>: supported.</li>
         * <li><strong>false</strong>: not supported.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;VpnEnableBgp&quot;:&quot;true&quot;,&quot;VisuallySsl&quot;:&quot;true&quot;,&quot;PbrPriority&quot;:&quot;true&quot;,&quot;VpnNewImage&quot;:&quot;true&quot;,&quot;description&quot;:&quot;Forwarding 1.3.24&quot;,&quot;VpnVersion&quot;:&quot;v1.2.4&quot;,&quot;IDaaSNewVersion&quot;:&quot;true&quot;}</p>
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * Tags.
         */
        public Builder tags(Tags tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The ID of the vSwitch to which the VPN gateway belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1dmzugdikc6hdgx****</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The ID of the VPC to which the VPN gateway belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp19m2yx1m5q0avyq****</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The instance ID of the VPN gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>vpn-bp1r3v1xqkl0w519g****</p>
         */
        public Builder vpnGatewayId(String vpnGatewayId) {
            this.vpnGatewayId = vpnGatewayId;
            return this;
        }

        /**
         * <p>&lt;props=&quot;intl&quot;&gt;The type of the VPN gateway. Valid value: <strong>Normal</strong>, which indicates a standard VPN gateway.</p>
         * <p>&lt;props=&quot;china&quot;&gt;</p>
         * <p>The type of the VPN gateway. Valid values:</p>
         * <ul>
         * <li><p><strong>Normal</strong>: standard VPN gateway.</p>
         * </li>
         * <li><p><strong>NationalStandard</strong>: National Standard VPN gateway.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        public Builder vpnType(String vpnType) {
            this.vpnType = vpnType;
            return this;
        }

        public DescribeVpnGatewayResponseBody build() {
            return new DescribeVpnGatewayResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeVpnGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeVpnGatewayResponseBody</p>
     */
    public static class EniInstanceIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EniInstanceId")
        private java.util.List<String> eniInstanceId;

        private EniInstanceIds(Builder builder) {
            this.eniInstanceId = builder.eniInstanceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EniInstanceIds create() {
            return builder().build();
        }

        /**
         * @return eniInstanceId
         */
        public java.util.List<String> getEniInstanceId() {
            return this.eniInstanceId;
        }

        public static final class Builder {
            private java.util.List<String> eniInstanceId; 

            private Builder() {
            } 

            private Builder(EniInstanceIds model) {
                this.eniInstanceId = model.eniInstanceId;
            } 

            /**
             * EniInstanceId.
             */
            public Builder eniInstanceId(java.util.List<String> eniInstanceId) {
                this.eniInstanceId = eniInstanceId;
                return this;
            }

            public EniInstanceIds build() {
                return new EniInstanceIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeVpnGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeVpnGatewayResponseBody</p>
     */
    public static class ReservationData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReservationEndTime")
        private String reservationEndTime;

        @com.aliyun.core.annotation.NameInMap("ReservationIpsec")
        private String reservationIpsec;

        @com.aliyun.core.annotation.NameInMap("ReservationMaxConnections")
        private Integer reservationMaxConnections;

        @com.aliyun.core.annotation.NameInMap("ReservationOrderType")
        private String reservationOrderType;

        @com.aliyun.core.annotation.NameInMap("ReservationSpec")
        private String reservationSpec;

        @com.aliyun.core.annotation.NameInMap("ReservationSsl")
        private String reservationSsl;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private ReservationData(Builder builder) {
            this.reservationEndTime = builder.reservationEndTime;
            this.reservationIpsec = builder.reservationIpsec;
            this.reservationMaxConnections = builder.reservationMaxConnections;
            this.reservationOrderType = builder.reservationOrderType;
            this.reservationSpec = builder.reservationSpec;
            this.reservationSsl = builder.reservationSsl;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReservationData create() {
            return builder().build();
        }

        /**
         * @return reservationEndTime
         */
        public String getReservationEndTime() {
            return this.reservationEndTime;
        }

        /**
         * @return reservationIpsec
         */
        public String getReservationIpsec() {
            return this.reservationIpsec;
        }

        /**
         * @return reservationMaxConnections
         */
        public Integer getReservationMaxConnections() {
            return this.reservationMaxConnections;
        }

        /**
         * @return reservationOrderType
         */
        public String getReservationOrderType() {
            return this.reservationOrderType;
        }

        /**
         * @return reservationSpec
         */
        public String getReservationSpec() {
            return this.reservationSpec;
        }

        /**
         * @return reservationSsl
         */
        public String getReservationSsl() {
            return this.reservationSsl;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String reservationEndTime; 
            private String reservationIpsec; 
            private Integer reservationMaxConnections; 
            private String reservationOrderType; 
            private String reservationSpec; 
            private String reservationSsl; 
            private String status; 

            private Builder() {
            } 

            private Builder(ReservationData model) {
                this.reservationEndTime = model.reservationEndTime;
                this.reservationIpsec = model.reservationIpsec;
                this.reservationMaxConnections = model.reservationMaxConnections;
                this.reservationOrderType = model.reservationOrderType;
                this.reservationSpec = model.reservationSpec;
                this.reservationSsl = model.reservationSsl;
                this.status = model.status;
            } 

            /**
             * <p>If the order type is <strong>TEMP_UPGRADE</strong> (temporary upgrade), this parameter indicates the time when the temporary upgrade is rolled back.</p>
             * <p>If the order type is <strong>RENEWCHANGE</strong> (renewal with specification change) or <strong>RENEW</strong> (renewal), this parameter indicates the time when the renewal or renewal with specification change takes effect.</p>
             * <p>The time follows the ISO 8601 standard in the yyyy-MM-ddTHH:mm:ssZ format. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-07-20T16:00:00Z</p>
             */
            public Builder reservationEndTime(String reservationEndTime) {
                this.reservationEndTime = reservationEndTime;
                return this;
            }

            /**
             * <p>The enabling status of the IPsec-VPN feature for the order that has not taken effect. Valid values:</p>
             * <ul>
             * <li><p><strong>enable</strong>: enabled.</p>
             * </li>
             * <li><p><strong>disable</strong>: disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder reservationIpsec(String reservationIpsec) {
                this.reservationIpsec = reservationIpsec;
                return this;
            }

            /**
             * <p>The maximum number of concurrent SSL-VPN connections for the order that has not taken effect.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder reservationMaxConnections(Integer reservationMaxConnections) {
                this.reservationMaxConnections = reservationMaxConnections;
                return this;
            }

            /**
             * <p>The type of the order that has not taken effect. Valid values:</p>
             * <ul>
             * <li><p><strong>RENEWCHANGE</strong>: renewal with specification change.</p>
             * </li>
             * <li><p><strong>TEMP_UPGRADE</strong>: temporary upgrade.</p>
             * </li>
             * <li><p><strong>RENEW</strong>: renewal.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TEMP_UPGRADE</p>
             */
            public Builder reservationOrderType(String reservationOrderType) {
                this.reservationOrderType = reservationOrderType;
                return this;
            }

            /**
             * <p>The bandwidth specification of the order that has not taken effect. Unit: Mbit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder reservationSpec(String reservationSpec) {
                this.reservationSpec = reservationSpec;
                return this;
            }

            /**
             * <p>The enabling status of the SSL-VPN feature for the order that has not taken effect. Valid values:</p>
             * <ul>
             * <li><p><strong>enable</strong>: enabled.</p>
             * </li>
             * <li><p><strong>disable</strong>: disabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder reservationSsl(String reservationSsl) {
                this.reservationSsl = reservationSsl;
                return this;
            }

            /**
             * <p>The status of the order that has not taken effect. Valid values:</p>
             * <ul>
             * <li><p><strong>1</strong>: The renewal or renewal with specification change order has not taken effect.</p>
             * </li>
             * <li><p><strong>2</strong>: The temporary upgrade order has taken effect. After the restoration time is reached, the system restores the specifications of the VPN gateway to the specifications before the temporary upgrade. In this case, <strong>ReservationIpsec</strong>, <strong>ReservationMaxConnections</strong>, <strong>ReservationSpec</strong>, and <strong>ReservationSsl</strong> indicate the specifications of the VPN gateway before the temporary upgrade.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public ReservationData build() {
                return new ReservationData(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeVpnGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeVpnGatewayResponseBody</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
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

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * Key.
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * Value.
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeVpnGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeVpnGatewayResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Tag")
        private java.util.List<Tag> tag;

        private Tags(Builder builder) {
            this.tag = builder.tag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tag
         */
        public java.util.List<Tag> getTag() {
            return this.tag;
        }

        public static final class Builder {
            private java.util.List<Tag> tag; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tag = model.tag;
            } 

            /**
             * <p>The system-generated labels of the VPN gateway.</p>
             * <ul>
             * <li><strong>VpnEnableBgp</strong>: specifies whether the VPN gateway supports the BGP feature.<ul>
             * <li><strong>true</strong>: supported.</li>
             * <li><strong>false</strong>: not supported.</li>
             * </ul>
             * </li>
             * <li><strong>VisuallySsl</strong>: specifies whether the VPN gateway supports viewing the connection information of SSL clients.<ul>
             * <li><strong>true</strong>: supported.</li>
             * <li><strong>false</strong>: not supported.</li>
             * </ul>
             * </li>
             * <li><strong>PbrPriority</strong>: specifies whether the VPN gateway supports configuring policy priority for policy-based routing.<ul>
             * <li><strong>true</strong>: supported.</li>
             * <li><strong>false</strong>: not supported.</li>
             * </ul>
             * </li>
             * <li><strong>VpnNewImage</strong>: specifies whether the VPN gateway is a new-type VPN gateway.<ul>
             * <li><strong>true</strong>: yes.</li>
             * <li><strong>false</strong>: no.</li>
             * </ul>
             * </li>
             * <li><strong>description</strong>: the description of the VPN gateway, for internal system use only.</li>
             * <li><strong>VpnVersion</strong>: the version number of the VPN gateway.</li>
             * <li><strong>IDaaSNewVersion</strong>: specifies whether the VPN gateway supports attaching an EIAM 2.0 instance.<ul>
             * <li><strong>true</strong>: supported.</li>
             * <li><strong>false</strong>: not supported.</li>
             * </ul>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>{&quot;VpnEnableBgp&quot;:&quot;true&quot;,&quot;VisuallySsl&quot;:&quot;true&quot;,&quot;PbrPriority&quot;:&quot;true&quot;,&quot;VpnNewImage&quot;:&quot;true&quot;,&quot;description&quot;:&quot;Forwarding 1.3.24&quot;,&quot;VpnVersion&quot;:&quot;v1.2.4&quot;,&quot;IDaaSNewVersion&quot;:&quot;true&quot;}</p>
             */
            public Builder tag(java.util.List<Tag> tag) {
                this.tag = tag;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
}
