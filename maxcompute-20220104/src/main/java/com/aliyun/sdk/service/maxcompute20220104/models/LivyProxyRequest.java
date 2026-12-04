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
 * {@link LivyProxyRequest} extends {@link RequestModel}
 *
 * <p>LivyProxyRequest</p>
 */
public class LivyProxyRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("livyServerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String livyServerName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("method")
    private String method;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("uri")
    private String uri;

    private LivyProxyRequest(Builder builder) {
        super(builder);
        this.livyServerName = builder.livyServerName;
        this.headers = builder.headers;
        this.method = builder.method;
        this.uri = builder.uri;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LivyProxyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return livyServerName
     */
    public String getLivyServerName() {
        return this.livyServerName;
    }

    /**
     * @return headers
     */
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    /**
     * @return method
     */
    public String getMethod() {
        return this.method;
    }

    /**
     * @return uri
     */
    public String getUri() {
        return this.uri;
    }

    public static final class Builder extends Request.Builder<LivyProxyRequest, Builder> {
        private String livyServerName; 
        private java.util.Map<String, String> headers; 
        private String method; 
        private String uri; 

        private Builder() {
            super();
        } 

        private Builder(LivyProxyRequest request) {
            super(request);
            this.livyServerName = request.livyServerName;
            this.headers = request.headers;
            this.method = request.method;
            this.uri = request.uri;
        } 

        /**
         * <p>The name of the Livy server that receives the forwarded request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>livy-demo</p>
         */
        public Builder livyServerName(String livyServerName) {
            this.putPathParameter("livyServerName", livyServerName);
            this.livyServerName = livyServerName;
            return this;
        }

        /**
         * <p>The HTTP request headers to forward to the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Accept&quot;:&quot;application/json&quot;}</p>
         */
        public Builder headers(java.util.Map<String, String> headers) {
            this.putBodyParameter("headers", headers);
            this.headers = headers;
            return this;
        }

        /**
         * <p>The HTTP method to forward, such as GET, POST, or DELETE.</p>
         * 
         * <strong>example:</strong>
         * <p>POST</p>
         */
        public Builder method(String method) {
            this.putBodyParameter("method", method);
            this.method = method;
            return this;
        }

        /**
         * <p>The relative path to forward to the Livy server, which can include query parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>/sessions</p>
         */
        public Builder uri(String uri) {
            this.putBodyParameter("uri", uri);
            this.uri = uri;
            return this;
        }

        @Override
        public LivyProxyRequest build() {
            return new LivyProxyRequest(this);
        } 

    } 

}
