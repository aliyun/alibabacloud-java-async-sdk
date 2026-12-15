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
         * <p>The split bill summary records on the current page. Each record corresponds to a split bill summary result at the selected daily or monthly granularity.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of records returned per page for this query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination cursor for the next page. An empty value indicates that the last page has been reached.</p>
         * 
         * <strong>example:</strong>
         * <p>example-next-token</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier for this API request. You can provide this value when troubleshooting issues.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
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
             * <p>The amount after discount. The amount after deducting the subscription-covered portion and bill discounts, which still includes the portion that can be offset by coupons.
             * Amount after discount (AmountAfterDiscount) = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount).</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder amountAfterDiscount(String amountAfterDiscount) {
                this.amountAfterDiscount = amountAfterDiscount;
                return this;
            }

            /**
             * <p>The amount after subscription deduction. The remaining pay-as-you-go costs after deducting the gross amount of the subscription-covered portion from the total gross amount.
             * Amount after subscription deduction (AmountAfterSubscriptionDeduction) = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount).
             * In the example, the 5 CNY pay-as-you-go costs are fully covered by the savings plan, leaving 0 CNY.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder amountAfterSubscriptionDeduction(String amountAfterSubscriptionDeduction) {
                this.amountAfterSubscriptionDeduction = amountAfterSubscriptionDeduction;
                return this;
            }

            /**
             * <p>The billing date. The date when the customer incurred consumption by using cloud products. For daily summaries, this value is returned in the yyyy-MM-dd format. For example, August 6, 2025 is returned as 2025-08-06.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-08-06</p>
             */
            public Builder billingDate(String billingDate) {
                this.billingDate = billingDate;
                return this;
            }

            /**
             * <p>The billing item code. Identifies the specific item within a commodity that incurred the cost. In the new version of bills, the billing item code for the instance type of the ecs commodity is instance_type.</p>
             * 
             * <strong>example:</strong>
             * <p>instance_type</p>
             */
            public Builder billingItemCode(String billingItemCode) {
                this.billingItemCode = billingItemCode;
                return this;
            }

            /**
             * <p>The billing item name. Indicates the specific charge item to which this cloud resource cost belongs, such as the instance type of ECS.</p>
             * 
             * <strong>example:</strong>
             * <p>Instance type</p>
             */
            public Builder billingItemName(String billingItemName) {
                this.billingItemName = billingItemName;
                return this;
            }

            /**
             * <p>The billing month. The month to which the bill belongs as listed in the contract. The API returns this value in the yyyy-MM format. For example, August 2025 is returned as 2025-08.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-08</p>
             */
            public Builder billingMonth(String billingMonth) {
                this.billingMonth = billingMonth;
                return this;
            }

            /**
             * <p>The charge duration. The duration used for billing when purchasing or using a cloud product. If benefits such as reserved instances are used to offset the duration, the billed duration is equal to the original duration minus the offset duration.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder chargeDuration(String chargeDuration) {
                this.chargeDuration = chargeDuration;
                return this;
            }

            /**
             * <p>The charge duration unit. Used to interpret the value of ChargeDuration. For example, 1 hour corresponds to the value 1 and the unit Hour.</p>
             * 
             * <strong>example:</strong>
             * <p>Hour</p>
             */
            public Builder chargeDurationUnit(String chargeDurationUnit) {
                this.chargeDurationUnit = chargeDurationUnit;
                return this;
            }

            /**
             * <p>The commodity code. Identifies a specific commodity sold under a cloud product. For example, the Elastic Compute Service product also includes the snapshot commodity with the code snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder commodityCode(String commodityCode) {
                this.commodityCode = commodityCode;
                return this;
            }

            /**
             * <p>The commodity name. The name of the commodity sold, corresponding to CommodityCode. For example, when the commodity code is snapshot, the commodity name is snapshot.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Computing Service server - Pay-as-you-go</p>
             */
            public Builder commodityName(String commodityName) {
                this.commodityName = commodityName;
                return this;
            }

            /**
             * <p>The transaction type. Subscription orders can correspond to new purchases, renewals, downgrades, upgrades, unsubscriptions, or exchanges. Pay-as-you-go corresponds to postpayment. Increases or decreases to historical bills correspond to adjustments. Installment services can correspond to fixed-fee installments.</p>
             * 
             * <strong>example:</strong>
             * <p>Postpayment</p>
             */
            public Builder consumeType(String consumeType) {
                this.consumeType = consumeType;
                return this;
            }

            /**
             * <p>The cost category. Records the name and value of the cost category that this cost hits, returned as a string. The example indicates that this cost is classified under the &quot;Business line&quot; category as &quot;Retail&quot;.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Business line&quot;:&quot;Retail&quot;}</p>
             */
            public Builder costCategories(String costCategories) {
                this.costCategories = costCategories;
                return this;
            }

            /**
             * <p>The financial unit. A cost classification unit maintained by the customer that can be used to aggregate split bill costs by department or project.</p>
             * 
             * <strong>example:</strong>
             * <p>R&amp;D Department</p>
             */
            public Builder costCenter(String costCenter) {
                this.costCenter = costCenter;
                return this;
            }

            /**
             * <p>The coupon deduction amount. The amount offset by coupons for this bill. This amount cannot be used for invoicing.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder couponDeductionAmount(String couponDeductionAmount) {
                this.couponDeductionAmount = couponDeductionAmount;
                return this;
            }

            /**
             * <p>The currency. The currency used for the list price. CNY indicates Chinese Yuan.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The discount amount. The total amount of discounts enjoyed by this bill, including website discounts and contract discounts. The coupon deduction amount is separately listed in CouponDeductionAmount.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder discountAmount(String discountAmount) {
                this.discountAmount = discountAmount;
                return this;
            }

            /**
             * <p>The gross amount. The total cost calculated based on the list price of the resource configuration selected by the customer. In the savings plan example in the documentation, 5 instances run for 1 hour each, and the list price is 1 CNY per instance per hour, resulting in a total gross amount of 5 CNY.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder grossAmount(String grossAmount) {
                this.grossAmount = grossAmount;
                return this;
            }

            /**
             * <p>The instance ID (billing granularity). The cloud product aggregates costs based on this object. The billing granularity varies across products. If the billing object is inconsistent with the resource granularity managed by the enterprise, costs can be further aggregated by attached resource.</p>
             * 
             * <strong>example:</strong>
             * <p>i-example001</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The instance specification. Indicates the cloud resource specification corresponding to this billing item. For example, ecs.g6.xlarge is an instance type of ECS.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.g6.xlarge</p>
             */
            public Builder instanceSpec(String instanceSpec) {
                this.instanceSpec = instanceSpec;
                return this;
            }

            /**
             * <p>The public IP address. The public IP address of the cloud resource corresponding to the bill.</p>
             * 
             * <strong>example:</strong>
             * <p>203.0.113.10</p>
             */
            public Builder internetIp(String internetIp) {
                this.internetIp = internetIp;
                return this;
            }

            /**
             * <p>The private IP address. The private IP address of the cloud resource corresponding to the bill.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.0.10</p>
             */
            public Builder intranetIp(String intranetIp) {
                this.intranetIp = intranetIp;
                return this;
            }

            /**
             * <p>The split bill summary record ID. Used to identify a record in the current daily or monthly summary results.</p>
             * 
             * <strong>example:</strong>
             * <p>example-line-001</p>
             */
            public Builder lineItemId(String lineItemId) {
                this.lineItemId = lineItemId;
                return this;
            }

            /**
             * <p>The line item type. Indicates the cause of the cost. Subscription prepaid costs are incurred when paying for subscription, resource plan, or savings plan orders. Subscription postpaid costs correspond to the postpaid portion of a subscription. Subscription unsubscription costs correspond to refunds for unsubscriptions. Pay-as-you-go costs for cloud resources are incurred based on the actual usage within a billing cycle. Other types include adjustment costs, rounding costs, guaranteed minimum and capped maximum costs, and commission costs.</p>
             * 
             * <strong>example:</strong>
             * <p>Pay-as-you-go costs for cloud resources</p>
             */
            public Builder lineItemType(String lineItemType) {
                this.lineItemType = lineItemType;
                return this;
            }

            /**
             * <p>The list price. The list unit price applicable to the commodity billing item. For example, when ECS is priced by instance and by hour, this field indicates the list unit price per instance per hour.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder listPrice(String listPrice) {
                this.listPrice = listPrice;
                return this;
            }

            /**
             * <p>The price unit. The pricing unit of the list price, corresponding to the usage and duration units of the billing item.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY/Instance/Hour</p>
             */
            public Builder listPriceUnit(String listPriceUnit) {
                this.listPriceUnit = listPriceUnit;
                return this;
            }

            /**
             * <p>&lt;props=&quot;china&quot;&gt;The payable amount (tax-inclusive): The actual amount payable by the user after enjoying subscription deductions, discounts, and coupon deductions.
             * Payable amount = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).
             * &lt;props=&quot;intl&quot;&gt;The payable amount: The actual amount payable by the user after enjoying subscription deductions, discounts, and coupon deductions. Taxes are listed separately as an independent line item type, so the payable amount in a single bill line is tax-exclusive.
             * Payable amount = Gross amount (GrossAmount) - Subscription deducted gross amount (SubscriptionDeductGrossAmount) - Discount amount (DiscountAmount) - Coupon deduction amount (CouponDeductionAmount).</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder payableAmount(String payableAmount) {
                this.payableAmount = payableAmount;
                return this;
            }

            /**
             * <p>The product code. Identifies the Alibaba Cloud product that incurred the cost. Under a product, costs can also be verified by specific commodity and billing item.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder productCode(String productCode) {
                this.productCode = productCode;
                return this;
            }

            /**
             * <p>The product name. The name of the cloud product corresponding to ProductCode.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic Compute Service</p>
             */
            public Builder productName(String productName) {
                this.productName = productName;
                return this;
            }

            /**
             * <p>The purchase configuration. Describes the configuration adopted for the current billing item, such as the vCPU and memory combination corresponding to the instance type.</p>
             * 
             * <strong>example:</strong>
             * <p>4 vCPU 16 GiB</p>
             */
            public Builder purchaseConfiguration(String purchaseConfiguration) {
                this.purchaseConfiguration = purchaseConfiguration;
                return this;
            }

            /**
             * <p>The region. The region selected when placing an order for a product deployed across regions, corresponding to RegionCode.</p>
             * 
             * <strong>example:</strong>
             * <p>China (Shanghai)</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The region code. The standard code of the logical region to which the cloud resource belongs. For example, cn-beijing indicates China (Beijing), and cn-shanghai indicates China (Shanghai).</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionCode(String regionCode) {
                this.regionCode = regionCode;
                return this;
            }

            /**
             * <p>The resource group. The group specified by the customer for the cloud resource in the Resource Management console.</p>
             * 
             * <strong>example:</strong>
             * <p>Production environment</p>
             */
            public Builder resourceGroup(String resourceGroup) {
                this.resourceGroup = resourceGroup;
                return this;
            }

            /**
             * <p>The resource ID. The identifier used to uniquely identify the resource in the cloud product, allowing customers to verify costs by actual cloud resource.</p>
             * 
             * <strong>example:</strong>
             * <p>i-example001</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource name. The name set by the customer for the cloud resource, which can be used to identify the resource in the bill.</p>
             * 
             * <strong>example:</strong>
             * <p>web-prod-01</p>
             */
            public Builder resourceName(String resourceName) {
                this.resourceName = resourceName;
                return this;
            }

            /**
             * <p>The resource ownership account. The name of the account that actually uses the cloud resource instance, corresponding to ResourceOwnerAccountId.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:owner@example.com">owner@example.com</a></p>
             */
            public Builder resourceOwnerAccount(String resourceOwnerAccount) {
                this.resourceOwnerAccount = resourceOwnerAccount;
                return this;
            }

            /**
             * <p>The ID of the resource ownership account. The identity of the account that actually uses the cloud resource instance, which can be different from the ID of the account that purchased the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000000000002</p>
             */
            public Builder resourceOwnerAccountId(String resourceOwnerAccountId) {
                this.resourceOwnerAccountId = resourceOwnerAccountId;
                return this;
            }

            /**
             * <p>The account that purchased the resource. The name of the Alibaba Cloud account that purchased the cloud resource instance, corresponding to ResourcePurchaseAccountId.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:purchase@example.com">purchase@example.com</a></p>
             */
            public Builder resourcePurchaseAccount(String resourcePurchaseAccount) {
                this.resourcePurchaseAccount = resourcePurchaseAccount;
                return this;
            }

            /**
             * <p>The ID of the account that purchased the resource. Identifies the Alibaba Cloud account that purchased the cloud resource instance.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000000000001</p>
             */
            public Builder resourcePurchaseAccountId(String resourcePurchaseAccountId) {
                this.resourcePurchaseAccountId = resourcePurchaseAccountId;
                return this;
            }

            /**
             * <p>The resource tag. The key-value pair added by the customer to the cloud resource. In the example, the tag key is department and the tag value is R&amp;D.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;department&quot;:&quot;R&amp;D&quot;}</p>
             */
            public Builder resourceTag(String resourceTag) {
                this.resourceTag = resourceTag;
                return this;
            }

            /**
             * <p>The service entity. The company that provides the product or service listed in the bill. The service entity may vary for different products.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud Computing Ltd</p>
             */
            public Builder serviceEntity(String serviceEntity) {
                this.serviceEntity = serviceEntity;
                return this;
            }

            /**
             * <p>The ID of the attached resource. The identity of the specific object to which the cost is split. When bills are split by OSS bucket, this field returns the identity of the corresponding bucket. When bills are split by elastic IP address (EIP) under an Internet Shared Bandwidth, this field returns the identity of the corresponding EIP.</p>
             * 
             * <strong>example:</strong>
             * <p>example-bucket</p>
             */
            public Builder splitItemId(String splitItemId) {
                this.splitItemId = splitItemId;
                return this;
            }

            /**
             * <p>The name of the attached resource. The name of the specific object to which this cost is split. For example, when Object Storage Service (OSS) splits bills by bucket, this field returns the name of the corresponding bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>example-bucket</p>
             */
            public Builder splitItemName(String splitItemName) {
                this.splitItemName = splitItemName;
                return this;
            }

            /**
             * <p>The subscription deducted amount. The committed spend actually consumed by the savings plan to cover pay-as-you-go costs. In the example, the 5 CNY list price is offset at a 40% rate, consuming 2 CNY of the committed spend.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder subscriptionDeductAmount(String subscriptionDeductAmount) {
                this.subscriptionDeductAmount = subscriptionDeductAmount;
                return this;
            }

            /**
             * <p>The subscription deducted gross amount. The pay-as-you-go resource costs covered by the savings plan are valued at the list price. In the documentation example, 5 instances run for 1 hour each, and the list price is 1 CNY per instance per hour, resulting in a total deducted gross amount of 5 CNY.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder subscriptionDeductGrossAmount(String subscriptionDeductGrossAmount) {
                this.subscriptionDeductGrossAmount = subscriptionDeductGrossAmount;
                return this;
            }

            /**
             * <p>The usage. The actual quantity entered into the billing formula after purchasing or using a cloud product. When resource plans or free quotas are used to offset the usage, the billed usage is equal to the original usage minus the offset usage.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder usage(String usage) {
                this.usage = usage;
                return this;
            }

            /**
             * <p>The usage unit. Used to interpret the value of Usage. The specific unit varies depending on the billing item.</p>
             * 
             * <strong>example:</strong>
             * <p>Instance</p>
             */
            public Builder usageUnit(String usageUnit) {
                this.usageUnit = usageUnit;
                return this;
            }

            /**
             * <p>The zone. The specific zone within the region where the cloud resource is deployed.</p>
             * 
             * <strong>example:</strong>
             * <p>Shanghai Zone B</p>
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
