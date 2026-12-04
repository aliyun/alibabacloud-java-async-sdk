// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link GetAgentUsageOverviewRequest} extends {@link RequestModel}
 *
 * <p>GetAgentUsageOverviewRequest</p>
 */
public class GetAgentUsageOverviewRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupBy")
    private String groupBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Month")
    private String month;

    private GetAgentUsageOverviewRequest(Builder builder) {
        super(builder);
        this.groupBy = builder.groupBy;
        this.month = builder.month;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentUsageOverviewRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return groupBy
     */
    public String getGroupBy() {
        return this.groupBy;
    }

    /**
     * @return month
     */
    public String getMonth() {
        return this.month;
    }

    public static final class Builder extends Request.Builder<GetAgentUsageOverviewRequest, Builder> {
        private String groupBy; 
        private String month; 

        private Builder() {
            super();
        } 

        private Builder(GetAgentUsageOverviewRequest request) {
            super(request);
            this.groupBy = request.groupBy;
            this.month = request.month;
        } 

        /**
         * <p>The stacking dimension. Valid values: source, model, and usage_type. Default value: source.</p>
         * 
         * <strong>example:</strong>
         * <p>source</p>
         */
        public Builder groupBy(String groupBy) {
            this.putQueryParameter("GroupBy", groupBy);
            this.groupBy = groupBy;
            return this;
        }

        /**
         * <p>The calendar month in YYYY-MM format. If omitted, the current month is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12</p>
         */
        public Builder month(String month) {
            this.putQueryParameter("Month", month);
            this.month = month;
            return this;
        }

        @Override
        public GetAgentUsageOverviewRequest build() {
            return new GetAgentUsageOverviewRequest(this);
        } 

    } 

}
