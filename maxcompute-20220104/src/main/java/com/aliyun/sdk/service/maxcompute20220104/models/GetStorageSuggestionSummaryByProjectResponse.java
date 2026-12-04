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
 * {@link GetStorageSuggestionSummaryByProjectResponse} extends {@link TeaModel}
 *
 * <p>GetStorageSuggestionSummaryByProjectResponse</p>
 */
public class GetStorageSuggestionSummaryByProjectResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private GetStorageSuggestionSummaryByProjectResponseBody body;

    private GetStorageSuggestionSummaryByProjectResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static GetStorageSuggestionSummaryByProjectResponse create() {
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
    public GetStorageSuggestionSummaryByProjectResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<GetStorageSuggestionSummaryByProjectResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(GetStorageSuggestionSummaryByProjectResponseBody body);

        @Override
        GetStorageSuggestionSummaryByProjectResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<GetStorageSuggestionSummaryByProjectResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private GetStorageSuggestionSummaryByProjectResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(GetStorageSuggestionSummaryByProjectResponse response) {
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
        public Builder body(GetStorageSuggestionSummaryByProjectResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public GetStorageSuggestionSummaryByProjectResponse build() {
            return new GetStorageSuggestionSummaryByProjectResponse(this);
        } 

    } 

}
