// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.workorder20210510.models;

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
 * {@link GetMessageTagRequest} extends {@link RequestModel}
 *
 * <p>GetMessageTagRequest</p>
 */
public class GetMessageTagRequest extends Request {
    private GetMessageTagRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMessageTagRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<GetMessageTagRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(GetMessageTagRequest request) {
            super(request);
        } 

        @Override
        public GetMessageTagRequest build() {
            return new GetMessageTagRequest(this);
        } 

    } 

}
