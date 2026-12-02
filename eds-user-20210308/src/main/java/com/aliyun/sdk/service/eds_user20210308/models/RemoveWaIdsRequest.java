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
 * {@link RemoveWaIdsRequest} extends {@link RequestModel}
 *
 * <p>RemoveWaIdsRequest</p>
 */
public class RemoveWaIdsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Platform")
    private String platform;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WaIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Long> waIds;

    private RemoveWaIdsRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.platform = builder.platform;
        this.waIds = builder.waIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveWaIdsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return platform
     */
    public String getPlatform() {
        return this.platform;
    }

    /**
     * @return waIds
     */
    public java.util.List<Long> getWaIds() {
        return this.waIds;
    }

    public static final class Builder extends Request.Builder<RemoveWaIdsRequest, Builder> {
        private String businessChannel; 
        private String platform; 
        private java.util.List<Long> waIds; 

        private Builder() {
            super();
        } 

        private Builder(RemoveWaIdsRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.platform = request.platform;
            this.waIds = request.waIds;
        } 

        /**
         * <p>The business channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The platform to which the Wuying administrator belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunConsole</p>
         */
        public Builder platform(String platform) {
            this.putQueryParameter("Platform", platform);
            this.platform = platform;
            return this;
        }

        /**
         * <p>The list of IDs of the Wuying administrators to remove.</p>
         * <p>This parameter is required.</p>
         */
        public Builder waIds(java.util.List<Long> waIds) {
            this.putQueryParameter("WaIds", waIds);
            this.waIds = waIds;
            return this;
        }

        @Override
        public RemoveWaIdsRequest build() {
            return new RemoveWaIdsRequest(this);
        } 

    } 

}
