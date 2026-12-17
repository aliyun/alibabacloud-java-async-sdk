// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20180501.models;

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
 * {@link ConversionDataRequest} extends {@link RequestModel}
 *
 * <p>ConversionDataRequest</p>
 */
public class ConversionDataRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ConversionRate")
    @com.aliyun.core.annotation.Validation(required = true)
    private String conversionRate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ReportTime")
    private Long reportTime;

    private ConversionDataRequest(Builder builder) {
        super(builder);
        this.conversionRate = builder.conversionRate;
        this.reportTime = builder.reportTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ConversionDataRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conversionRate
     */
    public String getConversionRate() {
        return this.conversionRate;
    }

    /**
     * @return reportTime
     */
    public Long getReportTime() {
        return this.reportTime;
    }

    public static final class Builder extends Request.Builder<ConversionDataRequest, Builder> {
        private String conversionRate; 
        private Long reportTime; 

        private Builder() {
            super();
        } 

        private Builder(ConversionDataRequest request) {
            super(request);
            this.conversionRate = request.conversionRate;
            this.reportTime = request.reportTime;
        } 

        /**
         * <p>The reported value for conversion rate monitoring.</p>
         * <blockquote>
         * <p>The value must be of the double type and fall within the range of [0, 1].</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0.53</p>
         */
        public Builder conversionRate(String conversionRate) {
            this.putBodyParameter("ConversionRate", conversionRate);
            this.conversionRate = conversionRate;
            return this;
        }

        /**
         * <p>The time when the conversion rate is observed. The value must be a UNIX timestamp in milliseconds.</p>
         * <blockquote>
         * <p>If this parameter is not specified, the current timestamp is used by default.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1349055900000</p>
         */
        public Builder reportTime(Long reportTime) {
            this.putBodyParameter("ReportTime", reportTime);
            this.reportTime = reportTime;
            return this;
        }

        @Override
        public ConversionDataRequest build() {
            return new ConversionDataRequest(this);
        } 

    } 

}
