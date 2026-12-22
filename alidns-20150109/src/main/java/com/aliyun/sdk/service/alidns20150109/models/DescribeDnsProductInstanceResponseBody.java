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
 * {@link DescribeDnsProductInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDnsProductInstanceResponseBody</p>
 */
public class DescribeDnsProductInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AutoRenewal")
    private Boolean autoRenewal;

    @com.aliyun.core.annotation.NameInMap("BindCount")
    private Long bindCount;

    @com.aliyun.core.annotation.NameInMap("BindDomainCount")
    private Long bindDomainCount;

    @com.aliyun.core.annotation.NameInMap("BindDomainUsedCount")
    private Long bindDomainUsedCount;

    @com.aliyun.core.annotation.NameInMap("BindUsedCount")
    private Long bindUsedCount;

    @com.aliyun.core.annotation.NameInMap("DDosDefendFlow")
    private Long dDosDefendFlow;

    @com.aliyun.core.annotation.NameInMap("DDosDefendQuery")
    private Long dDosDefendQuery;

    @com.aliyun.core.annotation.NameInMap("DnsSLBCount")
    private Long dnsSLBCount;

    @com.aliyun.core.annotation.NameInMap("DnsSecurity")
    private String dnsSecurity;

    @com.aliyun.core.annotation.NameInMap("DnsServers")
    private DnsServers dnsServers;

    @com.aliyun.core.annotation.NameInMap("Domain")
    private String domain;

    @com.aliyun.core.annotation.NameInMap("DomainType")
    private String domainType;

    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("EndTimestamp")
    private Long endTimestamp;

    @com.aliyun.core.annotation.NameInMap("Gslb")
    private Boolean gslb;

    @com.aliyun.core.annotation.NameInMap("ISPLines")
    private String ISPLines;

    @com.aliyun.core.annotation.NameInMap("ISPRegionLines")
    private String ISPRegionLines;

    @com.aliyun.core.annotation.NameInMap("InBlackHole")
    private Boolean inBlackHole;

    @com.aliyun.core.annotation.NameInMap("InClean")
    private Boolean inClean;

    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("MonitorFrequency")
    private Long monitorFrequency;

    @com.aliyun.core.annotation.NameInMap("MonitorNodeCount")
    private Long monitorNodeCount;

    @com.aliyun.core.annotation.NameInMap("MonitorTaskCount")
    private Long monitorTaskCount;

    @com.aliyun.core.annotation.NameInMap("OverseaDDosDefendFlow")
    private Long overseaDDosDefendFlow;

    @com.aliyun.core.annotation.NameInMap("OverseaLine")
    private String overseaLine;

    @com.aliyun.core.annotation.NameInMap("PaymentType")
    private String paymentType;

    @com.aliyun.core.annotation.NameInMap("RegionLines")
    private Boolean regionLines;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SearchEngineLines")
    private String searchEngineLines;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.NameInMap("StartTimestamp")
    private Long startTimestamp;

    @com.aliyun.core.annotation.NameInMap("SubDomainLevel")
    private Long subDomainLevel;

    @com.aliyun.core.annotation.NameInMap("TTLMinValue")
    private Long TTLMinValue;

    @com.aliyun.core.annotation.NameInMap("URLForwardCount")
    private Long URLForwardCount;

    @com.aliyun.core.annotation.NameInMap("VersionCode")
    private String versionCode;

    @com.aliyun.core.annotation.NameInMap("VersionName")
    private String versionName;

    private DescribeDnsProductInstanceResponseBody(Builder builder) {
        this.autoRenewal = builder.autoRenewal;
        this.bindCount = builder.bindCount;
        this.bindDomainCount = builder.bindDomainCount;
        this.bindDomainUsedCount = builder.bindDomainUsedCount;
        this.bindUsedCount = builder.bindUsedCount;
        this.dDosDefendFlow = builder.dDosDefendFlow;
        this.dDosDefendQuery = builder.dDosDefendQuery;
        this.dnsSLBCount = builder.dnsSLBCount;
        this.dnsSecurity = builder.dnsSecurity;
        this.dnsServers = builder.dnsServers;
        this.domain = builder.domain;
        this.domainType = builder.domainType;
        this.endTime = builder.endTime;
        this.endTimestamp = builder.endTimestamp;
        this.gslb = builder.gslb;
        this.ISPLines = builder.ISPLines;
        this.ISPRegionLines = builder.ISPRegionLines;
        this.inBlackHole = builder.inBlackHole;
        this.inClean = builder.inClean;
        this.instanceId = builder.instanceId;
        this.monitorFrequency = builder.monitorFrequency;
        this.monitorNodeCount = builder.monitorNodeCount;
        this.monitorTaskCount = builder.monitorTaskCount;
        this.overseaDDosDefendFlow = builder.overseaDDosDefendFlow;
        this.overseaLine = builder.overseaLine;
        this.paymentType = builder.paymentType;
        this.regionLines = builder.regionLines;
        this.requestId = builder.requestId;
        this.searchEngineLines = builder.searchEngineLines;
        this.startTime = builder.startTime;
        this.startTimestamp = builder.startTimestamp;
        this.subDomainLevel = builder.subDomainLevel;
        this.TTLMinValue = builder.TTLMinValue;
        this.URLForwardCount = builder.URLForwardCount;
        this.versionCode = builder.versionCode;
        this.versionName = builder.versionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDnsProductInstanceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoRenewal
     */
    public Boolean getAutoRenewal() {
        return this.autoRenewal;
    }

    /**
     * @return bindCount
     */
    public Long getBindCount() {
        return this.bindCount;
    }

    /**
     * @return bindDomainCount
     */
    public Long getBindDomainCount() {
        return this.bindDomainCount;
    }

    /**
     * @return bindDomainUsedCount
     */
    public Long getBindDomainUsedCount() {
        return this.bindDomainUsedCount;
    }

    /**
     * @return bindUsedCount
     */
    public Long getBindUsedCount() {
        return this.bindUsedCount;
    }

    /**
     * @return dDosDefendFlow
     */
    public Long getDDosDefendFlow() {
        return this.dDosDefendFlow;
    }

    /**
     * @return dDosDefendQuery
     */
    public Long getDDosDefendQuery() {
        return this.dDosDefendQuery;
    }

    /**
     * @return dnsSLBCount
     */
    public Long getDnsSLBCount() {
        return this.dnsSLBCount;
    }

    /**
     * @return dnsSecurity
     */
    public String getDnsSecurity() {
        return this.dnsSecurity;
    }

    /**
     * @return dnsServers
     */
    public DnsServers getDnsServers() {
        return this.dnsServers;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return domainType
     */
    public String getDomainType() {
        return this.domainType;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return endTimestamp
     */
    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    /**
     * @return gslb
     */
    public Boolean getGslb() {
        return this.gslb;
    }

    /**
     * @return ISPLines
     */
    public String getISPLines() {
        return this.ISPLines;
    }

    /**
     * @return ISPRegionLines
     */
    public String getISPRegionLines() {
        return this.ISPRegionLines;
    }

    /**
     * @return inBlackHole
     */
    public Boolean getInBlackHole() {
        return this.inBlackHole;
    }

    /**
     * @return inClean
     */
    public Boolean getInClean() {
        return this.inClean;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return monitorFrequency
     */
    public Long getMonitorFrequency() {
        return this.monitorFrequency;
    }

    /**
     * @return monitorNodeCount
     */
    public Long getMonitorNodeCount() {
        return this.monitorNodeCount;
    }

    /**
     * @return monitorTaskCount
     */
    public Long getMonitorTaskCount() {
        return this.monitorTaskCount;
    }

    /**
     * @return overseaDDosDefendFlow
     */
    public Long getOverseaDDosDefendFlow() {
        return this.overseaDDosDefendFlow;
    }

    /**
     * @return overseaLine
     */
    public String getOverseaLine() {
        return this.overseaLine;
    }

    /**
     * @return paymentType
     */
    public String getPaymentType() {
        return this.paymentType;
    }

    /**
     * @return regionLines
     */
    public Boolean getRegionLines() {
        return this.regionLines;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return searchEngineLines
     */
    public String getSearchEngineLines() {
        return this.searchEngineLines;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return startTimestamp
     */
    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    /**
     * @return subDomainLevel
     */
    public Long getSubDomainLevel() {
        return this.subDomainLevel;
    }

    /**
     * @return TTLMinValue
     */
    public Long getTTLMinValue() {
        return this.TTLMinValue;
    }

    /**
     * @return URLForwardCount
     */
    public Long getURLForwardCount() {
        return this.URLForwardCount;
    }

    /**
     * @return versionCode
     */
    public String getVersionCode() {
        return this.versionCode;
    }

    /**
     * @return versionName
     */
    public String getVersionName() {
        return this.versionName;
    }

    public static final class Builder {
        private Boolean autoRenewal; 
        private Long bindCount; 
        private Long bindDomainCount; 
        private Long bindDomainUsedCount; 
        private Long bindUsedCount; 
        private Long dDosDefendFlow; 
        private Long dDosDefendQuery; 
        private Long dnsSLBCount; 
        private String dnsSecurity; 
        private DnsServers dnsServers; 
        private String domain; 
        private String domainType; 
        private String endTime; 
        private Long endTimestamp; 
        private Boolean gslb; 
        private String ISPLines; 
        private String ISPRegionLines; 
        private Boolean inBlackHole; 
        private Boolean inClean; 
        private String instanceId; 
        private Long monitorFrequency; 
        private Long monitorNodeCount; 
        private Long monitorTaskCount; 
        private Long overseaDDosDefendFlow; 
        private String overseaLine; 
        private String paymentType; 
        private Boolean regionLines; 
        private String requestId; 
        private String searchEngineLines; 
        private String startTime; 
        private Long startTimestamp; 
        private Long subDomainLevel; 
        private Long TTLMinValue; 
        private Long URLForwardCount; 
        private String versionCode; 
        private String versionName; 

        private Builder() {
        } 

        private Builder(DescribeDnsProductInstanceResponseBody model) {
            this.autoRenewal = model.autoRenewal;
            this.bindCount = model.bindCount;
            this.bindDomainCount = model.bindDomainCount;
            this.bindDomainUsedCount = model.bindDomainUsedCount;
            this.bindUsedCount = model.bindUsedCount;
            this.dDosDefendFlow = model.dDosDefendFlow;
            this.dDosDefendQuery = model.dDosDefendQuery;
            this.dnsSLBCount = model.dnsSLBCount;
            this.dnsSecurity = model.dnsSecurity;
            this.dnsServers = model.dnsServers;
            this.domain = model.domain;
            this.domainType = model.domainType;
            this.endTime = model.endTime;
            this.endTimestamp = model.endTimestamp;
            this.gslb = model.gslb;
            this.ISPLines = model.ISPLines;
            this.ISPRegionLines = model.ISPRegionLines;
            this.inBlackHole = model.inBlackHole;
            this.inClean = model.inClean;
            this.instanceId = model.instanceId;
            this.monitorFrequency = model.monitorFrequency;
            this.monitorNodeCount = model.monitorNodeCount;
            this.monitorTaskCount = model.monitorTaskCount;
            this.overseaDDosDefendFlow = model.overseaDDosDefendFlow;
            this.overseaLine = model.overseaLine;
            this.paymentType = model.paymentType;
            this.regionLines = model.regionLines;
            this.requestId = model.requestId;
            this.searchEngineLines = model.searchEngineLines;
            this.startTime = model.startTime;
            this.startTimestamp = model.startTimestamp;
            this.subDomainLevel = model.subDomainLevel;
            this.TTLMinValue = model.TTLMinValue;
            this.URLForwardCount = model.URLForwardCount;
            this.versionCode = model.versionCode;
            this.versionName = model.versionName;
        } 

        /**
         * <p>Indicates whether auto-renewal is enabled for the instance.</p>
         * <ul>
         * <li><p>true: Auto-renewal is enabled.</p>
         * </li>
         * <li><p>false: Auto-renewal is disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoRenewal(Boolean autoRenewal) {
            this.autoRenewal = autoRenewal;
            return this;
        }

        /**
         * <p>The number of times the domain name bound to the paid DNS instance can be changed. This parameter is applicable to users of the Custom Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder bindCount(Long bindCount) {
            this.bindCount = bindCount;
            return this;
        }

        /**
         * <p>The number of domain names that can be bound to the paid DNS instance. This parameter is applicable to users of the Personal Edition and Enterprise Ultimate Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder bindDomainCount(Long bindDomainCount) {
            this.bindDomainCount = bindDomainCount;
            return this;
        }

        /**
         * <p>The number of domain names that are bound to the paid DNS instance. This parameter is applicable to users of the Personal Edition and Enterprise Ultimate Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder bindDomainUsedCount(Long bindDomainUsedCount) {
            this.bindDomainUsedCount = bindDomainUsedCount;
            return this;
        }

        /**
         * <p>The number of times the domain name bound to the paid DNS instance has been changed. This parameter is applicable to users of the Custom Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder bindUsedCount(Long bindUsedCount) {
            this.bindUsedCount = bindUsedCount;
            return this;
        }

        /**
         * <p>The DNS protection traffic. Unit: Gbit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder dDosDefendFlow(Long dDosDefendFlow) {
            this.dDosDefendFlow = dDosDefendFlow;
            return this;
        }

        /**
         * <p>The DNS protection queries per second (QPS). Unit: 10,000 QPS. This parameter is applicable to users of the Custom Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder dDosDefendQuery(Long dDosDefendQuery) {
            this.dDosDefendQuery = dDosDefendQuery;
            return this;
        }

        /**
         * <p>The load balancing capacity, which indicates the number of IP addresses supported for a single domain name and a single line.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        public Builder dnsSLBCount(Long dnsSLBCount) {
            this.dnsSLBCount = dnsSLBCount;
            return this;
        }

        /**
         * <p>The DNS security level. Valid values:</p>
         * <ul>
         * <li>no: None.</li>
         * <li>basic: Basic protection against DNS attacks.</li>
         * <li>advanced: Best-effort protection against DNS attacks.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>advanced</p>
         */
        public Builder dnsSecurity(String dnsSecurity) {
            this.dnsSecurity = dnsSecurity;
            return this;
        }

        /**
         * DnsServers.
         */
        public Builder dnsServers(DnsServers dnsServers) {
            this.dnsServers = dnsServers;
            return this;
        }

        /**
         * <p>The bound domain name.</p>
         * <p>If this parameter is empty, no domain name is bound.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder domain(String domain) {
            this.domain = domain;
            return this;
        }

        /**
         * <p>The instance type. Valid values:</p>
         * <ul>
         * <li>PUBLIC: authoritative hosted domain name instance</li>
         * <li>CACHE: authoritative proxy domain name instance</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder domainType(String domainType) {
            this.domainType = domainType;
            return this;
        }

        /**
         * <p>The time when the instance expires. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2015-12-12T09:23Z</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The time when the instance expires. The value is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1474335170000</p>
         */
        public Builder endTimestamp(Long endTimestamp) {
            this.endTimestamp = endTimestamp;
            return this;
        }

        /**
         * <p>Indicates whether Global Server Load Balancing (GSLB) is enabled.</p>
         * <ul>
         * <li><p>true: GSLB is enabled.</p>
         * </li>
         * <li><p>false: GSLB is disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder gslb(Boolean gslb) {
            this.gslb = gslb;
            return this;
        }

        /**
         * <p>The list of ISP lines for DNS resolution requests.</p>
         * <ul>
         * <li>China Telecom</li>
         * <li>China Mobile</li>
         * <li>China Unicom</li>
         * <li>China Education and Research Network (CERNET)</li>
         * <li>China Broadnet</li>
         * <li>Dr. Peng Telecom&amp;Media Group</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>China Telecom</p>
         */
        public Builder ISPLines(String ISPLines) {
            this.ISPLines = ISPLines;
            return this;
        }

        /**
         * <p>The list of ISP regional lines for DNS resolution requests.</p>
         * <ul>
         * <li>China Telecom (province)</li>
         * <li>China Mobile (province)</li>
         * <li>China Unicom (province)</li>
         * <li>CERNET (province)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>China Telecom_Zhejiang</p>
         */
        public Builder ISPRegionLines(String ISPRegionLines) {
            this.ISPRegionLines = ISPRegionLines;
            return this;
        }

        /**
         * <p>The blackhole filtering status of the domain name.</p>
         * <ul>
         * <li><p>true: The domain name is under blackhole filtering.</p>
         * </li>
         * <li><p>false: The domain name is not under blackhole filtering.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder inBlackHole(Boolean inBlackHole) {
            this.inBlackHole = inBlackHole;
            return this;
        }

        /**
         * <p>The traffic scrubbing status of the domain name.</p>
         * <ul>
         * <li>true: The domain name is under traffic scrubbing.</li>
         * <li>false: The domain name is not under traffic scrubbing.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder inClean(Boolean inClean) {
            this.inClean = inClean;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud DNS instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-8fxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The monitoring frequency. Unit: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder monitorFrequency(Long monitorFrequency) {
            this.monitorFrequency = monitorFrequency;
            return this;
        }

        /**
         * <p>The number of monitoring nodes.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder monitorNodeCount(Long monitorNodeCount) {
            this.monitorNodeCount = monitorNodeCount;
            return this;
        }

        /**
         * <p>The number of monitoring tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder monitorTaskCount(Long monitorTaskCount) {
            this.monitorTaskCount = monitorTaskCount;
            return this;
        }

        /**
         * <p>The overseas DNS protection traffic. Unit: Gbit/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder overseaDDosDefendFlow(Long overseaDDosDefendFlow) {
            this.overseaDDosDefendFlow = overseaDDosDefendFlow;
            return this;
        }

        /**
         * <p>The overseas lines.</p>
         * 
         * <strong>example:</strong>
         * <p>Overseas continents</p>
         */
        public Builder overseaLine(String overseaLine) {
            this.overseaLine = overseaLine;
            return this;
        }

        /**
         * <p>The billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>Subscription</p>
         */
        public Builder paymentType(String paymentType) {
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>Indicates whether regional lines are supported.</p>
         * <ul>
         * <li><p>true: Regional lines are supported.</p>
         * </li>
         * <li><p>false: Regional lines are not supported.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder regionLines(Boolean regionLines) {
            this.regionLines = regionLines;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-xxxxxxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of search engine lines for DNS resolution requests.</p>
         * <ul>
         * <li>Google</li>
         * <li>Baidu</li>
         * <li>Bing</li>
         * <li>Youdao</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Google</p>
         */
        public Builder searchEngineLines(String searchEngineLines) {
            this.searchEngineLines = searchEngineLines;
            return this;
        }

        /**
         * <p>The purchase time. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2015-12-12T09:23Z</p>
         */
        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The purchase time of the instance. The value is a timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1474335170000</p>
         */
        public Builder startTimestamp(Long startTimestamp) {
            this.startTimestamp = startTimestamp;
            return this;
        }

        /**
         * <p>The subdomain level.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder subDomainLevel(Long subDomainLevel) {
            this.subDomainLevel = subDomainLevel;
            return this;
        }

        /**
         * <p>The minimum time-to-live (TTL) value. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder TTLMinValue(Long TTLMinValue) {
            this.TTLMinValue = TTLMinValue;
            return this;
        }

        /**
         * <p>The number of URL forwarding records.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder URLForwardCount(Long URLForwardCount) {
            this.URLForwardCount = URLForwardCount;
            return this;
        }

        /**
         * <p>The code of the Alibaba Cloud DNS edition.</p>
         * 
         * <strong>example:</strong>
         * <p>version1</p>
         */
        public Builder versionCode(String versionCode) {
            this.versionCode = versionCode;
            return this;
        }

        /**
         * <p>The name of the Alibaba Cloud DNS edition.</p>
         * 
         * <strong>example:</strong>
         * <p>Enterprise Ultimate Edition</p>
         */
        public Builder versionName(String versionName) {
            this.versionName = versionName;
            return this;
        }

        public DescribeDnsProductInstanceResponseBody build() {
            return new DescribeDnsProductInstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDnsProductInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDnsProductInstanceResponseBody</p>
     */
    public static class DnsServers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DnsServer")
        private java.util.List<String> dnsServer;

        private DnsServers(Builder builder) {
            this.dnsServer = builder.dnsServer;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DnsServers create() {
            return builder().build();
        }

        /**
         * @return dnsServer
         */
        public java.util.List<String> getDnsServer() {
            return this.dnsServer;
        }

        public static final class Builder {
            private java.util.List<String> dnsServer; 

            private Builder() {
            } 

            private Builder(DnsServers model) {
                this.dnsServer = model.dnsServer;
            } 

            /**
             * DnsServer.
             */
            public Builder dnsServer(java.util.List<String> dnsServer) {
                this.dnsServer = dnsServer;
                return this;
            }

            public DnsServers build() {
                return new DnsServers(this);
            } 

        } 

    }
}
