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
 * {@link GetMvRecommendationsUtilityByProjectResponse} extends {@link TeaModel}
 *
 * <p>GetMvRecommendationsUtilityByProjectResponse</p>
 */
public class GetMvRecommendationsUtilityByProjectResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private GetMvRecommendationsUtilityByProjectResponseBody body;

    private GetMvRecommendationsUtilityByProjectResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static GetMvRecommendationsUtilityByProjectResponse create() {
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
    public GetMvRecommendationsUtilityByProjectResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<GetMvRecommendationsUtilityByProjectResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(GetMvRecommendationsUtilityByProjectResponseBody body);

        @Override
        GetMvRecommendationsUtilityByProjectResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<GetMvRecommendationsUtilityByProjectResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private GetMvRecommendationsUtilityByProjectResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(GetMvRecommendationsUtilityByProjectResponse response) {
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
        public Builder body(GetMvRecommendationsUtilityByProjectResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public GetMvRecommendationsUtilityByProjectResponse build() {
            return new GetMvRecommendationsUtilityByProjectResponse(this);
        } 

    } 

}
