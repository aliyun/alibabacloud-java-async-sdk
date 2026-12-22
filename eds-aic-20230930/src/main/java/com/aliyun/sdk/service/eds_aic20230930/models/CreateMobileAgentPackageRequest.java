// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_aic20230930.models;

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
 * {@link CreateMobileAgentPackageRequest} extends {@link RequestModel}
 *
 * <p>CreateMobileAgentPackageRequest</p>
 */
public class CreateMobileAgentPackageRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Amount")
    private String amount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoPay")
    private Boolean autoPay;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AutoRenew")
    private Boolean autoRenew;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BandwidthPackageId")
    private String bandwidthPackageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizRegionId")
    private String bizRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ChannelCookie")
    private String channelCookie;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CloudPhoneType")
    private String cloudPhoneType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreditAmount")
    private String creditAmount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CreditConfig")
    private String creditConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisplayConfig")
    private DisplayConfig displayConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ImageId")
    private String imageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceName")
    private String instanceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MobileAgentPackageSpec")
    private String mobileAgentPackageSpec;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PackageSpecId")
    private Long packageSpecId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PaidCallbackUrl")
    private String paidCallbackUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Period")
    private Integer period;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PeriodUnit")
    private String periodUnit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PromotionId")
    private String promotionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private CreateMobileAgentPackageRequest(Builder builder) {
        super(builder);
        this.amount = builder.amount;
        this.autoPay = builder.autoPay;
        this.autoRenew = builder.autoRenew;
        this.bandwidthPackageId = builder.bandwidthPackageId;
        this.bizRegionId = builder.bizRegionId;
        this.channelCookie = builder.channelCookie;
        this.cloudPhoneType = builder.cloudPhoneType;
        this.creditAmount = builder.creditAmount;
        this.creditConfig = builder.creditConfig;
        this.displayConfig = builder.displayConfig;
        this.imageId = builder.imageId;
        this.instanceName = builder.instanceName;
        this.mobileAgentPackageSpec = builder.mobileAgentPackageSpec;
        this.packageSpecId = builder.packageSpecId;
        this.paidCallbackUrl = builder.paidCallbackUrl;
        this.period = builder.period;
        this.periodUnit = builder.periodUnit;
        this.promotionId = builder.promotionId;
        this.tag = builder.tag;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateMobileAgentPackageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return amount
     */
    public String getAmount() {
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
     * @return bandwidthPackageId
     */
    public String getBandwidthPackageId() {
        return this.bandwidthPackageId;
    }

    /**
     * @return bizRegionId
     */
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    /**
     * @return channelCookie
     */
    public String getChannelCookie() {
        return this.channelCookie;
    }

    /**
     * @return cloudPhoneType
     */
    public String getCloudPhoneType() {
        return this.cloudPhoneType;
    }

    /**
     * @return creditAmount
     */
    public String getCreditAmount() {
        return this.creditAmount;
    }

    /**
     * @return creditConfig
     */
    public String getCreditConfig() {
        return this.creditConfig;
    }

    /**
     * @return displayConfig
     */
    public DisplayConfig getDisplayConfig() {
        return this.displayConfig;
    }

    /**
     * @return imageId
     */
    public String getImageId() {
        return this.imageId;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return mobileAgentPackageSpec
     */
    public String getMobileAgentPackageSpec() {
        return this.mobileAgentPackageSpec;
    }

    /**
     * @return packageSpecId
     */
    public Long getPackageSpecId() {
        return this.packageSpecId;
    }

    /**
     * @return paidCallbackUrl
     */
    public String getPaidCallbackUrl() {
        return this.paidCallbackUrl;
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
     * @return promotionId
     */
    public String getPromotionId() {
        return this.promotionId;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<CreateMobileAgentPackageRequest, Builder> {
        private String amount; 
        private Boolean autoPay; 
        private Boolean autoRenew; 
        private String bandwidthPackageId; 
        private String bizRegionId; 
        private String channelCookie; 
        private String cloudPhoneType; 
        private String creditAmount; 
        private String creditConfig; 
        private DisplayConfig displayConfig; 
        private String imageId; 
        private String instanceName; 
        private String mobileAgentPackageSpec; 
        private Long packageSpecId; 
        private String paidCallbackUrl; 
        private Integer period; 
        private String periodUnit; 
        private String promotionId; 
        private java.util.List<Tag> tag; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(CreateMobileAgentPackageRequest request) {
            super(request);
            this.amount = request.amount;
            this.autoPay = request.autoPay;
            this.autoRenew = request.autoRenew;
            this.bandwidthPackageId = request.bandwidthPackageId;
            this.bizRegionId = request.bizRegionId;
            this.channelCookie = request.channelCookie;
            this.cloudPhoneType = request.cloudPhoneType;
            this.creditAmount = request.creditAmount;
            this.creditConfig = request.creditConfig;
            this.displayConfig = request.displayConfig;
            this.imageId = request.imageId;
            this.instanceName = request.instanceName;
            this.mobileAgentPackageSpec = request.mobileAgentPackageSpec;
            this.packageSpecId = request.packageSpecId;
            this.paidCallbackUrl = request.paidCallbackUrl;
            this.period = request.period;
            this.periodUnit = request.periodUnit;
            this.promotionId = request.promotionId;
            this.tag = request.tag;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>The number of resource plans.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder amount(String amount) {
            this.putQueryParameter("Amount", amount);
            this.amount = amount;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic payment. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Automatic payment is enabled. Make sure that your account balance is sufficient.</li>
         * <li><strong>false</strong> (default): An order is generated but no payment is deducted.</li>
         * </ul>
         * <blockquote>
         * <p>If the balance of your payment method is insufficient, you can set this parameter to false. In this case, an unpaid order is generated. You can log on to the WUYING Cloud Phone console to complete the payment.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoPay(Boolean autoPay) {
            this.putQueryParameter("AutoPay", autoPay);
            this.autoPay = autoPay;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto-renewal for the instance. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong> (default): No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.putQueryParameter("AutoRenew", autoRenew);
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * <p>The bandwidth plan ID.</p>
         * 
         * <strong>example:</strong>
         * <p>np-791ncq8qcuoop9hta</p>
         */
        public Builder bandwidthPackageId(String bandwidthPackageId) {
            this.putQueryParameter("BandwidthPackageId", bandwidthPackageId);
            this.bandwidthPackageId = bandwidthPackageId;
            return this;
        }

        /**
         * <p>The region where the instance resides. Only cn-hangzhou is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder bizRegionId(String bizRegionId) {
            this.putQueryParameter("BizRegionId", bizRegionId);
            this.bizRegionId = bizRegionId;
            return this;
        }

        /**
         * <p>The channel cookie, which is passed through to the sales system when an order is placed.</p>
         * 
         * <strong>example:</strong>
         * <p>JYL02g1WNiOzMFtNd0wapOUP6zbrMSJxjY1qmGvwNI4Z****5M6ApO6PeZBRMsj1JY1QMgv4ni4zmFTndmW6pO%3E%3R</p>
         */
        public Builder channelCookie(String channelCookie) {
            this.putQueryParameter("ChannelCookie", channelCookie);
            this.channelCookie = channelCookie;
            return this;
        }

        /**
         * <p>The order channel type.</p>
         * 
         * <strong>example:</strong>
         * <p>MobileAgent</p>
         */
        public Builder cloudPhoneType(String cloudPhoneType) {
            this.putQueryParameter("CloudPhoneType", cloudPhoneType);
            this.cloudPhoneType = cloudPhoneType;
            return this;
        }

        /**
         * <p>The credit amount.</p>
         * 
         * <strong>example:</strong>
         * <p>10000.0</p>
         */
        public Builder creditAmount(String creditAmount) {
            this.putQueryParameter("CreditAmount", creditAmount);
            this.creditAmount = creditAmount;
            return this;
        }

        /**
         * <p>The credit limit configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder creditConfig(String creditConfig) {
            this.putQueryParameter("CreditConfig", creditConfig);
            this.creditConfig = creditConfig;
            return this;
        }

        /**
         * <p>The custom display configuration. This parameter is optional. If this parameter is not specified, the existing default display configuration is used. ResolutionWidth and ResolutionHeight must be specified in pairs. If only one of them is specified, InvalidDisplayConfig is returned. Dpi is supported only for the matrix (CPS) form. The instance group (VM) form does not support display density. If Dpi is specified for the VM form, InvalidDpi is returned because the display density for this form is derived from the resolution.</p>
         */
        public Builder displayConfig(DisplayConfig displayConfig) {
            String displayConfigShrink = shrink(displayConfig, "DisplayConfig", "json");
            this.putQueryParameter("DisplayConfig", displayConfigShrink);
            this.displayConfig = displayConfig;
            return this;
        }

        /**
         * <p>The image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>imgc-075cllfeuazh0****</p>
         */
        public Builder imageId(String imageId) {
            this.putQueryParameter("ImageId", imageId);
            this.imageId = imageId;
            return this;
        }

        /**
         * <p>The name of the node instance.</p>
         * 
         * <strong>example:</strong>
         * <p>CloudPhone</p>
         */
        public Builder instanceName(String instanceName) {
            this.putQueryParameter("InstanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The specification of the resource plan.</p>
         * 
         * <strong>example:</strong>
         * <p>advanced</p>
         */
        public Builder mobileAgentPackageSpec(String mobileAgentPackageSpec) {
            this.putQueryParameter("MobileAgentPackageSpec", mobileAgentPackageSpec);
            this.mobileAgentPackageSpec = mobileAgentPackageSpec;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated. You do not need to specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder packageSpecId(Long packageSpecId) {
            this.putQueryParameter("PackageSpecId", packageSpecId);
            this.packageSpecId = packageSpecId;
            return this;
        }

        /**
         * <p>The redirect URL for the payment success page.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://aim.wuying.aliyun.com/nodes">https://aim.wuying.aliyun.com/nodes</a></p>
         */
        public Builder paidCallbackUrl(String paidCallbackUrl) {
            this.putQueryParameter("PaidCallbackUrl", paidCallbackUrl);
            this.paidCallbackUrl = paidCallbackUrl;
            return this;
        }

        /**
         * <p>The subscription period of the resource. The unit is specified by PeriodUnit.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder period(Integer period) {
            this.putQueryParameter("Period", period);
            this.period = period;
            return this;
        }

        /**
         * <p>The unit of the subscription period of the resource. Valid values:</p>
         * <ul>
         * <li><strong>Month</strong>: Month.</li>
         * <li><strong>Year</strong>: Year.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        public Builder periodUnit(String periodUnit) {
            this.putQueryParameter("PeriodUnit", periodUnit);
            this.periodUnit = periodUnit;
            return this;
        }

        /**
         * <p>The promotion ID.</p>
         * 
         * <strong>example:</strong>
         * <p>50003308011****</p>
         */
        public Builder promotionId(String promotionId) {
            this.putQueryParameter("PromotionId", promotionId);
            this.promotionId = promotionId;
            return this;
        }

        /**
         * <p>The tags.</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putQueryParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-b</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public CreateMobileAgentPackageRequest build() {
            return new CreateMobileAgentPackageRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateMobileAgentPackageRequest} extends {@link TeaModel}
     *
     * <p>CreateMobileAgentPackageRequest</p>
     */
    public static class DisplayConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dpi")
        private Integer dpi;

        @com.aliyun.core.annotation.NameInMap("ResolutionHeight")
        private Integer resolutionHeight;

        @com.aliyun.core.annotation.NameInMap("ResolutionWidth")
        private Integer resolutionWidth;

        private DisplayConfig(Builder builder) {
            this.dpi = builder.dpi;
            this.resolutionHeight = builder.resolutionHeight;
            this.resolutionWidth = builder.resolutionWidth;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DisplayConfig create() {
            return builder().build();
        }

        /**
         * @return dpi
         */
        public Integer getDpi() {
            return this.dpi;
        }

        /**
         * @return resolutionHeight
         */
        public Integer getResolutionHeight() {
            return this.resolutionHeight;
        }

        /**
         * @return resolutionWidth
         */
        public Integer getResolutionWidth() {
            return this.resolutionWidth;
        }

        public static final class Builder {
            private Integer dpi; 
            private Integer resolutionHeight; 
            private Integer resolutionWidth; 

            private Builder() {
            } 

            private Builder(DisplayConfig model) {
                this.dpi = model.dpi;
                this.resolutionHeight = model.resolutionHeight;
                this.resolutionWidth = model.resolutionWidth;
            } 

            /**
             * <p>The display density, in dpi. Valid values: 120 to 600 (inclusive). The value must be an integer. This parameter is supported only for the matrix (CPS) form. If this parameter is specified for the instance group (VM) form, InvalidDpi is returned and no order is generated. The display density for the VM form is derived from the resolution.</p>
             * 
             * <strong>example:</strong>
             * <p>480</p>
             */
            public Builder dpi(Integer dpi) {
                this.dpi = dpi;
                return this;
            }

            /**
             * <p>The resolution height, in pixels. The value must be an even number. The valid value range varies based on the fulfillment form: 300 to 3000 for the instance group (VM) form, and 480 to 2640 for the matrix (CPS) form. This parameter must be specified together with ResolutionWidth. The width and height are validated separately, and there are no restrictions on the aspect ratio or the size relationship between the width and height.</p>
             * 
             * <strong>example:</strong>
             * <p>1920</p>
             */
            public Builder resolutionHeight(Integer resolutionHeight) {
                this.resolutionHeight = resolutionHeight;
                return this;
            }

            /**
             * <p>The resolution width, in pixels. The value must be an even number. The valid value range varies based on the fulfillment form: 300 to 3000 for the instance group (VM) form, and 480 to 2640 for the matrix (CPS) form. This parameter must be specified together with ResolutionHeight. If only one of them is specified, InvalidDisplayConfig is returned. If the value exceeds the valid range for the corresponding form, InvalidDisplayConfig is also returned and no order is generated.</p>
             * 
             * <strong>example:</strong>
             * <p>1080</p>
             */
            public Builder resolutionWidth(Integer resolutionWidth) {
                this.resolutionWidth = resolutionWidth;
                return this;
            }

            public DisplayConfig build() {
                return new DisplayConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateMobileAgentPackageRequest} extends {@link TeaModel}
     *
     * <p>CreateMobileAgentPackageRequest</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        @com.aliyun.core.annotation.Validation(maxLength = 128)
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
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
             * <p>The tag key. This parameter cannot be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>key</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>value</p>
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
