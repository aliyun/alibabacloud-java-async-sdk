// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DescribeSasLeftConditionResponse} extends {@link TeaModel}
 *
 * <p>DescribeSasLeftConditionResponse</p>
 */
public class DescribeSasLeftConditionResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private DescribeSasLeftConditionResponseBody body;

    private DescribeSasLeftConditionResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static DescribeSasLeftConditionResponse create() {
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
    public DescribeSasLeftConditionResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<DescribeSasLeftConditionResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(DescribeSasLeftConditionResponseBody body);

        @Override
        DescribeSasLeftConditionResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<DescribeSasLeftConditionResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private DescribeSasLeftConditionResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(DescribeSasLeftConditionResponse response) {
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
        public Builder body(DescribeSasLeftConditionResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public DescribeSasLeftConditionResponse build() {
            return new DescribeSasLeftConditionResponse(this);
        } 

    } 

}
