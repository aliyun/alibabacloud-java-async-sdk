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
 * {@link DescribeNeedUpgradeDomainLimitResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNeedUpgradeDomainLimitResponseBody</p>
 */
public class DescribeNeedUpgradeDomainLimitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("NeedUpgrade")
    private Boolean needUpgrade;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeNeedUpgradeDomainLimitResponseBody(Builder builder) {
        this.needUpgrade = builder.needUpgrade;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNeedUpgradeDomainLimitResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return needUpgrade
     */
    public Boolean getNeedUpgrade() {
        return this.needUpgrade;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean needUpgrade; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeNeedUpgradeDomainLimitResponseBody model) {
            this.needUpgrade = model.needUpgrade;
            this.requestId = model.requestId;
        } 

        /**
         * NeedUpgrade.
         */
        public Builder needUpgrade(Boolean needUpgrade) {
            this.needUpgrade = needUpgrade;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeNeedUpgradeDomainLimitResponseBody build() {
            return new DescribeNeedUpgradeDomainLimitResponseBody(this);
        } 

    } 

}
