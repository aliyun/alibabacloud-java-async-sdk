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
 * {@link CheckTunnelAdditionalResponse} extends {@link TeaModel}
 *
 * <p>CheckTunnelAdditionalResponse</p>
 */
public class CheckTunnelAdditionalResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private CheckTunnelAdditionalResponseBody body;

    private CheckTunnelAdditionalResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static CheckTunnelAdditionalResponse create() {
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
    public CheckTunnelAdditionalResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<CheckTunnelAdditionalResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(CheckTunnelAdditionalResponseBody body);

        @Override
        CheckTunnelAdditionalResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<CheckTunnelAdditionalResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private CheckTunnelAdditionalResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(CheckTunnelAdditionalResponse response) {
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
        public Builder body(CheckTunnelAdditionalResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public CheckTunnelAdditionalResponse build() {
            return new CheckTunnelAdditionalResponse(this);
        } 

    } 

}
