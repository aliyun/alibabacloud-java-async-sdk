// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link CreateWuyingServerRequest} extends {@link RequestModel}
 *
 * <p>CreateWuyingServerRequest</p>
 */
public class CreateWuyingServerRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Amount")
    private Integer amount;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoPay")
    private Boolean autoPay;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoRenew")
    private Boolean autoRenew;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Bandwidth")
    @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 2)
    private Integer bandwidth;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BizRegionId")
    private String bizRegionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ChargeType")
    private String chargeType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DataDisk")
    private java.util.List<DataDisk> dataDisk;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ErdmaEnabled")
    private Boolean erdmaEnabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GpuDriverVersion")
    private String gpuDriverVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HostName")
    private String hostName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IdempotenceToken")
    private String idempotenceToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImageId")
    private String imageId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MaxPrice")
    private Float maxPrice;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ModelConfig")
    private ModelConfig modelConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NetworkStrategyType")
    private String networkStrategyType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Password")
    private String password;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Period")
    private Integer period;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PeriodUnit")
    private String periodUnit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductType")
    private String productType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PromotionId")
    private String promotionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SavingPlanId")
    private String savingPlanId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ServerInstanceType")
    private String serverInstanceType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ServerPortRange")
    private String serverPortRange;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SubPayType")
    private String subPayType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SystemDiskCategory")
    private String systemDiskCategory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SystemDiskPerformanceLevel")
    private String systemDiskPerformanceLevel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SystemDiskSize")
    private Integer systemDiskSize;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VSwitchIds")
    private java.util.List<String> vSwitchIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("VirtualNodePoolId")
    private String virtualNodePoolId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("WuyingServerName")
    private String wuyingServerName;

    private CreateWuyingServerRequest(Builder builder) {
        super(builder);
        this.amount = builder.amount;
        this.autoPay = builder.autoPay;
        this.autoRenew = builder.autoRenew;
        this.bandwidth = builder.bandwidth;
        this.bizRegionId = builder.bizRegionId;
        this.chargeType = builder.chargeType;
        this.dataDisk = builder.dataDisk;
        this.erdmaEnabled = builder.erdmaEnabled;
        this.gpuDriverVersion = builder.gpuDriverVersion;
        this.hostName = builder.hostName;
        this.idempotenceToken = builder.idempotenceToken;
        this.imageId = builder.imageId;
        this.maxPrice = builder.maxPrice;
        this.modelConfig = builder.modelConfig;
        this.networkStrategyType = builder.networkStrategyType;
        this.officeSiteId = builder.officeSiteId;
        this.password = builder.password;
        this.period = builder.period;
        this.periodUnit = builder.periodUnit;
        this.productType = builder.productType;
        this.promotionId = builder.promotionId;
        this.savingPlanId = builder.savingPlanId;
        this.serverInstanceType = builder.serverInstanceType;
        this.serverPortRange = builder.serverPortRange;
        this.subPayType = builder.subPayType;
        this.systemDiskCategory = builder.systemDiskCategory;
        this.systemDiskPerformanceLevel = builder.systemDiskPerformanceLevel;
        this.systemDiskSize = builder.systemDiskSize;
        this.vSwitchIds = builder.vSwitchIds;
        this.virtualNodePoolId = builder.virtualNodePoolId;
        this.wuyingServerName = builder.wuyingServerName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateWuyingServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return amount
     */
    public Integer getAmount() {
        return this.amount;
    }

    /**
     * @return autoPay
     */
    public Boolean getAutoPay() {
        return this.autoPay;
    }

    /**
     * @return autoRenew
     */
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    /**
     * @return bandwidth
     */
    public Integer getBandwidth() {
        return this.bandwidth;
    }

    /**
     * @return bizRegionId
     */
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    /**
     * @return chargeType
     */
    public String getChargeType() {
        return this.chargeType;
    }

    /**
     * @return dataDisk
     */
    public java.util.List<DataDisk> getDataDisk() {
        return this.dataDisk;
    }

    /**
     * @return erdmaEnabled
     */
    public Boolean getErdmaEnabled() {
        return this.erdmaEnabled;
    }

    /**
     * @return gpuDriverVersion
     */
    public String getGpuDriverVersion() {
        return this.gpuDriverVersion;
    }

    /**
     * @return hostName
     */
    public String getHostName() {
        return this.hostName;
    }

    /**
     * @return idempotenceToken
     */
    public String getIdempotenceToken() {
        return this.idempotenceToken;
    }

    /**
     * @return imageId
     */
    public String getImageId() {
        return this.imageId;
    }

    /**
     * @return maxPrice
     */
    public Float getMaxPrice() {
        return this.maxPrice;
    }

    /**
     * @return modelConfig
     */
    public ModelConfig getModelConfig() {
        return this.modelConfig;
    }

    /**
     * @return networkStrategyType
     */
    public String getNetworkStrategyType() {
        return this.networkStrategyType;
    }

    /**
     * @return officeSiteId
     */
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * @return period
     */
    public Integer getPeriod() {
        return this.period;
    }

    /**
     * @return periodUnit
     */
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    /**
     * @return productType
     */
    public String getProductType() {
        return this.productType;
    }

    /**
     * @return promotionId
     */
    public String getPromotionId() {
        return this.promotionId;
    }

    /**
     * @return savingPlanId
     */
    public String getSavingPlanId() {
        return this.savingPlanId;
    }

    /**
     * @return serverInstanceType
     */
    public String getServerInstanceType() {
        return this.serverInstanceType;
    }

    /**
     * @return serverPortRange
     */
    public String getServerPortRange() {
        return this.serverPortRange;
    }

    /**
     * @return subPayType
     */
    public String getSubPayType() {
        return this.subPayType;
    }

    /**
     * @return systemDiskCategory
     */
    public String getSystemDiskCategory() {
        return this.systemDiskCategory;
    }

    /**
     * @return systemDiskPerformanceLevel
     */
    public String getSystemDiskPerformanceLevel() {
        return this.systemDiskPerformanceLevel;
    }

    /**
     * @return systemDiskSize
     */
    public Integer getSystemDiskSize() {
        return this.systemDiskSize;
    }

    /**
     * @return vSwitchIds
     */
    public java.util.List<String> getVSwitchIds() {
        return this.vSwitchIds;
    }

    /**
     * @return virtualNodePoolId
     */
    public String getVirtualNodePoolId() {
        return this.virtualNodePoolId;
    }

    /**
     * @return wuyingServerName
     */
    public String getWuyingServerName() {
        return this.wuyingServerName;
    }

    public static final class Builder extends Request.Builder<CreateWuyingServerRequest, Builder> {
        private Integer amount; 
        private Boolean autoPay; 
        private Boolean autoRenew; 
        private Integer bandwidth; 
        private String bizRegionId; 
        private String chargeType; 
        private java.util.List<DataDisk> dataDisk; 
        private Boolean erdmaEnabled; 
        private String gpuDriverVersion; 
        private String hostName; 
        private String idempotenceToken; 
        private String imageId; 
        private Float maxPrice; 
        private ModelConfig modelConfig; 
        private String networkStrategyType; 
        private String officeSiteId; 
        private String password; 
        private Integer period; 
        private String periodUnit; 
        private String productType; 
        private String promotionId; 
        private String savingPlanId; 
        private String serverInstanceType; 
        private String serverPortRange; 
        private String subPayType; 
        private String systemDiskCategory; 
        private String systemDiskPerformanceLevel; 
        private Integer systemDiskSize; 
        private java.util.List<String> vSwitchIds; 
        private String virtualNodePoolId; 
        private String wuyingServerName; 

        private Builder() {
            super();
        } 

        private Builder(CreateWuyingServerRequest request) {
            super(request);
            this.amount = request.amount;
            this.autoPay = request.autoPay;
            this.autoRenew = request.autoRenew;
            this.bandwidth = request.bandwidth;
            this.bizRegionId = request.bizRegionId;
            this.chargeType = request.chargeType;
            this.dataDisk = request.dataDisk;
            this.erdmaEnabled = request.erdmaEnabled;
            this.gpuDriverVersion = request.gpuDriverVersion;
            this.hostName = request.hostName;
            this.idempotenceToken = request.idempotenceToken;
            this.imageId = request.imageId;
            this.maxPrice = request.maxPrice;
            this.modelConfig = request.modelConfig;
            this.networkStrategyType = request.networkStrategyType;
            this.officeSiteId = request.officeSiteId;
            this.password = request.password;
            this.period = request.period;
            this.periodUnit = request.periodUnit;
            this.productType = request.productType;
            this.promotionId = request.promotionId;
            this.savingPlanId = request.savingPlanId;
            this.serverInstanceType = request.serverInstanceType;
            this.serverPortRange = request.serverPortRange;
            this.subPayType = request.subPayType;
            this.systemDiskCategory = request.systemDiskCategory;
            this.systemDiskPerformanceLevel = request.systemDiskPerformanceLevel;
            this.systemDiskSize = request.systemDiskSize;
            this.vSwitchIds = request.vSwitchIds;
            this.virtualNodePoolId = request.virtualNodePoolId;
            this.wuyingServerName = request.wuyingServerName;
        } 

        /**
         * <p>The number of workstations to create. Default value: <code>1</code>. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder amount(Integer amount) {
            this.putBodyParameter("Amount", amount);
            this.amount = amount;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic payment. Default value: <code>false</code>.</p>
         * <ul>
         * <li><code>true</code>: attempts to automatically pay when the order is placed.</li>
         * <li><code>false</code>: requires manual payment after the order is created.</li>
         * </ul>
         * <p>A returned workstation ID does not indicate that the resource has been created. You must still confirm that the order payment is completed and query the workstation status.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoPay(Boolean autoPay) {
            this.putBodyParameter("AutoPay", autoPay);
            this.autoPay = autoPay;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto-renewal. Default value: <code>false</code>.</p>
         * <ul>
         * <li><code>true</code>: enables auto-renewal.</li>
         * <li><code>false</code>: disables auto-renewal.</li>
         * </ul>
         * <p>Whether this parameter can be configured depends on the sales rules of the selected billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.putBodyParameter("AutoRenew", autoRenew);
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * <p>The bandwidth. Unit: Mbit/s. If this parameter is specified, the value must be greater than 0 and cannot exceed 1000.</p>
         * <p>This parameter is required when <code>NetworkStrategyType</code> is set to <code>DirectIp</code>. The value must also meet the actual available configurations of the target region and office network.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder bandwidth(Integer bandwidth) {
            this.putBodyParameter("Bandwidth", bandwidth);
            this.bandwidth = bandwidth;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder bizRegionId(String bizRegionId) {
            this.putBodyParameter("BizRegionId", bizRegionId);
            this.bizRegionId = bizRegionId;
            return this;
        }

        /**
         * <p>The billing method. <strong>This parameter is required.</strong> If this parameter is not specified or an unrecognized value is specified, <code>InvalidParameter.chargeType</code> is returned.</p>
         * <ul>
         * <li><code>PrePaid</code>: subscription. You must specify both <code>Period</code> and <code>PeriodUnit</code>, and use the matching <code>SubPayType=prePaid</code>.</li>
         * <li><code>PostPaid</code>: pay-as-you-go. The sub-billing method and specification must support the corresponding sales method.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PrePaid</p>
         */
        public Builder chargeType(String chargeType) {
            this.putBodyParameter("ChargeType", chargeType);
            this.chargeType = chargeType;
            return this;
        }

        /**
         * <p>The list of data cloud disks. This parameter is optional. You can configure up to 16 data cloud disks, and the number cannot exceed the maximum number supported by the selected workstation specification. The data cloud disk types and performance levels in the same request must be the same. The capacity of each data cloud disk is verified separately.</p>
         */
        public Builder dataDisk(java.util.List<DataDisk> dataDisk) {
            this.putBodyParameter("DataDisk", dataDisk);
            this.dataDisk = dataDisk;
            return this;
        }

        /**
         * <p>Specifies whether to enable the dedicated eRDMA NIC.</p>
         * <ul>
         * <li><code>true</code>: enabled.</li>
         * <li><code>false</code>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder erdmaEnabled(Boolean erdmaEnabled) {
            this.putBodyParameter("ErdmaEnabled", erdmaEnabled);
            this.erdmaEnabled = erdmaEnabled;
            return this;
        }

        /**
         * <p>The configuration version of the GPU driver, such as grid19.</p>
         * 
         * <strong>example:</strong>
         * <p>grid19</p>
         */
        public Builder gpuDriverVersion(String gpuDriverVersion) {
            this.putBodyParameter("GpuDriverVersion", gpuDriverVersion);
            this.gpuDriverVersion = gpuDriverVersion;
            return this;
        }

        /**
         * <p>The hostname. The limits are as follows:</p>
         * <ul>
         * <li><p>The hostname cannot start or end with a period (.) or a hyphen (-). Consecutive periods or hyphens are not allowed.</p>
         * </li>
         * <li><p>Windows workstation: The hostname must be 2 to 15 characters in length. Periods (.) are not supported. Consecutive hyphens are not allowed. The hostname cannot contain only digits. It can contain uppercase and lowercase letters, digits, and hyphens (-).</p>
         * </li>
         * <li><p>Linux workstation:</p>
         * <ul>
         * <li><p>The hostname must be 2 to 64 characters in length. Multiple periods (.) are supported. The string between two periods is a segment, and each segment can contain uppercase and lowercase letters, digits, and hyphens (-).</p>
         * </li>
         * <li><p>You can use the <code>${instance_id}</code> placeholder to write the instance ID into the <code>HostName</code> parameter. For example, if <code>HostName</code> is set to <code>k8s-${instance_id}</code> and the created ECS instance ID is <code>i-123abc****</code>, the hostname of the instance is <code>k8s-i-123abc****</code>.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p>When you create multiple workstation instances at a time, you can use the <code>name_prefix[begin_number,bits]name_suffix</code> naming format to uniformly name the workstations. For example, if <code>HostName</code> is set to <code>ecd-[1,4]-test</code>, the hostname of the first workstation is <code>ecd-0001-test</code>, the hostname of the second workstation is <code>ecd-0002-test</code>, and so on.</p>
         * <ul>
         * <li><p><code>name_prefix</code>: the prefix of the hostname.</p>
         * </li>
         * <li><p><code>[begin_number,bits]</code>: the sequential number in the hostname.</p>
         * <ul>
         * <li><p><code>begin_number</code>: the starting number. Valid values: 0 to 999999. Default value: 0. If the specified value is invalid, it is set to 0.</p>
         * </li>
         * <li><p><code>bits</code>: the number of digits. Valid values: 1 to 6. Default value: 6. If the specified value is invalid, it is set to 6.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p><code>name_suffix</code>: the suffix of the hostname.</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>testhost</p>
         */
        public Builder hostName(String hostName) {
            this.putBodyParameter("HostName", hostName);
            this.hostName = hostName;
            return this;
        }

        /**
         * <p>The idempotence token that ensures the uniqueness of the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>6a1b8c3d</p>
         */
        public Builder idempotenceToken(String idempotenceToken) {
            this.putBodyParameter("IdempotenceToken", idempotenceToken);
            this.idempotenceToken = idempotenceToken;
            return this;
        }

        /**
         * <p>The ID of the workstation image. <strong>This parameter is required when you create a workstation by calling this operation.</strong> If this parameter is not specified, <code>InvalidParameter.imageId</code> is returned.</p>
         * <p>You can call <a href="~~ListImage~~">ListImage</a> to obtain the image ID applicable to the target workstation.</p>
         * 
         * <strong>example:</strong>
         * <p>img-bp13mu****</p>
         */
        public Builder imageId(String imageId) {
            this.putBodyParameter("ImageId", imageId);
            this.imageId = imageId;
            return this;
        }

        /**
         * <p>The maximum bid for a preemptible workstation. This parameter is required when <code>ChargeType</code> is set to <code>PostPaid</code> and <code>SubPayType</code> is set to <code>spot</code>. If this parameter is not specified, <code>InvalidParameter.maxPrice</code> is returned. The final availability depends on the preemptible sales rules of the target specification.</p>
         * 
         * <strong>example:</strong>
         * <p>0.05</p>
         */
        public Builder maxPrice(Float maxPrice) {
            this.putBodyParameter("MaxPrice", maxPrice);
            this.maxPrice = maxPrice;
            return this;
        }

        /**
         * <p>The model configuration of the model workstation. This parameter is required when <code>ProductType</code> is set to <code>WuyingModelServer</code>. It includes the model identifier, access method, and runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ModelId&quot;:&quot;demo-model&quot;,&quot;ModelAccessMethod&quot;:&quot;Lan&quot;,&quot;ServerRunConfig&quot;:{&quot;SettingMode&quot;:&quot;Basic&quot;,&quot;MaxModelLen&quot;:16384,&quot;MaxNumSeqs&quot;:4}}</p>
         */
        public Builder modelConfig(ModelConfig modelConfig) {
            String modelConfigShrink = shrink(modelConfig, "ModelConfig", "json");
            this.putBodyParameter("ModelConfig", modelConfigShrink);
            this.modelConfig = modelConfig;
            return this;
        }

        /**
         * <p>The network policy type (invitational preview).</p>
         * 
         * <strong>example:</strong>
         * <p>DirectIp</p>
         */
        public Builder networkStrategyType(String networkStrategyType) {
            this.putBodyParameter("NetworkStrategyType", networkStrategyType);
            this.networkStrategyType = networkStrategyType;
            return this;
        }

        /**
         * <p>The ID of the office network. To specify an office network, specify the ID of an available office network for the current account in the target region.</p>
         * <p>If this parameter is not specified, the service attempts to reuse a valid office network configured for the current account in the region. If no reusable network is available, a default office network is created. If this process fails, the workstation creation fails.</p>
         * <p>The office network ID is different from the region ID and zone ID. You cannot use the zone ID returned by <a href="~~ListZones~~">ListZones</a> as a substitute.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-643067****</p>
         */
        public Builder officeSiteId(String officeSiteId) {
            this.putBodyParameter("OfficeSiteId", officeSiteId);
            this.officeSiteId = officeSiteId;
            return this;
        }

        /**
         * <p>The logon password of the workstation. <strong>This parameter is required when you create a workstation by calling this operation.</strong> If this parameter is not specified, <code>InvalidParameter.password</code> is returned.</p>
         * <p>The password must be 8 to 30 characters in length and must contain at least three of the following character types: uppercase letters, lowercase letters, digits, and special characters. Spaces, Chinese characters, backslashes, and double quotation marks are not supported. The supported special characters are:</p>
         * <pre><code class="language-text">()`~!@#$%^&amp;*-_+=|{}[]:;\&quot;&lt;&gt;,.?/
         * </code></pre>
         * <p>The password of a Windows workstation cannot start with a forward slash <code>/</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>YourPassword123</p>
         */
        public Builder password(String password) {
            this.putBodyParameter("Password", password);
            this.password = password;
            return this;
        }

        /**
         * <p>The numeric part of the subscription duration. This parameter is used together with <code>PeriodUnit</code>.</p>
         * <p><strong>This parameter is required when <code>ChargeType</code> is set to <code>PrePaid</code>, and <code>PeriodUnit</code> must also be specified. This parameter has no default value.</strong> If this parameter is not specified, <code>InvalidParameter.period</code> is returned (HTTP status code: 400). For example, <code>Period=1</code> and <code>PeriodUnit=Month</code> indicate a subscription duration of one month.</p>
         * <p>The numeric value and unit are verified based on the requested combination and are not automatically converted to other periods. The subscription duration must comply with the sales rules of the target workstation product. If the order verification determines that the combination exceeds the allowed range, <code>OrderPeriod.Invalid</code> is returned (HTTP status code: 400).</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder period(Integer period) {
            this.putBodyParameter("Period", period);
            this.period = period;
            return this;
        }

        /**
         * <p>The unit of the subscription duration. This parameter is used together with <code>Period</code>.</p>
         * <p><strong>This parameter is required when <code>ChargeType</code> is set to <code>PrePaid</code>, and <code>Period</code> must also be specified.</strong> If this parameter is not specified or an unrecognized unit is specified, <code>InvalidParameter.periodUnit</code> is returned (HTTP status code: 400). The value is case-sensitive.</p>
         * <p>The following units are recognized by this operation:</p>
         * <ul>
         * <li><code>Hour</code>: hour.</li>
         * <li><code>Day</code>: day.</li>
         * <li><code>Week</code>: week.</li>
         * <li><code>Month</code>: month.</li>
         * <li><code>Year</code>: year.</li>
         * </ul>
         * <p>The actual combination of unit and numeric value that can be purchased must comply with the sales rules of the target workstation product. A recognized unit does not mean that the combination can definitely be purchased.</p>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        public Builder periodUnit(String periodUnit) {
            this.putBodyParameter("PeriodUnit", periodUnit);
            this.periodUnit = periodUnit;
            return this;
        }

        /**
         * <p>The product type. For a model creation workstation, set this parameter to <code>WuyingModelServer</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>WuyingModelServer</p>
         */
        public Builder productType(String productType) {
            this.putBodyParameter("ProductType", productType);
            this.productType = productType;
            return this;
        }

        /**
         * <p>The ID of the discount.</p>
         * <blockquote>
         * <p>If <code>PromotionId</code> is specified, the system attempts to apply the corresponding discount.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>17440009****</p>
         */
        public Builder promotionId(String promotionId) {
            this.putBodyParameter("PromotionId", promotionId);
            this.promotionId = promotionId;
            return this;
        }

        /**
         * <p>The ID of the savings plan.</p>
         * 
         * <strong>example:</strong>
         * <p>spn-ce3f5b4fk**46CY</p>
         */
        public Builder savingPlanId(String savingPlanId) {
            this.putBodyParameter("SavingPlanId", savingPlanId);
            this.savingPlanId = savingPlanId;
            return this;
        }

        /**
         * <p>The workstation specification. <strong>This parameter is required.</strong> If this parameter is not specified, <code>InvalidParameter.serverInstanceType</code> is returned.</p>
         * <p>You can call <a href="~~ListNodeInstanceType~~">ListNodeInstanceType</a> to query the specifications available for purchase in the target region and confirm that they support the selected billing method.</p>
         * 
         * <strong>example:</strong>
         * <p>eds.proworkstation_flagship_elite_ne.96c384g.192g4x</p>
         */
        public Builder serverInstanceType(String serverInstanceType) {
            this.putBodyParameter("ServerInstanceType", serverInstanceType);
            this.serverInstanceType = serverInstanceType;
            return this;
        }

        /**
         * <p>The range of service ports.</p>
         * 
         * <strong>example:</strong>
         * <p>22/22</p>
         */
        public Builder serverPortRange(String serverPortRange) {
            this.putBodyParameter("ServerPortRange", serverPortRange);
            this.serverPortRange = serverPortRange;
            return this;
        }

        /**
         * <p>The sub-billing method. This parameter must match <code>ChargeType</code> and the sales method of the target specification.</p>
         * <p>Billing combinations for Enterprise Edition workstations:</p>
         * <ul>
         * <li><code>ChargeType=PrePaid</code>: use <code>prePaid</code>, which indicates subscription. It cannot be used with <code>postPaid</code>.</li>
         * <li><code>ChargeType=PostPaid</code>: usually use <code>postPaid</code>, which indicates pay-as-you-go. If you use <code>spot</code> for preemptible billing, you must also specify <code>MaxPrice</code>, and the target specification must support this method.</li>
         * </ul>
         * <p>If this parameter is not specified, the default value is <code>prePaid</code> for <code>PrePaid</code> and <code>postPaid</code> for <code>PostPaid</code>. Incompatible combinations may return <code>InvalidOrder.CommodityCodeNotMatch</code>.</p>
         * <p>The enum values are as follows. The actual availability depends on the sales method of the target resource. You cannot arbitrarily combine different billing methods.</p>
         * <ul>
         * <li><code>prePaid</code>: subscription.</li>
         * <li><code>postPaid</code>: pay-as-you-go.</li>
         * <li><code>spot</code>: preemptible billing.</li>
         * <li><code>duration</code>: duration package.</li>
         * <li><code>mau</code>: pay-as-you-go based on monthly active users.</li>
         * <li><code>monthPackage</code>: monthly subscription.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>prePaid</p>
         */
        public Builder subPayType(String subPayType) {
            this.putBodyParameter("SubPayType", subPayType);
            this.subPayType = subPayType;
            return this;
        }

        /**
         * <p>The type of the system cloud disk. Default value: <code>cloud_auto</code>.</p>
         * <ul>
         * <li><code>cloud</code>: basic cloud disk.</li>
         * <li><code>cloud_efficiency</code>: ultra disk.</li>
         * <li><code>cloud_ssd</code>: standard SSD.</li>
         * <li><code>cloud_essd</code>: ESSD.</li>
         * <li><code>cloud_auto</code>: ESSD AutoPL disk.</li>
         * </ul>
         * <p>If you set this parameter to <code>cloud_essd</code>, you must specify <code>SystemDiskPerformanceLevel</code>. The final availability is subject to the limits of the specification, region, and cloud disk capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_auto</p>
         */
        public Builder systemDiskCategory(String systemDiskCategory) {
            this.putBodyParameter("SystemDiskCategory", systemDiskCategory);
            this.systemDiskCategory = systemDiskCategory;
            return this;
        }

        /**
         * <p>The performance level of the ESSD system cloud disk. This parameter is required when <code>SystemDiskCategory</code> is set to <code>cloud_essd</code>.</p>
         * <ul>
         * <li><code>PL0</code>: ESSD performance level 0.</li>
         * <li><code>PL1</code>: ESSD performance level 1.</li>
         * <li><code>PL2</code>: ESSD performance level 2.</li>
         * <li><code>PL3</code>: ESSD performance level 3.</li>
         * </ul>
         * <p>The capacity must also meet the 10 GiB step size for system cloud disks: at least 20 GiB for PL0 and PL1, at least 470 GiB for PL2, and at least 1270 GiB for PL3.</p>
         * 
         * <strong>example:</strong>
         * <p>PL0</p>
         */
        public Builder systemDiskPerformanceLevel(String systemDiskPerformanceLevel) {
            this.putBodyParameter("SystemDiskPerformanceLevel", systemDiskPerformanceLevel);
            this.systemDiskPerformanceLevel = systemDiskPerformanceLevel;
            return this;
        }

        /**
         * <p>The size of the system cloud disk. Unit: GiB. Default value: <code>200</code>. The value must be a multiple of 10. The general valid range is 20 to 65536. The value must also meet the capacity limits of the selected cloud disk type and performance level.</p>
         * <p>The maximum size of a basic cloud disk is 2000 GiB. The maximum size of a standard SSD or ultra disk is 32768 GiB. If the system cloud disk capacity required by the selected image is greater than the requested value, the capacity required by the image is used during creation.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder systemDiskSize(Integer systemDiskSize) {
            this.putBodyParameter("SystemDiskSize", systemDiskSize);
            this.systemDiskSize = systemDiskSize;
            return this;
        }

        /**
         * <p>The list of vSwitches in the office network.</p>
         */
        public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
            this.putBodyParameter("VSwitchIds", vSwitchIds);
            this.vSwitchIds = vSwitchIds;
            return this;
        }

        /**
         * <p>The ID of the existing virtual node pool. This parameter is optional. If this parameter is specified, the node pool must exist and belong to the current account.</p>
         * <p>This operation associates the workstation with an existing node pool and does not create a node pool. If this parameter is not specified, no association is established.</p>
         * 
         * <strong>example:</strong>
         * <p>vnp-0b************gyw</p>
         */
        public Builder virtualNodePoolId(String virtualNodePoolId) {
            this.putBodyParameter("VirtualNodePoolId", virtualNodePoolId);
            this.virtualNodePoolId = virtualNodePoolId;
            return this;
        }

        /**
         * <p>The name of the workstation. A numeric suffix is automatically added when multiple workstations are created.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleServerName</p>
         */
        public Builder wuyingServerName(String wuyingServerName) {
            this.putBodyParameter("WuyingServerName", wuyingServerName);
            this.wuyingServerName = wuyingServerName;
            return this;
        }

        @Override
        public CreateWuyingServerRequest build() {
            return new CreateWuyingServerRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateWuyingServerRequest} extends {@link TeaModel}
     *
     * <p>CreateWuyingServerRequest</p>
     */
    public static class DataDisk extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataDiskCategory")
        private String dataDiskCategory;

        @com.aliyun.core.annotation.NameInMap("DataDiskPerformanceLevel")
        private String dataDiskPerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("DataDiskSize")
        private Integer dataDiskSize;

        private DataDisk(Builder builder) {
            this.dataDiskCategory = builder.dataDiskCategory;
            this.dataDiskPerformanceLevel = builder.dataDiskPerformanceLevel;
            this.dataDiskSize = builder.dataDiskSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataDisk create() {
            return builder().build();
        }

        /**
         * @return dataDiskCategory
         */
        public String getDataDiskCategory() {
            return this.dataDiskCategory;
        }

        /**
         * @return dataDiskPerformanceLevel
         */
        public String getDataDiskPerformanceLevel() {
            return this.dataDiskPerformanceLevel;
        }

        /**
         * @return dataDiskSize
         */
        public Integer getDataDiskSize() {
            return this.dataDiskSize;
        }

        public static final class Builder {
            private String dataDiskCategory; 
            private String dataDiskPerformanceLevel; 
            private Integer dataDiskSize; 

            private Builder() {
            } 

            private Builder(DataDisk model) {
                this.dataDiskCategory = model.dataDiskCategory;
                this.dataDiskPerformanceLevel = model.dataDiskPerformanceLevel;
                this.dataDiskSize = model.dataDiskSize;
            } 

            /**
             * <p>The type of the data cloud disk.</p>
             * <ul>
             * <li><code>cloud</code>: basic cloud disk.</li>
             * <li><code>cloud_efficiency</code>: ultra disk.</li>
             * <li><code>cloud_ssd</code>: standard SSD.</li>
             * <li><code>cloud_essd</code>: ESSD.</li>
             * <li><code>cloud_auto</code>: ESSD AutoPL disk.</li>
             * </ul>
             * <p>If this parameter is not specified, <code>cloud</code> is used. The final availability is subject to the limits of the specification, region, and cloud disk capacity.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_auto</p>
             */
            public Builder dataDiskCategory(String dataDiskCategory) {
                this.dataDiskCategory = dataDiskCategory;
                return this;
            }

            /**
             * <p>The performance level of the ESSD data cloud disk. This parameter takes effect when <code>cloud_essd</code> is used. Default value: <code>PL1</code>.</p>
             * <ul>
             * <li><code>PL0</code>: ESSD performance level 0.</li>
             * <li><code>PL1</code>: ESSD performance level 1.</li>
             * <li><code>PL2</code>: ESSD performance level 2.</li>
             * <li><code>PL3</code>: ESSD performance level 3.</li>
             * </ul>
             * <p>Based on the 10 GiB step size for data cloud disks, the minimum capacity is 10 GiB for PL0, 20 GiB for PL1, 470 GiB for PL2, and 1270 GiB for PL3.</p>
             * 
             * <strong>example:</strong>
             * <p>PL0</p>
             */
            public Builder dataDiskPerformanceLevel(String dataDiskPerformanceLevel) {
                this.dataDiskPerformanceLevel = dataDiskPerformanceLevel;
                return this;
            }

            /**
             * <p>The size of the data cloud disk. Unit: GiB. This parameter is required when you configure a data cloud disk. The value must be a positive integer and a multiple of 10, and cannot exceed 65536.</p>
             * <p>The value must also fall within the capacity range of the selected cloud disk type: up to 2000 GiB for basic cloud disks, 20 to 32768 GiB for standard SSDs and ultra disks. ESSDs must also meet the minimum capacity requirements of the performance level.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder dataDiskSize(Integer dataDiskSize) {
                this.dataDiskSize = dataDiskSize;
                return this;
            }

            public DataDisk build() {
                return new DataDisk(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateWuyingServerRequest} extends {@link TeaModel}
     *
     * <p>CreateWuyingServerRequest</p>
     */
    public static class ServerRunConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MaxModelLen")
        private Long maxModelLen;

        @com.aliyun.core.annotation.NameInMap("MaxNumSeqs")
        private Integer maxNumSeqs;

        @com.aliyun.core.annotation.NameInMap("SettingMode")
        private String settingMode;

        private ServerRunConfig(Builder builder) {
            this.maxModelLen = builder.maxModelLen;
            this.maxNumSeqs = builder.maxNumSeqs;
            this.settingMode = builder.settingMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServerRunConfig create() {
            return builder().build();
        }

        /**
         * @return maxModelLen
         */
        public Long getMaxModelLen() {
            return this.maxModelLen;
        }

        /**
         * @return maxNumSeqs
         */
        public Integer getMaxNumSeqs() {
            return this.maxNumSeqs;
        }

        /**
         * @return settingMode
         */
        public String getSettingMode() {
            return this.settingMode;
        }

        public static final class Builder {
            private Long maxModelLen; 
            private Integer maxNumSeqs; 
            private String settingMode; 

            private Builder() {
            } 

            private Builder(ServerRunConfig model) {
                this.maxModelLen = model.maxModelLen;
                this.maxNumSeqs = model.maxNumSeqs;
                this.settingMode = model.settingMode;
            } 

            /**
             * <p>The maximum context length of the model service. If this parameter is omitted, the default value of the selected specification is used. The value must be within the range allowed by the selected specification.</p>
             * 
             * <strong>example:</strong>
             * <p>16384</p>
             */
            public Builder maxModelLen(Long maxModelLen) {
                this.maxModelLen = maxModelLen;
                return this;
            }

            /**
             * <p>The maximum concurrency of the model service. If this parameter is omitted, the recommended value <code>RecommendedMaxNumSeqs</code> of the selected specification is used. The value must be within the range allowed by the selected specification.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder maxNumSeqs(Integer maxNumSeqs) {
                this.maxNumSeqs = maxNumSeqs;
                return this;
            }

            /**
             * <p>The setting mode of the model service runtime configuration. <code>Basic</code> indicates basic settings, and <code>CustomStartupCommand</code> indicates a custom startup command. If this parameter is omitted or set to <code>null</code>, <code>Basic</code> is used.</p>
             * 
             * <strong>example:</strong>
             * <p>Basic</p>
             */
            public Builder settingMode(String settingMode) {
                this.settingMode = settingMode;
                return this;
            }

            public ServerRunConfig build() {
                return new ServerRunConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateWuyingServerRequest} extends {@link TeaModel}
     *
     * <p>CreateWuyingServerRequest</p>
     */
    public static class ModelConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ModelAccessMethod")
        private String modelAccessMethod;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("ServedModelName")
        private String servedModelName;

        @com.aliyun.core.annotation.NameInMap("ServerRunConfig")
        private ServerRunConfig serverRunConfig;

        private ModelConfig(Builder builder) {
            this.modelAccessMethod = builder.modelAccessMethod;
            this.modelId = builder.modelId;
            this.servedModelName = builder.servedModelName;
            this.serverRunConfig = builder.serverRunConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ModelConfig create() {
            return builder().build();
        }

        /**
         * @return modelAccessMethod
         */
        public String getModelAccessMethod() {
            return this.modelAccessMethod;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return servedModelName
         */
        public String getServedModelName() {
            return this.servedModelName;
        }

        /**
         * @return serverRunConfig
         */
        public ServerRunConfig getServerRunConfig() {
            return this.serverRunConfig;
        }

        public static final class Builder {
            private String modelAccessMethod; 
            private String modelId; 
            private String servedModelName; 
            private ServerRunConfig serverRunConfig; 

            private Builder() {
            } 

            private Builder(ModelConfig model) {
                this.modelAccessMethod = model.modelAccessMethod;
                this.modelId = model.modelId;
                this.servedModelName = model.servedModelName;
                this.serverRunConfig = model.serverRunConfig;
            } 

            /**
             * <p>The model access method. <code>Normal</code> indicates standard access, and <code>Lan</code> indicates LAN access. Default value: <code>Normal</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>Lan</p>
             */
            public Builder modelAccessMethod(String modelAccessMethod) {
                this.modelAccessMethod = modelAccessMethod;
                return this;
            }

            /**
             * <p>The actual model ID, which is obtained from the model list. This parameter is required for a model creation workstation.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-model</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The custom model ID defined by the tenant. If this parameter is not specified, <code>ModelId</code> is used.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-model</p>
             */
            public Builder servedModelName(String servedModelName) {
                this.servedModelName = servedModelName;
                return this;
            }

            /**
             * <p>The runtime configuration of the model service, which includes the Settings mode, maximum context, and maximum concurrent. This parameter is required for a model creation workstation. To use the default values of the specification, you can pass <code>{&quot;SettingMode&quot;:&quot;Basic&quot;}</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;SettingMode&quot;:&quot;Basic&quot;,&quot;MaxModelLen&quot;:16384,&quot;MaxNumSeqs&quot;:4}</p>
             */
            public Builder serverRunConfig(ServerRunConfig serverRunConfig) {
                this.serverRunConfig = serverRunConfig;
                return this;
            }

            public ModelConfig build() {
                return new ModelConfig(this);
            } 

        } 

    }
}
