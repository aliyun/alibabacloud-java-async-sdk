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
 * {@link BatchUndeployHttpApiRoutesRequest} extends {@link RequestModel}
 *
 * <p>BatchUndeployHttpApiRoutesRequest</p>
 */
public class BatchUndeployHttpApiRoutesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("httpApiId")
    private String httpApiId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("async")
    private Boolean async;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("routeIds")
    private java.util.List<String> routeIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("undeployAll")
    private Boolean undeployAll;

    private BatchUndeployHttpApiRoutesRequest(Builder builder) {
        super(builder);
        this.httpApiId = builder.httpApiId;
        this.async = builder.async;
        this.routeIds = builder.routeIds;
        this.undeployAll = builder.undeployAll;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchUndeployHttpApiRoutesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return httpApiId
     */
    public String getHttpApiId() {
        return this.httpApiId;
    }

    /**
     * @return async
     */
    public Boolean getAsync() {
        return this.async;
    }

    /**
     * @return routeIds
     */
    public java.util.List<String> getRouteIds() {
        return this.routeIds;
    }

    /**
     * @return undeployAll
     */
    public Boolean getUndeployAll() {
        return this.undeployAll;
    }

    public static final class Builder extends Request.Builder<BatchUndeployHttpApiRoutesRequest, Builder> {
        private String httpApiId; 
        private Boolean async; 
        private java.util.List<String> routeIds; 
        private Boolean undeployAll; 

        private Builder() {
            super();
        } 

        private Builder(BatchUndeployHttpApiRoutesRequest request) {
            super(request);
            this.httpApiId = request.httpApiId;
            this.async = request.async;
            this.routeIds = request.routeIds;
            this.undeployAll = request.undeployAll;
        } 

        /**
         * <p>The ID of the HTTP API to which the routes belong. You can query the ID by calling ListHttpApis.</p>
         * 
         * <strong>example:</strong>
         * <p>api-cqoub6tlhtgv****</p>
         */
        public Builder httpApiId(String httpApiId) {
            this.putPathParameter("httpApiId", httpApiId);
            this.httpApiId = httpApiId;
            return this;
        }

        /**
         * <p>Specifies whether to undeploy the routes asynchronously. Default value: true. If this parameter is set to true, the acceptance result of the current request is returned. If this parameter is set to false, the system waits until the batch processing is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder async(Boolean async) {
            this.putBodyParameter("async", async);
            this.async = async;
            return this;
        }

        /**
         * <p>The list of route IDs to be undeployed. You can query the IDs by calling ListHttpApiRoutes. If undeployAll is false or not specified, you must specify at least one route ID that belongs to the HTTP API. Duplicate IDs are processed only once.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;hr-cr82undlhtgr01****&quot;,&quot;hr-cr82undlhtgr02****&quot;]</p>
         */
        public Builder routeIds(java.util.List<String> routeIds) {
            this.putBodyParameter("routeIds", routeIds);
            this.routeIds = routeIds;
            return this;
        }

        /**
         * <p>Specifies whether to undeploy all routes under the HTTP API. Default value: false. If this parameter is set to false, routes are selected based on routeIds. If this parameter is set to true, all routes are processed even if routeIds is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder undeployAll(Boolean undeployAll) {
            this.putBodyParameter("undeployAll", undeployAll);
            this.undeployAll = undeployAll;
            return this;
        }

        @Override
        public BatchUndeployHttpApiRoutesRequest build() {
            return new BatchUndeployHttpApiRoutesRequest(this);
        } 

    } 

}
