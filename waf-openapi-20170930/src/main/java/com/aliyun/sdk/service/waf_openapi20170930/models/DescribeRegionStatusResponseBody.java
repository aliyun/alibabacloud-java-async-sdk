// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930.models;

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
 * {@link DescribeRegionStatusResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRegionStatusResponseBody</p>
 */
public class DescribeRegionStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InDebt")
    private Integer inDebt;

    @com.aliyun.core.annotation.NameInMap("PayType")
    private Integer payType;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeRegionStatusResponseBody(Builder builder) {
        this.inDebt = builder.inDebt;
        this.payType = builder.payType;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRegionStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inDebt
     */
    public Integer getInDebt() {
        return this.inDebt;
    }

    /**
     * @return payType
     */
    public Integer getPayType() {
        return this.payType;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Integer inDebt; 
        private Integer payType; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeRegionStatusResponseBody model) {
            this.inDebt = model.inDebt;
            this.payType = model.payType;
            this.requestId = model.requestId;
        } 

        /**
         * InDebt.
         */
        public Builder inDebt(Integer inDebt) {
            this.inDebt = inDebt;
            return this;
        }

        /**
         * PayType.
         */
        public Builder payType(Integer payType) {
            this.payType = payType;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeRegionStatusResponseBody build() {
            return new DescribeRegionStatusResponseBody(this);
        } 

    } 

}
