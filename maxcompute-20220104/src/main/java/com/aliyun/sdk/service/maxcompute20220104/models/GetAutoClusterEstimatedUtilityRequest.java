// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetAutoClusterEstimatedUtilityRequest} extends {@link RequestModel}
 *
 * <p>GetAutoClusterEstimatedUtilityRequest</p>
 */
public class GetAutoClusterEstimatedUtilityRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("date")
    private String date;

    private GetAutoClusterEstimatedUtilityRequest(Builder builder) {
        super(builder);
        this.date = builder.date;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoClusterEstimatedUtilityRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return date
     */
    public String getDate() {
        return this.date;
    }

    public static final class Builder extends Request.Builder<GetAutoClusterEstimatedUtilityRequest, Builder> {
        private String date; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoClusterEstimatedUtilityRequest request) {
            super(request);
            this.date = request.date;
        } 

        /**
         * <p>The date of the analysis batch in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
         * 
         * <strong>example:</strong>
         * <p>20251123</p>
         */
        public Builder date(String date) {
            this.putQueryParameter("date", date);
            this.date = date;
            return this;
        }

        @Override
        public GetAutoClusterEstimatedUtilityRequest build() {
            return new GetAutoClusterEstimatedUtilityRequest(this);
        } 

    } 

}
