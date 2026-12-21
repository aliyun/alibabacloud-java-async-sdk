// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link CancelEmbodiedOperatorTaskResponse} extends {@link TeaModel}
 *
 * <p>CancelEmbodiedOperatorTaskResponse</p>
 */
public class CancelEmbodiedOperatorTaskResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private CancelEmbodiedOperatorTaskResponseBody body;

    private CancelEmbodiedOperatorTaskResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static CancelEmbodiedOperatorTaskResponse create() {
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
    public CancelEmbodiedOperatorTaskResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<CancelEmbodiedOperatorTaskResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(CancelEmbodiedOperatorTaskResponseBody body);

        @Override
        CancelEmbodiedOperatorTaskResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<CancelEmbodiedOperatorTaskResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private CancelEmbodiedOperatorTaskResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(CancelEmbodiedOperatorTaskResponse response) {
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
        public Builder body(CancelEmbodiedOperatorTaskResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public CancelEmbodiedOperatorTaskResponse build() {
            return new CancelEmbodiedOperatorTaskResponse(this);
        } 

    } 

}
