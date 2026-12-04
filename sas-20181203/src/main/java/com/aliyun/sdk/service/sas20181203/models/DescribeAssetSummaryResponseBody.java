// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeAssetSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAssetSummaryResponseBody</p>
 */
public class DescribeAssetSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AssetsSummary")
    private AssetsSummary assetsSummary;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeAssetSummaryResponseBody(Builder builder) {
        this.assetsSummary = builder.assetsSummary;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAssetSummaryResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetsSummary
     */
    public AssetsSummary getAssetsSummary() {
        return this.assetsSummary;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AssetsSummary assetsSummary; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeAssetSummaryResponseBody model) {
            this.assetsSummary = model.assetsSummary;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The asset statistics information.</p>
         */
        public Builder assetsSummary(AssetsSummary assetsSummary) {
            this.assetsSummary = assetsSummary;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0FA7F1F4-488D-52CA-9BFC-3E47793B49D1</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeAssetSummaryResponseBody build() {
            return new DescribeAssetSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAssetSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAssetSummaryResponseBody</p>
     */
    public static class AssetsSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TotalAssetAllRegion")
        private Integer totalAssetAllRegion;

        @com.aliyun.core.annotation.NameInMap("TotalCoreAllRegion")
        private Integer totalCoreAllRegion;

        @com.aliyun.core.annotation.NameInMap("TotalCoreNum")
        private Integer totalCoreNum;

        private AssetsSummary(Builder builder) {
            this.totalAssetAllRegion = builder.totalAssetAllRegion;
            this.totalCoreAllRegion = builder.totalCoreAllRegion;
            this.totalCoreNum = builder.totalCoreNum;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AssetsSummary create() {
            return builder().build();
        }

        /**
         * @return totalAssetAllRegion
         */
        public Integer getTotalAssetAllRegion() {
            return this.totalAssetAllRegion;
        }

        /**
         * @return totalCoreAllRegion
         */
        public Integer getTotalCoreAllRegion() {
            return this.totalCoreAllRegion;
        }

        /**
         * @return totalCoreNum
         */
        public Integer getTotalCoreNum() {
            return this.totalCoreNum;
        }

        public static final class Builder {
            private Integer totalAssetAllRegion; 
            private Integer totalCoreAllRegion; 
            private Integer totalCoreNum; 

            private Builder() {
            } 

            private Builder(AssetsSummary model) {
                this.totalAssetAllRegion = model.totalAssetAllRegion;
                this.totalCoreAllRegion = model.totalCoreAllRegion;
                this.totalCoreNum = model.totalCoreNum;
            } 

            /**
             * <p>The total number of assets in all regions.
             * Security Center uses independent service centers in the Chinese mainland and outside the Chinese mainland. You can determine the service region you are accessing based on the endpoint. For details about the regions included in different service regions, see <a href="https://help.aliyun.com/document_detail/42302.html">What is Security Center</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>2064</p>
             */
            public Builder totalAssetAllRegion(Integer totalAssetAllRegion) {
                this.totalAssetAllRegion = totalAssetAllRegion;
                return this;
            }

            /**
             * <p>The total number of cores for assets in all regions.
             * Security Center uses independent service centers in the Chinese mainland and outside the Chinese mainland. You can determine the service region you are accessing based on the endpoint. For details about the regions included in different service regions, see <a href="https://help.aliyun.com/document_detail/42302.html">What is Security Center</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>3200</p>
             */
            public Builder totalCoreAllRegion(Integer totalCoreAllRegion) {
                this.totalCoreAllRegion = totalCoreAllRegion;
                return this;
            }

            /**
             * <p>The total number of cores for assets in the current region.</p>
             * <p>Security Center uses independent service centers in the Chinese mainland and outside the Chinese mainland. You can determine the service region you are accessing based on the endpoint. For details about the regions included in different service regions, see <a href="https://help.aliyun.com/document_detail/42302.html">What is Security Center</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>1022</p>
             */
            public Builder totalCoreNum(Integer totalCoreNum) {
                this.totalCoreNum = totalCoreNum;
                return this;
            }

            public AssetsSummary build() {
                return new AssetsSummary(this);
            } 

        } 

    }
}
