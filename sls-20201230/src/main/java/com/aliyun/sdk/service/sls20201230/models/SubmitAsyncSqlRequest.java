// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link SubmitAsyncSqlRequest} extends {@link RequestModel}
 *
 * <p>SubmitAsyncSqlRequest</p>
 */
public class SubmitAsyncSqlRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Accept")
    private String accept;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("Accept-Encoding")
    private String acceptEncoding;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private SubmitAsyncSqlParams body;

    private SubmitAsyncSqlRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.accept = builder.accept;
        this.acceptEncoding = builder.acceptEncoding;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitAsyncSqlRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return accept
     */
    public String getAccept() {
        return this.accept;
    }

    /**
     * @return acceptEncoding
     */
    public String getAcceptEncoding() {
        return this.acceptEncoding;
    }

    /**
     * @return body
     */
    public SubmitAsyncSqlParams getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<SubmitAsyncSqlRequest, Builder> {
        private String project; 
        private String accept; 
        private String acceptEncoding; 
        private SubmitAsyncSqlParams body; 

        private Builder() {
            super();
        } 

        private Builder(SubmitAsyncSqlRequest request) {
            super(request);
            this.project = request.project;
            this.accept = request.accept;
            this.acceptEncoding = request.acceptEncoding;
            this.body = request.body;
        } 

        /**
         * <p>The idempotency token for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>sls-demo-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The data format of the response. The value must be application/x-protobuf.</p>
         * 
         * <strong>example:</strong>
         * <p>application/x-protobuf</p>
         */
        public Builder accept(String accept) {
            this.putHeaderParameter("Accept", accept);
            this.accept = accept;
            return this;
        }

        /**
         * <p>The compression format of the response. The value can be lz4.</p>
         * 
         * <strong>example:</strong>
         * <p>lz4</p>
         */
        public Builder acceptEncoding(String acceptEncoding) {
            this.putHeaderParameter("Accept-Encoding", acceptEncoding);
            this.acceptEncoding = acceptEncoding;
            return this;
        }

        /**
         * <p>The format of the response parameters. The value is `protobuf`.</p>
         */
        public Builder body(SubmitAsyncSqlParams body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        @Override
        public SubmitAsyncSqlRequest build() {
            return new SubmitAsyncSqlRequest(this);
        } 

    } 

}
