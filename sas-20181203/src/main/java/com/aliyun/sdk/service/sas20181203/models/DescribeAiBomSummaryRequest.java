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
 * {@link DescribeAiBomSummaryRequest} extends {@link RequestModel}
 *
 * <p>DescribeAiBomSummaryRequest</p>
 */
public class DescribeAiBomSummaryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Extend")
    private String extend;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    private DescribeAiBomSummaryRequest(Builder builder) {
        super(builder);
        this.bizType = builder.bizType;
        this.endTime = builder.endTime;
        this.extend = builder.extend;
        this.lang = builder.lang;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAiBomSummaryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizType
     */
    public String getBizType() {
        return this.bizType;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return extend
     */
    public String getExtend() {
        return this.extend;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<DescribeAiBomSummaryRequest, Builder> {
        private String bizType; 
        private Long endTime; 
        private String extend; 
        private String lang; 
        private Long startTime; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAiBomSummaryRequest request) {
            super(request);
            this.bizType = request.bizType;
            this.endTime = request.endTime;
            this.extend = request.extend;
            this.lang = request.lang;
            this.startTime = request.startTime;
        } 

        /**
         * <p>The business type. Valid values:</p>
         * <ul>
         * <li><strong>ai_bom</strong>: AI-BOM.</li>
         * <li><strong>ai_bom_risk</strong>: AI asset risk trend.</li>
         * <li><strong>secret_key</strong>: Secret key asset.</li>
         * <li><strong>exposure</strong>: Exposed asset. The match is case-insensitive. Invalid values are processed as <strong>ai_bom</strong>.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ai_bom</p>
         */
        public Builder bizType(String bizType) {
            this.putQueryParameter("BizType", bizType);
            this.bizType = bizType;
            return this;
        }

        /**
         * <p>The end time of the query. The value is a UNIX timestamp in milliseconds. This parameter is required when BizType is set to <strong>ai_bom_risk</strong>. The time range between StartTime and this parameter must not exceed 20 data points per day, and you can query data for up to the last 8 days.</p>
         * 
         * <strong>example:</strong>
         * <p>1657331224669</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The extended parameter. This parameter is required when BizType is set to <strong>secret_key</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder extend(String extend) {
            this.putQueryParameter("Extend", extend);
            this.extend = extend;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The start time of the query. The value is a UNIX timestamp in milliseconds. This parameter is required when BizType is set to <strong>ai_bom_risk</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1657244824669</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public DescribeAiBomSummaryRequest build() {
            return new DescribeAiBomSummaryRequest(this);
        } 

    } 

}
