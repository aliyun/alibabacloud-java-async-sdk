// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link ModifyP2pDesktopEgressModeResponse} extends {@link TeaModel}
 *
 * <p>ModifyP2pDesktopEgressModeResponse</p>
 */
public class ModifyP2pDesktopEgressModeResponse extends Response {
    @com.aliyun.core.annotation.NameInMap("headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("statusCode")
    private Integer statusCode;

    @com.aliyun.core.annotation.NameInMap("body")
    private ModifyP2pDesktopEgressModeResponseBody body;

    private ModifyP2pDesktopEgressModeResponse(BuilderImpl builder) {
        super(builder);
        this.headers = builder.headers;
        this.statusCode = builder.statusCode;
        this.body = builder.body;
    }

    public static ModifyP2pDesktopEgressModeResponse create() {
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
    public ModifyP2pDesktopEgressModeResponseBody getBody() {
        return this.body;
    }

    public interface Builder extends Response.Builder<ModifyP2pDesktopEgressModeResponse, Builder> {

        Builder headers(java.util.Map<String, String> headers);

        Builder statusCode(Integer statusCode);

        Builder body(ModifyP2pDesktopEgressModeResponseBody body);

        @Override
        ModifyP2pDesktopEgressModeResponse build();

    } 

    private static final class BuilderImpl
            extends Response.BuilderImpl<ModifyP2pDesktopEgressModeResponse, Builder>
            implements Builder {
        private java.util.Map<String, String> headers; 
        private Integer statusCode; 
        private ModifyP2pDesktopEgressModeResponseBody body; 

        private BuilderImpl() {
            super();
        } 

        private BuilderImpl(ModifyP2pDesktopEgressModeResponse response) {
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
        public Builder body(ModifyP2pDesktopEgressModeResponseBody body) {
            this.body = body;
            return this;
        }

        @Override
        public ModifyP2pDesktopEgressModeResponse build() {
            return new ModifyP2pDesktopEgressModeResponse(this);
        } 

    } 

}
