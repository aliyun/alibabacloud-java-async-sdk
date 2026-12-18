// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link HttpRouteSystemParameters} extends {@link TeaModel}
 *
 * <p>HttpRouteSystemParameters</p>
 */
public class HttpRouteSystemParameters extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("headerParameters")
    private java.util.List<HttpRouteSystemParameterMapping> headerParameters;

    @com.aliyun.core.annotation.NameInMap("queryParameters")
    private java.util.List<HttpRouteSystemParameterMapping> queryParameters;

    private HttpRouteSystemParameters(Builder builder) {
        this.headerParameters = builder.headerParameters;
        this.queryParameters = builder.queryParameters;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HttpRouteSystemParameters create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return headerParameters
     */
    public java.util.List<HttpRouteSystemParameterMapping> getHeaderParameters() {
        return this.headerParameters;
    }

    /**
     * @return queryParameters
     */
    public java.util.List<HttpRouteSystemParameterMapping> getQueryParameters() {
        return this.queryParameters;
    }

    public static final class Builder {
        private java.util.List<HttpRouteSystemParameterMapping> headerParameters; 
        private java.util.List<HttpRouteSystemParameterMapping> queryParameters; 

        private Builder() {
        } 

        private Builder(HttpRouteSystemParameters model) {
            this.headerParameters = model.headerParameters;
            this.queryParameters = model.queryParameters;
        } 

        /**
         * <p>The mappings written to the headers of backend requests.</p>
         */
        public Builder headerParameters(java.util.List<HttpRouteSystemParameterMapping> headerParameters) {
            this.headerParameters = headerParameters;
            return this;
        }

        /**
         * <p>The mappings written to the query parameters of backend requests.</p>
         */
        public Builder queryParameters(java.util.List<HttpRouteSystemParameterMapping> queryParameters) {
            this.queryParameters = queryParameters;
            return this;
        }

        public HttpRouteSystemParameters build() {
            return new HttpRouteSystemParameters(this);
        } 

    } 

}
