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
 * {@link CreateDiskPoolRequest} extends {@link RequestModel}
 *
 * <p>CreateDiskPoolRequest</p>
 */
public class CreateDiskPoolRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CapacityGb")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long capacityGb;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DiskPoolName")
    private String diskPoolName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EnableAutoExpand")
    private Boolean enableAutoExpand;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpandTargetThreshold")
    private Double expandTargetThreshold;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ExpandTriggerFreeThreshold")
    private Double expandTriggerFreeThreshold;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PaymentType")
    private String paymentType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String zoneId;

    private CreateDiskPoolRequest(Builder builder) {
        super(builder);
        this.capacityGb = builder.capacityGb;
        this.clientToken = builder.clientToken;
        this.diskPoolName = builder.diskPoolName;
        this.enableAutoExpand = builder.enableAutoExpand;
        this.expandTargetThreshold = builder.expandTargetThreshold;
        this.expandTriggerFreeThreshold = builder.expandTriggerFreeThreshold;
        this.paymentType = builder.paymentType;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.tag = builder.tag;
        this.type = builder.type;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDiskPoolRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return capacityGb
     */
    public Long getCapacityGb() {
        return this.capacityGb;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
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
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<CreateDiskPoolRequest, Builder> {
        private Long capacityGb; 
        private String clientToken; 
        private String diskPoolName; 
        private Boolean enableAutoExpand; 
        private Double expandTargetThreshold; 
        private Double expandTriggerFreeThreshold; 
        private String paymentType; 
        private String regionId; 
        private String resourceGroupId; 
        private java.util.List<Tag> tag; 
        private String type; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(CreateDiskPoolRequest request) {
            super(request);
            this.capacityGb = request.capacityGb;
            this.clientToken = request.clientToken;
            this.diskPoolName = request.diskPoolName;
            this.enableAutoExpand = request.enableAutoExpand;
            this.expandTargetThreshold = request.expandTargetThreshold;
            this.expandTriggerFreeThreshold = request.expandTriggerFreeThreshold;
            this.paymentType = request.paymentType;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.tag = request.tag;
            this.type = request.type;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>The capacity of the disk pool in GiB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10240</p>
         */
        public Builder capacityGb(Long capacityGb) {
            this.putBodyParameter("CapacityGb", capacityGb);
            this.capacityGb = capacityGb;
            return this;
        }

        /**
         * <p>The client token that is used to identify the request.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-42665544****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The name of the disk pool.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder diskPoolName(String diskPoolName) {
            this.putBodyParameter("DiskPoolName", diskPoolName);
            this.diskPoolName = diskPoolName;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic capacity expansion. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableAutoExpand(Boolean enableAutoExpand) {
            this.putBodyParameter("EnableAutoExpand", enableAutoExpand);
            this.enableAutoExpand = enableAutoExpand;
            return this;
        }

        /**
         * <p>The expansion step used to calculate the automatically expanded capacity. The expanded capacity equals the total capacity of the disk pool multiplied by the expansion step. Valid values: 0.1 to 1, which corresponds to 10% to 100%. Default value: 0.1.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        public Builder expandTargetThreshold(Double expandTargetThreshold) {
            this.putBodyParameter("ExpandTargetThreshold", expandTargetThreshold);
            this.expandTargetThreshold = expandTargetThreshold;
            return this;
        }

        /**
         * <p>The percentage of remaining capacity in the disk pool that triggers capacity expansion. When the percentage of remaining capacity in the disk pool is less than or equal to the trigger threshold, automatic capacity expansion is triggered. Valid values: 0.1 to 0.5, which corresponds to 10% to 50%. Default value: 0.4.</p>
         * 
         * <strong>example:</strong>
         * <p>0.2</p>
         */
        public Builder expandTriggerFreeThreshold(Double expandTriggerFreeThreshold) {
            this.putBodyParameter("ExpandTriggerFreeThreshold", expandTriggerFreeThreshold);
            this.expandTriggerFreeThreshold = expandTriggerFreeThreshold;
            return this;
        }

        /**
         * <p>The billing method. Only pay-as-you-go is supported. Default value: POSTPAY.</p>
         * 
         * <strong>example:</strong>
         * <p>POSTPAY</p>
         */
        public Builder paymentType(String paymentType) {
            this.putBodyParameter("PaymentType", paymentType);
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the resource group. This parameter is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aekz*****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The tag key-value pairs of the resource. This parameter is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>The type of the disk pool. Valid values:</p>
         * <ul>
         * <li>Standard: Basic.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Standard</p>
         */
        public Builder type(String type) {
            this.putBodyParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai-f</p>
         */
        public Builder zoneId(String zoneId) {
            this.putBodyParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public CreateDiskPoolRequest build() {
            return new CreateDiskPoolRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateDiskPoolRequest} extends {@link TeaModel}
     *
     * <p>CreateDiskPoolRequest</p>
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
             * <p>The tag key of the resource. Valid values of N: 1 to 20. The tag key cannot be an empty string. It can be up to 128 characters in length and cannot start with aliyun or acs:. It cannot contain http:// or https://.</p>
             * 
             * <strong>example:</strong>
             * <p>tag-key</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value of the resource. Valid values of N: 1 to 20. The tag value can be an empty string. It can be up to 128 characters in length and cannot start with acs:. It cannot contain http:// or https://.</p>
             * 
             * <strong>example:</strong>
             * <p>tag-value</p>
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
}
