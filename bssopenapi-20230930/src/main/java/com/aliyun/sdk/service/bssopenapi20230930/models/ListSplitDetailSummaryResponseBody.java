// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bssopenapi20230930.models;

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
 * {@link ListSplitDetailSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>ListSplitDetailSummaryResponseBody</p>
 */
public class ListSplitDetailSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListSplitDetailSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSplitDetailSummaryResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListSplitDetailSummaryResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * Data.
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * MaxResults.
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * NextToken.
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListSplitDetailSummaryResponseBody build() {
            return new ListSplitDetailSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSplitDetailSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>ListSplitDetailSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AmountAfterDiscount")
        private String amountAfterDiscount;

        @com.aliyun.core.annotation.NameInMap("AmountAfterSubscriptionDeduction")
        private String amountAfterSubscriptionDeduction;

        @com.aliyun.core.annotation.NameInMap("BillingDate")
        private String billingDate;

        @com.aliyun.core.annotation.NameInMap("BillingItemCode")
        private String billingItemCode;

        @com.aliyun.core.annotation.NameInMap("BillingItemName")
        private String billingItemName;

        @com.aliyun.core.annotation.NameInMap("BillingMonth")
        private String billingMonth;

        @com.aliyun.core.annotation.NameInMap("ChargeDuration")
        private String chargeDuration;

        @com.aliyun.core.annotation.NameInMap("ChargeDurationUnit")
        private String chargeDurationUnit;

        @com.aliyun.core.annotation.NameInMap("CommodityCode")
        private String commodityCode;

        @com.aliyun.core.annotation.NameInMap("CommodityName")
        private String commodityName;

        @com.aliyun.core.annotation.NameInMap("ConsumeType")
        private String consumeType;

        @com.aliyun.core.annotation.NameInMap("CostCategories")
        private String costCategories;

        @com.aliyun.core.annotation.NameInMap("CostCenter")
        private String costCenter;

        @com.aliyun.core.annotation.NameInMap("CouponDeductionAmount")
        private String couponDeductionAmount;

        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("DiscountAmount")
        private String discountAmount;

        @com.aliyun.core.annotation.NameInMap("GrossAmount")
        private String grossAmount;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceSpec")
        private String instanceSpec;

        @com.aliyun.core.annotation.NameInMap("InternetIp")
        private String internetIp;

        @com.aliyun.core.annotation.NameInMap("IntranetIp")
        private String intranetIp;

        @com.aliyun.core.annotation.NameInMap("LineItemId")
        private String lineItemId;

        @com.aliyun.core.annotation.NameInMap("LineItemType")
        private String lineItemType;

        @com.aliyun.core.annotation.NameInMap("ListPrice")
        private String listPrice;

        @com.aliyun.core.annotation.NameInMap("ListPriceUnit")
        private String listPriceUnit;

        @com.aliyun.core.annotation.NameInMap("PayableAmount")
        private String payableAmount;

        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("ProductName")
        private String productName;

        @com.aliyun.core.annotation.NameInMap("PurchaseConfiguration")
        private String purchaseConfiguration;

        @com.aliyun.core.annotation.NameInMap("Region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("RegionCode")
        private String regionCode;

        @com.aliyun.core.annotation.NameInMap("ResourceGroup")
        private String resourceGroup;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceName")
        private String resourceName;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
        private String resourceOwnerAccount;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccountId")
        private String resourceOwnerAccountId;

        @com.aliyun.core.annotation.NameInMap("ResourcePurchaseAccount")
        private String resourcePurchaseAccount;

        @com.aliyun.core.annotation.NameInMap("ResourcePurchaseAccountId")
        private String resourcePurchaseAccountId;

        @com.aliyun.core.annotation.NameInMap("ResourceTag")
        private String resourceTag;

        @com.aliyun.core.annotation.NameInMap("ServiceEntity")
        private String serviceEntity;

        @com.aliyun.core.annotation.NameInMap("SplitItemId")
        private String splitItemId;

        @com.aliyun.core.annotation.NameInMap("SplitItemName")
        private String splitItemName;

        @com.aliyun.core.annotation.NameInMap("SubscriptionDeductAmount")
        private String subscriptionDeductAmount;

        @com.aliyun.core.annotation.NameInMap("SubscriptionDeductGrossAmount")
        private String subscriptionDeductGrossAmount;

        @com.aliyun.core.annotation.NameInMap("Usage")
        private String usage;

        @com.aliyun.core.annotation.NameInMap("UsageUnit")
        private String usageUnit;

        @com.aliyun.core.annotation.NameInMap("Zone")
        private String zone;

        private Data(Builder builder) {
            this.amountAfterDiscount = builder.amountAfterDiscount;
            this.amountAfterSubscriptionDeduction = builder.amountAfterSubscriptionDeduction;
            this.billingDate = builder.billingDate;
            this.billingItemCode = builder.billingItemCode;
            this.billingItemName = builder.billingItemName;
            this.billingMonth = builder.billingMonth;
            this.chargeDuration = builder.chargeDuration;
            this.chargeDurationUnit = builder.chargeDurationUnit;
            this.commodityCode = builder.commodityCode;
            this.commodityName = builder.commodityName;
            this.consumeType = builder.consumeType;
            this.costCategories = builder.costCategories;
            this.costCenter = builder.costCenter;
            this.couponDeductionAmount = builder.couponDeductionAmount;
            this.currency = builder.currency;
            this.discountAmount = builder.discountAmount;
            this.grossAmount = builder.grossAmount;
            this.instanceId = builder.instanceId;
            this.instanceSpec = builder.instanceSpec;
            this.internetIp = builder.internetIp;
            this.intranetIp = builder.intranetIp;
            this.lineItemId = builder.lineItemId;
            this.lineItemType = builder.lineItemType;
            this.listPrice = builder.listPrice;
            this.listPriceUnit = builder.listPriceUnit;
            this.payableAmount = builder.payableAmount;
            this.productCode = builder.productCode;
            this.productName = builder.productName;
            this.purchaseConfiguration = builder.purchaseConfiguration;
            this.region = builder.region;
            this.regionCode = builder.regionCode;
            this.resourceGroup = builder.resourceGroup;
            this.resourceId = builder.resourceId;
            this.resourceName = builder.resourceName;
            this.resourceOwnerAccount = builder.resourceOwnerAccount;
            this.resourceOwnerAccountId = builder.resourceOwnerAccountId;
            this.resourcePurchaseAccount = builder.resourcePurchaseAccount;
            this.resourcePurchaseAccountId = builder.resourcePurchaseAccountId;
            this.resourceTag = builder.resourceTag;
            this.serviceEntity = builder.serviceEntity;
            this.splitItemId = builder.splitItemId;
            this.splitItemName = builder.splitItemName;
            this.subscriptionDeductAmount = builder.subscriptionDeductAmount;
            this.subscriptionDeductGrossAmount = builder.subscriptionDeductGrossAmount;
            this.usage = builder.usage;
            this.usageUnit = builder.usageUnit;
            this.zone = builder.zone;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return amountAfterDiscount
         */
        public String getAmountAfterDiscount() {
            return this.amountAfterDiscount;
        }

        /**
         * @return amountAfterSubscriptionDeduction
         */
        public String getAmountAfterSubscriptionDeduction() {
            return this.amountAfterSubscriptionDeduction;
        }

        /**
         * @return billingDate
         */
        public String getBillingDate() {
            return this.billingDate;
        }

        /**
         * @return billingItemCode
         */
        public String getBillingItemCode() {
            return this.billingItemCode;
        }

        /**
         * @return billingItemName
         */
        public String getBillingItemName() {
            return this.billingItemName;
        }

        /**
         * @return billingMonth
         */
        public String getBillingMonth() {
            return this.billingMonth;
        }

        /**
         * @return chargeDuration
         */
        public String getChargeDuration() {
            return this.chargeDuration;
        }

        /**
         * @return chargeDurationUnit
         */
        public String getChargeDurationUnit() {
            return this.chargeDurationUnit;
        }

        /**
         * @return commodityCode
         */
        public String getCommodityCode() {
            return this.commodityCode;
        }

        /**
         * @return commodityName
         */
        public String getCommodityName() {
            return this.commodityName;
        }

        /**
         * @return consumeType
         */
        public String getConsumeType() {
            return this.consumeType;
        }

        /**
         * @return costCategories
         */
        public String getCostCategories() {
            return this.costCategories;
        }

        /**
         * @return costCenter
         */
        public String getCostCenter() {
            return this.costCenter;
        }

        /**
         * @return couponDeductionAmount
         */
        public String getCouponDeductionAmount() {
            return this.couponDeductionAmount;
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return discountAmount
         */
        public String getDiscountAmount() {
            return this.discountAmount;
        }

        /**
         * @return grossAmount
         */
        public String getGrossAmount() {
            return this.grossAmount;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceSpec
         */
        public String getInstanceSpec() {
            return this.instanceSpec;
        }

        /**
         * @return internetIp
         */
        public String getInternetIp() {
            return this.internetIp;
        }

        /**
         * @return intranetIp
         */
        public String getIntranetIp() {
            return this.intranetIp;
        }

        /**
         * @return lineItemId
         */
        public String getLineItemId() {
            return this.lineItemId;
        }

        /**
         * @return lineItemType
         */
        public String getLineItemType() {
            return this.lineItemType;
        }

        /**
         * @return listPrice
         */
        public String getListPrice() {
            return this.listPrice;
        }

        /**
         * @return listPriceUnit
         */
        public String getListPriceUnit() {
            return this.listPriceUnit;
        }

        /**
         * @return payableAmount
         */
        public String getPayableAmount() {
            return this.payableAmount;
        }

        /**
         * @return productCode
         */
        public String getProductCode() {
            return this.productCode;
        }

        /**
         * @return productName
         */
        public String getProductName() {
            return this.productName;
        }

        /**
         * @return purchaseConfiguration
         */
        public String getPurchaseConfiguration() {
            return this.purchaseConfiguration;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return regionCode
         */
        public String getRegionCode() {
            return this.regionCode;
        }

        /**
         * @return resourceGroup
         */
        public String getResourceGroup() {
            return this.resourceGroup;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceName
         */
        public String getResourceName() {
            return this.resourceName;
        }

        /**
         * @return resourceOwnerAccount
         */
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        /**
         * @return resourceOwnerAccountId
         */
        public String getResourceOwnerAccountId() {
            return this.resourceOwnerAccountId;
        }

        /**
         * @return resourcePurchaseAccount
         */
        public String getResourcePurchaseAccount() {
            return this.resourcePurchaseAccount;
        }

        /**
         * @return resourcePurchaseAccountId
         */
        public String getResourcePurchaseAccountId() {
            return this.resourcePurchaseAccountId;
        }

        /**
         * @return resourceTag
         */
        public String getResourceTag() {
            return this.resourceTag;
        }

        /**
         * @return serviceEntity
         */
        public String getServiceEntity() {
            return this.serviceEntity;
        }

        /**
         * @return splitItemId
         */
        public String getSplitItemId() {
            return this.splitItemId;
        }

        /**
         * @return splitItemName
         */
        public String getSplitItemName() {
            return this.splitItemName;
        }

        /**
         * @return subscriptionDeductAmount
         */
        public String getSubscriptionDeductAmount() {
            return this.subscriptionDeductAmount;
        }

        /**
         * @return subscriptionDeductGrossAmount
         */
        public String getSubscriptionDeductGrossAmount() {
            return this.subscriptionDeductGrossAmount;
        }

        /**
         * @return usage
         */
        public String getUsage() {
            return this.usage;
        }

        /**
         * @return usageUnit
         */
        public String getUsageUnit() {
            return this.usageUnit;
        }

        /**
         * @return zone
         */
        public String getZone() {
            return this.zone;
        }

        public static final class Builder {
            private String amountAfterDiscount; 
            private String amountAfterSubscriptionDeduction; 
            private String billingDate; 
            private String billingItemCode; 
            private String billingItemName; 
            private String billingMonth; 
            private String chargeDuration; 
            private String chargeDurationUnit; 
            private String commodityCode; 
            private String commodityName; 
            private String consumeType; 
            private String costCategories; 
            private String costCenter; 
            private String couponDeductionAmount; 
            private String currency; 
            private String discountAmount; 
            private String grossAmount; 
            private String instanceId; 
            private String instanceSpec; 
            private String internetIp; 
            private String intranetIp; 
            private String lineItemId; 
            private String lineItemType; 
            private String listPrice; 
            private String listPriceUnit; 
            private String payableAmount; 
            private String productCode; 
            private String productName; 
            private String purchaseConfiguration; 
            private String region; 
            private String regionCode; 
            private String resourceGroup; 
            private String resourceId; 
            private String resourceName; 
            private String resourceOwnerAccount; 
            private String resourceOwnerAccountId; 
            private String resourcePurchaseAccount; 
            private String resourcePurchaseAccountId; 
            private String resourceTag; 
            private String serviceEntity; 
            private String splitItemId; 
            private String splitItemName; 
            private String subscriptionDeductAmount; 
            private String subscriptionDeductGrossAmount; 
            private String usage; 
            private String usageUnit; 
            private String zone; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.amountAfterDiscount = model.amountAfterDiscount;
                this.amountAfterSubscriptionDeduction = model.amountAfterSubscriptionDeduction;
                this.billingDate = model.billingDate;
                this.billingItemCode = model.billingItemCode;
                this.billingItemName = model.billingItemName;
                this.billingMonth = model.billingMonth;
                this.chargeDuration = model.chargeDuration;
                this.chargeDurationUnit = model.chargeDurationUnit;
                this.commodityCode = model.commodityCode;
                this.commodityName = model.commodityName;
                this.consumeType = model.consumeType;
                this.costCategories = model.costCategories;
                this.costCenter = model.costCenter;
                this.couponDeductionAmount = model.couponDeductionAmount;
                this.currency = model.currency;
                this.discountAmount = model.discountAmount;
                this.grossAmount = model.grossAmount;
                this.instanceId = model.instanceId;
                this.instanceSpec = model.instanceSpec;
                this.internetIp = model.internetIp;
                this.intranetIp = model.intranetIp;
                this.lineItemId = model.lineItemId;
                this.lineItemType = model.lineItemType;
                this.listPrice = model.listPrice;
                this.listPriceUnit = model.listPriceUnit;
                this.payableAmount = model.payableAmount;
                this.productCode = model.productCode;
                this.productName = model.productName;
                this.purchaseConfiguration = model.purchaseConfiguration;
                this.region = model.region;
                this.regionCode = model.regionCode;
                this.resourceGroup = model.resourceGroup;
                this.resourceId = model.resourceId;
                this.resourceName = model.resourceName;
                this.resourceOwnerAccount = model.resourceOwnerAccount;
                this.resourceOwnerAccountId = model.resourceOwnerAccountId;
                this.resourcePurchaseAccount = model.resourcePurchaseAccount;
                this.resourcePurchaseAccountId = model.resourcePurchaseAccountId;
                this.resourceTag = model.resourceTag;
                this.serviceEntity = model.serviceEntity;
                this.splitItemId = model.splitItemId;
                this.splitItemName = model.splitItemName;
                this.subscriptionDeductAmount = model.subscriptionDeductAmount;
                this.subscriptionDeductGrossAmount = model.subscriptionDeductGrossAmount;
                this.usage = model.usage;
                this.usageUnit = model.usageUnit;
                this.zone = model.zone;
            } 

            /**
             * AmountAfterDiscount.
             */
            public Builder amountAfterDiscount(String amountAfterDiscount) {
                this.amountAfterDiscount = amountAfterDiscount;
                return this;
            }

            /**
             * AmountAfterSubscriptionDeduction.
             */
            public Builder amountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
                this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
                return this;
            }

            /**
             * BillingDate.
             */
            public Builder billingDate(String billingDate) {
                this.billingDate = billingDate;
                return this;
            }

            /**
             * BillingItemCode.
             */
            public Builder billingItemCode(String billingItemCode) {
                this.billingItemCode = billingItemCode;
                return this;
            }

            /**
             * BillingItemName.
             */
            public Builder billingItemName(String billingItemName) {
                this.billingItemName = billingItemName;
                return this;
            }

            /**
             * BillingMonth.
             */
            public Builder billingMonth(String billingMonth) {
                this.billingMonth = billingMonth;
                return this;
            }

            /**
             * ChargeDuration.
             */
            public Builder chargeDuration(String chargeDuration) {
                this.chargeDuration = chargeDuration;
                return this;
            }

            /**
             * ChargeDurationUnit.
             */
            public Builder chargeDurationUnit(String chargeDurationUnit) {
                this.chargeDurationUnit = chargeDurationUnit;
                return this;
            }

            /**
             * CommodityCode.
             */
            public Builder commodityCode(String commodityCode) {
                this.commodityCode = commodityCode;
                return this;
            }

            /**
             * CommodityName.
             */
            public Builder commodityName(String commodityName) {
                this.commodityName = commodityName;
                return this;
            }

            /**
             * ConsumeType.
             */
            public Builder consumeType(String consumeType) {
                this.consumeType = consumeType;
                return this;
            }

            /**
             * CostCategories.
             */
            public Builder costCategories(String costCategories) {
                this.costCategories = costCategories;
                return this;
            }

            /**
             * CostCenter.
             */
            public Builder costCenter(String costCenter) {
                this.costCenter = costCenter;
                return this;
            }

            /**
             * CouponDeductionAmount.
             */
            public Builder couponDeductionAmount(String couponDeductionAmount) {
                this.couponDeductionAmount = couponDeductionAmount;
                return this;
            }

            /**
             * Currency.
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * DiscountAmount.
             */
            public Builder discountAmount(String discountAmount) {
                this.discountAmount = discountAmount;
                return this;
            }

            /**
             * GrossAmount.
             */
            public Builder grossAmount(String grossAmount) {
                this.grossAmount = grossAmount;
                return this;
            }

            /**
             * InstanceId.
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * InstanceSpec.
             */
            public Builder instanceSpec(String instanceSpec) {
                this.instanceSpec = instanceSpec;
                return this;
            }

            /**
             * InternetIp.
             */
            public Builder internetIp(String internetIp) {
                this.internetIp = internetIp;
                return this;
            }

            /**
             * IntranetIp.
             */
            public Builder intranetIp(String intranetIp) {
                this.intranetIp = intranetIp;
                return this;
            }

            /**
             * LineItemId.
             */
            public Builder lineItemId(String lineItemId) {
                this.lineItemId = lineItemId;
                return this;
            }

            /**
             * LineItemType.
             */
            public Builder lineItemType(String lineItemType) {
                this.lineItemType = lineItemType;
                return this;
            }

            /**
             * ListPrice.
             */
            public Builder listPrice(String listPrice) {
                this.listPrice = listPrice;
                return this;
            }

            /**
             * ListPriceUnit.
             */
            public Builder listPriceUnit(String listPriceUnit) {
                this.listPriceUnit = listPriceUnit;
                return this;
            }

            /**
             * PayableAmount.
             */
            public Builder payableAmount(String payableAmount) {
                this.payableAmount = payableAmount;
                return this;
            }

            /**
             * ProductCode.
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * ProductName.
             */
            public Builder productName(String productName) {
                this.productName = productName;
                return this;
            }

            /**
             * PurchaseConfiguration.
             */
            public Builder purchaseConfiguration(String purchaseConfiguration) {
                this.purchaseConfiguration = purchaseConfiguration;
                return this;
            }

            /**
             * Region.
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * RegionCode.
             */
            public Builder regionCode(String regionCode) {
                this.regionCode = regionCode;
                return this;
            }

            /**
             * ResourceGroup.
             */
            public Builder resourceGroup(String resourceGroup) {
                this.resourceGroup = resourceGroup;
                return this;
            }

            /**
             * ResourceId.
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * ResourceName.
             */
            public Builder resourceName(String resourceName) {
                this.resourceName = resourceName;
                return this;
            }

            /**
             * ResourceOwnerAccount.
             */
            public Builder resourceOwnerAccount(String resourceOwnerAccount) {
                this.resourceOwnerAccount = resourceOwnerAccount;
                return this;
            }

            /**
             * ResourceOwnerAccountId.
             */
            public Builder resourceOwnerAccountId(String resourceOwnerAccountId) {
                this.resourceOwnerAccountId = resourceOwnerAccountId;
                return this;
            }

            /**
             * ResourcePurchaseAccount.
             */
            public Builder resourcePurchaseAccount(String resourcePurchaseAccount) {
                this.resourcePurchaseAccount = resourcePurchaseAccount;
                return this;
            }

            /**
             * ResourcePurchaseAccountId.
             */
            public Builder resourcePurchaseAccountId(String resourcePurchaseAccountId) {
                this.resourcePurchaseAccountId = resourcePurchaseAccountId;
                return this;
            }

            /**
             * ResourceTag.
             */
            public Builder resourceTag(String resourceTag) {
                this.resourceTag = resourceTag;
                return this;
            }

            /**
             * ServiceEntity.
             */
            public Builder serviceEntity(String serviceEntity) {
                this.serviceEntity = serviceEntity;
                return this;
            }

            /**
             * SplitItemId.
             */
            public Builder splitItemId(String splitItemId) {
                this.splitItemId = splitItemId;
                return this;
            }

            /**
             * SplitItemName.
             */
            public Builder splitItemName(String splitItemName) {
                this.splitItemName = splitItemName;
                return this;
            }

            /**
             * SubscriptionDeductAmount.
             */
            public Builder subscriptionDeductAmount(String subscriptionDeductAmount) {
                this.subscriptionDeductAmount = subscriptionDeductAmount;
                return this;
            }

            /**
             * SubscriptionDeductGrossAmount.
             */
            public Builder subscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
                this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
                return this;
            }

            /**
             * Usage.
             */
            public Builder usage(String usage) {
                this.usage = usage;
                return this;
            }

            /**
             * UsageUnit.
             */
            public Builder usageUnit(String usageUnit) {
                this.usageUnit = usageUnit;
                return this;
            }

            /**
             * Zone.
             */
            public Builder zone(String zone) {
                this.zone = zone;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
