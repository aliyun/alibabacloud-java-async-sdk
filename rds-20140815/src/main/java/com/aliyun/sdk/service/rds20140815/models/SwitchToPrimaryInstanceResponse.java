// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link SwitchToPrimaryInstanceResponse} extends {@link TeaModel}
 *
 * <p>SwitchToPrimaryInstanceResponse</p>
 */
public class SwitchToPrimaryInstanceResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private SwitchToPrimaryInstanceResponseBody body;

    private SwitchToPrimaryInstanceResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static SwitchToPrimaryInstanceResponse create() {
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
    public SwitchToPrimaryInstanceResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<SwitchToPrimaryInstanceResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(SwitchToPrimaryInstanceResponseBody body);

        @Override
        SwitchToPrimaryInstanceResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<SwitchToPrimaryInstanceResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private SwitchToPrimaryInstanceResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(SwitchToPrimaryInstanceResponse response) {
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
        public Builder body(SwitchToPrimaryInstanceResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public SwitchToPrimaryInstanceResponse build() {
            return new SwitchToPrimaryInstanceResponse(this);
        } 

    } 

}
