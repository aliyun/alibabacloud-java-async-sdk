// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261215.models;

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
 * {@link StreamVoiceRequest} extends {@link RequestModel}
 *
 * <p>StreamVoiceRequest</p>
 */
public class StreamVoiceRequest extends Request {
    private StreamVoiceRequest(Builder builder) {
        super(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StreamVoiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    public static final class Builder extends Request.Builder<StreamVoiceRequest, Builder> {

        private Builder() {
            super();
        } 

        private Builder(StreamVoiceRequest request) {
            super(request);
        } 

        @Override
        public StreamVoiceRequest build() {
            return new StreamVoiceRequest(this);
        } 

    } 

}
