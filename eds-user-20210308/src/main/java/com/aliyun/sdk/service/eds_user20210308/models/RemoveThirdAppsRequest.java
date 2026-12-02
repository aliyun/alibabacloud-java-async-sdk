// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link RemoveThirdAppsRequest} extends {@link RequestModel}
 *
 * <p>RemoveThirdAppsRequest</p>
 */
public class RemoveThirdAppsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppKeys")
    private java.util.List<String> appKeys;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    private RemoveThirdAppsRequest(Builder builder) {
        super(builder);
        this.appKeys = builder.appKeys;
        this.businessChannel = builder.businessChannel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveThirdAppsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appKeys
     */
    public java.util.List<String> getAppKeys() {
        return this.appKeys;
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public static final class Builder extends Request.Builder<RemoveThirdAppsRequest, Builder> {
        private java.util.List<String> appKeys; 
        private String businessChannel; 

        private Builder() {
            super();
        } 

        private Builder(RemoveThirdAppsRequest request) {
            super(request);
            this.appKeys = request.appKeys;
            this.businessChannel = request.businessChannel;
        } 

        /**
         * <p>The list of third-party application identifiers to delete.</p>
         */
        public Builder appKeys(java.util.List<String> appKeys) {
            this.putQueryParameter("AppKeys", appKeys);
            this.appKeys = appKeys;
            return this;
        }

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        @Override
        public RemoveThirdAppsRequest build() {
            return new RemoveThirdAppsRequest(this);
        } 

    } 

}
