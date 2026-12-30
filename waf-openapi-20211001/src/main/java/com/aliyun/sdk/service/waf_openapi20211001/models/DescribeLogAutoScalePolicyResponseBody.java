// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20211001.models;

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
 * {@link DescribeLogAutoScalePolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeLogAutoScalePolicyResponseBody</p>
 */
public class DescribeLogAutoScalePolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ExpandEnabled")
    private Boolean expandEnabled;

    @com.aliyun.core.annotation.NameInMap("ExpandMaxCapacityTB")
    private Double expandMaxCapacityTB;

    @com.aliyun.core.annotation.NameInMap("ExpandStepTB")
    private Double expandStepTB;

    @com.aliyun.core.annotation.NameInMap("ExpandThresholdPercent")
    private Integer expandThresholdPercent;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeLogAutoScalePolicyResponseBody(Builder builder) {
        this.expandEnabled = builder.expandEnabled;
        this.expandMaxCapacityTB = builder.expandMaxCapacityTB;
        this.expandStepTB = builder.expandStepTB;
        this.expandThresholdPercent = builder.expandThresholdPercent;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeLogAutoScalePolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expandEnabled
     */
    public Boolean getExpandEnabled() {
        return this.expandEnabled;
    }

    /**
     * @return expandMaxCapacityTB
     */
    public Double getExpandMaxCapacityTB() {
        return this.expandMaxCapacityTB;
    }

    /**
     * @return expandStepTB
     */
    public Double getExpandStepTB() {
        return this.expandStepTB;
    }

    /**
     * @return expandThresholdPercent
     */
    public Integer getExpandThresholdPercent() {
        return this.expandThresholdPercent;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean expandEnabled; 
        private Double expandMaxCapacityTB; 
        private Double expandStepTB; 
        private Integer expandThresholdPercent; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeLogAutoScalePolicyResponseBody model) {
            this.expandEnabled = model.expandEnabled;
            this.expandMaxCapacityTB = model.expandMaxCapacityTB;
            this.expandStepTB = model.expandStepTB;
            this.expandThresholdPercent = model.expandThresholdPercent;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether automatic capacity expansion for logs is enabled. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: enabled.</p>
         * </li>
         * <li><p><strong>false</strong>: disabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder expandEnabled(Boolean expandEnabled) {
            this.expandEnabled = expandEnabled;
            return this;
        }

        /**
         * <p>The maximum capacity for automatic log expansion. Unit: TB.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder expandMaxCapacityTB(Double expandMaxCapacityTB) {
            this.expandMaxCapacityTB = expandMaxCapacityTB;
            return this;
        }

        /**
         * <p>The log capacity increment for each expansion. Unit: TB.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        public Builder expandStepTB(Double expandStepTB) {
            this.expandStepTB = expandStepTB;
            return this;
        }

        /**
         * <p>The log usage threshold that triggers capacity expansion. Unit: percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        public Builder expandThresholdPercent(Integer expandThresholdPercent) {
            this.expandThresholdPercent = expandThresholdPercent;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0C4ADFD4-5B7D-591D-A607-A45C*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeLogAutoScalePolicyResponseBody build() {
            return new DescribeLogAutoScalePolicyResponseBody(this);
        } 

    } 

}
