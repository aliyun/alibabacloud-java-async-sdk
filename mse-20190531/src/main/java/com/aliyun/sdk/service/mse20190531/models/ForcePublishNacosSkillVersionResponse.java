// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mse20190531.models;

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
 * {@link ForcePublishNacosSkillVersionResponse} extends {@link TeaModel}
 *
 * <p>ForcePublishNacosSkillVersionResponse</p>
 */
public class ForcePublishNacosSkillVersionResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private ForcePublishNacosSkillVersionResponseBody body;

    private ForcePublishNacosSkillVersionResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static ForcePublishNacosSkillVersionResponse create() {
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
    public ForcePublishNacosSkillVersionResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<ForcePublishNacosSkillVersionResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(ForcePublishNacosSkillVersionResponseBody body);

        @Override
        ForcePublishNacosSkillVersionResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<ForcePublishNacosSkillVersionResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private ForcePublishNacosSkillVersionResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(ForcePublishNacosSkillVersionResponse response) {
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
        public Builder body(ForcePublishNacosSkillVersionResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public ForcePublishNacosSkillVersionResponse build() {
            return new ForcePublishNacosSkillVersionResponse(this);
        } 

    } 

}
