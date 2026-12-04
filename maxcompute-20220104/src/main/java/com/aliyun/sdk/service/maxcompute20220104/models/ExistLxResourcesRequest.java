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
 * {@link ExistLxResourcesRequest} extends {@link RequestModel}
 *
 * <p>ExistLxResourcesRequest</p>
 */
public class ExistLxResourcesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("commodityCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String commodityCode;

    private ExistLxResourcesRequest(Builder builder) {
        super(builder);
        this.commodityCode = builder.commodityCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExistLxResourcesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return commodityCode
     */
    public String getCommodityCode() {
        return this.commodityCode;
    }

    public static final class Builder extends Request.Builder<ExistLxResourcesRequest, Builder> {
        private String commodityCode; 

        private Builder() {
            super();
        } 

        private Builder(ExistLxResourcesRequest request) {
            super(request);
            this.commodityCode = request.commodityCode;
        } 

        /**
         * <p>The MaxCompute commodity code used for the query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_MaxAgent_public_cn</p>
         */
        public Builder commodityCode(String commodityCode) {
            this.putPathParameter("commodityCode", commodityCode);
            this.commodityCode = commodityCode;
            return this;
        }

        @Override
        public ExistLxResourcesRequest build() {
            return new ExistLxResourcesRequest(this);
        } 

    } 

}
