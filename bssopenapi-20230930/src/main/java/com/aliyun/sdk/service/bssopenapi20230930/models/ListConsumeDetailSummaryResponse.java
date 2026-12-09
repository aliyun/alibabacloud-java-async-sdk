// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bssopenapi20230930.models;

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
 * {@link ListConsumeDetailSummaryResponse} extends {@link TeaModel}
 *
 * <p>ListConsumeDetailSummaryResponse</p>
 */
public class ListConsumeDetailSummaryResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private ListConsumeDetailSummaryResponseBody body;

    private ListConsumeDetailSummaryResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static ListConsumeDetailSummaryResponse create() {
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
    public ListConsumeDetailSummaryResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<ListConsumeDetailSummaryResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(ListConsumeDetailSummaryResponseBody body);

        @Override
        ListConsumeDetailSummaryResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<ListConsumeDetailSummaryResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private ListConsumeDetailSummaryResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(ListConsumeDetailSummaryResponse response) {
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
        public Builder body(ListConsumeDetailSummaryResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public ListConsumeDetailSummaryResponse build() {
            return new ListConsumeDetailSummaryResponse(this);
        } 

    } 

}
