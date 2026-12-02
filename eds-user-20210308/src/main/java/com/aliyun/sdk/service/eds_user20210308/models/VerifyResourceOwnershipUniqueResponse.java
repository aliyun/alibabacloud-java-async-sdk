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
 * {@link VerifyResourceOwnershipUniqueResponse} extends {@link TeaModel}
 *
 * <p>VerifyResourceOwnershipUniqueResponse</p>
 */
public class VerifyResourceOwnershipUniqueResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private VerifyResourceOwnershipUniqueResponseBody body;

    private VerifyResourceOwnershipUniqueResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static VerifyResourceOwnershipUniqueResponse create() {
        return new BuilderImpl().build();
    }

@Override
    public Builder toBuilder() {
        return new BuilderImpl(this);
    }

    /**
     * @return headers
     */
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    /**
     * @return statusCode
     */
    public Integer getStatusCode() {
        return this.statusCode;
    }

    /**
     * @return body
     */
    public VerifyResourceOwnershipUniqueResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<VerifyResourceOwnershipUniqueResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(VerifyResourceOwnershipUniqueResponseBody body);

        @Override
        VerifyResourceOwnershipUniqueResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<VerifyResourceOwnershipUniqueResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private VerifyResourceOwnershipUniqueResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(VerifyResourceOwnershipUniqueResponse response) {
            super(response);
            this.headers = response.headers;
            this.statusCode = response.statusCode;
            this.body = response.body;
        } 

        /**
         * headers.
         */
        @Override
        public Builder headers(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        /**
         * statusCode.
         */
        @Override
        public Builder statusCode(Integer statusCode) {
            this.statusCode = statusCode;
            return this;
        }

        /**
         * body.
         */
        @Override
        public Builder body(VerifyResourceOwnershipUniqueResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public VerifyResourceOwnershipUniqueResponse build() {
            return new VerifyResourceOwnershipUniqueResponse(this);
        } 

    } 

}
