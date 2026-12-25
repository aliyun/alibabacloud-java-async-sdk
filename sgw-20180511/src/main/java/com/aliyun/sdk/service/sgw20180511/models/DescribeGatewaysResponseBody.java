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
 * {@link DescribeGatewaysResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewaysResponseBody</p>
 */
public class DescribeGatewaysResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Gateways")
    private Gateways gateways;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeGatewaysResponseBody(Builder builder) {
        this.code = builder.code;
        this.gateways = builder.gateways;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewaysResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return gateways
     */
    public Gateways getGateways() {
        return this.gateways;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private Gateways gateways; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeGatewaysResponseBody model) {
            this.code = model.code;
            this.gateways = model.gateways;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The HTTP status code. A status code of 200 indicates that the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Gateways.
         */
        public Builder gateways(Gateways gateways) {
            this.gateways = gateways;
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
         * <p>The page number of the gateway list.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2C4A8287-66F4-45F9-84E3-866E4232C763</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of gateways in the specified gateway cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeGatewaysResponseBody build() {
            return new DescribeGatewaysResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewaysResponseBody</p>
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
    /**
     * 
     * {@link DescribeGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewaysResponseBody</p>
     */
    public static class Gateway extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActivatedTime")
        private Long activatedTime;

        @com.aliyun.core.annotation.NameInMap("BuyURL")
        private String buyURL;

        @com.aliyun.core.annotation.NameInMap("Capacity")
        private Integer capacity;

        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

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

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PublicNetworkBandwidth")
        private Integer publicNetworkBandwidth;

        @com.aliyun.core.annotation.NameInMap("RenewURL")
        private String renewURL;

        @com.aliyun.core.annotation.NameInMap("SecondaryVSwitchId")
        private String secondaryVSwitchId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("StorageBundleId")
        private String storageBundleId;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("UntrustedEnvInstanceType")
        private String untrustedEnvInstanceType;

        @com.aliyun.core.annotation.NameInMap("VSwitchId")
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private Gateway(Builder builder) {
            this.activatedTime = builder.activatedTime;
            this.buyURL = builder.buyURL;
            this.capacity = builder.capacity;
            this.category = builder.category;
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
            this.name = builder.name;
            this.publicNetworkBandwidth = builder.publicNetworkBandwidth;
            this.renewURL = builder.renewURL;
            this.secondaryVSwitchId = builder.secondaryVSwitchId;
            this.status = builder.status;
            this.storageBundleId = builder.storageBundleId;
            this.taskId = builder.taskId;
            this.type = builder.type;
            this.untrustedEnvInstanceType = builder.untrustedEnvInstanceType;
            this.vSwitchId = builder.vSwitchId;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Gateway create() {
            return builder().build();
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
            private String name; 
            private Integer publicNetworkBandwidth; 
            private String renewURL; 
            private String secondaryVSwitchId; 
            private String status; 
            private String storageBundleId; 
            private String taskId; 
            private String type; 
            private String untrustedEnvInstanceType; 
            private String vSwitchId; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(Gateway model) {
                this.activatedTime = model.activatedTime;
                this.buyURL = model.buyURL;
                this.capacity = model.capacity;
                this.category = model.category;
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
                this.name = model.name;
                this.publicNetworkBandwidth = model.publicNetworkBandwidth;
                this.renewURL = model.renewURL;
                this.secondaryVSwitchId = model.secondaryVSwitchId;
                this.status = model.status;
                this.storageBundleId = model.storageBundleId;
                this.taskId = model.taskId;
                this.type = model.type;
                this.untrustedEnvInstanceType = model.untrustedEnvInstanceType;
                this.vSwitchId = model.vSwitchId;
                this.vpcId = model.vpcId;
            } 

            /**
             * ActivatedTime.
             */
            public Builder activatedTime(Long activatedTime) {
                this.activatedTime = activatedTime;
                return this;
            }

            /**
             * BuyURL.
             */
            public Builder buyURL(String buyURL) {
                this.buyURL = buyURL;
                return this;
            }

            /**
             * Capacity.
             */
            public Builder capacity(Integer capacity) {
                this.capacity = capacity;
                return this;
            }

            /**
             * Category.
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * CommonBuyInstanceId.
             */
            public Builder commonBuyInstanceId(String commonBuyInstanceId) {
                this.commonBuyInstanceId = commonBuyInstanceId;
                return this;
            }

            /**
             * CreatedTime.
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * DataLoadInterval.
             */
            public Builder dataLoadInterval(Integer dataLoadInterval) {
                this.dataLoadInterval = dataLoadInterval;
                return this;
            }

            /**
             * DataLoadType.
             */
            public Builder dataLoadType(String dataLoadType) {
                this.dataLoadType = dataLoadType;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * EcsInstanceId.
             */
            public Builder ecsInstanceId(String ecsInstanceId) {
                this.ecsInstanceId = ecsInstanceId;
                return this;
            }

            /**
             * ElasticGateway.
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
             * ExpireStatus.
             */
            public Builder expireStatus(Integer expireStatus) {
                this.expireStatus = expireStatus;
                return this;
            }

            /**
             * ExpiredTime.
             */
            public Builder expiredTime(Long expiredTime) {
                this.expiredTime = expiredTime;
                return this;
            }

            /**
             * GatewayClass.
             */
            public Builder gatewayClass(String gatewayClass) {
                this.gatewayClass = gatewayClass;
                return this;
            }

            /**
             * GatewayId.
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * GatewayRegionId.
             */
            public Builder gatewayRegionId(String gatewayRegionId) {
                this.gatewayRegionId = gatewayRegionId;
                return this;
            }

            /**
             * GatewayType.
             */
            public Builder gatewayType(String gatewayType) {
                this.gatewayType = gatewayType;
                return this;
            }

            /**
             * GatewayVersion.
             */
            public Builder gatewayVersion(String gatewayVersion) {
                this.gatewayVersion = gatewayVersion;
                return this;
            }

            /**
             * HighAvailability.
             */
            public Builder highAvailability(Boolean highAvailability) {
                this.highAvailability = highAvailability;
                return this;
            }

            /**
             * InnerIp.
             */
            public Builder innerIp(String innerIp) {
                this.innerIp = innerIp;
                return this;
            }

            /**
             * InnerIpv6Ip.
             */
            public Builder innerIpv6Ip(String innerIpv6Ip) {
                this.innerIpv6Ip = innerIpv6Ip;
                return this;
            }

            /**
             * Ip.
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * IsPostPaid.
             */
            public Builder isPostPaid(Boolean isPostPaid) {
                this.isPostPaid = isPostPaid;
                return this;
            }

            /**
             * IsReleaseAfterExpiration.
             */
            public Builder isReleaseAfterExpiration(Boolean isReleaseAfterExpiration) {
                this.isReleaseAfterExpiration = isReleaseAfterExpiration;
                return this;
            }

            /**
             * LastErrorKey.
             */
            public Builder lastErrorKey(String lastErrorKey) {
                this.lastErrorKey = lastErrorKey;
                return this;
            }

            /**
             * Location.
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * MaxThroughput.
             */
            public Builder maxThroughput(Integer maxThroughput) {
                this.maxThroughput = maxThroughput;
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
             * PublicNetworkBandwidth.
             */
            public Builder publicNetworkBandwidth(Integer publicNetworkBandwidth) {
                this.publicNetworkBandwidth = publicNetworkBandwidth;
                return this;
            }

            /**
             * RenewURL.
             */
            public Builder renewURL(String renewURL) {
                this.renewURL = renewURL;
                return this;
            }

            /**
             * SecondaryVSwitchId.
             */
            public Builder secondaryVSwitchId(String secondaryVSwitchId) {
                this.secondaryVSwitchId = secondaryVSwitchId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * StorageBundleId.
             */
            public Builder storageBundleId(String storageBundleId) {
                this.storageBundleId = storageBundleId;
                return this;
            }

            /**
             * TaskId.
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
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
             * UntrustedEnvInstanceType.
             */
            public Builder untrustedEnvInstanceType(String untrustedEnvInstanceType) {
                this.untrustedEnvInstanceType = untrustedEnvInstanceType;
                return this;
            }

            /**
             * VSwitchId.
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * VpcId.
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public Gateway build() {
                return new Gateway(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeGatewaysResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewaysResponseBody</p>
     */
    public static class Gateways extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Gateway")
        private java.util.List<Gateway> gateway;

        private Gateways(Builder builder) {
            this.gateway = builder.gateway;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Gateways create() {
            return builder().build();
        }

        /**
         * @return gateway
         */
        public java.util.List<Gateway> getGateway() {
            return this.gateway;
        }

        public static final class Builder {
            private java.util.List<Gateway> gateway; 

            private Builder() {
            } 

            private Builder(Gateways model) {
                this.gateway = model.gateway;
            } 

            /**
             * Gateway.
             */
            public Builder gateway(java.util.List<Gateway> gateway) {
                this.gateway = gateway;
                return this;
            }

            public Gateways build() {
                return new Gateways(this);
            } 

        } 

    }
}
