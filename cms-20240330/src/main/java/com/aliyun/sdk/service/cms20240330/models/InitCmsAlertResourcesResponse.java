// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link InitCmsAlertResourcesResponse} extends {@link TeaModel}
 *
 * <p>InitCmsAlertResourcesResponse</p>
 */
public class InitCmsAlertResourcesResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private InitCmsAlertResourcesResponseBody body;

    private InitCmsAlertResourcesResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static InitCmsAlertResourcesResponse create() {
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
    public InitCmsAlertResourcesResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<InitCmsAlertResourcesResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(InitCmsAlertResourcesResponseBody body);

        @Override
        InitCmsAlertResourcesResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<InitCmsAlertResourcesResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private InitCmsAlertResourcesResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(InitCmsAlertResourcesResponse response) {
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
        public Builder body(InitCmsAlertResourcesResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public InitCmsAlertResourcesResponse build() {
            return new InitCmsAlertResourcesResponse(this);
        } 

    } 

}
