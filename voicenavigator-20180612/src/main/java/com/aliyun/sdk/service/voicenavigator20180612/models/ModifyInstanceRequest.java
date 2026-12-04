// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.voicenavigator20180612.models;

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
 * {@link ModifyInstanceRequest} extends {@link RequestModel}
 *
 * <p>ModifyInstanceRequest</p>
 */
public class ModifyInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Concurrency")
    private Long concurrency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SharedConcurrencyEnabled")
    private Boolean sharedConcurrencyEnabled;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SharedHybridConcurrencyEnabled")
    private Boolean sharedHybridConcurrencyEnabled;

    private ModifyInstanceRequest(Builder builder) {
        super(builder);
        this.concurrency = builder.concurrency;
        this.description = builder.description;
        this.instanceId = builder.instanceId;
        this.name = builder.name;
        this.sharedConcurrencyEnabled = builder.sharedConcurrencyEnabled;
        this.sharedHybridConcurrencyEnabled = builder.sharedHybridConcurrencyEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return concurrency
     */
    public Long getConcurrency() {
        return this.concurrency;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return sharedConcurrencyEnabled
     */
    public Boolean getSharedConcurrencyEnabled() {
        return this.sharedConcurrencyEnabled;
    }

    /**
     * @return sharedHybridConcurrencyEnabled
     */
    public Boolean getSharedHybridConcurrencyEnabled() {
        return this.sharedHybridConcurrencyEnabled;
    }

    public static final class Builder extends Request.Builder<ModifyInstanceRequest, Builder> {
        private Long concurrency; 
        private String description; 
        private String instanceId; 
        private String name; 
        private Boolean sharedConcurrencyEnabled; 
        private Boolean sharedHybridConcurrencyEnabled; 

        private Builder() {
            super();
        } 

        private Builder(ModifyInstanceRequest request) {
            super(request);
            this.concurrency = request.concurrency;
            this.description = request.description;
            this.instanceId = request.instanceId;
            this.name = request.name;
            this.sharedConcurrencyEnabled = request.sharedConcurrencyEnabled;
            this.sharedHybridConcurrencyEnabled = request.sharedHybridConcurrencyEnabled;
        } 

        /**
         * <p>The maximum concurrency of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder concurrency(Long concurrency) {
            this.putQueryParameter("Concurrency", concurrency);
            this.concurrency = concurrency;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Description</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12f407b22cbe4890ac595f09985848d5</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample resource</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>Specifies whether to enable subscription sharing at the current level. This setting is independent of the hybrid sharing setting, and valid script values are controlled by the corresponding setting of the parent instance. If this parameter is not specified, the value remains unchanged. An explicit value of false takes effect.</p>
         */
        public Builder sharedConcurrencyEnabled(Boolean sharedConcurrencyEnabled) {
            this.putQueryParameter("SharedConcurrencyEnabled", sharedConcurrencyEnabled);
            this.sharedConcurrencyEnabled = sharedConcurrencyEnabled;
            return this;
        }

        /**
         * <p>Specifies whether to enable hybrid sharing at the current level. This setting takes effect only for HYBRID, and valid script values are controlled by the corresponding setting of the parent instance. If this parameter is not specified, the value remains unchanged. An explicit value of false takes effect.</p>
         */
        public Builder sharedHybridConcurrencyEnabled(Boolean sharedHybridConcurrencyEnabled) {
            this.putQueryParameter("SharedHybridConcurrencyEnabled", sharedHybridConcurrencyEnabled);
            this.sharedHybridConcurrencyEnabled = sharedHybridConcurrencyEnabled;
            return this;
        }

        @Override
        public ModifyInstanceRequest build() {
            return new ModifyInstanceRequest(this);
        } 

    } 

}
