// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link ListModelProvidersForRoutingRequest} extends {@link RequestModel}
 *
 * <p>ListModelProvidersForRoutingRequest</p>
 */
public class ListModelProvidersForRoutingRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RoutingScene")
    @com.aliyun.core.annotation.Validation(required = true)
    private String routingScene;

    private ListModelProvidersForRoutingRequest(Builder builder) {
        super(builder);
        this.routingScene = builder.routingScene;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListModelProvidersForRoutingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return routingScene
     */
    public String getRoutingScene() {
        return this.routingScene;
    }

    public static final class Builder extends Request.Builder<ListModelProvidersForRoutingRequest, Builder> {
        private String routingScene; 

        private Builder() {
            super();
        } 

        private Builder(ListModelProvidersForRoutingRequest request) {
            super(request);
            this.routingScene = request.routingScene;
        } 

        /**
         * <p>The routing scenario. This parameter is case-sensitive. Valid values: Chat and VideoGeneration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>VideoGeneration</p>
         */
        public Builder routingScene(String routingScene) {
            this.putQueryParameter("RoutingScene", routingScene);
            this.routingScene = routingScene;
            return this;
        }

        @Override
        public ListModelProvidersForRoutingRequest build() {
            return new ListModelProvidersForRoutingRequest(this);
        } 

    } 

}
