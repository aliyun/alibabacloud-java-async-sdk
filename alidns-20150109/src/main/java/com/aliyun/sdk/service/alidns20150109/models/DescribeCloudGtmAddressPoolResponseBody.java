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
 * {@link DescribeCloudGtmAddressPoolResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCloudGtmAddressPoolResponseBody</p>
 */
public class DescribeCloudGtmAddressPoolResponseBody extends TeaModel {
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

    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SequenceLbStrategyMode")
    private String sequenceLbStrategyMode;

    @com.aliyun.core.annotation.NameInMap("UpdateTime")
    private String updateTime;

    @com.aliyun.core.annotation.NameInMap("UpdateTimestamp")
    private Long updateTimestamp;

    private DescribeCloudGtmAddressPoolResponseBody(Builder builder) {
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
        this.remark = builder.remark;
        this.requestId = builder.requestId;
        this.sequenceLbStrategyMode = builder.sequenceLbStrategyMode;
        this.updateTime = builder.updateTime;
        this.updateTimestamp = builder.updateTimestamp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCloudGtmAddressPoolResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return sequenceLbStrategyMode
     */
    public String getSequenceLbStrategyMode() {
        return this.sequenceLbStrategyMode;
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
        private String remark; 
        private String requestId; 
        private String sequenceLbStrategyMode; 
        private String updateTime; 
        private Long updateTimestamp; 

        private Builder() {
        } 

        private Builder(DescribeCloudGtmAddressPoolResponseBody model) {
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
            this.remark = model.remark;
            this.requestId = model.requestId;
            this.sequenceLbStrategyMode = model.sequenceLbStrategyMode;
            this.updateTime = model.updateTime;
            this.updateTimestamp = model.updateTimestamp;
        } 

        /**
         * <p>The load balancing policy for the addresses in the address pool. Valid values:</p>
         * <ul>
         * <li><p>round_robin: For a DNS request from any source, all addresses are returned. The addresses are rotated in each response.</p>
         * </li>
         * <li><p>sequence: For a DNS request from any source, the address with the highest priority is returned. Priority is determined by the `SerialNumber`, where a smaller value indicates a higher priority. If the highest-priority address is unavailable, the address with the next highest priority is returned.</p>
         * </li>
         * <li><p>weight: A weight can be set for each address. DNS requests are resolved based on the specified weight ratio.</p>
         * </li>
         * <li><p>source_nearest: Global Traffic Manager (GTM) returns an address based on the source of the DNS request. This implements proximity-based access for users.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>round_robin</p>
         */
        public Builder addressLbStrategy(String addressLbStrategy) {
            this.addressLbStrategy = addressLbStrategy;
            return this;
        }

        /**
         * <p>The unique ID of the address pool.</p>
         * 
         * <strong>example:</strong>
         * <p>pool-89564674533755****</p>
         */
        public Builder addressPoolId(String addressPoolId) {
            this.addressPoolId = addressPoolId;
            return this;
        }

        /**
         * <p>The name of the address pool.</p>
         * 
         * <strong>example:</strong>
         * <p>AddressPool-1</p>
         */
        public Builder addressPoolName(String addressPoolName) {
            this.addressPoolName = addressPoolName;
            return this;
        }

        /**
         * <p>The type of the address pool. Valid values:</p>
         * <ul>
         * <li><p>IPv4</p>
         * </li>
         * <li><p>IPv6</p>
         * </li>
         * <li><p>domain</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>IPv4</p>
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
         * <p>The availability status of the address pool. Valid values:</p>
         * <ul>
         * <li><p>available: Available.</p>
         * </li>
         * <li><p>unavailable: Unavailable.</p>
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
         * <p>The time when the address pool was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-15T01:46Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The timestamp that indicates when the address pool was created.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        public Builder createTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }

        /**
         * <p>The status of the address pool. Valid values:</p>
         * <ul>
         * <li><p>enable: Enabled</p>
         * </li>
         * <li><p>disable: Disabled</p>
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
         * <p>The condition used to determine the health status of the address pool. Valid values:</p>
         * <ul>
         * <li><p>any_ok: At least one address is available.</p>
         * </li>
         * <li><p>p30_ok: At least 30% of the addresses are available.</p>
         * </li>
         * <li><p>p50_ok: At least 50% of the addresses are available.</p>
         * </li>
         * <li><p>p70_ok: At least 70% of the addresses are available.</p>
         * </li>
         * <li><p>all_ok: All addresses are available.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>any_ok</p>
         */
        public Builder healthJudgement(String healthJudgement) {
            this.healthJudgement = healthJudgement;
            return this;
        }

        /**
         * <p>The health status of the address pool. Valid values:</p>
         * <ul>
         * <li><p>ok: The address pool is healthy. All addresses in the address pool are available.</p>
         * </li>
         * <li><p>ok_alert: The address pool is in an alert state. Some addresses are unavailable, but the address pool is still considered healthy. In this state, DNS resolution is performed for available addresses, but not for unavailable addresses.</p>
         * </li>
         * <li><p>exceptional: The address pool is unhealthy. Some or all addresses are unavailable, and the address pool is considered unhealthy.</p>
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
         * <p>The notes on the address.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>6856BCF6-11D6-4D7E-AC53-FD579933522B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The service recovery mode for a primary address that becomes available again when the load balancing policy is set to `sequence`. Valid values:</p>
         * <ul>
         * <li><p>preemptive: The system preferentially uses the address with a smaller `SerialNumber`.</p>
         * </li>
         * <li><p>non_preemptive: The system continues to use the current address.</p>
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
         * <p>The time when the address pool was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-15T01:46Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The timestamp that indicates when the address pool was last modified.</p>
         * 
         * <strong>example:</strong>
         * <p>1527690629357</p>
         */
        public Builder updateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }

        public DescribeCloudGtmAddressPoolResponseBody build() {
            return new DescribeCloudGtmAddressPoolResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCloudGtmAddressPoolResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmAddressPoolResponseBody</p>
     */
    public static class HealthTask extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("TemplateId")
        private String templateId;

        @com.aliyun.core.annotation.NameInMap("TemplateName")
        private String templateName;

        private HealthTask(Builder builder) {
            this.port = builder.port;
            this.templateId = builder.templateId;
            this.templateName = builder.templateName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HealthTask create() {
            return builder().build();
        }

        /**
         * @return port
         */
        public Integer getPort() {
            return this.port;
        }

        /**
         * @return templateId
         */
        public String getTemplateId() {
            return this.templateId;
        }

        /**
         * @return templateName
         */
        public String getTemplateName() {
            return this.templateName;
        }

        public static final class Builder {
            private Integer port; 
            private String templateId; 
            private String templateName; 

            private Builder() {
            } 

            private Builder(HealthTask model) {
                this.port = model.port;
                this.templateId = model.templateId;
                this.templateName = model.templateName;
            } 

            /**
             * Port.
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * TemplateId.
             */
            public Builder templateId(String templateId) {
                this.templateId = templateId;
                return this;
            }

            /**
             * TemplateName.
             */
            public Builder templateName(String templateName) {
                this.templateName = templateName;
                return this;
            }

            public HealthTask build() {
                return new HealthTask(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudGtmAddressPoolResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmAddressPoolResponseBody</p>
     */
    public static class HealthTasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HealthTask")
        private java.util.List<HealthTask> healthTask;

        private HealthTasks(Builder builder) {
            this.healthTask = builder.healthTask;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HealthTasks create() {
            return builder().build();
        }

        /**
         * @return healthTask
         */
        public java.util.List<HealthTask> getHealthTask() {
            return this.healthTask;
        }

        public static final class Builder {
            private java.util.List<HealthTask> healthTask; 

            private Builder() {
            } 

            private Builder(HealthTasks model) {
                this.healthTask = model.healthTask;
            } 

            /**
             * HealthTask.
             */
            public Builder healthTask(java.util.List<HealthTask> healthTask) {
                this.healthTask = healthTask;
                return this;
            }

            public HealthTasks build() {
                return new HealthTasks(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCloudGtmAddressPoolResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmAddressPoolResponseBody</p>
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
     * {@link DescribeCloudGtmAddressPoolResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmAddressPoolResponseBody</p>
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

        @com.aliyun.core.annotation.NameInMap("HealthTasks")
        private HealthTasks healthTasks;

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
            this.healthTasks = builder.healthTasks;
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
         * @return healthTasks
         */
        public HealthTasks getHealthTasks() {
            return this.healthTasks;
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
            private HealthTasks healthTasks; 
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
                this.healthTasks = model.healthTasks;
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
             * <p>The availability status of the address pool. Valid values:</p>
             * <ul>
             * <li><p>available: Available.</p>
             * </li>
             * <li><p>unavailable: Unavailable.</p>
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
             * <p>The time when the address pool was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-15T01:46Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The timestamp that indicates when the address pool was created.</p>
             * 
             * <strong>example:</strong>
             * <p>1527690629357</p>
             */
            public Builder createTimestamp(Long createTimestamp) {
                this.createTimestamp = createTimestamp;
                return this;
            }

            /**
             * <p>The status of the address pool. Valid values:</p>
             * <ul>
             * <li><p>enable: Enabled</p>
             * </li>
             * <li><p>disable: Disabled</p>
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
             * <p>The condition used to determine the health status of the address pool. Valid values:</p>
             * <ul>
             * <li><p>any_ok: At least one address is available.</p>
             * </li>
             * <li><p>p30_ok: At least 30% of the addresses are available.</p>
             * </li>
             * <li><p>p50_ok: At least 50% of the addresses are available.</p>
             * </li>
             * <li><p>p70_ok: At least 70% of the addresses are available.</p>
             * </li>
             * <li><p>all_ok: All addresses are available.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>any_ok</p>
             */
            public Builder healthJudgement(String healthJudgement) {
                this.healthJudgement = healthJudgement;
                return this;
            }

            /**
             * <p>The health status of the address pool. Valid values:</p>
             * <ul>
             * <li><p>ok: The address pool is healthy. All addresses in the address pool are available.</p>
             * </li>
             * <li><p>ok_alert: The address pool is in an alert state. Some addresses are unavailable, but the address pool is still considered healthy. In this state, DNS resolution is performed for available addresses, but not for unavailable addresses.</p>
             * </li>
             * <li><p>exceptional: The address pool is unhealthy. Some or all addresses are unavailable, and the address pool is considered unhealthy.</p>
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
             * HealthTasks.
             */
            public Builder healthTasks(HealthTasks healthTasks) {
                this.healthTasks = healthTasks;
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
             * <p>The notes on the address.</p>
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
             * <p>The time when the address pool was last modified.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-03-15T01:46Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The timestamp that indicates when the address pool was last modified.</p>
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
     * {@link DescribeCloudGtmAddressPoolResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCloudGtmAddressPoolResponseBody</p>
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
}
