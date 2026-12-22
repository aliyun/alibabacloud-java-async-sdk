// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribeAtiRegistrantRequest} extends {@link RequestModel}
 *
 * <p>DescribeAtiRegistrantRequest</p>
 */
public class DescribeAtiRegistrantRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistrantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String registrantId;

    private DescribeAtiRegistrantRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.registrantId = builder.registrantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAtiRegistrantRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return registrantId
     */
    public String getRegistrantId() {
        return this.registrantId;
    }

    public static final class Builder extends Request.Builder<DescribeAtiRegistrantRequest, Builder> {
        private String clientToken; 
        private String registrantId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeAtiRegistrantRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.registrantId = request.registrantId;
        } 

        /**
         * <p>Ensures the idempotence of the request. You can generate a parameter value from your client to ensure that the value is unique across different requests. The ClientToken supports only ASCII characters and can be up to 64 characters in length.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request may be different.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiIsInR5cC.....</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The ID of the real-name verified registrant.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2072277378616354816</p>
         */
        public Builder registrantId(String registrantId) {
            this.putQueryParameter("RegistrantId", registrantId);
            this.registrantId = registrantId;
            return this;
        }

        @Override
        public DescribeAtiRegistrantRequest build() {
            return new DescribeAtiRegistrantRequest(this);
        } 

    } 

}
