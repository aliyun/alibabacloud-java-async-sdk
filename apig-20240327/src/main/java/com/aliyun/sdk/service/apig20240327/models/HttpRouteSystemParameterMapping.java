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
 * {@link HttpRouteSystemParameterMapping} extends {@link TeaModel}
 *
 * <p>HttpRouteSystemParameterMapping</p>
 */
public class HttpRouteSystemParameterMapping extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    private HttpRouteSystemParameterMapping(Builder builder) {
        this.name = builder.name;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HttpRouteSystemParameterMapping create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder {
        private String name; 
        private String source; 

        private Builder() {
        } 

        private Builder(HttpRouteSystemParameterMapping model) {
            this.name = model.name;
            this.source = model.source;
        } 

        /**
         * <p>If omitted or empty, APIID, APIName, RouteId, RouteName, ConsumerID, ConsumerName, and ConsumerExtInfo use x-apig-api-id, x-apig-api-name, x-apig-route-id, x-apig-route-name, x-apig-consumer-id, x-apig-consumer-name, and x-apig-consumer-ext-info, respectively. Header and query parameters share the default names. The header cannot be Host, a pseudo-header, X-Mse-Consumer, or X-Mse-Consumer-Id.</p>
         * 
         * <strong>example:</strong>
         * <p>x-apig-route-name</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>APIID and APIName use the published ID and name of the HTTP API to which the matched route belongs. RouteId and RouteName use the resource ID and published logical name of the route. ConsumerID, ConsumerName, and ConsumerExtInfo use the ID, name, and extended information of the successfully authenticated consumer. If the source value is empty, the original request value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>RouteName</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public HttpRouteSystemParameterMapping build() {
            return new HttpRouteSystemParameterMapping(this);
        } 

    } 

}
