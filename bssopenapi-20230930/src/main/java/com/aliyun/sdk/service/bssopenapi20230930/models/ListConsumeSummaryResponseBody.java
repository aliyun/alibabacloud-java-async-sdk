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
 * {@link ListConsumeSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>ListConsumeSummaryResponseBody</p>
 */
public class ListConsumeSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListConsumeSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListConsumeSummaryResponseBody create() {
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

        private Builder(ListConsumeSummaryResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The consumption summary records returned in this request. An empty array is returned if no matching records are found.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of records per page used in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The query token for the next page. If a non-empty value is returned, pass it as is to the next request and keep other query conditions unchanged. If it is not returned or is empty, pagination ends.</p>
         * 
         * <strong>example:</strong>
         * <p>example-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier for this request, used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListConsumeSummaryResponseBody build() {
            return new ListConsumeSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListConsumeSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>ListConsumeSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AmountAfterCouponDeduction")
        private String amountAfterCouponDeduction;

        @com.aliyun.core.annotation.NameInMap("AmountAfterPromotionDeduction")
        private String amountAfterPromotionDeduction;

        @com.aliyun.core.annotation.NameInMap("AmountAfterSavingPlanDeduction")
        private String amountAfterSavingPlanDeduction;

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

        @com.aliyun.core.annotation.NameInMap("BillingQuantity")
        private String billingQuantity;

        @com.aliyun.core.annotation.NameInMap("BillingQuantityUnit")
        private String billingQuantityUnit;

        @com.aliyun.core.annotation.NameInMap("ChargeDuration")
        private String chargeDuration;

        @com.aliyun.core.annotation.NameInMap("ChargeDurationUnit")
        private String chargeDurationUnit;

        @com.aliyun.core.annotation.NameInMap("ChargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("CommodityCode")
        private String commodityCode;

        @com.aliyun.core.annotation.NameInMap("CommodityName")
        private String commodityName;

        @com.aliyun.core.annotation.NameInMap("ConsumeType")
        private String consumeType;

        @com.aliyun.core.annotation.NameInMap("CouponAmount")
        private String couponAmount;

        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("HashKey")
        private String hashKey;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("InstanceSpec")
        private String instanceSpec;

        @com.aliyun.core.annotation.NameInMap("LineItemType")
        private String lineItemType;

        @com.aliyun.core.annotation.NameInMap("ListPrice")
        private String listPrice;

        @com.aliyun.core.annotation.NameInMap("ListPriceUnit")
        private String listPriceUnit;

        @com.aliyun.core.annotation.NameInMap("ListUnitPrice")
        private String listUnitPrice;

        @com.aliyun.core.annotation.NameInMap("ProductCode")
        private String productCode;

        @com.aliyun.core.annotation.NameInMap("ProductName")
        private String productName;

        @com.aliyun.core.annotation.NameInMap("PromotionAmount")
        private String promotionAmount;

        @com.aliyun.core.annotation.NameInMap("PurchaseConfiguration")
        private String purchaseConfiguration;

        @com.aliyun.core.annotation.NameInMap("RegionCode")
        private String regionCode;

        @com.aliyun.core.annotation.NameInMap("RegionName")
        private String regionName;

        @com.aliyun.core.annotation.NameInMap("RequireAmount")
        private String requireAmount;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccountId")
        private String resourceOwnerAccountId;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccountName")
        private String resourceOwnerAccountName;

        @com.aliyun.core.annotation.NameInMap("ResourcePurchaseAccountId")
        private String resourcePurchaseAccountId;

        @com.aliyun.core.annotation.NameInMap("ResourcePurchaseAccountName")
        private String resourcePurchaseAccountName;

        @com.aliyun.core.annotation.NameInMap("SavingPlanDeductAmount")
        private String savingPlanDeductAmount;

        @com.aliyun.core.annotation.NameInMap("SavingPlanDeductListPrice")
        private String savingPlanDeductListPrice;

        @com.aliyun.core.annotation.NameInMap("ServiceEntity")
        private String serviceEntity;

        @com.aliyun.core.annotation.NameInMap("SubscriptionDeductGrossAmount")
        private String subscriptionDeductGrossAmount;

        private Data(Builder builder) {
            this.amountAfterCouponDeduction = builder.amountAfterCouponDeduction;
            this.amountAfterPromotionDeduction = builder.amountAfterPromotionDeduction;
            this.amountAfterSavingPlanDeduction = builder.amountAfterSavingPlanDeduction;
            this.amountAfterSubscriptionDeduction = builder.amountAfterSubscriptionDeduction;
            this.billingDate = builder.billingDate;
            this.billingFormula = builder.billingFormula;
            this.billingItemCode = builder.billingItemCode;
            this.billingItemName = builder.billingItemName;
            this.billingMonth = builder.billingMonth;
            this.billingQuantity = builder.billingQuantity;
            this.billingQuantityUnit = builder.billingQuantityUnit;
            this.chargeDuration = builder.chargeDuration;
            this.chargeDurationUnit = builder.chargeDurationUnit;
            this.chargeType = builder.chargeType;
            this.commodityCode = builder.commodityCode;
            this.commodityName = builder.commodityName;
            this.consumeType = builder.consumeType;
            this.couponAmount = builder.couponAmount;
            this.currency = builder.currency;
            this.hashKey = builder.hashKey;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.instanceSpec = builder.instanceSpec;
            this.lineItemType = builder.lineItemType;
            this.listPrice = builder.listPrice;
            this.listPriceUnit = builder.listPriceUnit;
            this.listUnitPrice = builder.listUnitPrice;
            this.productCode = builder.productCode;
            this.productName = builder.productName;
            this.promotionAmount = builder.promotionAmount;
            this.purchaseConfiguration = builder.purchaseConfiguration;
            this.regionCode = builder.regionCode;
            this.regionName = builder.regionName;
            this.requireAmount = builder.requireAmount;
            this.resourceId = builder.resourceId;
            this.resourceOwnerAccountId = builder.resourceOwnerAccountId;
            this.resourceOwnerAccountName = builder.resourceOwnerAccountName;
            this.resourcePurchaseAccountId = builder.resourcePurchaseAccountId;
            this.resourcePurchaseAccountName = builder.resourcePurchaseAccountName;
            this.savingPlanDeductAmount = builder.savingPlanDeductAmount;
            this.savingPlanDeductListPrice = builder.savingPlanDeductListPrice;
            this.serviceEntity = builder.serviceEntity;
            this.subscriptionDeductGrossAmount = builder.subscriptionDeductGrossAmount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return amountAfterCouponDeduction
         */
        public String getAmountAfterCouponDeduction() {
            return this.amountAfterCouponDeduction;
        }

        /**
         * @return amountAfterPromotionDeduction
         */
        public String getAmountAfterPromotionDeduction() {
            return this.amountAfterPromotionDeduction;
        }

        /**
         * @return amountAfterSavingPlanDeduction
         */
        public String getAmountAfterSavingPlanDeduction() {
            return this.amountAfterSavingPlanDeduction;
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
         * @return billingQuantity
         */
        public String getBillingQuantity() {
            return this.billingQuantity;
        }

        /**
         * @return billingQuantityUnit
         */
        public String getBillingQuantityUnit() {
            return this.billingQuantityUnit;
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
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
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
         * @return couponAmount
         */
        public String getCouponAmount() {
            return this.couponAmount;
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return hashKey
         */
        public String getHashKey() {
            return this.hashKey;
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
         * @return listUnitPrice
         */
        public String getListUnitPrice() {
            return this.listUnitPrice;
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
         * @return promotionAmount
         */
        public String getPromotionAmount() {
            return this.promotionAmount;
        }

        /**
         * @return purchaseConfiguration
         */
        public String getPurchaseConfiguration() {
            return this.purchaseConfiguration;
        }

        /**
         * @return regionCode
         */
        public String getRegionCode() {
            return this.regionCode;
        }

        /**
         * @return regionName
         */
        public String getRegionName() {
            return this.regionName;
        }

        /**
         * @return requireAmount
         */
        public String getRequireAmount() {
            return this.requireAmount;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceOwnerAccountId
         */
        public String getResourceOwnerAccountId() {
            return this.resourceOwnerAccountId;
        }

        /**
         * @return resourceOwnerAccountName
         */
        public String getResourceOwnerAccountName() {
            return this.resourceOwnerAccountName;
        }

        /**
         * @return resourcePurchaseAccountId
         */
        public String getResourcePurchaseAccountId() {
            return this.resourcePurchaseAccountId;
        }

        /**
         * @return resourcePurchaseAccountName
         */
        public String getResourcePurchaseAccountName() {
            return this.resourcePurchaseAccountName;
        }

        /**
         * @return savingPlanDeductAmount
         */
        public String getSavingPlanDeductAmount() {
            return this.savingPlanDeductAmount;
        }

        /**
         * @return savingPlanDeductListPrice
         */
        public String getSavingPlanDeductListPrice() {
            return this.savingPlanDeductListPrice;
        }

        /**
         * @return serviceEntity
         */
        public String getServiceEntity() {
            return this.serviceEntity;
        }

        /**
         * @return subscriptionDeductGrossAmount
         */
        public String getSubscriptionDeductGrossAmount() {
            return this.subscriptionDeductGrossAmount;
        }

        public static final class Builder {
            private String amountAfterCouponDeduction; 
            private String amountAfterPromotionDeduction; 
            private String amountAfterSavingPlanDeduction; 
            private String amountAfterSubscriptionDeduction; 
            private String billingDate; 
            private String billingFormula; 
            private String billingItemCode; 
            private String billingItemName; 
            private String billingMonth; 
            private String billingQuantity; 
            private String billingQuantityUnit; 
            private String chargeDuration; 
            private String chargeDurationUnit; 
            private String chargeType; 
            private String commodityCode; 
            private String commodityName; 
            private String consumeType; 
            private String couponAmount; 
            private String currency; 
            private String hashKey; 
            private String instanceId; 
            private String instanceName; 
            private String instanceSpec; 
            private String lineItemType; 
            private String listPrice; 
            private String listPriceUnit; 
            private String listUnitPrice; 
            private String productCode; 
            private String productName; 
            private String promotionAmount; 
            private String purchaseConfiguration; 
            private String regionCode; 
            private String regionName; 
            private String requireAmount; 
            private String resourceId; 
            private String resourceOwnerAccountId; 
            private String resourceOwnerAccountName; 
            private String resourcePurchaseAccountId; 
            private String resourcePurchaseAccountName; 
            private String savingPlanDeductAmount; 
            private String savingPlanDeductListPrice; 
            private String serviceEntity; 
            private String subscriptionDeductGrossAmount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.amountAfterCouponDeduction = model.amountAfterCouponDeduction;
                this.amountAfterPromotionDeduction = model.amountAfterPromotionDeduction;
                this.amountAfterSavingPlanDeduction = model.amountAfterSavingPlanDeduction;
                this.amountAfterSubscriptionDeduction = model.amountAfterSubscriptionDeduction;
                this.billingDate = model.billingDate;
                this.billingFormula = model.billingFormula;
                this.billingItemCode = model.billingItemCode;
                this.billingItemName = model.billingItemName;
                this.billingMonth = model.billingMonth;
                this.billingQuantity = model.billingQuantity;
                this.billingQuantityUnit = model.billingQuantityUnit;
                this.chargeDuration = model.chargeDuration;
                this.chargeDurationUnit = model.chargeDurationUnit;
                this.chargeType = model.chargeType;
                this.commodityCode = model.commodityCode;
                this.commodityName = model.commodityName;
                this.consumeType = model.consumeType;
                this.couponAmount = model.couponAmount;
                this.currency = model.currency;
                this.hashKey = model.hashKey;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.instanceSpec = model.instanceSpec;
                this.lineItemType = model.lineItemType;
                this.listPrice = model.listPrice;
                this.listPriceUnit = model.listPriceUnit;
                this.listUnitPrice = model.listUnitPrice;
                this.productCode = model.productCode;
                this.productName = model.productName;
                this.promotionAmount = model.promotionAmount;
                this.purchaseConfiguration = model.purchaseConfiguration;
                this.regionCode = model.regionCode;
                this.regionName = model.regionName;
                this.requireAmount = model.requireAmount;
                this.resourceId = model.resourceId;
                this.resourceOwnerAccountId = model.resourceOwnerAccountId;
                this.resourceOwnerAccountName = model.resourceOwnerAccountName;
                this.resourcePurchaseAccountId = model.resourcePurchaseAccountId;
                this.resourcePurchaseAccountName = model.resourcePurchaseAccountName;
                this.savingPlanDeductAmount = model.savingPlanDeductAmount;
                this.savingPlanDeductListPrice = model.savingPlanDeductListPrice;
                this.serviceEntity = model.serviceEntity;
                this.subscriptionDeductGrossAmount = model.subscriptionDeductGrossAmount;
            } 

            /**
             * <p>The amount after coupon deduction, which is the result of deducting coupons from the amount after discount. When all related fields are available, it equals AmountAfterPromotionDeduction - CouponAmount.</p>
             * 
             * <strong>example:</strong>
             * <p>65</p>
             */
            public Builder amountAfterCouponDeduction(String amountAfterCouponDeduction) {
                this.amountAfterCouponDeduction = amountAfterCouponDeduction;
                return this;
            }

            /**
             * <p>The amount after discount, which represents the amount after applying discounts such as official website discounts and contract discounts. Coupons are not deducted at this point. When all related fields are available, it equals AmountAfterSavingPlanDeduction - PromotionAmount.</p>
             * 
             * <strong>example:</strong>
             * <p>70</p>
             */
            public Builder amountAfterPromotionDeduction(String amountAfterPromotionDeduction) {
                this.amountAfterPromotionDeduction = amountAfterPromotionDeduction;
                return this;
            }

            /**
             * <p>The amount after savings plan deduction, which is the remaining amount after deducting the list price of the savings plan deduction from the total list price. When all related fields are available, it equals ListPrice - SavingPlanDeductListPrice.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder amountAfterSavingPlanDeduction(String amountAfterSavingPlanDeduction) {
                this.amountAfterSavingPlanDeduction = amountAfterSavingPlanDeduction;
                return this;
            }

            /**
             * <p>The amount after subscription deduction, which is the total list price minus the total list price deducted by subscriptions. Discounts and coupons are not deducted.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder amountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
                this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
                return this;
            }

            /**
             * <p>The billing date, which is the consumption date of the cloud service, in the format of yyyy-MM-dd. It has a value only when summarized by day.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-01</p>
             */
            public Builder billingDate(String billingDate) {
                this.billingDate = billingDate;
                return this;
            }

            /**
             * <p>The billing formula, which describes how the total list price is calculated. It should be understood in conjunction with the list price on the official website, usage, duration, and other billing factors.</p>
             * 
             * <strong>example:</strong>
             * <p>List price × Usage × Duration</p>
             */
            public Builder billingFormula(String billingFormula) {
                this.billingFormula = billingFormula;
                return this;
            }

            /**
             * <p>The billing item code, which identifies the billing item to which the fee belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>example_billing_item</p>
             */
            public Builder billingItemCode(String billingItemCode) {
                this.billingItemCode = billingItemCode;
                return this;
            }

            /**
             * <p>The billing item name, which is the display name of the billing item to which the fee belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample billing item</p>
             */
            public Builder billingItemName(String billingItemName) {
                this.billingItemName = billingItemName;
                return this;
            }

            /**
             * <p>The billing month, which represents the billing month to which the fee belongs, in the format of yyyy-MM.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10</p>
             */
            public Builder billingMonth(String billingMonth) {
                this.billingMonth = billingMonth;
                return this;
            }

            /**
             * <p>The usage that is ultimately used for fee calculation. When usage deduction applies, this is the usage before deduction minus the usage deducted by resource plans, free quotas, and other deductions.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder billingQuantity(String billingQuantity) {
                this.billingQuantity = billingQuantity;
                return this;
            }

            /**
             * <p>The usage unit, used in conjunction with BillingQuantity.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder billingQuantityUnit(String billingQuantityUnit) {
                this.billingQuantityUnit = billingQuantityUnit;
                return this;
            }

            /**
             * <p>The duration, which represents the purchase or usage duration involved in billing. It has a value only when the billing formula involves time. When duration deduction applies, this is the duration before deduction minus the deducted duration.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder chargeDuration(String chargeDuration) {
                this.chargeDuration = chargeDuration;
                return this;
            }

            /**
             * <p>The duration unit, used in conjunction with ChargeDuration.</p>
             * 
             * <strong>example:</strong>
             * <p>Hour</p>
             */
            public Builder chargeDurationUnit(String chargeDurationUnit) {
                this.chargeDurationUnit = chargeDurationUnit;
                return this;
            }

            /**
             * <p>The billing method. Returns the display name, such as subscription or pay-as-you-go.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go</p>
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * <p>The commodity code, used to uniquely identify a specific commodity under a cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder commodityCode(String commodityCode) {
                this.commodityCode = commodityCode;
                return this;
            }

            /**
             * <p>The commodity name, which is the display name of a specific commodity under a cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample commodity</p>
             */
            public Builder commodityName(String commodityName) {
                this.commodityName = commodityName;
                return this;
            }

            /**
             * <p>The transaction type, which describes the transaction behavior that generated the bill, such as new purchase, renewal, upgrade, downgrade, unsubscription, pay-as-you-go, or adjustment. Returns the display name.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go</p>
             */
            public Builder consumeType(String consumeType) {
                this.consumeType = consumeType;
                return this;
            }

            /**
             * <p>The coupon deduction amount, which is the fee covered by coupons. This amount cannot be used for invoicing.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder couponAmount(String couponAmount) {
                this.couponAmount = couponAmount;
                return this;
            }

            /**
             * <p>The currency, which represents the currency used for the list price and amounts in this record. For example, CNY indicates Chinese Yuan.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The summary record identifier, used as an opaque string. It can be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>example-summary-key</p>
             */
            public Builder hashKey(String hashKey) {
                this.hashKey = hashKey;
                return this;
            }

            /**
             * <p>The instance ID at the billing granularity, which represents the instance identity used to aggregate fees when a cloud service generates a bill. The billing granularity may differ from the resource management granularity, so it may differ from ResourceId.</p>
             * 
             * <strong>example:</strong>
             * <p>i-example001</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The resource name, which is the name set by the user for the cloud resource. Whether it is returned depends on whether the product supports querying and whether the resource information is available.</p>
             * 
             * <strong>example:</strong>
             * <p>example-resource</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The specifications, used to describe the specification information corresponding to the billing item.</p>
             * 
             * <strong>example:</strong>
             * <p>example.spec</p>
             */
            public Builder instanceSpec(String instanceSpec) {
                this.instanceSpec = instanceSpec;
                return this;
            }

            /**
             * <p>The line item type, which describes the nature of the fee, such as subscription prepaid fee, subscription postpaid fee, subscription unsubscription fee, pay-as-you-go fee for cloud resources, adjustment fee, or rounding fee. Returns the display name.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go fee for cloud resources</p>
             */
            public Builder lineItemType(String lineItemType) {
                this.lineItemType = lineItemType;
                return this;
            }

            /**
             * <p>The total list price, which represents the total amount calculated based on the list price for the purchased cloud resource configuration. Savings plan deductions, discounts, and coupons are not deducted yet. Note that ListPrice in this API is the total amount. For the unit list price, see ListUnitPrice.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder listPrice(String listPrice) {
                this.listPrice = listPrice;
                return this;
            }

            /**
             * <p>The price unit, which is the unit corresponding to the list price ListUnitPrice on the official website, such as CNY/GB.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY/GB/hour</p>
             */
            public Builder listPriceUnit(String listPriceUnit) {
                this.listPriceUnit = listPriceUnit;
                return this;
            }

            /**
             * <p>The list price on the official website, which is the unit list price of the commodity. It differs in meaning from the total list price ListPrice. In scenarios such as tiered pricing, you cannot recalculate the fee by simply multiplying a single unit price by the total usage.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder listUnitPrice(String listUnitPrice) {
                this.listUnitPrice = listUnitPrice;
                return this;
            }

            /**
             * <p>The product code, used to uniquely identify a specific cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The product name, which is the display name of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service</p>
             */
            public Builder productName(String productName) {
                this.productName = productName;
                return this;
            }

            /**
             * <p>The discount amount, which represents the total discounts such as official website discounts and contract discounts. Coupon deductions are separately recorded in CouponAmount.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder promotionAmount(String promotionAmount) {
                this.promotionAmount = promotionAmount;
                return this;
            }

            /**
             * <p>The configuration, used to describe the configuration options corresponding to the billing item.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample configuration</p>
             */
            public Builder purchaseConfiguration(String purchaseConfiguration) {
                this.purchaseConfiguration = purchaseConfiguration;
                return this;
            }

            /**
             * <p>The region code, which represents the code of the logical region where the cloud resource is located.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionCode(String regionCode) {
                this.regionCode = regionCode;
                return this;
            }

            /**
             * <p>The region, which represents the display name of the region where the cloud resource is located. For products sold by region, this usually corresponds to the region selected when placing the order.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Hangzhou)</p>
             */
            public Builder regionName(String regionName) {
                this.regionName = regionName;
                return this;
            }

            /**
             * <p>The payable amount, which is the fee to be paid after savings plan deductions, discounts, and coupon deductions. In the new version of bills, this corresponds to the payable amount (tax-inclusive) caliber. For fee verification, refer to the actual return value of this field.</p>
             * 
             * <strong>example:</strong>
             * <p>65</p>
             */
            public Builder requireAmount(String requireAmount) {
                this.requireAmount = requireAmount;
                return this;
            }

            /**
             * <p>The resource ID, used to uniquely identify a cloud resource in the corresponding cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>i-example001</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The ID of the resource ownership account, which is the ID of the account that actually uses the cloud resource instance. It may differ from the purchasing account.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder resourceOwnerAccountId(String resourceOwnerAccountId) {
                this.resourceOwnerAccountId = resourceOwnerAccountId;
                return this;
            }

            /**
             * <p>The resource ownership account, which is the name of the account that actually uses the cloud resource instance. It may differ from the purchasing account.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
             */
            public Builder resourceOwnerAccountName(String resourceOwnerAccountName) {
                this.resourceOwnerAccountName = resourceOwnerAccountName;
                return this;
            }

            /**
             * <p>The ID of the resource purchasing account, which is the ID of the account that placed the order to purchase the cloud resource instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder resourcePurchaseAccountId(String resourcePurchaseAccountId) {
                this.resourcePurchaseAccountId = resourcePurchaseAccountId;
                return this;
            }

            /**
             * <p>The resource purchasing account, which is the name of the account that placed the order to purchase the cloud resource instance.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:buyer@example.com">buyer@example.com</a></p>
             */
            public Builder resourcePurchaseAccountName(String resourcePurchaseAccountName) {
                this.resourcePurchaseAccountName = resourcePurchaseAccountName;
                return this;
            }

            /**
             * <p>The savings plan deduction amount, which is the committed spend of the savings plan consumed to complete this deduction. It is not the list price amount of the deducted resource and cannot replace SavingPlanDeductListPrice when deducting from the total list price.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder savingPlanDeductAmount(String savingPlanDeductAmount) {
                this.savingPlanDeductAmount = savingPlanDeductAmount;
                return this;
            }

            /**
             * <p>The total list price deducted by savings plans, which is the amount calculated based on the list price for the pay-as-you-go resource fees deducted by the savings plan.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder savingPlanDeductListPrice(String savingPlanDeductListPrice) {
                this.savingPlanDeductListPrice = savingPlanDeductListPrice;
                return this;
            }

            /**
             * <p>The service entity, which is the name of the company that actually provides the product or service. Different products may correspond to different companies.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample service entity</p>
             */
            public Builder serviceEntity(String serviceEntity) {
                this.serviceEntity = serviceEntity;
                return this;
            }

            /**
             * <p>The total list price deducted by subscriptions, which is the sum of the total list price deducted by SPN and credit-based deductions.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder subscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
                this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
