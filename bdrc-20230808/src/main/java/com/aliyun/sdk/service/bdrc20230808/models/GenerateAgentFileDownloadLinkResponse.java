// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link GenerateAgentFileDownloadLinkResponse} extends {@link TeaModel}
 *
 * <p>GenerateAgentFileDownloadLinkResponse</p>
 */
public class GenerateAgentFileDownloadLinkResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private GenerateAgentFileDownloadLinkResponseBody body;

    private GenerateAgentFileDownloadLinkResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static GenerateAgentFileDownloadLinkResponse create() {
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
    public GenerateAgentFileDownloadLinkResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<GenerateAgentFileDownloadLinkResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(GenerateAgentFileDownloadLinkResponseBody body);

        @Override
        GenerateAgentFileDownloadLinkResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<GenerateAgentFileDownloadLinkResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private GenerateAgentFileDownloadLinkResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(GenerateAgentFileDownloadLinkResponse response) {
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
        public Builder body(GenerateAgentFileDownloadLinkResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public GenerateAgentFileDownloadLinkResponse build() {
            return new GenerateAgentFileDownloadLinkResponse(this);
        } 

    } 

}
