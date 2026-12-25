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
 * {@link CountAlertRulesByFieldsResponse} extends {@link TeaModel}
 *
 * <p>CountAlertRulesByFieldsResponse</p>
 */
public class CountAlertRulesByFieldsResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private CountAlertRulesByFieldsResponseBody body;

    private CountAlertRulesByFieldsResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static CountAlertRulesByFieldsResponse create() {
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
    public CountAlertRulesByFieldsResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<CountAlertRulesByFieldsResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(CountAlertRulesByFieldsResponseBody body);

        @Override
        CountAlertRulesByFieldsResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<CountAlertRulesByFieldsResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private CountAlertRulesByFieldsResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(CountAlertRulesByFieldsResponse response) {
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
        public Builder body(CountAlertRulesByFieldsResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public CountAlertRulesByFieldsResponse build() {
            return new CountAlertRulesByFieldsResponse(this);
        } 

    } 

}
