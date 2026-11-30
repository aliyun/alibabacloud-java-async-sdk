// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930.models;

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
 * {@link AppOpenAckRequest} extends {@link RequestModel}
 *
 * <p>AppOpenAckRequest</p>
 */
public class AppOpenAckRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Ack")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ack;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AsyncMethod")
    @com.aliyun.core.annotation.Validation(required = true)
    private String asyncMethod;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceId;

    private AppOpenAckRequest(Builder builder) {
        super(builder);
        this.ack = builder.ack;
        this.appName = builder.appName;
        this.asyncMethod = builder.asyncMethod;
        this.region = builder.region;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.serviceId = builder.serviceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AppOpenAckRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ack
     */
    public String getAck() {
        return this.ack;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return asyncMethod
     */
    public String getAsyncMethod() {
        return this.asyncMethod;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return serviceId
     */
    public String getServiceId() {
        return this.serviceId;
    }

    public static final class Builder extends Request.Builder<AppOpenAckRequest, Builder> {
        private String ack; 
        private String appName; 
        private String asyncMethod; 
        private String region; 
        private Long resourceOwnerId; 
        private String serviceId; 

        private Builder() {
            super();
        } 

        private Builder(AppOpenAckRequest request) {
            super(request);
            this.ack = request.ack;
            this.appName = request.appName;
            this.asyncMethod = request.asyncMethod;
            this.region = request.region;
            this.resourceOwnerId = request.resourceOwnerId;
            this.serviceId = request.serviceId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder ack(String ack) {
            this.putQueryParameter("Ack", ack);
            this.ack = ack;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder appName(String appName) {
            this.putQueryParameter("AppName", appName);
            this.appName = appName;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder asyncMethod(String asyncMethod) {
            this.putQueryParameter("AsyncMethod", asyncMethod);
            this.asyncMethod = asyncMethod;
            return this;
        }

        /**
         * Region.
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder serviceId(String serviceId) {
            this.putQueryParameter("ServiceId", serviceId);
            this.serviceId = serviceId;
            return this;
        }

        @Override
        public AppOpenAckRequest build() {
            return new AppOpenAckRequest(this);
        } 

    } 

}
