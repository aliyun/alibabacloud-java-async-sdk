// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link DescribeKeyContentRequest} extends {@link RequestModel}
 *
 * <p>DescribeKeyContentRequest</p>
 */
public class DescribeKeyContentRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeyId")
    private String keyId;

    private DescribeKeyContentRequest(Builder builder) {
        super(builder);
        this.keyId = builder.keyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeKeyContentRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return keyId
     */
    public String getKeyId() {
        return this.keyId;
    }

    public static final class Builder extends Request.Builder<DescribeKeyContentRequest, Builder> {
        private String keyId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeKeyContentRequest request) {
            super(request);
            this.keyId = request.keyId;
        } 

        /**
         * <p>The ID of the API key to query.</p>
         * 
         * <strong>example:</strong>
         * <p>ak-xxxxxxxxxxxxxxxxx</p>
         */
        public Builder keyId(String keyId) {
            this.putQueryParameter("KeyId", keyId);
            this.keyId = keyId;
            return this;
        }

        @Override
        public DescribeKeyContentRequest build() {
            return new DescribeKeyContentRequest(this);
        } 

    } 

}
