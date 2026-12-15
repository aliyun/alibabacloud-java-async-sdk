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
         * <p>The list of consumption bill summary records on the current page. An empty list is returned if no matching records are found within the query scope.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of records per page for this query. The actual number of returned records is determined by the number of elements in Data.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The starting token for the next page. If a non-empty value is returned, pass it to the next request. An empty value indicates that the last page has been reached.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwYWdlIjoyfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID for this API call. You can provide this ID when troubleshooting issues.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4ABC-8DEF-1234567890AB</p>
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
             * <p>The amount after discount. The amount after deducting the portion covered by the savings plan and the bill discounts. This amount still includes the portion that can be deducted by coupons.</p>
             * <p>Amount after discount (AmountAfterDiscount) = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount).</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder amountAfterDiscount(String amountAfterDiscount) {
                this.amountAfterDiscount = amountAfterDiscount;
                return this;
            }

            /**
             * <p>The amount after savings plan deduction. The remaining pay-as-you-go fees after deducting the list price of the portion covered by the savings plan from the gross amount.</p>
             * <p>Amount after savings plan deduction (AmountAfterSubscriptionDeduction) = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount).</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder amountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
                this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
                return this;
            }

            /**
             * <p>The billing date. The date when the user incurred consumption by using the cloud product. The API uses the YYYY-MM-DD format. This field may be empty when summarized by month.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-08-06</p>
             */
            public Builder billingDate(String billingDate) {
                this.billingDate = billingDate;
                return this;
            }

            /**
             * <p>The billing formula. Describes how the list price of this record is calculated. The specific formula depends on the billing item.</p>
             * 
             * <strong>example:</strong>
             * <p>List price × Usage × Duration</p>
             */
            public Builder billingFormula(String billingFormula) {
                this.billingFormula = billingFormula;
                return this;
            }

            /**
             * <p>The billing item code, which identifies the billing item to which this cloud resource fee belongs. An example is the billing item code for the ECS instance type in the new bill.</p>
             * 
             * <strong>example:</strong>
             * <p>instance_type</p>
             */
            public Builder billingItemCode(String billingItemCode) {
                this.billingItemCode = billingItemCode;
                return this;
            }

            /**
             * <p>The billing item name, which is the name of the billing item to which this cloud resource fee belongs in the bill.</p>
             * 
             * <strong>example:</strong>
             * <p>Instance type</p>
             */
            public Builder billingItemName(String billingItemName) {
                this.billingItemName = billingItemName;
                return this;
            }

            /**
             * <p>The billing month. Corresponds to the billing month listed in the contract. The API uses the YYYY-MM format.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-08</p>
             */
            public Builder billingMonth(String billingMonth) {
                this.billingMonth = billingMonth;
                return this;
            }

            /**
             * <p>The duration. The duration involved in billing when purchasing or using the cloud product. If duration deduction occurs, the value is the duration before deduction minus the deducted duration. This field has a value only when the billing formula includes duration.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder chargeDuration(String chargeDuration) {
                this.chargeDuration = chargeDuration;
                return this;
            }

            /**
             * <p>The duration unit, which indicates the time unit used to measure ChargeDuration, such as hours or days.</p>
             * 
             * <strong>example:</strong>
             * <p>Hour</p>
             */
            public Builder chargeDurationUnit(String chargeDurationUnit) {
                this.chargeDurationUnit = chargeDurationUnit;
                return this;
            }

            /**
             * <p>The commodity code, used to uniquely identify the specific commodity sold under the cloud product.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder commodityCode(String commodityCode) {
                this.commodityCode = commodityCode;
                return this;
            }

            /**
             * <p>The commodity name, which is the specific commodity name corresponding to CommodityCode under the cloud product.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service (Pay-as-you-go)</p>
             */
            public Builder commodityName(String commodityName) {
                this.commodityName = commodityName;
                return this;
            }

            /**
             * <p>The transaction type. Indicates the transaction that generated the bill, including new purchase, renewal, downgrade, upgrade, unsubscription, exchange, fixed-fee installment, pay-as-you-go, and adjustment. For example, the transaction type for pay-as-you-go products is pay-as-you-go, and a subscription order that is refunded after payment corresponds to unsubscription.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go</p>
             */
            public Builder consumeType(String consumeType) {
                this.consumeType = consumeType;
                return this;
            }

            /**
             * <p>The coupon deduction amount. The amount deducted by using coupons in the bill. This portion of the amount cannot be invoiced.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder couponDeductionAmount(String couponDeductionAmount) {
                this.couponDeductionAmount = couponDeductionAmount;
                return this;
            }

            /**
             * <p>The pricing currency. The currency used for the list price. For example, CNY indicates Chinese Yuan.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The discount amount. The total amount of discounts enjoyed by this bill, including official website discounts and contract discounts.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder discountAmount(String discountAmount) {
                this.discountAmount = discountAmount;
                return this;
            }

            /**
             * <p>The gross amount. The total amount calculated based on the list price, according to the resource configuration selected by the user and the corresponding billing formula.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder grossAmount(String grossAmount) {
                this.grossAmount = grossAmount;
                return this;
            }

            /**
             * <p>The instance ID (billing granularity). Identifies the instance used by the cloud product to collect and aggregate fees. The billing granularity varies by product. If it is inconsistent with the resource management granularity, fees must be split to reconcile based on actual resources.</p>
             * 
             * <strong>example:</strong>
             * <p>i-example001</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The resource name. The custom name set by the user for the cloud resource, which is displayed as Resource Name in the bill details.</p>
             * 
             * <strong>example:</strong>
             * <p>example-resource</p>
             */
            public Builder instanceName(String instanceName) {
                this.instanceName = instanceName;
                return this;
            }

            /**
             * <p>The specification. Describes the specification corresponding to the billing item in the bill, such as the instance type of ECS.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.g6.xlarge</p>
             */
            public Builder instanceSpec(String instanceSpec) {
                this.instanceSpec = instanceSpec;
                return this;
            }

            /**
             * <p>The bill line item ID, used to identify the record in this summary. For examples, refer to the truncated format of the bill detail ID in the Help Center. The actual value is subject to the API response.</p>
             * 
             * <strong>example:</strong>
             * <p>202508_0103v1_001_0c89...</p>
             */
            public Builder lineItemId(String lineItemId) {
                this.lineItemId = lineItemId;
                return this;
            }

            /**
             * <p>The fee type. Indicates the cause of the fee. For example, subscription prepaid fees correspond to the subscription payment made when placing an order, subscription postpaid fees correspond to the postpaid portion of a subscription, and subscription unsubscription fees correspond to refunds. Pay-as-you-go fees for cloud resources are generated based on actual usage within the billing cycle. Adjustment fees, rounding fees, minimum commitment and capping fees, and commission fees correspond to bill adjustments, settlement differences, contract agreements, and platform commissions, respectively.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go fee for cloud resources</p>
             */
            public Builder lineItemType(String lineItemType) {
                this.lineItemType = lineItemType;
                return this;
            }

            /**
             * <p>The list price. The list unit price of the commodity, priced according to the price unit specified by ListPriceUnit.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder listPrice(String listPrice) {
                this.listPrice = listPrice;
                return this;
            }

            /**
             * <p>The price unit. Describes the unit used to price the list price. For example, CNY/instance/hour indicates the list price for running one instance for one hour.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY/instance/hour</p>
             */
            public Builder listPriceUnit(String listPriceUnit) {
                this.listPriceUnit = listPriceUnit;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;The payable amount (tax-inclusive): the actual amount payable by the user after enjoying savings plan deductions, discounts, and coupon deductions.</p>
             * <p>Payable amount = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).
             * &lt;props=&quot;intl&quot;&gt;The payable amount: the actual amount payable by the user after enjoying savings plan deductions, discounts, and coupon deductions. Taxes are listed separately as an independent fee type, so the payable amount in a single bill line is tax-exclusive.</p>
             * <p>Payable amount = Gross amount (GrossAmount) - Gross amount deducted by the savings plan (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder payableAmount(String payableAmount) {
                this.payableAmount = payableAmount;
                return this;
            }

            /**
             * <p>The product code, used to uniquely identify the Alibaba Cloud product to which the fee belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The product name, which is the name of the cloud product corresponding to ProductCode in the bill.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service</p>
             */
            public Builder productName(String productName) {
                this.productName = productName;
                return this;
            }

            /**
             * <p>The purchase configuration. Describes the configuration adopted when this billing item is billed, such as the selected instance type.</p>
             * 
             * <strong>example:</strong>
             * <p>Instance type: ecs.g6.xlarge</p>
             */
            public Builder purchaseConfiguration(String purchaseConfiguration) {
                this.purchaseConfiguration = purchaseConfiguration;
                return this;
            }

            /**
             * <p>The region. For products deployed by region, this indicates the region selected when placing the order.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Shanghai)</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The region code. The code of the logical region where the cloud resource is located. For example, the code for Beijing is cn-beijing, and the code for Shanghai is cn-shanghai.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionCode(String regionCode) {
                this.regionCode = regionCode;
                return this;
            }

            /**
             * <p>The resource ID. The unique identity that the cloud product or service will allocate during resource allocation for a specific resource, used to locate the actually used resource.</p>
             * 
             * <strong>example:</strong>
             * <p>i-example001</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource ownership account. The name of the account that actually uses the resource instance, which may be different from the account that purchased the resource.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
             */
            public Builder resourceOwnerAccount(String resourceOwnerAccount) {
                this.resourceOwnerAccount = resourceOwnerAccount;
                return this;
            }

            /**
             * <p>The resource ownership account ID. The identity of the account that actually uses the resource instance. The purchaser and the user can be different accounts.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123457</p>
             */
            public Builder resourceOwnerAccountId(String resourceOwnerAccountId) {
                this.resourceOwnerAccountId = resourceOwnerAccountId;
                return this;
            }

            /**
             * <p>The account that purchased the resource. The name of the Alibaba Cloud account used to purchase the resource instance.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:buyer@example.com">buyer@example.com</a></p>
             */
            public Builder resourcePurchaseAccount(String resourcePurchaseAccount) {
                this.resourcePurchaseAccount = resourcePurchaseAccount;
                return this;
            }

            /**
             * <p>The ID of the account that purchased the resource. Identifies the Alibaba Cloud account that purchased the resource instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder resourcePurchaseAccountId(String resourcePurchaseAccountId) {
                this.resourcePurchaseAccountId = resourcePurchaseAccountId;
                return this;
            }

            /**
             * <p>The service entity. The name of the company that provides the cloud product or service. Different products may be provided by different companies.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud Computing Ltd</p>
             */
            public Builder serviceEntity(String serviceEntity) {
                this.serviceEntity = serviceEntity;
                return this;
            }

            /**
             * <p>The savings plan deduction amount. The committed amount actually consumed by the savings plan to cover this pay-as-you-go fee, calculated based on the savings plan discount.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder subscriptionDeductAmount(String subscriptionDeductAmount) {
                this.subscriptionDeductAmount = subscriptionDeductAmount;
                return this;
            }

            /**
             * <p>The gross amount deducted by the savings plan. The amount of pay-as-you-go resource fees covered by the savings plan, converted based on the original list price of the resources.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder subscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
                this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
                return this;
            }

            /**
             * <p>The usage. The actual quantity involved in billing after purchasing or using the cloud product. If usage is deducted by using a resource plan or free quota, the value is the usage before deduction minus the deducted usage.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder usage(String usage) {
                this.usage = usage;
                return this;
            }

            /**
             * <p>The usage unit, which indicates the unit of measurement used for Usage. For example, when measured by the number of instances, the unit is instance.</p>
             * 
             * <strong>example:</strong>
             * <p>Instance</p>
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
