// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ebs20210730.models;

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
 * {@link GetDiskPoolResponseBody} extends {@link TeaModel}
 *
 * <p>GetDiskPoolResponseBody</p>
 */
public class GetDiskPoolResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DiskPool")
    private DiskPool diskPool;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetDiskPoolResponseBody(Builder builder) {
        this.diskPool = builder.diskPool;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDiskPoolResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return diskPool
     */
    public DiskPool getDiskPool() {
        return this.diskPool;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private DiskPool diskPool; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetDiskPoolResponseBody model) {
            this.diskPool = model.diskPool;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The disk pool instances.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder diskPool(DiskPool diskPool) {
            this.diskPool = diskPool;
            return this;
        }

        /**
         * <p>The request ID. This ID is returned regardless of whether the API call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>C123F94F-4E38-19AE-942A-A8D6F44F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetDiskPoolResponseBody build() {
            return new GetDiskPoolResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDiskPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetDiskPoolResponseBody</p>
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
             * <p>The tag key of the dedicated cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>ack.aliyun.com</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value of the dedicated cluster.</p>
             * 
             * <strong>example:</strong>
             * <p>jslcht</p>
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
     * {@link GetDiskPoolResponseBody} extends {@link TeaModel}
     *
     * <p>GetDiskPoolResponseBody</p>
     */
    public static class DiskPool extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AliUid")
        private String aliUid;

        @com.aliyun.core.annotation.NameInMap("AutoResizePolicy")
        private String autoResizePolicy;

        @com.aliyun.core.annotation.NameInMap("BpsPerGb")
        private Double bpsPerGb;

        @com.aliyun.core.annotation.NameInMap("CapacityGb")
        private Long capacityGb;

        @com.aliyun.core.annotation.NameInMap("CreateAt")
        private Long createAt;

        @com.aliyun.core.annotation.NameInMap("DeleteAt")
        private Long deleteAt;

        @com.aliyun.core.annotation.NameInMap("DeviceCreatedCount")
        private Long deviceCreatedCount;

        @com.aliyun.core.annotation.NameInMap("DeviceCreatedSizeGb")
        private Long deviceCreatedSizeGb;

        @com.aliyun.core.annotation.NameInMap("DiskCategory")
        private String diskCategory;

        @com.aliyun.core.annotation.NameInMap("DiskPoolId")
        private String diskPoolId;

        @com.aliyun.core.annotation.NameInMap("DiskPoolName")
        private String diskPoolName;

        @com.aliyun.core.annotation.NameInMap("EnableAutoExpand")
        private Boolean enableAutoExpand;

        @com.aliyun.core.annotation.NameInMap("EnableAutoShrink")
        private Boolean enableAutoShrink;

        @com.aliyun.core.annotation.NameInMap("ExpandTargetThreshold")
        private Double expandTargetThreshold;

        @com.aliyun.core.annotation.NameInMap("ExpandTriggerFreeThreshold")
        private Double expandTriggerFreeThreshold;

        @com.aliyun.core.annotation.NameInMap("LastResizeAt")
        private Long lastResizeAt;

        @com.aliyun.core.annotation.NameInMap("ModifyAt")
        private Long modifyAt;

        @com.aliyun.core.annotation.NameInMap("PaymentType")
        private String paymentType;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Tag")
        private java.util.List<Tag> tag;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("TypeChangedAt")
        private Long typeChangedAt;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private DiskPool(Builder builder) {
            this.aliUid = builder.aliUid;
            this.autoResizePolicy = builder.autoResizePolicy;
            this.bpsPerGb = builder.bpsPerGb;
            this.capacityGb = builder.capacityGb;
            this.createAt = builder.createAt;
            this.deleteAt = builder.deleteAt;
            this.deviceCreatedCount = builder.deviceCreatedCount;
            this.deviceCreatedSizeGb = builder.deviceCreatedSizeGb;
            this.diskCategory = builder.diskCategory;
            this.diskPoolId = builder.diskPoolId;
            this.diskPoolName = builder.diskPoolName;
            this.enableAutoExpand = builder.enableAutoExpand;
            this.enableAutoShrink = builder.enableAutoShrink;
            this.expandTargetThreshold = builder.expandTargetThreshold;
            this.expandTriggerFreeThreshold = builder.expandTriggerFreeThreshold;
            this.lastResizeAt = builder.lastResizeAt;
            this.modifyAt = builder.modifyAt;
            this.paymentType = builder.paymentType;
            this.regionId = builder.regionId;
            this.resourceGroupId = builder.resourceGroupId;
            this.status = builder.status;
            this.tag = builder.tag;
            this.type = builder.type;
            this.typeChangedAt = builder.typeChangedAt;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DiskPool create() {
            return builder().build();
        }

        /**
         * @return aliUid
         */
        public String getAliUid() {
            return this.aliUid;
        }

        /**
         * @return autoResizePolicy
         */
        public String getAutoResizePolicy() {
            return this.autoResizePolicy;
        }

        /**
         * @return bpsPerGb
         */
        public Double getBpsPerGb() {
            return this.bpsPerGb;
        }

        /**
         * @return capacityGb
         */
        public Long getCapacityGb() {
            return this.capacityGb;
        }

        /**
         * @return createAt
         */
        public Long getCreateAt() {
            return this.createAt;
        }

        /**
         * @return deleteAt
         */
        public Long getDeleteAt() {
            return this.deleteAt;
        }

        /**
         * @return deviceCreatedCount
         */
        public Long getDeviceCreatedCount() {
            return this.deviceCreatedCount;
        }

        /**
         * @return deviceCreatedSizeGb
         */
        public Long getDeviceCreatedSizeGb() {
            return this.deviceCreatedSizeGb;
        }

        /**
         * @return diskCategory
         */
        public String getDiskCategory() {
            return this.diskCategory;
        }

        /**
         * @return diskPoolId
         */
        public String getDiskPoolId() {
            return this.diskPoolId;
        }

        /**
         * @return diskPoolName
         */
        public String getDiskPoolName() {
            return this.diskPoolName;
        }

        /**
         * @return enableAutoExpand
         */
        public Boolean getEnableAutoExpand() {
            return this.enableAutoExpand;
        }

        /**
         * @return enableAutoShrink
         */
        public Boolean getEnableAutoShrink() {
            return this.enableAutoShrink;
        }

        /**
         * @return expandTargetThreshold
         */
        public Double getExpandTargetThreshold() {
            return this.expandTargetThreshold;
        }

        /**
         * @return expandTriggerFreeThreshold
         */
        public Double getExpandTriggerFreeThreshold() {
            return this.expandTriggerFreeThreshold;
        }

        /**
         * @return lastResizeAt
         */
        public Long getLastResizeAt() {
            return this.lastResizeAt;
        }

        /**
         * @return modifyAt
         */
        public Long getModifyAt() {
            return this.modifyAt;
        }

        /**
         * @return paymentType
         */
        public String getPaymentType() {
            return this.paymentType;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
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
        public java.util.List<Tag> getTag() {
            return this.tag;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return typeChangedAt
         */
        public Long getTypeChangedAt() {
            return this.typeChangedAt;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String aliUid; 
            private String autoResizePolicy; 
            private Double bpsPerGb; 
            private Long capacityGb; 
            private Long createAt; 
            private Long deleteAt; 
            private Long deviceCreatedCount; 
            private Long deviceCreatedSizeGb; 
            private String diskCategory; 
            private String diskPoolId; 
            private String diskPoolName; 
            private Boolean enableAutoExpand; 
            private Boolean enableAutoShrink; 
            private Double expandTargetThreshold; 
            private Double expandTriggerFreeThreshold; 
            private Long lastResizeAt; 
            private Long modifyAt; 
            private String paymentType; 
            private String regionId; 
            private String resourceGroupId; 
            private String status; 
            private java.util.List<Tag> tag; 
            private String type; 
            private Long typeChangedAt; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(DiskPool model) {
                this.aliUid = model.aliUid;
                this.autoResizePolicy = model.autoResizePolicy;
                this.bpsPerGb = model.bpsPerGb;
                this.capacityGb = model.capacityGb;
                this.createAt = model.createAt;
                this.deleteAt = model.deleteAt;
                this.deviceCreatedCount = model.deviceCreatedCount;
                this.deviceCreatedSizeGb = model.deviceCreatedSizeGb;
                this.diskCategory = model.diskCategory;
                this.diskPoolId = model.diskPoolId;
                this.diskPoolName = model.diskPoolName;
                this.enableAutoExpand = model.enableAutoExpand;
                this.enableAutoShrink = model.enableAutoShrink;
                this.expandTargetThreshold = model.expandTargetThreshold;
                this.expandTriggerFreeThreshold = model.expandTriggerFreeThreshold;
                this.lastResizeAt = model.lastResizeAt;
                this.modifyAt = model.modifyAt;
                this.paymentType = model.paymentType;
                this.regionId = model.regionId;
                this.resourceGroupId = model.resourceGroupId;
                this.status = model.status;
                this.tag = model.tag;
                this.type = model.type;
                this.typeChangedAt = model.typeChangedAt;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1587697898****</p>
             */
            public Builder aliUid(String aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The automatic expansion policy.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enableAutoExpand&quot;:true,&quot;enableAutoShrink&quot;:false,&quot;expandTargetThreshold&quot;:0.1,&quot;expandTriggerFreeThreshold&quot;:0.2}</p>
             */
            public Builder autoResizePolicy(String autoResizePolicy) {
                this.autoResizePolicy = autoResizePolicy;
                return this;
            }

            /**
             * <p>The performance density, which is the throughput delivered per GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>0.1</p>
             */
            public Builder bpsPerGb(Double bpsPerGb) {
                this.bpsPerGb = bpsPerGb;
                return this;
            }

            /**
             * <p>The capacity of the disk pool in GiB.</p>
             * 
             * <strong>example:</strong>
             * <p>10240</p>
             */
            public Builder capacityGb(Long capacityGb) {
                this.capacityGb = capacityGb;
                return this;
            }

            /**
             * <p>The creation timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder createAt(Long createAt) {
                this.createAt = createAt;
                return this;
            }

            /**
             * <p>The release timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder deleteAt(Long deleteAt) {
                this.deleteAt = deleteAt;
                return this;
            }

            /**
             * <p>The number of created cloud disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder deviceCreatedCount(Long deviceCreatedCount) {
                this.deviceCreatedCount = deviceCreatedCount;
                return this;
            }

            /**
             * <p>The total capacity of the created cloud disks.</p>
             * 
             * <strong>example:</strong>
             * <p>1024</p>
             */
            public Builder deviceCreatedSizeGb(Long deviceCreatedSizeGb) {
                this.deviceCreatedSizeGb = deviceCreatedSizeGb;
                return this;
            }

            /**
             * <p>The cloud disk category. Valid values:</p>
             * <ul>
             * <li>cloud_agentic_disk: Agentic Disk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>cloud_agentic_disk</p>
             */
            public Builder diskCategory(String diskCategory) {
                this.diskCategory = diskCategory;
                return this;
            }

            /**
             * <p>The ID of the disk pool instance.</p>
             * 
             * <strong>example:</strong>
             * <p>dp-xxxxx</p>
             */
            public Builder diskPoolId(String diskPoolId) {
                this.diskPoolId = diskPoolId;
                return this;
            }

            /**
             * <p>The name of the disk pool.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder diskPoolName(String diskPoolName) {
                this.diskPoolName = diskPoolName;
                return this;
            }

            /**
             * <p>Specifies whether automatic capacity expansion is enabled. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableAutoExpand(Boolean enableAutoExpand) {
                this.enableAutoExpand = enableAutoExpand;
                return this;
            }

            /**
             * <p>Specifies whether automatic scale-in is enabled for the cluster. Default value: false. This parameter cannot be modified.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enableAutoShrink(Boolean enableAutoShrink) {
                this.enableAutoShrink = enableAutoShrink;
                return this;
            }

            /**
             * <p>The automatic expansion capacity is calculated by multiplying the total capacity of the disk pool by the expansion step. Valid values for the expansion step range from 0.1 to 1, which corresponds to 10% to 100%. Default value: 0.1. This field is currently returned in the AutoResizePolicy field and is not returned separately.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder expandTargetThreshold(Double expandTargetThreshold) {
                this.expandTargetThreshold = expandTargetThreshold;
                return this;
            }

            /**
             * <p>The percentage of remaining capacity in the disk pool that triggers expansion. Automatic expansion is triggered when the percentage of remaining capacity in the disk pool is less than or equal to this threshold. Valid values range from 0.1 to 0.5, which corresponds to 10% to 50%. Default value: 0.4. This field is currently returned in the AutoResizePolicy field and is not returned separately.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder expandTriggerFreeThreshold(Double expandTriggerFreeThreshold) {
                this.expandTriggerFreeThreshold = expandTriggerFreeThreshold;
                return this;
            }

            /**
             * <p>The timestamp of the last expansion.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder lastResizeAt(Long lastResizeAt) {
                this.lastResizeAt = lastResizeAt;
                return this;
            }

            /**
             * <p>The modification timestamp.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder modifyAt(Long modifyAt) {
                this.modifyAt = modifyAt;
                return this;
            }

            /**
             * <p>The billing method. Only pay-as-you-go is currently supported. Default value: POSTPAY. This field is currently not returned.</p>
             * 
             * <strong>example:</strong>
             * <p>POSTPAY</p>
             */
            public Builder paymentType(String paymentType) {
                this.paymentType = paymentType;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The ID of the enterprise resource group to which the disk pool belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-aek3lwgiiepiijq</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The status of the disk pool.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of tags, which contains up to 20 sub-items.</p>
             * 
             * <strong>example:</strong>
             * <p>[]</p>
             */
            public Builder tag(java.util.List<Tag> tag) {
                this.tag = tag;
                return this;
            }

            /**
             * <p>The disk pool type. Valid values:</p>
             * <ul>
             * <li>Standard: Basic.
             * Default value: Standard.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Standard</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The timestamp of the type change.</p>
             * 
             * <strong>example:</strong>
             * <p>1797584227</p>
             */
            public Builder typeChangedAt(Long typeChangedAt) {
                this.typeChangedAt = typeChangedAt;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-k</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public DiskPool build() {
                return new DiskPool(this);
            } 

        } 

    }
}
