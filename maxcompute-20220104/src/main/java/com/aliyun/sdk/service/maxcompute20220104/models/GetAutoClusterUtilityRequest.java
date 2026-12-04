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
 * {@link GetAutoClusterUtilityRequest} extends {@link RequestModel}
 *
 * <p>GetAutoClusterUtilityRequest</p>
 */
public class GetAutoClusterUtilityRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("sinceCreated")
    private Boolean sinceCreated;

    private GetAutoClusterUtilityRequest(Builder builder) {
        super(builder);
        this.sinceCreated = builder.sinceCreated;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAutoClusterUtilityRequest create() {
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

    public static final class Builder extends Request.Builder<GetAutoClusterUtilityRequest, Builder> {
        private Boolean sinceCreated; 

        private Builder() {
            super();
        } 

        private Builder(GetAutoClusterUtilityRequest request) {
            super(request);
            this.sinceCreated = request.sinceCreated;
        } 

        /**
         * <p>Specifies the scope of benefit statistics. Valid values:</p>
         * <ul>
         * <li>true: Retrieves the cumulative benefits since clustering was applied.</li>
         * <li>false: Retrieves the daily benefits from the latest batch of data.
         * Default value: false.</li>
         * </ul>
         */
        public Builder sinceCreated(Boolean sinceCreated) {
            this.putQueryParameter("sinceCreated", sinceCreated);
            this.sinceCreated = sinceCreated;
            return this;
        }

        @Override
        public GetAutoClusterUtilityRequest build() {
            return new GetAutoClusterUtilityRequest(this);
        } 

    } 

}
