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
 * {@link GetAttackSurfaceBillingStatisticsRequest} extends {@link RequestModel}
 *
 * <p>GetAttackSurfaceBillingStatisticsRequest</p>
 */
public class GetAttackSurfaceBillingStatisticsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndDate")
    private Long endDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Scene")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> scene;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartDate")
    private Long startDate;

    private GetAttackSurfaceBillingStatisticsRequest(Builder builder) {
        super(builder);
        this.endDate = builder.endDate;
        this.scene = builder.scene;
        this.startDate = builder.startDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAttackSurfaceBillingStatisticsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endDate
     */
    public Long getEndDate() {
        return this.endDate;
    }

    /**
     * @return scene
     */
    public java.util.List<String> getScene() {
        return this.scene;
    }

    /**
     * @return startDate
     */
    public Long getStartDate() {
        return this.startDate;
    }

    public static final class Builder extends Request.Builder<GetAttackSurfaceBillingStatisticsRequest, Builder> {
        private Long endDate; 
        private java.util.List<String> scene; 
        private Long startDate; 

        private Builder() {
            super();
        } 

        private Builder(GetAttackSurfaceBillingStatisticsRequest request) {
            super(request);
            this.endDate = request.endDate;
            this.scene = request.scene;
            this.startDate = request.startDate;
        } 

        /**
         * <p>The end date for the trend query. The value is a millisecond timestamp that corresponds to 00:00:00 on the specified day. The interval is closed. The default value varies by scenario: yesterday for PostPaidTrendLicense, and today for PostPaidTrendCredits.</p>
         * 
         * <strong>example:</strong>
         * <p>1798473600000</p>
         */
        public Builder endDate(Long endDate) {
            this.putQueryParameter("EndDate", endDate);
            this.endDate = endDate;
            return this;
        }

        /**
         * <p>The list of query scenarios. You can specify multiple scenarios at a time. Valid values:</p>
         * <ul>
         * <li><strong>AssetTotal</strong>: The total number of assets and billable assets.</li>
         * <li><strong>PostPaidTrendLicense</strong>: The daily trend of excess usage calculated by asset count.</li>
         * <li><strong>PostPaidTrendCredits</strong>: The daily trend of excess usage calculated by credit quota.</li>
         * </ul>
         * <p>This parameter is required.</p>
         */
        public Builder scene(java.util.List<String> scene) {
            this.putQueryParameter("Scene", scene);
            this.scene = scene;
            return this;
        }

        /**
         * <p>The start date for the trend query. The value is a millisecond timestamp that corresponds to 00:00:00 on the specified day. The interval is closed. Default value: 30 days before today. The maximum time span between StartDate and EndDate is 30 days. If the time span exceeds 30 days, the start date is automatically truncated to 30 days before the end date.</p>
         * 
         * <strong>example:</strong>
         * <p>1796054400000</p>
         */
        public Builder startDate(Long startDate) {
            this.putQueryParameter("StartDate", startDate);
            this.startDate = startDate;
            return this;
        }

        @Override
        public GetAttackSurfaceBillingStatisticsRequest build() {
            return new GetAttackSurfaceBillingStatisticsRequest(this);
        } 

    } 

}
