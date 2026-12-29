// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link BuyLxCommodityRequest} extends {@link RequestModel}
 *
 * <p>BuyLxCommodityRequest</p>
 */
public class BuyLxCommodityRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BuyLxCommodityRequest")
    private BuyLxCommodityRequestBuyLxCommodityRequest buyLxCommodityRequest;

    private BuyLxCommodityRequest(Builder builder) {
        super(builder);
        this.buyLxCommodityRequest = builder.buyLxCommodityRequest;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BuyLxCommodityRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return buyLxCommodityRequest
     */
    public BuyLxCommodityRequestBuyLxCommodityRequest getBuyLxCommodityRequest() {
        return this.buyLxCommodityRequest;
    }

    public static final class Builder extends Request.Builder<BuyLxCommodityRequest, Builder> {
        private BuyLxCommodityRequestBuyLxCommodityRequest buyLxCommodityRequest; 

        private Builder() {
            super();
        } 

        private Builder(BuyLxCommodityRequest request) {
            super(request);
            this.buyLxCommodityRequest = request.buyLxCommodityRequest;
        } 

        /**
         * <p>The request parameters for purchasing Lingxiao resources.</p>
         */
        public Builder buyLxCommodityRequest(BuyLxCommodityRequestBuyLxCommodityRequest buyLxCommodityRequest) {
            this.putBodyParameter("BuyLxCommodityRequest", buyLxCommodityRequest);
            this.buyLxCommodityRequest = buyLxCommodityRequest;
            return this;
        }

        @Override
        public BuyLxCommodityRequest build() {
            return new BuyLxCommodityRequest(this);
        } 

    } 

    /**
     * 
     * {@link BuyLxCommodityRequest} extends {@link TeaModel}
     *
     * <p>BuyLxCommodityRequest</p>
     */
    public static class BuyLxCommodityRequestBuyLxCommodityRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CommodityName")
        private String commodityName;

        @com.aliyun.core.annotation.NameInMap("CommodityNum")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer commodityNum;

        @com.aliyun.core.annotation.NameInMap("CommoditySpec")
        private String commoditySpec;

        @com.aliyun.core.annotation.NameInMap("CommodityType")
        private String commodityType;

        @com.aliyun.core.annotation.NameInMap("Duration")
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("PricingCycle")
        private String pricingCycle;

        private BuyLxCommodityRequestBuyLxCommodityRequest(Builder builder) {
            this.commodityName = builder.commodityName;
            this.commodityNum = builder.commodityNum;
            this.commoditySpec = builder.commoditySpec;
            this.commodityType = builder.commodityType;
            this.duration = builder.duration;
            this.pricingCycle = builder.pricingCycle;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BuyLxCommodityRequestBuyLxCommodityRequest create() {
            return builder().build();
        }

        /**
         * @return commodityName
         */
        public String getCommodityName() {
            return this.commodityName;
        }

        /**
         * @return commodityNum
         */
        public Integer getCommodityNum() {
            return this.commodityNum;
        }

        /**
         * @return commoditySpec
         */
        public String getCommoditySpec() {
            return this.commoditySpec;
        }

        /**
         * @return commodityType
         */
        public String getCommodityType() {
            return this.commodityType;
        }

        /**
         * @return duration
         */
        public Integer getDuration() {
            return this.duration;
        }

        /**
         * @return pricingCycle
         */
        public String getPricingCycle() {
            return this.pricingCycle;
        }

        public static final class Builder {
            private String commodityName; 
            private Integer commodityNum; 
            private String commoditySpec; 
            private String commodityType; 
            private Integer duration; 
            private String pricingCycle; 

            private Builder() {
            } 

            private Builder(BuyLxCommodityRequestBuyLxCommodityRequest model) {
                this.commodityName = model.commodityName;
                this.commodityNum = model.commodityNum;
                this.commoditySpec = model.commoditySpec;
                this.commodityType = model.commodityType;
                this.duration = model.duration;
                this.pricingCycle = model.pricingCycle;
            } 

            /**
             * <p>The commodity name.</p>
             * 
             * <strong>example:</strong>
             * <p>RESOURCE_UDR</p>
             */
            public Builder commodityName(String commodityName) {
                this.commodityName = commodityName;
                return this;
            }

            /**
             * <p>The purchase quantity.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder commodityNum(Integer commodityNum) {
                this.commodityNum = commodityNum;
                return this;
            }

            /**
             * <p>The commodity specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder commoditySpec(String commoditySpec) {
                this.commoditySpec = commoditySpec;
                return this;
            }

            /**
             * <p>The commodity type.</p>
             * 
             * <strong>example:</strong>
             * <p>sc_flinkserverlessudr_dp_cn_20230331141844_0883</p>
             */
            public Builder commodityType(String commodityType) {
                this.commodityType = commodityType;
                return this;
            }

            /**
             * <p>The number of cycles.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The billing cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>Month</p>
             */
            public Builder pricingCycle(String pricingCycle) {
                this.pricingCycle = pricingCycle;
                return this;
            }

            public BuyLxCommodityRequestBuyLxCommodityRequest build() {
                return new BuyLxCommodityRequestBuyLxCommodityRequest(this);
            } 

        } 

    }
}
