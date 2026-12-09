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
 * {@link ListSplitSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>ListSplitSummaryResponseBody</p>
 */
public class ListSplitSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListSplitSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSplitSummaryResponseBody create() {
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

        private Builder(ListSplitSummaryResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The array of split bill summary records returned in the current request. This array may be empty if no matching records are found.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of records per page for the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token used to query the next page. If the token is not empty, pass it as the NextToken parameter in the next request. If the token is empty or not returned, no more pages are available. Continue querying as long as the token is not empty, even if the number of returned records is less than MaxResults or the current page is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-token-example</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used to locate the request.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListSplitSummaryResponseBody build() {
            return new ListSplitSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSplitSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>ListSplitSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AmountAfterCouponDeduction")
        private String amountAfterCouponDeduction;

        @com.aliyun.core.annotation.NameInMap("AmountAfterPromotionDeduction")
        private String amountAfterPromotionDeduction;

        @com.aliyun.core.annotation.NameInMap("AmountAfterSavingPlanDeduction")
        private String amountAfterSavingPlanDeduction;

        @com.aliyun.core.annotation.NameInMap("BillingDate")
        private String billingDate;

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

        @com.aliyun.core.annotation.NameInMap("CostCategories")
        private String costCategories;

        @com.aliyun.core.annotation.NameInMap("CouponAmount")
        private String couponAmount;

        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("FinanceUnitName")
        private String financeUnitName;

        @com.aliyun.core.annotation.NameInMap("HashKey")
        private String hashKey;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("InstanceName")
        private String instanceName;

        @com.aliyun.core.annotation.NameInMap("InstanceSpec")
        private String instanceSpec;

        @com.aliyun.core.annotation.NameInMap("InternetIp")
        private String internetIp;

        @com.aliyun.core.annotation.NameInMap("IntranetIp")
        private String intranetIp;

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

        @com.aliyun.core.annotation.NameInMap("ResourceGroup")
        private String resourceGroup;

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

        @com.aliyun.core.annotation.NameInMap("ResourceTag")
        private String resourceTag;

        @com.aliyun.core.annotation.NameInMap("SavingPlanDeductAmount")
        private String savingPlanDeductAmount;

        @com.aliyun.core.annotation.NameInMap("SavingPlanDeductListPrice")
        private String savingPlanDeductListPrice;

        @com.aliyun.core.annotation.NameInMap("ServiceEntity")
        private String serviceEntity;

        @com.aliyun.core.annotation.NameInMap("SplitItemId")
        private String splitItemId;

        @com.aliyun.core.annotation.NameInMap("SplitItemName")
        private String splitItemName;

        @com.aliyun.core.annotation.NameInMap("Zone")
        private String zone;

        private Data(Builder builder) {
            this.amountAfterCouponDeduction = builder.amountAfterCouponDeduction;
            this.amountAfterPromotionDeduction = builder.amountAfterPromotionDeduction;
            this.amountAfterSavingPlanDeduction = builder.amountAfterSavingPlanDeduction;
            this.billingDate = builder.billingDate;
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
            this.costCategories = builder.costCategories;
            this.couponAmount = builder.couponAmount;
            this.currency = builder.currency;
            this.financeUnitName = builder.financeUnitName;
            this.hashKey = builder.hashKey;
            this.instanceId = builder.instanceId;
            this.instanceName = builder.instanceName;
            this.instanceSpec = builder.instanceSpec;
            this.internetIp = builder.internetIp;
            this.intranetIp = builder.intranetIp;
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
            this.resourceGroup = builder.resourceGroup;
            this.resourceId = builder.resourceId;
            this.resourceOwnerAccountId = builder.resourceOwnerAccountId;
            this.resourceOwnerAccountName = builder.resourceOwnerAccountName;
            this.resourcePurchaseAccountId = builder.resourcePurchaseAccountId;
            this.resourcePurchaseAccountName = builder.resourcePurchaseAccountName;
            this.resourceTag = builder.resourceTag;
            this.savingPlanDeductAmount = builder.savingPlanDeductAmount;
            this.savingPlanDeductListPrice = builder.savingPlanDeductListPrice;
            this.serviceEntity = builder.serviceEntity;
            this.splitItemId = builder.splitItemId;
            this.splitItemName = builder.splitItemName;
            this.zone = builder.zone;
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
         * @return costCategories
         */
        public String getCostCategories() {
            return this.costCategories;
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
         * @return financeUnitName
         */
        public String getFinanceUnitName() {
            return this.financeUnitName;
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
         * @return resourceTag
         */
        public String getResourceTag() {
            return this.resourceTag;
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
         * @return zone
         */
        public String getZone() {
            return this.zone;
        }

        public static final class Builder {
            private String amountAfterCouponDeduction; 
            private String amountAfterPromotionDeduction; 
            private String amountAfterSavingPlanDeduction; 
            private String billingDate; 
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
            private String costCategories; 
            private String couponAmount; 
            private String currency; 
            private String financeUnitName; 
            private String hashKey; 
            private String instanceId; 
            private String instanceName; 
            private String instanceSpec; 
            private String internetIp; 
            private String intranetIp; 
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
            private String resourceGroup; 
            private String resourceId; 
            private String resourceOwnerAccountId; 
            private String resourceOwnerAccountName; 
            private String resourcePurchaseAccountId; 
            private String resourcePurchaseAccountName; 
            private String resourceTag; 
            private String savingPlanDeductAmount; 
            private String savingPlanDeductListPrice; 
            private String serviceEntity; 
            private String splitItemId; 
            private String splitItemName; 
            private String zone; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.amountAfterCouponDeduction = model.amountAfterCouponDeduction;
                this.amountAfterPromotionDeduction = model.amountAfterPromotionDeduction;
                this.amountAfterSavingPlanDeduction = model.amountAfterSavingPlanDeduction;
                this.billingDate = model.billingDate;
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
                this.costCategories = model.costCategories;
                this.couponAmount = model.couponAmount;
                this.currency = model.currency;
                this.financeUnitName = model.financeUnitName;
                this.hashKey = model.hashKey;
                this.instanceId = model.instanceId;
                this.instanceName = model.instanceName;
                this.instanceSpec = model.instanceSpec;
                this.internetIp = model.internetIp;
                this.intranetIp = model.intranetIp;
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
                this.resourceGroup = model.resourceGroup;
                this.resourceId = model.resourceId;
                this.resourceOwnerAccountId = model.resourceOwnerAccountId;
                this.resourceOwnerAccountName = model.resourceOwnerAccountName;
                this.resourcePurchaseAccountId = model.resourcePurchaseAccountId;
                this.resourcePurchaseAccountName = model.resourcePurchaseAccountName;
                this.resourceTag = model.resourceTag;
                this.savingPlanDeductAmount = model.savingPlanDeductAmount;
                this.savingPlanDeductListPrice = model.savingPlanDeductListPrice;
                this.serviceEntity = model.serviceEntity;
                this.splitItemId = model.splitItemId;
                this.splitItemName = model.splitItemName;
                this.zone = model.zone;
            } 

            /**
             * <p>The amount after coupon deduction. This value equals AmountAfterPromotionDeduction minus CouponAmount.</p>
             * 
             * <strong>example:</strong>
             * <p>85</p>
             */
            public Builder amountAfterCouponDeduction(String amountAfterCouponDeduction) {
                this.amountAfterCouponDeduction = amountAfterCouponDeduction;
                return this;
            }

            /**
             * <p>The amount after discount. This is the amount after official website discounts and contract discounts are applied, but before coupons are deducted. If the savings plan deduction data is complete, this value equals ListPrice minus SavingPlanDeductListPrice minus PromotionAmount. If the savings plan deduction list price is unavailable, this value equals ListPrice minus PromotionAmount.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder amountAfterPromotionDeduction(String amountAfterPromotionDeduction) {
                this.amountAfterPromotionDeduction = amountAfterPromotionDeduction;
                return this;
            }

            /**
             * <p>The amount after savings plan deduction. This value equals ListPrice minus SavingPlanDeductListPrice. This field may be empty if no savings plan deduction data is available.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder amountAfterSavingPlanDeduction(String amountAfterSavingPlanDeduction) {
                this.amountAfterSavingPlanDeduction = amountAfterSavingPlanDeduction;
                return this;
            }

            /**
             * <p>The billing date. This is the date when the cloud service was consumed, in the yyyy-MM-dd format. This field has a value only when the data is aggregated by day.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-01</p>
             */
            public Builder billingDate(String billingDate) {
                this.billingDate = billingDate;
                return this;
            }

            /**
             * <p>The billing item code. This is the billing item to which the cloud resource expense belongs. Whether this field has a value depends on the split bill record and summary data.</p>
             * 
             * <strong>example:</strong>
             * <p>example_billing_item</p>
             */
            public Builder billingItemCode(String billingItemCode) {
                this.billingItemCode = billingItemCode;
                return this;
            }

            /**
             * <p>The billing item name.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample billing item</p>
             */
            public Builder billingItemName(String billingItemName) {
                this.billingItemName = billingItemName;
                return this;
            }

            /**
             * <p>The billing month. This is the month to which the expense belongs, in the yyyy-MM format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09</p>
             */
            public Builder billingMonth(String billingMonth) {
                this.billingMonth = billingMonth;
                return this;
            }

            /**
             * <p>The usage. This is the total usage that is billed. You must interpret this value in the context of the product, billing item, and unit. Do not directly add usage values if the units or billing rules differ.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder billingQuantity(String billingQuantity) {
                this.billingQuantity = billingQuantity;
                return this;
            }

            /**
             * <p>The usage unit. This is used in conjunction with BillingQuantity.</p>
             * 
             * <strong>example:</strong>
             * <p>GB</p>
             */
            public Builder billingQuantityUnit(String billingQuantityUnit) {
                this.billingQuantityUnit = billingQuantityUnit;
                return this;
            }

            /**
             * <p>The usage duration. This is the total duration of purchasing or using the cloud service. This field is used when the corresponding Billable methods include a duration component.</p>
             * 
             * <strong>example:</strong>
             * <p>24</p>
             */
            public Builder chargeDuration(String chargeDuration) {
                this.chargeDuration = chargeDuration;
                return this;
            }

            /**
             * <p>The duration unit. This is used in conjunction with ChargeDuration.</p>
             * 
             * <strong>example:</strong>
             * <p>Hours</p>
             */
            public Builder chargeDurationUnit(String chargeDurationUnit) {
                this.chargeDurationUnit = chargeDurationUnit;
                return this;
            }

            /**
             * <p>The display name of the billing method. The value is returned based on the language of the request, such as Subscription or Pay-as-you-go. To filter records, use Subscription or PayAsYouGo.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go</p>
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * <p>The commodity code. This is the unique identifier of a specific commodity under a cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss</p>
             */
            public Builder commodityCode(String commodityCode) {
                this.commodityCode = commodityCode;
                return this;
            }

            /**
             * <p>The commodity name.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample commodity</p>
             */
            public Builder commodityName(String commodityName) {
                this.commodityName = commodityName;
                return this;
            }

            /**
             * <p>The display name of the transaction type. This identifies the transaction associated with the bill, such as new purchase, renewal, upgrade, downgrade, unsubscription, pay-as-you-go, or adjustment. Do not use the display name as the filter code for ConsumeType.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go</p>
             */
            public Builder consumeType(String consumeType) {
                this.consumeType = consumeType;
                return this;
            }

            /**
             * <p>The cost category. This indicates the cost category and category value to which the record belongs. The value is returned as a string and can be empty. The specific content is subject to the bill record.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;business&quot;:&quot;commerce&quot;}</p>
             */
            public Builder costCategories(String costCategories) {
                this.costCategories = costCategories;
                return this;
            }

            /**
             * <p>The coupon deduction amount. This amount cannot be used for invoicing.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder couponAmount(String couponAmount) {
                this.couponAmount = couponAmount;
                return this;
            }

            /**
             * <p>The currency of the amounts and prices.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The financial unit name. A financial unit is used to group or classify expenses and must be maintained by the user.</p>
             * 
             * <strong>example:</strong>
             * <p>engineering</p>
             */
            public Builder financeUnitName(String financeUnitName) {
                this.financeUnitName = financeUnitName;
                return this;
            }

            /**
             * <p>The identifier of the summary record. This is used as an opaque string and can be empty. This identifier may change when summary dimensions such as resource groups and tags change.</p>
             * 
             * <strong>example:</strong>
             * <p>example-split-summary-key</p>
             */
            public Builder hashKey(String hashKey) {
                this.hashKey = hashKey;
                return this;
            }

            /**
             * <p>The instance ID at the billing granularity. This is the dimension used for cost statistics and aggregation when the cloud service generates bills. This ID may differ from the resource ID.</p>
             * 
             * <strong>example:</strong>
             * <p>oss-cn-hangzhou-example</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The resource name. This is the custom name assigned to the cloud resource by the user. Whether this field has a value depends on whether the product and resource information can be obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>example-resource</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The instance specifications. This describes the specifications of the resource or billing item associated with the current record.</p>
             * 
             * <strong>example:</strong>
             * <p>example.spec</p>
             */
            public Builder instanceSpec(String instanceSpec) {
                this.instanceSpec = instanceSpec;
                return this;
            }

            /**
             * <p>The public IP address. This field is returned only if the product supports it and the relevant resource information can be obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10</p>
             */
            public Builder internetIp(String internetIp) {
                this.internetIp = internetIp;
                return this;
            }

            /**
             * <p>The private IP address. This field is returned only if the product supports it and the relevant resource information can be obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.0.10</p>
             */
            public Builder intranetIp(String intranetIp) {
                this.intranetIp = intranetIp;
                return this;
            }

            /**
             * <p>The display name of the line item type. This identifies the nature of the expense on the bill, such as subscription upfront fee, subscription unsubscription fee, pay-as-you-go fee, adjustment fee, or rounding fee. Do not use the display name as the filter code for LineItemType.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go fee</p>
             */
            public Builder lineItemType(String lineItemType) {
                this.lineItemType = lineItemType;
                return this;
            }

            /**
             * <p>The total list price. This is the total list price of the selected configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder listPrice(String listPrice) {
                this.listPrice = listPrice;
                return this;
            }

            /**
             * <p>The price unit. This is used in conjunction with ListUnitPrice.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY/GB</p>
             */
            public Builder listPriceUnit(String listPriceUnit) {
                this.listPriceUnit = listPriceUnit;
                return this;
            }

            /**
             * <p>The list unit price on the official website. Whether this field has a value depends on the split bill and summary data. Do not multiply the total usage by a single unit price to recalculate all bills.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder listUnitPrice(String listUnitPrice) {
                this.listUnitPrice = listUnitPrice;
                return this;
            }

            /**
             * <p>The product code. This is the unique identifier of a specific cloud service on Alibaba Cloud.</p>
             * 
             * <strong>example:</strong>
             * <p>oss</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The product name.</p>
             * 
             * <strong>example:</strong>
             * <p>Object Storage Service</p>
             */
            public Builder productName(String productName) {
                this.productName = productName;
                return this;
            }

            /**
             * <p>The discount amount. This is the total discount applied to the bill, including official website discounts and contract discounts.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder promotionAmount(String promotionAmount) {
                this.promotionAmount = promotionAmount;
                return this;
            }

            /**
             * <p>The purchase configuration for billable items, which describes the configurations related to the billable item.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample configuration</p>
             */
            public Builder purchaseConfiguration(String purchaseConfiguration) {
                this.purchaseConfiguration = purchaseConfiguration;
                return this;
            }

            /**
             * <p>The region code. This is the code of the logical region where the cloud resource is located.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionCode(String regionCode) {
                this.regionCode = regionCode;
                return this;
            }

            /**
             * <p>The region name. This indicates the region selected when the order was placed.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Hangzhou)</p>
             */
            public Builder regionName(String regionName) {
                this.regionName = regionName;
                return this;
            }

            /**
             * <p>The payable amount, including tax. This is the actual amount the user must pay after all discounts, savings plan deductions, and coupons are applied. If all amount fields are populated, this value equals ListPrice minus SavingPlanDeductListPrice minus PromotionAmount minus CouponAmount. Use this field to verify expenses. If other amount fields are missing, do not treat null values as zeros to calculate the payable amount.</p>
             * 
             * <strong>example:</strong>
             * <p>85</p>
             */
            public Builder requireAmount(String requireAmount) {
                this.requireAmount = requireAmount;
                return this;
            }

            /**
             * <p>The resource group. This is the group to which the cloud resource belongs, as configured in the Resource Management console.</p>
             * 
             * <strong>example:</strong>
             * <p>production</p>
             */
            public Builder resourceGroup(String resourceGroup) {
                this.resourceGroup = resourceGroup;
                return this;
            }

            /**
             * <p>The resource ID. This is the identifier used to uniquely identify a resource in a cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>example-bucket</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The ID of the resource ownership account. This is the ID of the account that actually uses the resource, which may differ from the purchasing account.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder resourceOwnerAccountId(String resourceOwnerAccountId) {
                this.resourceOwnerAccountId = resourceOwnerAccountId;
                return this;
            }

            /**
             * <p>The name of the resource ownership account.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
             */
            public Builder resourceOwnerAccountName(String resourceOwnerAccountName) {
                this.resourceOwnerAccountName = resourceOwnerAccountName;
                return this;
            }

            /**
             * <p>The ID of the purchasing account. This is the ID of the account that purchased the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder resourcePurchaseAccountId(String resourcePurchaseAccountId) {
                this.resourcePurchaseAccountId = resourcePurchaseAccountId;
                return this;
            }

            /**
             * <p>The name of the purchasing account.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:buyer@example.com">buyer@example.com</a></p>
             */
            public Builder resourcePurchaseAccountName(String resourcePurchaseAccountName) {
                this.resourcePurchaseAccountName = resourcePurchaseAccountName;
                return this;
            }

            /**
             * <p>The resource tag. This is the custom tag added to the Alibaba Cloud resource. The value is returned as a string and can be empty.</p>
             * 
             * <strong>example:</strong>
             * <p>env prod</p>
             */
            public Builder resourceTag(String resourceTag) {
                this.resourceTag = resourceTag;
                return this;
            }

            /**
             * <p>The savings plan deduction amount. This is the committed spend consumed by the savings plan itself. This field has a different meaning from SavingPlanDeductListPrice. The two fields are not interchangeable, and this amount must not be deducted from the payable amount again.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder savingPlanDeductAmount(String savingPlanDeductAmount) {
                this.savingPlanDeductAmount = savingPlanDeductAmount;
                return this;
            }

            /**
             * <p>The total list price deducted by the savings plan. This is the total list price of the pay-as-you-go cloud resources that are offset by the savings plan.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder savingPlanDeductListPrice(String savingPlanDeductListPrice) {
                this.savingPlanDeductListPrice = savingPlanDeductListPrice;
                return this;
            }

            /**
             * <p>The service entity. This is the name of the company that provides the product or service. Alibaba Cloud offers a wide range of products, and some products may be provided by different companies.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample service entity</p>
             */
            public Builder serviceEntity(String serviceEntity) {
                this.serviceEntity = serviceEntity;
                return this;
            }

            /**
             * <p>The split item ID. This is the code that corresponds to the specific split granularity of the bill. For example, if OSS is split by bucket, this is the bucket code. This field may be empty for records that are not split.</p>
             * 
             * <strong>example:</strong>
             * <p>example-bucket</p>
             */
            public Builder splitItemId(String splitItemId) {
                this.splitItemId = splitItemId;
                return this;
            }

            /**
             * <p>The split item name. This is the name that corresponds to the specific split granularity of the bill.</p>
             * 
             * <strong>example:</strong>
             * <p>example-bucket</p>
             */
            public Builder splitItemName(String splitItemName) {
                this.splitItemName = splitItemName;
                return this;
            }

            /**
             * <p>The zone. A display name may be returned.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Hangzhou) Zone I</p>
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
