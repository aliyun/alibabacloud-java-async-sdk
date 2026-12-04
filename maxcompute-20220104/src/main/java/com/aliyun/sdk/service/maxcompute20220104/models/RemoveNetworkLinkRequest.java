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
 * {@link RemoveNetworkLinkRequest} extends {@link RequestModel}
 *
 * <p>RemoveNetworkLinkRequest</p>
 */
public class RemoveNetworkLinkRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("networkLinkName")
    private String networkLinkName;

    private RemoveNetworkLinkRequest(Builder builder) {
        super(builder);
        this.networkLinkName = builder.networkLinkName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveNetworkLinkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return networkLinkName
     */
    public String getNetworkLinkName() {
        return this.networkLinkName;
    }

    public static final class Builder extends Request.Builder<RemoveNetworkLinkRequest, Builder> {
        private String networkLinkName; 

        private Builder() {
            super();
        } 

        private Builder(RemoveNetworkLinkRequest request) {
            super(request);
            this.networkLinkName = request.networkLinkName;
        } 

        /**
         * <p>The name of the network connectivity in the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics-vpc-link</p>
         */
        public Builder networkLinkName(String networkLinkName) {
            this.putPathParameter("networkLinkName", networkLinkName);
            this.networkLinkName = networkLinkName;
            return this;
        }

        @Override
        public RemoveNetworkLinkRequest build() {
            return new RemoveNetworkLinkRequest(this);
        } 

    } 

}
