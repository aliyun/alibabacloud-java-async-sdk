// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribeCloudGtmInstanceConfigFullInfoResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCloudGtmInstanceConfigFullInfoResponseBody</p>
 */
public class DescribeCloudGtmInstanceConfigFullInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AddressPoolLbStrategy")
    private String addressPoolLbStrategy;

    @com.aliyun.core.annotation.NameInMap("AddressPools")
    private AddressPools addressPools;

    @com.aliyun.core.annotation.NameInMap("AlertConfig")
    private String alertConfig;

    @com.aliyun.core.annotation.NameInMap("AlertGroup")
    private String alertGroup;

    @com.aliyun.core.annotation.NameInMap("AvailableStatus")
    private String availableStatus;

    @com.aliyun.core.annotation.NameInMap("CommodityCode")
    private String commodityCode;

    @com.aliyun.core.annotation.NameInMap("ConfigId")
    private String configId;

    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
    private Long createTimestamp;

    @com.aliyun.core.annotation.NameInMap("EnableStatus")
    private String enableStatus;

    @com.aliyun.core.annotation.NameInMap("HealthStatus")
    private String healthStatus;

    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ScheduleDomainName")
    private String scheduleDomainName;

    @com.aliyun.core.annotation.NameInMap("ScheduleHostname")
    private String scheduleHostname;

    @com.aliyun.core.annotation.NameInMap("ScheduleRrType")
    private String scheduleRrType;

    @com.aliyun.core.annotation.NameInMap("ScheduleZoneMode")
    private String scheduleZoneMode;

    @com.aliyun.core.annotation.NameInMap("ScheduleZoneName")
    private String scheduleZoneName;

    @com.aliyun.core.annotation.NameInMap("SequenceLbStrategyMode")
    private String sequenceLbStrategyMode;

    @com.aliyun.core.annotation.NameInMap("Ttl")
    private Integer ttl;

    @com.aliyun.core.annotation.NameInMap("UpdateTime")
    private String updateTime;

    @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
    private Long updateTimestamp;

    @com.aliyun.core.annotation.NameInMap("VersionCode")
    private String versionCode;

    private DescribeCloudGtmInstanceConfigFullInfoResponseBody(Builder builder) {
        this.addressPoolLbStrategy = builder.addressPoolLbStrategy;
        this.addressPools = builder.addressPools;
        this.alertConfig = builder.alertConfig;
        this.alertGroup = builder.alertGroup;
        this.availableStatus = builder.availableStatus;
        this.commodityCode = builder.commodityCode;
        this.configId = builder.configId;
        this.createTime = builder.createTime;
        this.createTimestamp = builder.createTimestamp;
        this.enableStatus = builder.enableStatus;
        this.healthStatus = builder.healthStatus;
        this.instanceId = builder.instanceId;
        this.instanceName = builder.instanceName;
        this.remark = builder.remark;
        this.requestId = builder.requestId;
        this.scheduleDomainName = builder.scheduleDomainName;
        this.scheduleHostname = builder.scheduleHostname;
        this.scheduleRrType = builder.scheduleRrType;
        this.scheduleZoneMode = builder.scheduleZoneMode;
        this.scheduleZoneName = builder.scheduleZoneName;
        this.sequenceLbStrategyMode = builder.sequenceLbStrategyMode;
        this.ttl = builder.ttl;
        this.updateTime = builder.updateTime;
        this.updateTimestamp = builder.updateTimestamp;
        this.versionCode = builder.versionCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCloudGtmInstanceConfigFullInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addressPoolLbStrategy
     */
    public String getAddressPoolLbStrategy() {
        return this.addressPoolLbStrategy;
    }

    /**
     * @return addressPools
     */
    public AddressPools getAddressPools() {
        return this.addressPools;
    }

    /**
     * @return alertConfig
     */
    public String getAlertConfig() {
        return this.alertConfig;
    }

    /**
     * @return alertGroup
     */
    public String getAlertGroup() {
        return this.alertGroup;
    }

    /**
     * @return availableStatus
     */
    public String getAvailableStatus() {
        return this.availableStatus;
    }

    /**
     * @return commodityCode
     */
    public String getCommodityCode() {
        return this.commodityCode;
    }

    /**
     * @return configId
     */
    public String getConfigId() {
        return this.configId;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return createTimestamp
     */
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    /**
     * @return enableStatus
     */
    public String getEnableStatus() {
        return this.enableStatus;
    }

    /**
     * @return healthStatus
     */
    public String getHealthStatus() {
        return this.healthStatus;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scheduleDomainName
     */
    public String getScheduleDomainName() {
        return this.scheduleDomainName;
    }

    /**
     * @return scheduleHostname
     */
    public String getScheduleHostname() {
        return this.scheduleHostname;
    }

    /**
     * @return scheduleRrType
     */
    public String getScheduleRrType() {
        return this.scheduleRrType;
    }

    /**
     * @return scheduleZoneMode
     */
    public String getScheduleZoneMode() {
        return this.scheduleZoneMode;
    }

    /**
     * @return scheduleZoneName
     */
    public String getScheduleZoneName() {
        return this.scheduleZoneName;
    }

    /**
     * @return sequenceLbStrategyMode
     */
    public String getSequenceLbStrategyMode() {
        return this.sequenceLbStrategyMode;
    }

    /**
     * @return ttl
     */
    public Integer getTtl() {
        return this.ttl;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    /**
     * @return updateTimestamp
     */
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    /**
     * @return versionCode
     */
    public String getVersionCode() {
        return this.versionCode;
    }

    public static final class Builder {
        private String addressPoolLbStrategy; 
        private AddressPools addressPools; 
        private String alertConfig; 
        private String alertGroup; 
        private String availableStatus; 
        private String commodityCode; 
        private String configId; 
        private String createTime; 
        private Long createTimestamp; 
        private String enableStatus; 
        private String healthStatus; 
        private String instanceId; 
        private String instanceName; 
        private String remark; 
        private String requestId; 
        private String scheduleDomainName; 
        private String scheduleHostname; 
        private String scheduleRrType; 
        private String scheduleZoneMode; 
        private String scheduleZoneName; 
        private String sequenceLbStrategyMode; 
        private Integer ttl; 
        private String updateTime; 
        private Long updateTimestamp; 
        private String versionCode; 

        private Builder() {
        } 

        private Builder(DescribeCloudGtmInstanceConfigFullInfoResponseBody model) {
            this.addressPoolLbStrategy = model.addressPoolLbStrategy;
            this.addressPools = model.addressPools;
            this.alertConfig = model.alertConfig;
            this.alertGroup = model.alertGroup;
            this.availableStatus = model.availableStatus;
            this.commodityCode = model.commodityCode;
            this.configId = model.configId;
            this.createTime = model.createTime;
            this.createTimestamp = model.createTimestamp;
            this.enableStatus = model.enableStatus;
            this.healthStatus = model.healthStatus;
            this.instanceId = model.instanceId;
            this.instanceName = model.instanceName;
            this.remark = model.remark;
            this.requestId = model.requestId;
            this.scheduleDomainName = model.scheduleDomainName;
            this.scheduleHostname = model.scheduleHostname;
            this.scheduleRrType = model.scheduleRrType;
            this.scheduleZoneMode = model.scheduleZoneMode;
            this.scheduleZoneName = model.scheduleZoneName;
            this.sequenceLbStrategyMode = model.sequenceLbStrategyMode;
            this.ttl = model.ttl;
            this.updateTime = model.updateTime;
            this.updateTimestamp = model.updateTimestamp;
            this.versionCode = model.versionCode;
        } 

        /**
         * <p>The load balancing policy among address pools. Valid values:</p>
         * <ul>
         * <li><p>round_robin: round-robin. For DNS queries from any source, all address pools are returned, and the address pools are rotated and sorted each time.</p>
         * </li>
         * <li><p>sequence: sequence. For DNS queries from any source, the address pool with the smaller sequence number is returned. The sequence number indicates the priority of the address pool. A smaller sequence number indicates a higher priority. If the address pool with the smaller sequence number is unavailable, the address pool with the next smaller sequence number is returned.</p>
         * </li>
         * <li><p>weight: weight. You can set different weight values for each address pool to return address pools based on the weight ratio for DNS queries.</p>
         * </li>
         * <li><p>source_nearest: nearest access. This is the intelligent DNS resolution feature. GTM can return different address pools based on the source of the DNS query to achieve nearest access for users.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>round_robin</p>
         */
        public Builder addressPoolLbStrategy(String addressPoolLbStrategy) {
            this.addressPoolLbStrategy = addressPoolLbStrategy;
            return this;
        }

        /**
         * AddressPools.
         */
        public Builder addressPools(AddressPools addressPools) {
            this.addressPools = addressPools;
            return this;
        }

        /**
         * <p>The alert notification configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;NoticeType&quot;:&quot;addr_alert&quot;,&quot;SmsNotice&quot;:true,&quot;EmailNotice&quot;:true,&quot;DingtalkNotice&quot;:true},{&quot;NoticeType&quot;:&quot;addr_resume&quot;,&quot;SmsNotice&quot;:true,&quot;EmailNotice&quot;:true,&quot;DingtalkNotice&quot;:true},{&quot;NoticeType&quot;:&quot;addr_pool_unavailable&quot;,&quot;SmsNotice&quot;:true,&quot;EmailNotice&quot;:true,&quot;DingtalkNotice&quot;:true},{&quot;NoticeType&quot;:&quot;addr_pool_available&quot;,&quot;SmsNotice&quot;:true,&quot;EmailNotice&quot;:true,&quot;DingtalkNotice&quot;:true}]&quot;</p>
         */
        public Builder alertConfig(String alertConfig) {
            this.alertConfig = alertConfig;
            return this;
        }

        /**
         * <p>The alert notification group.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Alibaba Cloud account alert contact&quot;]</p>
         */
        public Builder alertGroup(String alertGroup) {
            this.alertGroup = alertGroup;
            return this;
        }

        /**
         * <p>The service availability status of the domain name instance. Valid values:</p>
         * <ul>
         * <li><p>available: available. The domain name is <strong>enabled</strong> and its health status is <strong>normal</strong>. The service availability status of the access domain name is <strong>available</strong>.</p>
         * </li>
         * <li><p>unavailable: unavailable. The domain name is <strong>disabled</strong> or its health status is <strong>abnormal</strong>. The service availability status of the access domain name is <strong>unavailable</strong>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>available</p>
         */
        public Builder availableStatus(String availableStatus) {
            this.availableStatus = availableStatus;
            return this;
        }

        /**
         * <p>The commodity code. Valid values:</p>
         * <ul>
         * <li><p>dns_gtm_public_cn: the commodity code for the China site.</p>
         * </li>
         * <li><p>dns_gtm_public_intl: the commodity code for the international site.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>dns_gtm_public_cn</p>
         */
        public Builder commodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }

        /**
         * <p>The ID of the domain name instance configuration.
         * If the same access domain name and the same GTM instance are configured with both A and AAAA records, two domain name instance configurations are generated for the GTM instance. The ConfigId uniquely identifies a domain name instance configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Config-000****</p>
         */
        public Builder configId(String configId) {
            this.configId = configId;
            return this;
        }

        /**
         * <p>The time when the instance was created. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-15T01:46Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The timestamp of when the instance was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        public Builder createTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }

        /**
         * <p>The enablement status of the domain name instance. Valid values:</p>
         * <ul>
         * <li><p>enable: enabled. The intelligent scheduling policy of the GTM instance takes effect.</p>
         * </li>
         * <li><p>disable: disabled. The intelligent scheduling policy of the GTM instance is unavailable.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        public Builder enableStatus(String enableStatus) {
            this.enableStatus = enableStatus;
            return this;
        }

        /**
         * <p>The health status of the domain name instance. Valid values:</p>
         * <ul>
         * <li><p>ok: normal. All address pools referenced by the access domain name are available.</p>
         * </li>
         * <li><p>ok_alert: warning. Some address pools referenced by the access domain name are unavailable. In the warning state, available address pools are resolved normally, and unavailable address pools stop being resolved.</p>
         * </li>
         * <li><p>exceptional: abnormal. All address pools referenced by the access domain name are unavailable. In this case, addresses in the non-empty address pool with the smaller sequence number referenced by the instance are used for fallback resolution to help the client obtain the resolution result as much as possible.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ok</p>
         */
        public Builder healthStatus(String healthStatus) {
            this.healthStatus = healthStatus;
            return this;
        }

        /**
         * <p>The instance ID of the Global Traffic Manager (GTM) 3.0.</p>
         * 
         * <strong>example:</strong>
         * <p>gtm-cn-wwo3a3h****</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The name of the scheduling instance.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder instanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The remark of the domain name instance configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>29D0F8F8-5499-4F6C-9FDC-1EE13BF55925</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The GTM access domain name. The format is the host record of the access domain name (the value of the ScheduleHostname parameter) plus the primary domain or subdomain (the value of the ScheduleZoneName parameter).</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder scheduleDomainName(String scheduleDomainName) {
            this.scheduleDomainName = scheduleDomainName;
            return this;
        }

        /**
         * <p>The host record of the GTM access domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>www</p>
         */
        public Builder scheduleHostname(String scheduleHostname) {
            this.scheduleHostname = scheduleHostname;
            return this;
        }

        /**
         * <p>The DNS record type of the scheduling domain name. Valid values:</p>
         * <ul>
         * <li><p>A: IPv4 address</p>
         * </li>
         * <li><p>AAAA: IPv6 address</p>
         * </li>
         * <li><p>CNAME: domain name</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        public Builder scheduleRrType(String scheduleRrType) {
            this.scheduleRrType = scheduleRrType;
            return this;
        }

        /**
         * <p>The allocation mode for the access domain name. Valid values:</p>
         * <ul>
         * <li><p>custom: custom access domain name. You can specify a custom host record and associate it with the primary domain or subdomain under the account to which the GTM instance belongs to generate the access domain name.</p>
         * </li>
         * <li><p>sys_assign: system-allocated access domain name. This feature is no longer supported. Do not select this mode.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder scheduleZoneMode(String scheduleZoneMode) {
            this.scheduleZoneMode = scheduleZoneMode;
            return this;
        }

        /**
         * <p>The primary domain (example.com) or subdomain (a.example.com) of the GTM access domain name. Generally, this is a domain name hosted in the authoritative resolution of the Alibaba Cloud DNS console under the account to which the GTM instance belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder scheduleZoneName(String scheduleZoneName) {
            this.scheduleZoneName = scheduleZoneName;
            return this;
        }

        /**
         * <p>The service mode when a preceding resource recovers from an exception and the load balancing policy among address pools is set to sequence. Valid values:</p>
         * <ul>
         * <li><p>preemptive: preemptive mode. When the preceding resource recovers, the address pool with the smaller sequence number is preferentially used.</p>
         * </li>
         * <li><p>non_preemptive: non-preemptive mode. When the preceding resource recovers, the current address pool is still used.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>preemptive</p>
         */
        public Builder sequenceLbStrategyMode(String sequenceLbStrategyMode) {
            this.sequenceLbStrategyMode = sequenceLbStrategyMode;
            return this;
        }

        /**
         * <p>The global time-to-live (TTL) in seconds. This is the TTL value for resolving the access domain name to the addresses in the address pool. It affects the cache duration of the DNS record in the local DNS of the ISP. Custom TTL values are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder ttl(Integer ttl) {
            this.ttl = ttl;
            return this;
        }

        /**
         * <p>The time when the instance was last updated. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-15T01:46Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The timestamp of when the instance was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        /**
         * <p>The edition of the GTM 3.0 instance. Valid values:</p>
         * <ul>
         * <li><p>standard: Standard Edition</p>
         * </li>
         * <li><p>ultimate: Ultimate Edition</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ultimate</p>
         */
        public Builder versionCode(String versionCode) {
            this.versionCode = versionCode;
            return this;
        }

        public DescribeCloudGtmInstanceConfigFullInfoResponseBody build() {
            return new DescribeCloudGtmInstanceConfigFullInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCloudGtmInstanceConfigFullInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmInstanceConfigFullInfoResponseBody</p>
     */
    public static class RequestSource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RequestSource")
        private java.util.List<String> requestSource;

        private RequestSource(Builder builder) {
            this.requestSource = builder.requestSource;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RequestSource create() {
            return builder().build();
        }

        /**
         * @return requestSource
         */
        public java.util.List<String> getRequestSource() {
            return this.requestSource;
        }

        public static final class Builder {
            private java.util.List<String> requestSource; 

            private Builder() {
            } 

            private Builder(RequestSource model) {
                this.requestSource = model.requestSource;
            } 

            /**
             * RequestSource.
             */
            public Builder requestSource(java.util.List<String> requestSource) {
                this.requestSource = requestSource;
                return this;
            }

            public RequestSource build() {
                return new RequestSource(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudGtmInstanceConfigFullInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmInstanceConfigFullInfoResponseBody</p>
     */
    public static class Address extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Address")
        private String address;

        @com.aliyun.core.annotation.NameInMap("AddressId")
        private String addressId;

        @com.aliyun.core.annotation.NameInMap("AttributeInfo")
        private String attributeInfo;

        @com.aliyun.core.annotation.NameInMap("AvailableMode")
        private String availableMode;

        @com.aliyun.core.annotation.NameInMap("AvailableStatus")
        private String availableStatus;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("EnableStatus")
        private String enableStatus;

        @com.aliyun.core.annotation.NameInMap("HealthJudgement")
        private String healthJudgement;

        @com.aliyun.core.annotation.NameInMap("HealthStatus")
        private String healthStatus;

        @com.aliyun.core.annotation.NameInMap("ManualAvailableStatus")
        private String manualAvailableStatus;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("RequestSource")
        private RequestSource requestSource;

        @com.aliyun.core.annotation.NameInMap("SeqNonPreemptiveSchedule")
        private Boolean seqNonPreemptiveSchedule;

        @com.aliyun.core.annotation.NameInMap("SerialNumber")
        private Integer serialNumber;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
        private Long updateTimestamp;

        @com.aliyun.core.annotation.NameInMap("WeightValue")
        private Integer weightValue;

        private Address(Builder builder) {
            this.address = builder.address;
            this.addressId = builder.addressId;
            this.attributeInfo = builder.attributeInfo;
            this.availableMode = builder.availableMode;
            this.availableStatus = builder.availableStatus;
            this.createTime = builder.createTime;
            this.createTimestamp = builder.createTimestamp;
            this.enableStatus = builder.enableStatus;
            this.healthJudgement = builder.healthJudgement;
            this.healthStatus = builder.healthStatus;
            this.manualAvailableStatus = builder.manualAvailableStatus;
            this.name = builder.name;
            this.remark = builder.remark;
            this.requestSource = builder.requestSource;
            this.seqNonPreemptiveSchedule = builder.seqNonPreemptiveSchedule;
            this.serialNumber = builder.serialNumber;
            this.type = builder.type;
            this.updateTime = builder.updateTime;
            this.updateTimestamp = builder.updateTimestamp;
            this.weightValue = builder.weightValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Address create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return addressId
         */
        public String getAddressId() {
            return this.addressId;
        }

        /**
         * @return attributeInfo
         */
        public String getAttributeInfo() {
            return this.attributeInfo;
        }

        /**
         * @return availableMode
         */
        public String getAvailableMode() {
            return this.availableMode;
        }

        /**
         * @return availableStatus
         */
        public String getAvailableStatus() {
            return this.availableStatus;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return createTimestamp
         */
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        /**
         * @return enableStatus
         */
        public String getEnableStatus() {
            return this.enableStatus;
        }

        /**
         * @return healthJudgement
         */
        public String getHealthJudgement() {
            return this.healthJudgement;
        }

        /**
         * @return healthStatus
         */
        public String getHealthStatus() {
            return this.healthStatus;
        }

        /**
         * @return manualAvailableStatus
         */
        public String getManualAvailableStatus() {
            return this.manualAvailableStatus;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return requestSource
         */
        public RequestSource getRequestSource() {
            return this.requestSource;
        }

        /**
         * @return seqNonPreemptiveSchedule
         */
        public Boolean getSeqNonPreemptiveSchedule() {
            return this.seqNonPreemptiveSchedule;
        }

        /**
         * @return serialNumber
         */
        public Integer getSerialNumber() {
            return this.serialNumber;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return updateTimestamp
         */
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        /**
         * @return weightValue
         */
        public Integer getWeightValue() {
            return this.weightValue;
        }

        public static final class Builder {
            private String address; 
            private String addressId; 
            private String attributeInfo; 
            private String availableMode; 
            private String availableStatus; 
            private String createTime; 
            private Long createTimestamp; 
            private String enableStatus; 
            private String healthJudgement; 
            private String healthStatus; 
            private String manualAvailableStatus; 
            private String name; 
            private String remark; 
            private RequestSource requestSource; 
            private Boolean seqNonPreemptiveSchedule; 
            private Integer serialNumber; 
            private String type; 
            private String updateTime; 
            private Long updateTimestamp; 
            private Integer weightValue; 

            private Builder() {
            } 

            private Builder(Address model) {
                this.address = model.address;
                this.addressId = model.addressId;
                this.attributeInfo = model.attributeInfo;
                this.availableMode = model.availableMode;
                this.availableStatus = model.availableStatus;
                this.createTime = model.createTime;
                this.createTimestamp = model.createTimestamp;
                this.enableStatus = model.enableStatus;
                this.healthJudgement = model.healthJudgement;
                this.healthStatus = model.healthStatus;
                this.manualAvailableStatus = model.manualAvailableStatus;
                this.name = model.name;
                this.remark = model.remark;
                this.requestSource = model.requestSource;
                this.seqNonPreemptiveSchedule = model.seqNonPreemptiveSchedule;
                this.serialNumber = model.serialNumber;
                this.type = model.type;
                this.updateTime = model.updateTime;
                this.updateTimestamp = model.updateTimestamp;
                this.weightValue = model.weightValue;
            } 

            /**
             * Address.
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * AddressId.
             */
            public Builder addressId(String addressId) {
                this.addressId = addressId;
                return this;
            }

            /**
             * AttributeInfo.
             */
            public Builder attributeInfo(String attributeInfo) {
                this.attributeInfo = attributeInfo;
                return this;
            }

            /**
             * AvailableMode.
             */
            public Builder availableMode(String availableMode) {
                this.availableMode = availableMode;
                return this;
            }

            /**
             * <p>The service availability status of the domain name instance. Valid values:</p>
             * <ul>
             * <li><p>available: available. The domain name is <strong>enabled</strong> and its health status is <strong>normal</strong>. The service availability status of the access domain name is <strong>available</strong>.</p>
             * </li>
             * <li><p>unavailable: unavailable. The domain name is <strong>disabled</strong> or its health status is <strong>abnormal</strong>. The service availability status of the access domain name is <strong>unavailable</strong>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>available</p>
             */
            public Builder availableStatus(String availableStatus) {
                this.availableStatus = availableStatus;
                return this;
            }

            /**
             * <p>The time when the instance was created. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-15T01:46Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The timestamp of when the instance was created.</p>
             * 
             * <strong>example:</strong>
             * <p>1527690629357</p>
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * <p>The enablement status of the domain name instance. Valid values:</p>
             * <ul>
             * <li><p>enable: enabled. The intelligent scheduling policy of the GTM instance takes effect.</p>
             * </li>
             * <li><p>disable: disabled. The intelligent scheduling policy of the GTM instance is unavailable.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder enableStatus(String enableStatus) {
                this.enableStatus = enableStatus;
                return this;
            }

            /**
             * HealthJudgement.
             */
            public Builder healthJudgement(String healthJudgement) {
                this.healthJudgement = healthJudgement;
                return this;
            }

            /**
             * <p>The health status of the domain name instance. Valid values:</p>
             * <ul>
             * <li><p>ok: normal. All address pools referenced by the access domain name are available.</p>
             * </li>
             * <li><p>ok_alert: warning. Some address pools referenced by the access domain name are unavailable. In the warning state, available address pools are resolved normally, and unavailable address pools stop being resolved.</p>
             * </li>
             * <li><p>exceptional: abnormal. All address pools referenced by the access domain name are unavailable. In this case, addresses in the non-empty address pool with the smaller sequence number referenced by the instance are used for fallback resolution to help the client obtain the resolution result as much as possible.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ok</p>
             */
            public Builder healthStatus(String healthStatus) {
                this.healthStatus = healthStatus;
                return this;
            }

            /**
             * ManualAvailableStatus.
             */
            public Builder manualAvailableStatus(String manualAvailableStatus) {
                this.manualAvailableStatus = manualAvailableStatus;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The remark of the domain name instance configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * RequestSource.
             */
            public Builder requestSource(RequestSource requestSource) {
                this.requestSource = requestSource;
                return this;
            }

            /**
             * SeqNonPreemptiveSchedule.
             */
            public Builder seqNonPreemptiveSchedule(Boolean seqNonPreemptiveSchedule) {
                this.seqNonPreemptiveSchedule = seqNonPreemptiveSchedule;
                return this;
            }

            /**
             * SerialNumber.
             */
            public Builder serialNumber(Integer serialNumber) {
                this.serialNumber = serialNumber;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The time when the instance was last updated. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-15T01:46Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The timestamp of when the instance was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>1527690629357</p>
             */
            public Builder updateTimestamp(Long updateTimestamp) {
                this.updateTimestamp = updateTimestamp;
                return this;
            }

            /**
             * WeightValue.
             */
            public Builder weightValue(Integer weightValue) {
                this.weightValue = weightValue;
                return this;
            }

            public Address build() {
                return new Address(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudGtmInstanceConfigFullInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmInstanceConfigFullInfoResponseBody</p>
     */
    public static class Addresses extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Address")
        private java.util.List<Address> address;

        private Addresses(Builder builder) {
            this.address = builder.address;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Addresses create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public java.util.List<Address> getAddress() {
            return this.address;
        }

        public static final class Builder {
            private java.util.List<Address> address; 

            private Builder() {
            } 

            private Builder(Addresses model) {
                this.address = model.address;
            } 

            /**
             * Address.
             */
            public Builder address(java.util.List<Address> address) {
                this.address = address;
                return this;
            }

            public Addresses build() {
                return new Addresses(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudGtmInstanceConfigFullInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmInstanceConfigFullInfoResponseBody</p>
     */
    public static class AddressPoolRequestSource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RequestSource")
        private java.util.List<String> requestSource;

        private AddressPoolRequestSource(Builder builder) {
            this.requestSource = builder.requestSource;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AddressPoolRequestSource create() {
            return builder().build();
        }

        /**
         * @return requestSource
         */
        public java.util.List<String> getRequestSource() {
            return this.requestSource;
        }

        public static final class Builder {
            private java.util.List<String> requestSource; 

            private Builder() {
            } 

            private Builder(AddressPoolRequestSource model) {
                this.requestSource = model.requestSource;
            } 

            /**
             * RequestSource.
             */
            public Builder requestSource(java.util.List<String> requestSource) {
                this.requestSource = requestSource;
                return this;
            }

            public AddressPoolRequestSource build() {
                return new AddressPoolRequestSource(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudGtmInstanceConfigFullInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmInstanceConfigFullInfoResponseBody</p>
     */
    public static class AddressPool extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddressLbStrategy")
        private String addressLbStrategy;

        @com.aliyun.core.annotation.NameInMap("AddressPoolId")
        private String addressPoolId;

        @com.aliyun.core.annotation.NameInMap("AddressPoolName")
        private String addressPoolName;

        @com.aliyun.core.annotation.NameInMap("AddressPoolType")
        private String addressPoolType;

        @com.aliyun.core.annotation.NameInMap("Addresses")
        private Addresses addresses;

        @com.aliyun.core.annotation.NameInMap("AvailableStatus")
        private String availableStatus;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("CreateTimestamp")
        private Long createTimestamp;

        @com.aliyun.core.annotation.NameInMap("EnableStatus")
        private String enableStatus;

        @com.aliyun.core.annotation.NameInMap("HealthJudgement")
        private String healthJudgement;

        @com.aliyun.core.annotation.NameInMap("HealthStatus")
        private String healthStatus;

        @com.aliyun.core.annotation.NameInMap("RequestSource")
        private AddressPoolRequestSource requestSource;

        @com.aliyun.core.annotation.NameInMap("SeqNonPreemptiveSchedule")
        private Boolean seqNonPreemptiveSchedule;

        @com.aliyun.core.annotation.NameInMap("SequenceLbStrategyMode")
        private String sequenceLbStrategyMode;

        @com.aliyun.core.annotation.NameInMap("SerialNumber")
        private Integer serialNumber;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
        private Long updateTimestamp;

        @com.aliyun.core.annotation.NameInMap("WeightValue")
        private Integer weightValue;

        private AddressPool(Builder builder) {
            this.addressLbStrategy = builder.addressLbStrategy;
            this.addressPoolId = builder.addressPoolId;
            this.addressPoolName = builder.addressPoolName;
            this.addressPoolType = builder.addressPoolType;
            this.addresses = builder.addresses;
            this.availableStatus = builder.availableStatus;
            this.createTime = builder.createTime;
            this.createTimestamp = builder.createTimestamp;
            this.enableStatus = builder.enableStatus;
            this.healthJudgement = builder.healthJudgement;
            this.healthStatus = builder.healthStatus;
            this.requestSource = builder.requestSource;
            this.seqNonPreemptiveSchedule = builder.seqNonPreemptiveSchedule;
            this.sequenceLbStrategyMode = builder.sequenceLbStrategyMode;
            this.serialNumber = builder.serialNumber;
            this.updateTime = builder.updateTime;
            this.updateTimestamp = builder.updateTimestamp;
            this.weightValue = builder.weightValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AddressPool create() {
            return builder().build();
        }

        /**
         * @return addressLbStrategy
         */
        public String getAddressLbStrategy() {
            return this.addressLbStrategy;
        }

        /**
         * @return addressPoolId
         */
        public String getAddressPoolId() {
            return this.addressPoolId;
        }

        /**
         * @return addressPoolName
         */
        public String getAddressPoolName() {
            return this.addressPoolName;
        }

        /**
         * @return addressPoolType
         */
        public String getAddressPoolType() {
            return this.addressPoolType;
        }

        /**
         * @return addresses
         */
        public Addresses getAddresses() {
            return this.addresses;
        }

        /**
         * @return availableStatus
         */
        public String getAvailableStatus() {
            return this.availableStatus;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return createTimestamp
         */
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        /**
         * @return enableStatus
         */
        public String getEnableStatus() {
            return this.enableStatus;
        }

        /**
         * @return healthJudgement
         */
        public String getHealthJudgement() {
            return this.healthJudgement;
        }

        /**
         * @return healthStatus
         */
        public String getHealthStatus() {
            return this.healthStatus;
        }

        /**
         * @return requestSource
         */
        public AddressPoolRequestSource getRequestSource() {
            return this.requestSource;
        }

        /**
         * @return seqNonPreemptiveSchedule
         */
        public Boolean getSeqNonPreemptiveSchedule() {
            return this.seqNonPreemptiveSchedule;
        }

        /**
         * @return sequenceLbStrategyMode
         */
        public String getSequenceLbStrategyMode() {
            return this.sequenceLbStrategyMode;
        }

        /**
         * @return serialNumber
         */
        public Integer getSerialNumber() {
            return this.serialNumber;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return updateTimestamp
         */
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        /**
         * @return weightValue
         */
        public Integer getWeightValue() {
            return this.weightValue;
        }

        public static final class Builder {
            private String addressLbStrategy; 
            private String addressPoolId; 
            private String addressPoolName; 
            private String addressPoolType; 
            private Addresses addresses; 
            private String availableStatus; 
            private String createTime; 
            private Long createTimestamp; 
            private String enableStatus; 
            private String healthJudgement; 
            private String healthStatus; 
            private AddressPoolRequestSource requestSource; 
            private Boolean seqNonPreemptiveSchedule; 
            private String sequenceLbStrategyMode; 
            private Integer serialNumber; 
            private String updateTime; 
            private Long updateTimestamp; 
            private Integer weightValue; 

            private Builder() {
            } 

            private Builder(AddressPool model) {
                this.addressLbStrategy = model.addressLbStrategy;
                this.addressPoolId = model.addressPoolId;
                this.addressPoolName = model.addressPoolName;
                this.addressPoolType = model.addressPoolType;
                this.addresses = model.addresses;
                this.availableStatus = model.availableStatus;
                this.createTime = model.createTime;
                this.createTimestamp = model.createTimestamp;
                this.enableStatus = model.enableStatus;
                this.healthJudgement = model.healthJudgement;
                this.healthStatus = model.healthStatus;
                this.requestSource = model.requestSource;
                this.seqNonPreemptiveSchedule = model.seqNonPreemptiveSchedule;
                this.sequenceLbStrategyMode = model.sequenceLbStrategyMode;
                this.serialNumber = model.serialNumber;
                this.updateTime = model.updateTime;
                this.updateTimestamp = model.updateTimestamp;
                this.weightValue = model.weightValue;
            } 

            /**
             * AddressLbStrategy.
             */
            public Builder addressLbStrategy(String addressLbStrategy) {
                this.addressLbStrategy = addressLbStrategy;
                return this;
            }

            /**
             * AddressPoolId.
             */
            public Builder addressPoolId(String addressPoolId) {
                this.addressPoolId = addressPoolId;
                return this;
            }

            /**
             * AddressPoolName.
             */
            public Builder addressPoolName(String addressPoolName) {
                this.addressPoolName = addressPoolName;
                return this;
            }

            /**
             * AddressPoolType.
             */
            public Builder addressPoolType(String addressPoolType) {
                this.addressPoolType = addressPoolType;
                return this;
            }

            /**
             * Addresses.
             */
            public Builder addresses(Addresses addresses) {
                this.addresses = addresses;
                return this;
            }

            /**
             * <p>The service availability status of the domain name instance. Valid values:</p>
             * <ul>
             * <li><p>available: available. The domain name is <strong>enabled</strong> and its health status is <strong>normal</strong>. The service availability status of the access domain name is <strong>available</strong>.</p>
             * </li>
             * <li><p>unavailable: unavailable. The domain name is <strong>disabled</strong> or its health status is <strong>abnormal</strong>. The service availability status of the access domain name is <strong>unavailable</strong>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>available</p>
             */
            public Builder availableStatus(String availableStatus) {
                this.availableStatus = availableStatus;
                return this;
            }

            /**
             * <p>The time when the instance was created. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-15T01:46Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The timestamp of when the instance was created.</p>
             * 
             * <strong>example:</strong>
             * <p>1527690629357</p>
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * <p>The enablement status of the domain name instance. Valid values:</p>
             * <ul>
             * <li><p>enable: enabled. The intelligent scheduling policy of the GTM instance takes effect.</p>
             * </li>
             * <li><p>disable: disabled. The intelligent scheduling policy of the GTM instance is unavailable.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enable</p>
             */
            public Builder enableStatus(String enableStatus) {
                this.enableStatus = enableStatus;
                return this;
            }

            /**
             * HealthJudgement.
             */
            public Builder healthJudgement(String healthJudgement) {
                this.healthJudgement = healthJudgement;
                return this;
            }

            /**
             * <p>The health status of the domain name instance. Valid values:</p>
             * <ul>
             * <li><p>ok: normal. All address pools referenced by the access domain name are available.</p>
             * </li>
             * <li><p>ok_alert: warning. Some address pools referenced by the access domain name are unavailable. In the warning state, available address pools are resolved normally, and unavailable address pools stop being resolved.</p>
             * </li>
             * <li><p>exceptional: abnormal. All address pools referenced by the access domain name are unavailable. In this case, addresses in the non-empty address pool with the smaller sequence number referenced by the instance are used for fallback resolution to help the client obtain the resolution result as much as possible.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ok</p>
             */
            public Builder healthStatus(String healthStatus) {
                this.healthStatus = healthStatus;
                return this;
            }

            /**
             * RequestSource.
             */
            public Builder requestSource(AddressPoolRequestSource requestSource) {
                this.requestSource = requestSource;
                return this;
            }

            /**
             * SeqNonPreemptiveSchedule.
             */
            public Builder seqNonPreemptiveSchedule(Boolean seqNonPreemptiveSchedule) {
                this.seqNonPreemptiveSchedule = seqNonPreemptiveSchedule;
                return this;
            }

            /**
             * <p>The service mode when a preceding resource recovers from an exception and the load balancing policy among address pools is set to sequence. Valid values:</p>
             * <ul>
             * <li><p>preemptive: preemptive mode. When the preceding resource recovers, the address pool with the smaller sequence number is preferentially used.</p>
             * </li>
             * <li><p>non_preemptive: non-preemptive mode. When the preceding resource recovers, the current address pool is still used.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>preemptive</p>
             */
            public Builder sequenceLbStrategyMode(String sequenceLbStrategyMode) {
                this.sequenceLbStrategyMode = sequenceLbStrategyMode;
                return this;
            }

            /**
             * SerialNumber.
             */
            public Builder serialNumber(Integer serialNumber) {
                this.serialNumber = serialNumber;
                return this;
            }

            /**
             * <p>The time when the instance was last updated. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-15T01:46Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The timestamp of when the instance was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>1527690629357</p>
             */
            public Builder updateTimestamp(Long updateTimestamp) {
                this.updateTimestamp = updateTimestamp;
                return this;
            }

            /**
             * WeightValue.
             */
            public Builder weightValue(Integer weightValue) {
                this.weightValue = weightValue;
                return this;
            }

            public AddressPool build() {
                return new AddressPool(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudGtmInstanceConfigFullInfoResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmInstanceConfigFullInfoResponseBody</p>
     */
    public static class AddressPools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddressPool")
        private java.util.List<AddressPool> addressPool;

        private AddressPools(Builder builder) {
            this.addressPool = builder.addressPool;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AddressPools create() {
            return builder().build();
        }

        /**
         * @return addressPool
         */
        public java.util.List<AddressPool> getAddressPool() {
            return this.addressPool;
        }

        public static final class Builder {
            private java.util.List<AddressPool> addressPool; 

            private Builder() {
            } 

            private Builder(AddressPools model) {
                this.addressPool = model.addressPool;
            } 

            /**
             * AddressPool.
             */
            public Builder addressPool(java.util.List<AddressPool> addressPool) {
                this.addressPool = addressPool;
                return this;
            }

            public AddressPools build() {
                return new AddressPools(this);
            } 

        } 

    }
}
