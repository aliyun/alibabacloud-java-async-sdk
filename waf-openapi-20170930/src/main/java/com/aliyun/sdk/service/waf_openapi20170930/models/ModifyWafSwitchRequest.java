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
 * {@link ModifyWafSwitchRequest} extends {@link RequestModel}
 *
 * <p>ModifyWafSwitchRequest</p>
 */
public class ModifyWafSwitchRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Caller")
    @com.aliyun.core.annotation.Validation(required = true)
    private String caller;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceOn")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer serviceOn;

    private ModifyWafSwitchRequest(Builder builder) {
        super(builder);
        this.caller = builder.caller;
        this.domain = builder.domain;
        this.instanceId = builder.instanceId;
        this.region = builder.region;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.serviceOn = builder.serviceOn;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyWafSwitchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return caller
     */
    public String getCaller() {
        return this.caller;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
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
     * @return serviceOn
     */
    public Integer getServiceOn() {
        return this.serviceOn;
    }

    public static final class Builder extends Request.Builder<ModifyWafSwitchRequest, Builder> {
        private String caller; 
        private String domain; 
        private String instanceId; 
        private String region; 
        private Long resourceOwnerId; 
        private Integer serviceOn; 

        private Builder() {
            super();
        } 

        private Builder(ModifyWafSwitchRequest request) {
            super(request);
            this.caller = request.caller;
            this.domain = request.domain;
            this.instanceId = request.instanceId;
            this.region = request.region;
            this.resourceOwnerId = request.resourceOwnerId;
            this.serviceOn = request.serviceOn;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder caller(String caller) {
            this.putQueryParameter("Caller", caller);
            this.caller = caller;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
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
        public Builder serviceOn(Integer serviceOn) {
            this.putQueryParameter("ServiceOn", serviceOn);
            this.serviceOn = serviceOn;
            return this;
        }

        @Override
        public ModifyWafSwitchRequest build() {
            return new ModifyWafSwitchRequest(this);
        } 

    } 

}
