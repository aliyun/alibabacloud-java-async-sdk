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
 * {@link ListDataPermissionCustomerIdentitiesResponse} extends {@link TeaModel}
 *
 * <p>ListDataPermissionCustomerIdentitiesResponse</p>
 */
public class ListDataPermissionCustomerIdentitiesResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private ListDataPermissionCustomerIdentitiesResponseBody body;

    private ListDataPermissionCustomerIdentitiesResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static ListDataPermissionCustomerIdentitiesResponse create() {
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
    public ListDataPermissionCustomerIdentitiesResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<ListDataPermissionCustomerIdentitiesResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(ListDataPermissionCustomerIdentitiesResponseBody body);

        @Override
        ListDataPermissionCustomerIdentitiesResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<ListDataPermissionCustomerIdentitiesResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private ListDataPermissionCustomerIdentitiesResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(ListDataPermissionCustomerIdentitiesResponse response) {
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
        public Builder body(ListDataPermissionCustomerIdentitiesResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public ListDataPermissionCustomerIdentitiesResponse build() {
            return new ListDataPermissionCustomerIdentitiesResponse(this);
        } 

    } 

}
