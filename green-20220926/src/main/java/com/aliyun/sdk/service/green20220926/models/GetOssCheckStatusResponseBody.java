// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220926.models;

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
 * {@link GetOssCheckStatusResponseBody} extends {@link TeaModel}
 *
 * <p>GetOssCheckStatusResponseBody</p>
 */
public class GetOssCheckStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Bid")
    private String bid;

    @com.aliyun.core.annotation.NameInMap("Buy")
    private Boolean buy;

    @com.aliyun.core.annotation.NameInMap("CommodityCode")
    private String commodityCode;

    @com.aliyun.core.annotation.NameInMap("Indebt")
    private Boolean indebt;

    @com.aliyun.core.annotation.NameInMap("RamStatus")
    private String ramStatus;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SlsStatus")
    private String slsStatus;

    private GetOssCheckStatusResponseBody(Builder builder) {
        this.bid = builder.bid;
        this.buy = builder.buy;
        this.commodityCode = builder.commodityCode;
        this.indebt = builder.indebt;
        this.ramStatus = builder.ramStatus;
        this.requestId = builder.requestId;
        this.slsStatus = builder.slsStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetOssCheckStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bid
     */
    public String getBid() {
        return this.bid;
    }

    /**
     * @return buy
     */
    public Boolean getBuy() {
        return this.buy;
    }

    /**
     * @return commodityCode
     */
    public String getCommodityCode() {
        return this.commodityCode;
    }

    /**
     * @return indebt
     */
    public Boolean getIndebt() {
        return this.indebt;
    }

    /**
     * @return ramStatus
     */
    public String getRamStatus() {
        return this.ramStatus;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return slsStatus
     */
    public String getSlsStatus() {
        return this.slsStatus;
    }

    public static final class Builder {
        private String bid; 
        private Boolean buy; 
        private String commodityCode; 
        private Boolean indebt; 
        private String ramStatus; 
        private String requestId; 
        private String slsStatus; 

        private Builder() {
        } 

        private Builder(GetOssCheckStatusResponseBody model) {
            this.bid = model.bid;
            this.buy = model.buy;
            this.commodityCode = model.commodityCode;
            this.indebt = model.indebt;
            this.ramStatus = model.ramStatus;
            this.requestId = model.requestId;
            this.slsStatus = model.slsStatus;
        } 

        /**
         * <p>The Alibaba Cloud account ID (Bid).</p>
         * 
         * <strong>example:</strong>
         * <p>26842</p>
         */
        public Builder bid(String bid) {
            this.bid = bid;
            return this;
        }

        /**
         * <p>Indicates whether the commodity is activated on Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder buy(Boolean buy) {
            this.buy = buy;
            return this;
        }

        /**
         * <p>The commodity code.</p>
         * 
         * <strong>example:</strong>
         * <p>lvwang_cip_public_cn</p>
         */
        public Builder commodityCode(String commodityCode) {
            this.commodityCode = commodityCode;
            return this;
        }

        /**
         * <p>Indicates whether the account has overdue payments.</p>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder indebt(Boolean indebt) {
            this.indebt = indebt;
            return this;
        }

        /**
         * <p>Indicates whether RAM authorization is granted.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder ramStatus(String ramStatus) {
            this.ramStatus = ramStatus;
            return this;
        }

        /**
         * <p>The ID assigned by the backend to uniquely identify a request. This ID can be used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the log analysis feature is authorized.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder slsStatus(String slsStatus) {
            this.slsStatus = slsStatus;
            return this;
        }

        public GetOssCheckStatusResponseBody build() {
            return new GetOssCheckStatusResponseBody(this);
        } 

    } 

}
