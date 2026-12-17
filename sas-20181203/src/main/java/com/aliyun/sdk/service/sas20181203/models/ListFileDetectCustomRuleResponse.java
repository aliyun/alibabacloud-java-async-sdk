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
 * {@link ListFileDetectCustomRuleResponse} extends {@link TeaModel}
 *
 * <p>ListFileDetectCustomRuleResponse</p>
 */
public class ListFileDetectCustomRuleResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private ListFileDetectCustomRuleResponseBody body;

    private ListFileDetectCustomRuleResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static ListFileDetectCustomRuleResponse create() {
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
    public ListFileDetectCustomRuleResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<ListFileDetectCustomRuleResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(ListFileDetectCustomRuleResponseBody body);

        @Override
        ListFileDetectCustomRuleResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<ListFileDetectCustomRuleResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private ListFileDetectCustomRuleResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(ListFileDetectCustomRuleResponse response) {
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
        public Builder body(ListFileDetectCustomRuleResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public ListFileDetectCustomRuleResponse build() {
            return new ListFileDetectCustomRuleResponse(this);
        } 

    } 

}
