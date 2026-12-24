// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpBatchCreateTasksResponse} extends {@link TeaModel}
 *
 * <p>SddpBatchCreateTasksResponse</p>
 */
public class SddpBatchCreateTasksResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private SddpBatchCreateTasksResponseBody body;

    private SddpBatchCreateTasksResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static SddpBatchCreateTasksResponse create() {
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
    public SddpBatchCreateTasksResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<SddpBatchCreateTasksResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(SddpBatchCreateTasksResponseBody body);

        @Override
        SddpBatchCreateTasksResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<SddpBatchCreateTasksResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private SddpBatchCreateTasksResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(SddpBatchCreateTasksResponse response) {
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
        public Builder body(SddpBatchCreateTasksResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public SddpBatchCreateTasksResponse build() {
            return new SddpBatchCreateTasksResponse(this);
        } 

    } 

}
