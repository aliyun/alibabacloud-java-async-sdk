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
 * {@link PageQueryProjectUserInfoResponse} extends {@link TeaModel}
 *
 * <p>PageQueryProjectUserInfoResponse</p>
 */
public class PageQueryProjectUserInfoResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private PageQueryProjectUserInfoResponseBody body;

    private PageQueryProjectUserInfoResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static PageQueryProjectUserInfoResponse create() {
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
    public PageQueryProjectUserInfoResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<PageQueryProjectUserInfoResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(PageQueryProjectUserInfoResponseBody body);

        @Override
        PageQueryProjectUserInfoResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<PageQueryProjectUserInfoResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private PageQueryProjectUserInfoResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(PageQueryProjectUserInfoResponse response) {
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
        public Builder body(PageQueryProjectUserInfoResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public PageQueryProjectUserInfoResponse build() {
            return new PageQueryProjectUserInfoResponse(this);
        } 

    } 

}
