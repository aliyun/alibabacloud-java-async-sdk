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
 * {@link DescribeCouponRequest} extends {@link RequestModel}
 *
 * <p>DescribeCouponRequest</p>
 */
public class DescribeCouponRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CouponId")
    private Long couponId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CouponNo")
    private String couponNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CouponTemplateIdList")
    private java.util.List<Long> couponTemplateIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CouponType")
    private String couponType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EcIdAccountIds")
    private java.util.List<EcIdAccountIds> ecIdAccountIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EffectiveEndTime")
    private Long effectiveEndTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EffectiveStartTime")
    private Long effectiveStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpireEndDate")
    private Long expireEndDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpireStartDate")
    private Long expireStartDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeShare")
    private Boolean includeShare;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Nbid")
    private String nbid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductCode")
    private String productCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private DescribeCouponRequest(Builder builder) {
        super(builder);
        this.couponId = builder.couponId;
        this.couponNo = builder.couponNo;
        this.couponTemplateIdList = builder.couponTemplateIdList;
        this.couponType = builder.couponType;
        this.currentPage = builder.currentPage;
        this.ecIdAccountIds = builder.ecIdAccountIds;
        this.effectiveEndTime = builder.effectiveEndTime;
        this.effectiveStartTime = builder.effectiveStartTime;
        this.expireEndDate = builder.expireEndDate;
        this.expireStartDate = builder.expireStartDate;
        this.includeShare = builder.includeShare;
        this.maxResults = builder.maxResults;
        this.nbid = builder.nbid;
        this.nextToken = builder.nextToken;
        this.pageSize = builder.pageSize;
        this.productCode = builder.productCode;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCouponRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return couponTemplateIdList
     */
    public java.util.List<Long> getCouponTemplateIdList() {
        return this.couponTemplateIdList;
    }

    /**
     * @return couponType
     */
    public String getCouponType() {
        return this.couponType;
    }

    /**
     * @return currentPage
     */
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return ecIdAccountIds
     */
    public java.util.List<EcIdAccountIds> getEcIdAccountIds() {
        return this.ecIdAccountIds;
    }

    /**
     * @return effectiveEndTime
     */
    public Long getEffectiveEndTime() {
        return this.effectiveEndTime;
    }

    /**
     * @return effectiveStartTime
     */
    public Long getEffectiveStartTime() {
        return this.effectiveStartTime;
    }

    /**
     * @return expireEndDate
     */
    public Long getExpireEndDate() {
        return this.expireEndDate;
    }

    /**
     * @return expireStartDate
     */
    public Long getExpireStartDate() {
        return this.expireStartDate;
    }

    /**
     * @return includeShare
     */
    public Boolean getIncludeShare() {
        return this.includeShare;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nbid
     */
    public String getNbid() {
        return this.nbid;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return productCode
     */
    public String getProductCode() {
        return this.productCode;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<DescribeCouponRequest, Builder> {
        private Long couponId; 
        private String couponNo; 
        private java.util.List<Long> couponTemplateIdList; 
        private String couponType; 
        private Integer currentPage; 
        private java.util.List<EcIdAccountIds> ecIdAccountIds; 
        private Long effectiveEndTime; 
        private Long effectiveStartTime; 
        private Long expireEndDate; 
        private Long expireStartDate; 
        private Boolean includeShare; 
        private Integer maxResults; 
        private String nbid; 
        private String nextToken; 
        private Integer pageSize; 
        private String productCode; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(DescribeCouponRequest request) {
            super(request);
            this.couponId = request.couponId;
            this.couponNo = request.couponNo;
            this.couponTemplateIdList = request.couponTemplateIdList;
            this.couponType = request.couponType;
            this.currentPage = request.currentPage;
            this.ecIdAccountIds = request.ecIdAccountIds;
            this.effectiveEndTime = request.effectiveEndTime;
            this.effectiveStartTime = request.effectiveStartTime;
            this.expireEndDate = request.expireEndDate;
            this.expireStartDate = request.expireStartDate;
            this.includeShare = request.includeShare;
            this.maxResults = request.maxResults;
            this.nbid = request.nbid;
            this.nextToken = request.nextToken;
            this.pageSize = request.pageSize;
            this.productCode = request.productCode;
            this.status = request.status;
        } 

        /**
         * <p>The coupon ID.</p>
         * 
         * <strong>example:</strong>
         * <p>351430260343</p>
         */
        public Builder couponId(Long couponId) {
            this.putQueryParameter("CouponId", couponId);
            this.couponId = couponId;
            return this;
        }

        /**
         * <p>The coupon code.</p>
         * 
         * <strong>example:</strong>
         * <p>554863270150</p>
         */
        public Builder couponNo(String couponNo) {
            this.putQueryParameter("CouponNo", couponNo);
            this.couponNo = couponNo;
            return this;
        }

        /**
         * <p>The list of coupon template IDs.</p>
         */
        public Builder couponTemplateIdList(java.util.List<Long> couponTemplateIdList) {
            String couponTemplateIdListShrink = shrink(couponTemplateIdList, "CouponTemplateIdList", "json");
            this.putQueryParameter("CouponTemplateIdList", couponTemplateIdListShrink);
            this.couponTemplateIdList = couponTemplateIdList;
            return this;
        }

        /**
         * <p>The coupon type.</p>
         * 
         * <strong>example:</strong>
         * <p>CERTAIN</p>
         */
        public Builder couponType(String couponType) {
            this.putQueryParameter("CouponType", couponType);
            this.couponType = couponType;
            return this;
        }

        /**
         * <p>The current page number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Integer currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The list of enterprises and accounts. If this parameter is left empty, the coupons of the current account are queried.</p>
         */
        public Builder ecIdAccountIds(java.util.List<EcIdAccountIds> ecIdAccountIds) {
            String ecIdAccountIdsShrink = shrink(ecIdAccountIds, "EcIdAccountIds", "json");
            this.putQueryParameter("EcIdAccountIds", ecIdAccountIdsShrink);
            this.ecIdAccountIds = ecIdAccountIds;
            return this;
        }

        /**
         * <p>The effective end time, specified as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1708423156000</p>
         */
        public Builder effectiveEndTime(Long effectiveEndTime) {
            this.putQueryParameter("EffectiveEndTime", effectiveEndTime);
            this.effectiveEndTime = effectiveEndTime;
            return this;
        }

        /**
         * <p>The effective start time, specified as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1684750028000</p>
         */
        public Builder effectiveStartTime(Long effectiveStartTime) {
            this.putQueryParameter("EffectiveStartTime", effectiveStartTime);
            this.effectiveStartTime = effectiveStartTime;
            return this;
        }

        /**
         * <p>The expiration end time, specified as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1708423156000</p>
         */
        public Builder expireEndDate(Long expireEndDate) {
            this.putQueryParameter("ExpireEndDate", expireEndDate);
            this.expireEndDate = expireEndDate;
            return this;
        }

        /**
         * <p>The expiration start time, specified as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1684750028000</p>
         */
        public Builder expireStartDate(Long expireStartDate) {
            this.putQueryParameter("ExpireStartDate", expireStartDate);
            this.expireStartDate = expireStartDate;
            return this;
        }

        /**
         * <p>Specifies whether to include shared coupons.</p>
         */
        public Builder includeShare(Boolean includeShare) {
            this.putQueryParameter("IncludeShare", includeShare);
            this.includeShare = includeShare;
            return this;
        }

        /**
         * <p>The maximum number of entries to return for a single query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The level-1 site information.</p>
         * 
         * <strong>example:</strong>
         * <p>2684201000001</p>
         */
        public Builder nbid(String nbid) {
            this.putQueryParameter("Nbid", nbid);
            this.nbid = nbid;
            return this;
        }

        /**
         * <p>The token used to start the next query. If this parameter is left empty, no more pages exist.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The number of items per page.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The product code.</p>
         * 
         * <strong>example:</strong>
         * <p>sfm</p>
         */
        public Builder productCode(String productCode) {
            this.putQueryParameter("ProductCode", productCode);
            this.productCode = productCode;
            return this;
        }

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public DescribeCouponRequest build() {
            return new DescribeCouponRequest(this);
        } 

    } 

    /**
     * 
     * {@link DescribeCouponRequest} extends {@link TeaModel}
     *
     * <p>DescribeCouponRequest</p>
     */
    public static class EcIdAccountIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountIds")
        private java.util.List<Long> accountIds;

        @com.aliyun.core.annotation.NameInMap("EcId")
        private String ecId;

        private EcIdAccountIds(Builder builder) {
            this.accountIds = builder.accountIds;
            this.ecId = builder.ecId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EcIdAccountIds create() {
            return builder().build();
        }

        /**
         * @return accountIds
         */
        public java.util.List<Long> getAccountIds() {
            return this.accountIds;
        }

        /**
         * @return ecId
         */
        public String getEcId() {
            return this.ecId;
        }

        public static final class Builder {
            private java.util.List<Long> accountIds; 
            private String ecId; 

            private Builder() {
            } 

            private Builder(EcIdAccountIds model) {
                this.accountIds = model.accountIds;
                this.ecId = model.ecId;
            } 

            /**
             * <p>The list of accessed accounts. If this parameter is left empty, all accounts under the current entity ID are selected.</p>
             */
            public Builder accountIds(java.util.List<Long> accountIds) {
                this.accountIds = accountIds;
                return this;
            }

            /**
             * <p>The enterprise entity ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1501603440974415</p>
             */
            public Builder ecId(String ecId) {
                this.ecId = ecId;
                return this;
            }

            public EcIdAccountIds build() {
                return new EcIdAccountIds(this);
            } 

        } 

    }
}
