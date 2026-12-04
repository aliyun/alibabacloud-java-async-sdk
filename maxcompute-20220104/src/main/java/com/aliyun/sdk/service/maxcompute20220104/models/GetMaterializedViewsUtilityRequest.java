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
 * {@link GetMaterializedViewsUtilityRequest} extends {@link RequestModel}
 *
 * <p>GetMaterializedViewsUtilityRequest</p>
 */
public class GetMaterializedViewsUtilityRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sinceCreated")
    private Boolean sinceCreated;

    private GetMaterializedViewsUtilityRequest(Builder builder) {
        super(builder);
        this.sinceCreated = builder.sinceCreated;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMaterializedViewsUtilityRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return sinceCreated
     */
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

    public static final class Builder extends Request.Builder<GetMaterializedViewsUtilityRequest, Builder> {
        private Boolean sinceCreated; 

        private Builder() {
            super();
        } 

        private Builder(GetMaterializedViewsUtilityRequest request) {
            super(request);
            this.sinceCreated = request.sinceCreated;
        } 

        /**
         * <p>The statistical scope. Valid values:</p>
         * <ul>
         * <li>true: cumulative benefits up to the latest statistical date.</li>
         * <li>false: benefits of the previous day.
         * Default value: true.</li>
         * </ul>
         */
        public Builder sinceCreated(Boolean sinceCreated) {
            this.putQueryParameter("sinceCreated", sinceCreated);
            this.sinceCreated = sinceCreated;
            return this;
        }

        @Override
        public GetMaterializedViewsUtilityRequest build() {
            return new GetMaterializedViewsUtilityRequest(this);
        } 

    } 

}
