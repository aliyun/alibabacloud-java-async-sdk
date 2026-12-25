// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link DescribeGatewayResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewayResponseBody</p>
 */
public class DescribeGatewayResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ActivatedTime")
    private Long activatedTime;

    @com.aliyun.core.annotation.NameInMap("BuyURL")
    private String buyURL;

    @com.aliyun.core.annotation.NameInMap("Capacity")
    private Integer capacity;

    @com.aliyun.core.annotation.NameInMap("Category")
    private String category;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CommonBuyInstanceId")
    private String commonBuyInstanceId;

    @com.aliyun.core.annotation.NameInMap("CreatedTime")
    private Long createdTime;

    @com.aliyun.core.annotation.NameInMap("DataLoadInterval")
    private Integer dataLoadInterval;

    @com.aliyun.core.annotation.NameInMap("DataLoadType")
    private String dataLoadType;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EcsInstanceId")
    private String ecsInstanceId;

    @com.aliyun.core.annotation.NameInMap("ElasticGateway")
    private Boolean elasticGateway;

    @com.aliyun.core.annotation.NameInMap("ElasticNodes")
    private ElasticNodes elasticNodes;

    @com.aliyun.core.annotation.NameInMap("ExpireStatus")
    private Integer expireStatus;

    @com.aliyun.core.annotation.NameInMap("ExpiredTime")
    private Long expiredTime;

    @com.aliyun.core.annotation.NameInMap("GatewayClass")
    private String gatewayClass;

    @com.aliyun.core.annotation.NameInMap("GatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.NameInMap("GatewayRegionId")
    private String gatewayRegionId;

    @com.aliyun.core.annotation.NameInMap("GatewayType")
    private String gatewayType;

    @com.aliyun.core.annotation.NameInMap("GatewayVersion")
    private String gatewayVersion;

    @com.aliyun.core.annotation.NameInMap("HighAvailability")
    private Boolean highAvailability;

    @com.aliyun.core.annotation.NameInMap("InnerIp")
    private String innerIp;

    @com.aliyun.core.annotation.NameInMap("InnerIpv6Ip")
    private String innerIpv6Ip;

    @com.aliyun.core.annotation.NameInMap("Ip")
    private String ip;

    @com.aliyun.core.annotation.NameInMap("IsPostPaid")
    private Boolean isPostPaid;

    @com.aliyun.core.annotation.NameInMap("IsReleaseAfterExpiration")
    private Boolean isReleaseAfterExpiration;

    @com.aliyun.core.annotation.NameInMap("LastErrorKey")
    private String lastErrorKey;

    @com.aliyun.core.annotation.NameInMap("Location")
    private String location;

    @com.aliyun.core.annotation.NameInMap("MaxThroughput")
    private Integer maxThroughput;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("PublicNetworkBandwidth")
    private Integer publicNetworkBandwidth;

    @com.aliyun.core.annotation.NameInMap("RenewURL")
    private String renewURL;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecondaryVSwitchId")
    private String secondaryVSwitchId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("StorageBundleId")
    private String storageBundleId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private String taskId;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.NameInMap("UntrustedEnvInstanceType")
    private String untrustedEnvInstanceType;

    @com.aliyun.core.annotation.NameInMap("UntrustedEnvOssEndpoint")
    private String untrustedEnvOssEndpoint;

    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    private DescribeGatewayResponseBody(Builder builder) {
        this.activatedTime = builder.activatedTime;
        this.buyURL = builder.buyURL;
        this.capacity = builder.capacity;
        this.category = builder.category;
        this.code = builder.code;
        this.commonBuyInstanceId = builder.commonBuyInstanceId;
        this.createdTime = builder.createdTime;
        this.dataLoadInterval = builder.dataLoadInterval;
        this.dataLoadType = builder.dataLoadType;
        this.description = builder.description;
        this.ecsInstanceId = builder.ecsInstanceId;
        this.elasticGateway = builder.elasticGateway;
        this.elasticNodes = builder.elasticNodes;
        this.expireStatus = builder.expireStatus;
        this.expiredTime = builder.expiredTime;
        this.gatewayClass = builder.gatewayClass;
        this.gatewayId = builder.gatewayId;
        this.gatewayRegionId = builder.gatewayRegionId;
        this.gatewayType = builder.gatewayType;
        this.gatewayVersion = builder.gatewayVersion;
        this.highAvailability = builder.highAvailability;
        this.innerIp = builder.innerIp;
        this.innerIpv6Ip = builder.innerIpv6Ip;
        this.ip = builder.ip;
        this.isPostPaid = builder.isPostPaid;
        this.isReleaseAfterExpiration = builder.isReleaseAfterExpiration;
        this.lastErrorKey = builder.lastErrorKey;
        this.location = builder.location;
        this.maxThroughput = builder.maxThroughput;
        this.message = builder.message;
        this.name = builder.name;
        this.publicNetworkBandwidth = builder.publicNetworkBandwidth;
        this.renewURL = builder.renewURL;
        this.requestId = builder.requestId;
        this.secondaryVSwitchId = builder.secondaryVSwitchId;
        this.status = builder.status;
        this.storageBundleId = builder.storageBundleId;
        this.success = builder.success;
        this.taskId = builder.taskId;
        this.type = builder.type;
        this.untrustedEnvInstanceType = builder.untrustedEnvInstanceType;
        this.untrustedEnvOssEndpoint = builder.untrustedEnvOssEndpoint;
        this.vSwitchId = builder.vSwitchId;
        this.vpcId = builder.vpcId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewayResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return activatedTime
     */
    public Long getActivatedTime() {
        return this.activatedTime;
    }

    /**
     * @return buyURL
     */
    public String getBuyURL() {
        return this.buyURL;
    }

    /**
     * @return capacity
     */
    public Integer getCapacity() {
        return this.capacity;
    }

    /**
     * @return category
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return commonBuyInstanceId
     */
    public String getCommonBuyInstanceId() {
        return this.commonBuyInstanceId;
    }

    /**
     * @return createdTime
     */
    public Long getCreatedTime() {
        return this.createdTime;
    }

    /**
     * @return dataLoadInterval
     */
    public Integer getDataLoadInterval() {
        return this.dataLoadInterval;
    }

    /**
     * @return dataLoadType
     */
    public String getDataLoadType() {
        return this.dataLoadType;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return ecsInstanceId
     */
    public String getEcsInstanceId() {
        return this.ecsInstanceId;
    }

    /**
     * @return elasticGateway
     */
    public Boolean getElasticGateway() {
        return this.elasticGateway;
    }

    /**
     * @return elasticNodes
     */
    public ElasticNodes getElasticNodes() {
        return this.elasticNodes;
    }

    /**
     * @return expireStatus
     */
    public Integer getExpireStatus() {
        return this.expireStatus;
    }

    /**
     * @return expiredTime
     */
    public Long getExpiredTime() {
        return this.expiredTime;
    }

    /**
     * @return gatewayClass
     */
    public String getGatewayClass() {
        return this.gatewayClass;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return gatewayRegionId
     */
    public String getGatewayRegionId() {
        return this.gatewayRegionId;
    }

    /**
     * @return gatewayType
     */
    public String getGatewayType() {
        return this.gatewayType;
    }

    /**
     * @return gatewayVersion
     */
    public String getGatewayVersion() {
        return this.gatewayVersion;
    }

    /**
     * @return highAvailability
     */
    public Boolean getHighAvailability() {
        return this.highAvailability;
    }

    /**
     * @return innerIp
     */
    public String getInnerIp() {
        return this.innerIp;
    }

    /**
     * @return innerIpv6Ip
     */
    public String getInnerIpv6Ip() {
        return this.innerIpv6Ip;
    }

    /**
     * @return ip
     */
    public String getIp() {
        return this.ip;
    }

    /**
     * @return isPostPaid
     */
    public Boolean getIsPostPaid() {
        return this.isPostPaid;
    }

    /**
     * @return isReleaseAfterExpiration
     */
    public Boolean getIsReleaseAfterExpiration() {
        return this.isReleaseAfterExpiration;
    }

    /**
     * @return lastErrorKey
     */
    public String getLastErrorKey() {
        return this.lastErrorKey;
    }

    /**
     * @return location
     */
    public String getLocation() {
        return this.location;
    }

    /**
     * @return maxThroughput
     */
    public Integer getMaxThroughput() {
        return this.maxThroughput;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return publicNetworkBandwidth
     */
    public Integer getPublicNetworkBandwidth() {
        return this.publicNetworkBandwidth;
    }

    /**
     * @return renewURL
     */
    public String getRenewURL() {
        return this.renewURL;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return secondaryVSwitchId
     */
    public String getSecondaryVSwitchId() {
        return this.secondaryVSwitchId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return storageBundleId
     */
    public String getStorageBundleId() {
        return this.storageBundleId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return untrustedEnvInstanceType
     */
    public String getUntrustedEnvInstanceType() {
        return this.untrustedEnvInstanceType;
    }

    /**
     * @return untrustedEnvOssEndpoint
     */
    public String getUntrustedEnvOssEndpoint() {
        return this.untrustedEnvOssEndpoint;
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

    public static final class Builder {
        private Long activatedTime; 
        private String buyURL; 
        private Integer capacity; 
        private String category; 
        private String code; 
        private String commonBuyInstanceId; 
        private Long createdTime; 
        private Integer dataLoadInterval; 
        private String dataLoadType; 
        private String description; 
        private String ecsInstanceId; 
        private Boolean elasticGateway; 
        private ElasticNodes elasticNodes; 
        private Integer expireStatus; 
        private Long expiredTime; 
        private String gatewayClass; 
        private String gatewayId; 
        private String gatewayRegionId; 
        private String gatewayType; 
        private String gatewayVersion; 
        private Boolean highAvailability; 
        private String innerIp; 
        private String innerIpv6Ip; 
        private String ip; 
        private Boolean isPostPaid; 
        private Boolean isReleaseAfterExpiration; 
        private String lastErrorKey; 
        private String location; 
        private Integer maxThroughput; 
        private String message; 
        private String name; 
        private Integer publicNetworkBandwidth; 
        private String renewURL; 
        private String requestId; 
        private String secondaryVSwitchId; 
        private String status; 
        private String storageBundleId; 
        private Boolean success; 
        private String taskId; 
        private String type; 
        private String untrustedEnvInstanceType; 
        private String untrustedEnvOssEndpoint; 
        private String vSwitchId; 
        private String vpcId; 

        private Builder() {
        } 

        private Builder(DescribeGatewayResponseBody model) {
            this.activatedTime = model.activatedTime;
            this.buyURL = model.buyURL;
            this.capacity = model.capacity;
            this.category = model.category;
            this.code = model.code;
            this.commonBuyInstanceId = model.commonBuyInstanceId;
            this.createdTime = model.createdTime;
            this.dataLoadInterval = model.dataLoadInterval;
            this.dataLoadType = model.dataLoadType;
            this.description = model.description;
            this.ecsInstanceId = model.ecsInstanceId;
            this.elasticGateway = model.elasticGateway;
            this.elasticNodes = model.elasticNodes;
            this.expireStatus = model.expireStatus;
            this.expiredTime = model.expiredTime;
            this.gatewayClass = model.gatewayClass;
            this.gatewayId = model.gatewayId;
            this.gatewayRegionId = model.gatewayRegionId;
            this.gatewayType = model.gatewayType;
            this.gatewayVersion = model.gatewayVersion;
            this.highAvailability = model.highAvailability;
            this.innerIp = model.innerIp;
            this.innerIpv6Ip = model.innerIpv6Ip;
            this.ip = model.ip;
            this.isPostPaid = model.isPostPaid;
            this.isReleaseAfterExpiration = model.isReleaseAfterExpiration;
            this.lastErrorKey = model.lastErrorKey;
            this.location = model.location;
            this.maxThroughput = model.maxThroughput;
            this.message = model.message;
            this.name = model.name;
            this.publicNetworkBandwidth = model.publicNetworkBandwidth;
            this.renewURL = model.renewURL;
            this.requestId = model.requestId;
            this.secondaryVSwitchId = model.secondaryVSwitchId;
            this.status = model.status;
            this.storageBundleId = model.storageBundleId;
            this.success = model.success;
            this.taskId = model.taskId;
            this.type = model.type;
            this.untrustedEnvInstanceType = model.untrustedEnvInstanceType;
            this.untrustedEnvOssEndpoint = model.untrustedEnvOssEndpoint;
            this.vSwitchId = model.vSwitchId;
            this.vpcId = model.vpcId;
        } 

        /**
         * <p>The time when the gateway was activated. The timestamp is in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1578986214</p>
         */
        public Builder activatedTime(Long activatedTime) {
            this.activatedTime = activatedTime;
            return this;
        }

        /**
         * <p>The purchase and payment URL for the subscription gateway when the payment is incomplete.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://expense.console.aliyun.com/?returnExpense=true#/order/list/">https://expense.console.aliyun.com/?returnExpense=true#/order/list/</a></p>
         */
        public Builder buyURL(String buyURL) {
            this.buyURL = buyURL;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        public Builder capacity(Integer capacity) {
            this.capacity = capacity;
            return this;
        }

        /**
         * <p>The category of the gateway. Default value: <code>Aliyun</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Aliyun</p>
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * <p>The status code. A status code of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The instance ID of the subscription gateway in the sales system.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-000fhosecoziy6ri****</p>
         */
        public Builder commonBuyInstanceId(String commonBuyInstanceId) {
            this.commonBuyInstanceId = commonBuyInstanceId;
            return this;
        }

        /**
         * <p>The time when the gateway was created. The timestamp is in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1532099461</p>
         */
        public Builder createdTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        public Builder dataLoadInterval(Integer dataLoadInterval) {
            this.dataLoadInterval = dataLoadInterval;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>Deprecated</p>
         */
        public Builder dataLoadType(String dataLoadType) {
            this.dataLoadType = dataLoadType;
            return this;
        }

        /**
         * <p>The description of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>For testing</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The ECS instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-uf62406gy5vyao4y8***</p>
         */
        public Builder ecsInstanceId(String ecsInstanceId) {
            this.ecsInstanceId = ecsInstanceId;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder elasticGateway(Boolean elasticGateway) {
            this.elasticGateway = elasticGateway;
            return this;
        }

        /**
         * ElasticNodes.
         */
        public Builder elasticNodes(ElasticNodes elasticNodes) {
            this.elasticNodes = elasticNodes;
            return this;
        }

        /**
         * <p>The expiration status of the subscription gateway. Valid values:</p>
         * <ul>
         * <li><p>0: normal</p>
         * </li>
         * <li><p>1: expiring</p>
         * </li>
         * <li><p>2: expired</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder expireStatus(Integer expireStatus) {
            this.expireStatus = expireStatus;
            return this;
        }

        /**
         * <p>The expiration time of the subscription gateway. The timestamp is in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1532530021</p>
         */
        public Builder expiredTime(Long expiredTime) {
            this.expiredTime = expiredTime;
            return this;
        }

        /**
         * <p>The specifications of the gateway. This parameter is returned only if the gateway is a cloud gateway. Valid values:</p>
         * <ul>
         * <li><p>Basic: basic</p>
         * </li>
         * <li><p>Standard: standard</p>
         * </li>
         * <li><p>Enhanced: enhanced</p>
         * </li>
         * <li><p>Advanced: advanced</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Basic</p>
         */
        public Builder gatewayClass(String gatewayClass) {
            this.gatewayClass = gatewayClass;
            return this;
        }

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-0000ewknguw5o96vn***</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The region of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder gatewayRegionId(String gatewayRegionId) {
            this.gatewayRegionId = gatewayRegionId;
            return this;
        }

        /**
         * <p>The type of the gateway. Valid values:</p>
         * <ul>
         * <li><p>File: file gateway</p>
         * </li>
         * <li><p>Iscsi: block gateway</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>File</p>
         */
        public Builder gatewayType(String gatewayType) {
            this.gatewayType = gatewayType;
            return this;
        }

        /**
         * <p>The version of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.39</p>
         */
        public Builder gatewayVersion(String gatewayVersion) {
            this.gatewayVersion = gatewayVersion;
            return this;
        }

        /**
         * <p>Indicates whether the gateway is a high-availability gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder highAvailability(Boolean highAvailability) {
            this.highAvailability = highAvailability;
            return this;
        }

        /**
         * <p>The mount IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>172.19.55.65</p>
         */
        public Builder innerIp(String innerIp) {
            this.innerIp = innerIp;
            return this;
        }

        /**
         * <p>The IPv6 address.</p>
         * 
         * <strong>example:</strong>
         * <p>2408:4004::ffff:ffff:ffff:ffff:ffff:ffff</p>
         */
        public Builder innerIpv6Ip(String innerIpv6Ip) {
            this.innerIpv6Ip = innerIpv6Ip;
            return this;
        }

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p><code>47.101.**.**</code></p>
         */
        public Builder ip(String ip) {
            this.ip = ip;
            return this;
        }

        /**
         * <p>Indicates whether the gateway is a pay-as-you-go gateway. Valid values:</p>
         * <ul>
         * <li><p>true: The gateway is a pay-as-you-go gateway.</p>
         * </li>
         * <li><p>false: The gateway is a subscription gateway.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isPostPaid(Boolean isPostPaid) {
            this.isPostPaid = isPostPaid;
            return this;
        }

        /**
         * <p>Indicates whether an upfront gateway is released upon expiration. Valid values:</p>
         * <ul>
         * <li><p>true: The gateway is automatically released and directly accepted.</p>
         * </li>
         * <li><p>false: The billing method of the upfront gateway is automatically changed to the pay-as-you-go pattern upon expiration.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isReleaseAfterExpiration(Boolean isReleaseAfterExpiration) {
            this.isReleaseAfterExpiration = isReleaseAfterExpiration;
            return this;
        }

        /**
         * <p>The error keyword.</p>
         * 
         * <strong>example:</strong>
         * <p>InternalError</p>
         */
        public Builder lastErrorKey(String lastErrorKey) {
            this.lastErrorKey = lastErrorKey;
            return this;
        }

        /**
         * <p>The location of the gateway. Valid values:</p>
         * <ul>
         * <li><p>Cloud: cloud gateway</p>
         * </li>
         * <li><p>On_Premise: on-premises gateway</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Cloud</p>
         */
        public Builder location(String location) {
            this.location = location;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder maxThroughput(Integer maxThroughput) {
            this.maxThroughput = maxThroughput;
            return this;
        }

        /**
         * <p>The description of the request result.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The name of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>alex***</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The Internet bandwidth for data, in Mbit/s. This parameter is returned if the gateway is a cloud gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder publicNetworkBandwidth(Integer publicNetworkBandwidth) {
            this.publicNetworkBandwidth = publicNetworkBandwidth;
            return this;
        }

        /**
         * <p>The renewal URL for the subscription gateway.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&orderType=RENEW&instanceId=ca-0007va9bnideidndn***#/renew">https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&amp;orderType=RENEW&amp;instanceId=ca-0007va9bnideidndn***#/renew</a></p>
         */
        public Builder renewURL(String renewURL) {
            this.renewURL = renewURL;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>736C7733-FCED-4AFB-8407-C325F210CE03</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The vSwitch ID of the secondary node for the high-availability gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1xw499jo5****</p>
         */
        public Builder secondaryVSwitchId(String secondaryVSwitchId) {
            this.secondaryVSwitchId = secondaryVSwitchId;
            return this;
        }

        /**
         * <p>The status of the gateway. Valid values:</p>
         * <ul>
         * <li><p>Initialized: initialized</p>
         * </li>
         * <li><p>Deactivated: deactivated</p>
         * </li>
         * <li><p>Activated: activated</p>
         * </li>
         * <li><p>Deploying: deploying</p>
         * </li>
         * <li><p>Running: running</p>
         * </li>
         * <li><p>Stopping: stopping</p>
         * </li>
         * <li><p>Stopped: stopped</p>
         * </li>
         * <li><p>Starting: starting</p>
         * </li>
         * <li><p>Rebooting: rebooting</p>
         * </li>
         * <li><p>Deleting: deleting</p>
         * </li>
         * <li><p>Failed: failed</p>
         * </li>
         * <li><p>Upgrading: upgrading</p>
         * </li>
         * <li><p>Modifying: modifying</p>
         * </li>
         * <li><p>Unknown: no heartbeat received for a long time</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Initialized</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The ID of the gateway cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>sb-000dt67z4ijqfocpy***</p>
         */
        public Builder storageBundleId(String storageBundleId) {
            this.storageBundleId = storageBundleId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li><p>true: yes</p>
         * </li>
         * <li><p>false: no</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>t-0000iwdggbharrw6r***</p>
         */
        public Builder taskId(String taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>See the GatewayType parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>File</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The actual specifications of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;The actual specifications of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g6.large</p>
         */
        public Builder untrustedEnvInstanceType(String untrustedEnvInstanceType) {
            this.untrustedEnvInstanceType = untrustedEnvInstanceType;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The OSS endpoint of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;The OSS endpoint of the gateway in untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">Cloud Box</a>) scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>oss-cn-hangzhou.aliyuncs.com</p>
         */
        public Builder untrustedEnvOssEndpoint(String untrustedEnvOssEndpoint) {
            this.untrustedEnvOssEndpoint = untrustedEnvOssEndpoint;
            return this;
        }

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1b3mvml55ziekq7e***</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf6j237kxmsw08auey***</p>
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        public DescribeGatewayResponseBody build() {
            return new DescribeGatewayResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeGatewayResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewayResponseBody</p>
     */
    public static class ElasticNodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ElasticNode")
        private java.util.List<String> elasticNode;

        private ElasticNodes(Builder builder) {
            this.elasticNode = builder.elasticNode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ElasticNodes create() {
            return builder().build();
        }

        /**
         * @return elasticNode
         */
        public java.util.List<String> getElasticNode() {
            return this.elasticNode;
        }

        public static final class Builder {
            private java.util.List<String> elasticNode; 

            private Builder() {
            } 

            private Builder(ElasticNodes model) {
                this.elasticNode = model.elasticNode;
            } 

            /**
             * ElasticNode.
             */
            public Builder elasticNode(java.util.List<String> elasticNode) {
                this.elasticNode = elasticNode;
                return this;
            }

            public ElasticNodes build() {
                return new ElasticNodes(this);
            } 

        } 

    }
}
