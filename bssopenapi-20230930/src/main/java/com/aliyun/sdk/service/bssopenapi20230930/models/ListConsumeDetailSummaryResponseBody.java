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
 * {@link ListConsumeDetailSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>ListConsumeDetailSummaryResponseBody</p>
 */
public class ListConsumeDetailSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListConsumeDetailSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListConsumeDetailSummaryResponseBody create() {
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

        private Builder(ListConsumeDetailSummaryResponseBody model) {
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

        public ListConsumeDetailSummaryResponseBody build() {
            return new ListConsumeDetailSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListConsumeDetailSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>ListConsumeDetailSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AmountAfterDiscount")
        private String amountAfterDiscount;

        @com.aliyun.core.annotation.NameInMap("AmountAfterSubscriptionDeduction")
        private String amountAfterSubscriptionDeduction;

        @com.aliyun.core.annotation.NameInMap("BillingDate")
        private String billingDate;

        @com.aliyun.core.annotation.NameInMap("BillingFormula")
        private String billingFormula;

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

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("InstanceSpec")
        private String instanceSpec;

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

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
        private String resourceOwnerAccount;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccountId")
        private String resourceOwnerAccountId;

        @com.aliyun.core.annotation.NameInMap("ResourcePurchaseAccount")
        private String resourcePurchaseAccount;

        @com.aliyun.core.annotation.NameInMap("ResourcePurchaseAccountId")
        private String resourcePurchaseAccountId;

        @com.aliyun.core.annotation.NameInMap("ServiceEntity")
        private String serviceEntity;

        @com.aliyun.core.annotation.NameInMap("SubscriptionDeductAmount")
        private String subscriptionDeductAmount;

        @com.aliyun.core.annotation.NameInMap("SubscriptionDeductGrossAmount")
        private String subscriptionDeductGrossAmount;

        @com.aliyun.core.annotation.NameInMap("Usage")
        private String usage;

        @com.aliyun.core.annotation.NameInMap("UsageUnit")
        private String usageUnit;

        private Data(Builder builder) {
            this.amountAfterDiscount = builder.amountAfterDiscount;
            this.amountAfterSubscriptionDeduction = builder.amountAfterSubscriptionDeduction;
            this.billingDate = builder.billingDate;
            this.billingFormula = builder.billingFormula;
            this.billingItemCode = builder.billingItemCode;
            this.billingItemName = builder.billingItemName;
            this.billingMonth = builder.billingMonth;
            this.chargeDuration = builder.chargeDuration;
            this.chargeDurationUnit = builder.chargeDurationUnit;
            this.commodityCode = builder.commodityCode;
            this.commodityName = builder.commodityName;
            this.consumeType = builder.consumeType;
            this.couponDeductionAmount = builder.couponDeductionAmount;
            this.currency = builder.currency;
            this.discountAmount = builder.discountAmount;
            this.grossAmount = builder.grossAmount;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.instanceSpec = builder.instanceSpec;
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
            this.resourceId = builder.resourceId;
            this.resourceOwnerAccount = builder.resourceOwnerAccount;
            this.resourceOwnerAccountId = builder.resourceOwnerAccountId;
            this.resourcePurchaseAccount = builder.resourcePurchaseAccount;
            this.resourcePurchaseAccountId = builder.resourcePurchaseAccountId;
            this.serviceEntity = builder.serviceEntity;
            this.subscriptionDeductAmount = builder.subscriptionDeductAmount;
            this.subscriptionDeductGrossAmount = builder.subscriptionDeductGrossAmount;
            this.usage = builder.usage;
            this.usageUnit = builder.usageUnit;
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
         * @return billingFormula
         */
        public String getBillingFormula() {
            return this.billingFormula;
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
         * @return instanceName
         */
        public String getInstanceName() {
            return this.instanceName;
        }

        /**
         * @return instanceSpec
         */
        public String getInstanceSpec() {
            return this.instanceSpec;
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
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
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
         * @return serviceEntity
         */
        public String getServiceEntity() {
            return this.serviceEntity;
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

        public static final class Builder {
            private String amountAfterDiscount; 
            private String amountAfterSubscriptionDeduction; 
            private String billingDate; 
            private String billingFormula; 
            private String billingItemCode; 
            private String billingItemName; 
            private String billingMonth; 
            private String chargeDuration; 
            private String chargeDurationUnit; 
            private String commodityCode; 
            private String commodityName; 
            private String consumeType; 
            private String couponDeductionAmount; 
            private String currency; 
            private String discountAmount; 
            private String grossAmount; 
            private String instanceId; 
            private String instanceName; 
            private String instanceSpec; 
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
            private String resourceId; 
            private String resourceOwnerAccount; 
            private String resourceOwnerAccountId; 
            private String resourcePurchaseAccount; 
            private String resourcePurchaseAccountId; 
            private String serviceEntity; 
            private String subscriptionDeductAmount; 
            private String subscriptionDeductGrossAmount; 
            private String usage; 
            private String usageUnit; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.amountAfterDiscount = model.amountAfterDiscount;
                this.amountAfterSubscriptionDeduction = model.amountAfterSubscriptionDeduction;
                this.billingDate = model.billingDate;
                this.billingFormula = model.billingFormula;
                this.billingItemCode = model.billingItemCode;
                this.billingItemName = model.billingItemName;
                this.billingMonth = model.billingMonth;
                this.chargeDuration = model.chargeDuration;
                this.chargeDurationUnit = model.chargeDurationUnit;
                this.commodityCode = model.commodityCode;
                this.commodityName = model.commodityName;
                this.consumeType = model.consumeType;
                this.couponDeductionAmount = model.couponDeductionAmount;
                this.currency = model.currency;
                this.discountAmount = model.discountAmount;
                this.grossAmount = model.grossAmount;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.instanceSpec = model.instanceSpec;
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
                this.resourceId = model.resourceId;
                this.resourceOwnerAccount = model.resourceOwnerAccount;
                this.resourceOwnerAccountId = model.resourceOwnerAccountId;
                this.resourcePurchaseAccount = model.resourcePurchaseAccount;
                this.resourcePurchaseAccountId = model.resourcePurchaseAccountId;
                this.serviceEntity = model.serviceEntity;
                this.subscriptionDeductAmount = model.subscriptionDeductAmount;
                this.subscriptionDeductGrossAmount = model.subscriptionDeductGrossAmount;
                this.usage = model.usage;
                this.usageUnit = model.usageUnit;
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
             * BillingFormula.
             */
            public Builder billingFormula(String billingFormula) {
                this.billingFormula = billingFormula;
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
             * InstanceName.
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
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
             * ResourceId.
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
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
             * ServiceEntity.
             */
            public Builder serviceEntity(String serviceEntity) {
                this.serviceEntity = serviceEntity;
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

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
