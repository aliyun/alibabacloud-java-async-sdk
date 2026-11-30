// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930.models;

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
 * {@link DescribeNeedUpgradeDomainLimitResponse} extends {@link TeaModel}
 *
 * <p>DescribeNeedUpgradeDomainLimitResponse</p>
 */
public class DescribeNeedUpgradeDomainLimitResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private DescribeNeedUpgradeDomainLimitResponseBody body;

    private DescribeNeedUpgradeDomainLimitResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static DescribeNeedUpgradeDomainLimitResponse create() {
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
    public DescribeNeedUpgradeDomainLimitResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<DescribeNeedUpgradeDomainLimitResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(DescribeNeedUpgradeDomainLimitResponseBody body);

        @Override
        DescribeNeedUpgradeDomainLimitResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<DescribeNeedUpgradeDomainLimitResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private DescribeNeedUpgradeDomainLimitResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(DescribeNeedUpgradeDomainLimitResponse response) {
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
        public Builder body(DescribeNeedUpgradeDomainLimitResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public DescribeNeedUpgradeDomainLimitResponse build() {
            return new DescribeNeedUpgradeDomainLimitResponse(this);
        } 

    } 

}
