// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwen2bscan20261109.models;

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
 * {@link OpenQwenScanServiceRequest} extends {@link RequestModel}
 *
 * <p>OpenQwenScanServiceRequest</p>
 */
public class OpenQwenScanServiceRequest extends Request {
    private OpenQwenScanServiceRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OpenQwenScanServiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<OpenQwenScanServiceRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(OpenQwenScanServiceRequest request) {
            super(request);
        } 

        @Override
        public OpenQwenScanServiceRequest build() {
            return new OpenQwenScanServiceRequest(this);
        } 

    } 

}
