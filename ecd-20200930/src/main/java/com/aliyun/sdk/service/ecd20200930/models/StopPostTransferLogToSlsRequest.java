// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link StopPostTransferLogToSlsRequest} extends {@link RequestModel}
 *
 * <p>StopPostTransferLogToSlsRequest</p>
 */
public class StopPostTransferLogToSlsRequest extends Request {
    private StopPostTransferLogToSlsRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StopPostTransferLogToSlsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<StopPostTransferLogToSlsRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(StopPostTransferLogToSlsRequest request) {
            super(request);
        } 

        @Override
        public StopPostTransferLogToSlsRequest build() {
            return new StopPostTransferLogToSlsRequest(this);
        } 

    } 

}
