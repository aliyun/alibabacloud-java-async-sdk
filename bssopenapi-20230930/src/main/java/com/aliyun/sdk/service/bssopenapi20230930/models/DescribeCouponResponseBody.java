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
 * {@link DescribeCouponResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCouponResponseBody</p>
 */
public class DescribeCouponResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    private Integer currentPage;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeCouponResponseBody(Builder builder) {
        this.currentPage = builder.currentPage;
        this.data = builder.data;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCouponResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer currentPage; 
        private java.util.List<Data> data; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeCouponResponseBody model) {
            this.currentPage = model.currentPage;
            this.data = model.data;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The data list.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The number of items per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>C880B065-A781-4F19-B6DD-3E0E3B715C64</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeCouponResponseBody build() {
            return new DescribeCouponResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCouponResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCouponResponseBody</p>
     */
    public static class ShareUidList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Uid")
        private String uid;

        @com.aliyun.core.annotation.NameInMap("UserNick")
        private String userNick;

        private ShareUidList(Builder builder) {
            this.uid = builder.uid;
            this.userNick = builder.userNick;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ShareUidList create() {
            return builder().build();
        }

        /**
         * @return uid
         */
        public String getUid() {
            return this.uid;
        }

        /**
         * @return userNick
         */
        public String getUserNick() {
            return this.userNick;
        }

        public static final class Builder {
            private String uid; 
            private String userNick; 

            private Builder() {
            } 

            private Builder(ShareUidList model) {
                this.uid = model.uid;
                this.userNick = model.userNick;
            } 

            /**
             * <p>The Alibaba Cloud UID.</p>
             * 
             * <strong>example:</strong>
             * <p>1902671110151254</p>
             */
            public Builder uid(String uid) {
                this.uid = uid;
                return this;
            }

            /**
             * <p>The Alibaba Cloud account.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud Computing Ltd</p>
             */
            public Builder userNick(String userNick) {
                this.userNick = userNick;
                return this;
            }

            public ShareUidList build() {
                return new ShareUidList(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeCouponResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeCouponResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Amount")
        private String amount;

        @com.aliyun.core.annotation.NameInMap("CertainAmount")
        private String certainAmount;

        @com.aliyun.core.annotation.NameInMap("CouponId")
        private Long couponId;

        @com.aliyun.core.annotation.NameInMap("CouponNo")
        private String couponNo;

        @com.aliyun.core.annotation.NameInMap("CouponType")
        private String couponType;

        @com.aliyun.core.annotation.NameInMap("CouponTypeName")
        private String couponTypeName;

        @com.aliyun.core.annotation.NameInMap("Currency")
        private String currency;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("FirstBuy")
        private Boolean firstBuy;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("ItemNames")
        private java.util.List<String> itemNames;

        @com.aliyun.core.annotation.NameInMap("MoneyLimit")
        private String moneyLimit;

        @com.aliyun.core.annotation.NameInMap("OrderTimeRule")
        private String orderTimeRule;

        @com.aliyun.core.annotation.NameInMap("RemainAmount")
        private String remainAmount;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("ShareUidList")
        private java.util.List<ShareUidList> shareUidList;

        @com.aliyun.core.annotation.NameInMap("ShowSetDeductTagButton")
        private Boolean showSetDeductTagButton;

        @com.aliyun.core.annotation.NameInMap("Site")
        private String site;

        @com.aliyun.core.annotation.NameInMap("SiteName")
        private String siteName;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SuitAccount")
        private String suitAccount;

        @com.aliyun.core.annotation.NameInMap("SuitItemType")
        private String suitItemType;

        @com.aliyun.core.annotation.NameInMap("UniversalType")
        private String universalType;

        @com.aliyun.core.annotation.NameInMap("YhOrderTypes")
        private java.util.List<String> yhOrderTypes;

        private Data(Builder builder) {
            this.amount = builder.amount;
            this.certainAmount = builder.certainAmount;
            this.couponId = builder.couponId;
            this.couponNo = builder.couponNo;
            this.couponType = builder.couponType;
            this.couponTypeName = builder.couponTypeName;
            this.currency = builder.currency;
            this.endTime = builder.endTime;
            this.firstBuy = builder.firstBuy;
            this.gmtCreate = builder.gmtCreate;
            this.itemNames = builder.itemNames;
            this.moneyLimit = builder.moneyLimit;
            this.orderTimeRule = builder.orderTimeRule;
            this.remainAmount = builder.remainAmount;
            this.remark = builder.remark;
            this.shareUidList = builder.shareUidList;
            this.showSetDeductTagButton = builder.showSetDeductTagButton;
            this.site = builder.site;
            this.siteName = builder.siteName;
            this.startTime = builder.startTime;
            this.status = builder.status;
            this.suitAccount = builder.suitAccount;
            this.suitItemType = builder.suitItemType;
            this.universalType = builder.universalType;
            this.yhOrderTypes = builder.yhOrderTypes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return amount
         */
        public String getAmount() {
            return this.amount;
        }

        /**
         * @return certainAmount
         */
        public String getCertainAmount() {
            return this.certainAmount;
        }

        /**
         * @return couponId
         */
        public Long getCouponId() {
            return this.couponId;
        }

        /**
         * @return couponNo
         */
        public String getCouponNo() {
            return this.couponNo;
        }

        /**
         * @return couponType
         */
        public String getCouponType() {
            return this.couponType;
        }

        /**
         * @return couponTypeName
         */
        public String getCouponTypeName() {
            return this.couponTypeName;
        }

        /**
         * @return currency
         */
        public String getCurrency() {
            return this.currency;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return firstBuy
         */
        public Boolean getFirstBuy() {
            return this.firstBuy;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return itemNames
         */
        public java.util.List<String> getItemNames() {
            return this.itemNames;
        }

        /**
         * @return moneyLimit
         */
        public String getMoneyLimit() {
            return this.moneyLimit;
        }

        /**
         * @return orderTimeRule
         */
        public String getOrderTimeRule() {
            return this.orderTimeRule;
        }

        /**
         * @return remainAmount
         */
        public String getRemainAmount() {
            return this.remainAmount;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return shareUidList
         */
        public java.util.List<ShareUidList> getShareUidList() {
            return this.shareUidList;
        }

        /**
         * @return showSetDeductTagButton
         */
        public Boolean getShowSetDeductTagButton() {
            return this.showSetDeductTagButton;
        }

        /**
         * @return site
         */
        public String getSite() {
            return this.site;
        }

        /**
         * @return siteName
         */
        public String getSiteName() {
            return this.siteName;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return suitAccount
         */
        public String getSuitAccount() {
            return this.suitAccount;
        }

        /**
         * @return suitItemType
         */
        public String getSuitItemType() {
            return this.suitItemType;
        }

        /**
         * @return universalType
         */
        public String getUniversalType() {
            return this.universalType;
        }

        /**
         * @return yhOrderTypes
         */
        public java.util.List<String> getYhOrderTypes() {
            return this.yhOrderTypes;
        }

        public static final class Builder {
            private String amount; 
            private String certainAmount; 
            private Long couponId; 
            private String couponNo; 
            private String couponType; 
            private String couponTypeName; 
            private String currency; 
            private String endTime; 
            private Boolean firstBuy; 
            private String gmtCreate; 
            private java.util.List<String> itemNames; 
            private String moneyLimit; 
            private String orderTimeRule; 
            private String remainAmount; 
            private String remark; 
            private java.util.List<ShareUidList> shareUidList; 
            private Boolean showSetDeductTagButton; 
            private String site; 
            private String siteName; 
            private String startTime; 
            private String status; 
            private String suitAccount; 
            private String suitItemType; 
            private String universalType; 
            private java.util.List<String> yhOrderTypes; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.amount = model.amount;
                this.certainAmount = model.certainAmount;
                this.couponId = model.couponId;
                this.couponNo = model.couponNo;
                this.couponType = model.couponType;
                this.couponTypeName = model.couponTypeName;
                this.currency = model.currency;
                this.endTime = model.endTime;
                this.firstBuy = model.firstBuy;
                this.gmtCreate = model.gmtCreate;
                this.itemNames = model.itemNames;
                this.moneyLimit = model.moneyLimit;
                this.orderTimeRule = model.orderTimeRule;
                this.remainAmount = model.remainAmount;
                this.remark = model.remark;
                this.shareUidList = model.shareUidList;
                this.showSetDeductTagButton = model.showSetDeductTagButton;
                this.site = model.site;
                this.siteName = model.siteName;
                this.startTime = model.startTime;
                this.status = model.status;
                this.suitAccount = model.suitAccount;
                this.suitItemType = model.suitItemType;
                this.universalType = model.universalType;
                this.yhOrderTypes = model.yhOrderTypes;
            } 

            /**
             * <p>The face value.</p>
             * 
             * <strong>example:</strong>
             * <p>9929.750000</p>
             */
            public Builder amount(String amount) {
                this.amount = amount;
                return this;
            }

            /**
             * <p>CertainAmount</p>
             * 
             * <strong>example:</strong>
             * <p>100.00</p>
             */
            public Builder certainAmount(String certainAmount) {
                this.certainAmount = certainAmount;
                return this;
            }

            /**
             * <p>The coupon ID.</p>
             * 
             * <strong>example:</strong>
             * <p>59243658</p>
             */
            public Builder couponId(Long couponId) {
                this.couponId = couponId;
                return this;
            }

            /**
             * <p>The coupon code.</p>
             * 
             * <strong>example:</strong>
             * <p>731074910070</p>
             */
            public Builder couponNo(String couponNo) {
                this.couponNo = couponNo;
                return this;
            }

            /**
             * <p>The coupon type.</p>
             * 
             * <strong>example:</strong>
             * <p>CERTAIN</p>
             */
            public Builder couponType(String couponType) {
                this.couponType = couponType;
                return this;
            }

            /**
             * <p>The coupon type name.</p>
             * 
             * <strong>example:</strong>
             * <p>Threshold discount coupon</p>
             */
            public Builder couponTypeName(String couponTypeName) {
                this.couponTypeName = couponTypeName;
                return this;
            }

            /**
             * <p>The currency.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder currency(String currency) {
                this.currency = currency;
                return this;
            }

            /**
             * <p>The end time in ISO 8601 format. The time zone is UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-03-06T15:12Z</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>Indicates whether a first-purchase limit applies.</p>
             */
            public Builder firstBuy(Boolean firstBuy) {
                this.firstBuy = firstBuy;
                return this;
            }

            /**
             * <p>The time when the coupon was issued.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-03-02T15:12Z</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The list of product codes.</p>
             */
            public Builder itemNames(java.util.List<String> itemNames) {
                this.itemNames = itemNames;
                return this;
            }

            /**
             * <p>The amount limit.</p>
             * 
             * <strong>example:</strong>
             * <p>No order amount limit</p>
             */
            public Builder moneyLimit(String moneyLimit) {
                this.moneyLimit = moneyLimit;
                return this;
            }

            /**
             * <p>The order duration limit rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Subscription rule: The coupon can be used only for orders with a duration greater than 3,600 seconds</p>
             */
            public Builder orderTimeRule(String orderTimeRule) {
                this.orderTimeRule = orderTimeRule;
                return this;
            }

            /**
             * <p>The remaining amount.</p>
             * 
             * <strong>example:</strong>
             * <p>100.00</p>
             */
            public Builder remainAmount(String remainAmount) {
                this.remainAmount = remainAmount;
                return this;
            }

            /**
             * <p>The remark.</p>
             * 
             * <strong>example:</strong>
             * <p>New purchase on the 28th</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The list of shared accounts.</p>
             */
            public Builder shareUidList(java.util.List<ShareUidList> shareUidList) {
                this.shareUidList = shareUidList;
                return this;
            }

            /**
             * <p>Indicates whether the tag deduction button is displayed.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder showSetDeductTagButton(Boolean showSetDeductTagButton) {
                this.showSetDeductTagButton = showSetDeductTagButton;
                return this;
            }

            /**
             * <p>The site.</p>
             * 
             * <strong>example:</strong>
             * <p>CHINA</p>
             */
            public Builder site(String site) {
                this.site = site;
                return this;
            }

            /**
             * <p>The site name.</p>
             * 
             * <strong>example:</strong>
             * <p>Official website direct sales</p>
             */
            public Builder siteName(String siteName) {
                this.siteName = siteName;
                return this;
            }

            /**
             * <p>The start time in ISO 8601 format. The time zone is UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-03-02T15:12Z</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The status.</p>
             * 
             * <strong>example:</strong>
             * <p>Available</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The applicable account.</p>
             * 
             * <strong>example:</strong>
             * <p>1902671110151254</p>
             */
            public Builder suitAccount(String suitAccount) {
                this.suitAccount = suitAccount;
                return this;
            }

            /**
             * <p>The applicable product type. Valid values: all: Applicable to all products. white: Applicable to specified products. black: Not applicable to specified products.</p>
             * 
             * <strong>example:</strong>
             * <p>all</p>
             */
            public Builder suitItemType(String suitItemType) {
                this.suitItemType = suitItemType;
                return this;
            }

            /**
             * <p>The application scope of the coupon.</p>
             * 
             * <strong>example:</strong>
             * <p>UNIVERSAL</p>
             */
            public Builder universalType(String universalType) {
                this.universalType = universalType;
                return this;
            }

            /**
             * <p>The list of applicable order types for the coupon.</p>
             */
            public Builder yhOrderTypes(java.util.List<String> yhOrderTypes) {
                this.yhOrderTypes = yhOrderTypes;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
