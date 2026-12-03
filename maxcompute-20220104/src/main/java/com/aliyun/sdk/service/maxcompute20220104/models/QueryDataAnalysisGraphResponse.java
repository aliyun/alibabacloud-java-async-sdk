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
 * {@link QueryDataAnalysisGraphResponse} extends {@link TeaModel}
 *
 * <p>QueryDataAnalysisGraphResponse</p>
 */
public class QueryDataAnalysisGraphResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private QueryDataAnalysisGraphResponseBody body;

    private QueryDataAnalysisGraphResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static QueryDataAnalysisGraphResponse create() {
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
    public QueryDataAnalysisGraphResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<QueryDataAnalysisGraphResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(QueryDataAnalysisGraphResponseBody body);

        @Override
        QueryDataAnalysisGraphResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<QueryDataAnalysisGraphResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private QueryDataAnalysisGraphResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(QueryDataAnalysisGraphResponse response) {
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
        public Builder body(QueryDataAnalysisGraphResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public QueryDataAnalysisGraphResponse build() {
            return new QueryDataAnalysisGraphResponse(this);
        } 

    } 

}
