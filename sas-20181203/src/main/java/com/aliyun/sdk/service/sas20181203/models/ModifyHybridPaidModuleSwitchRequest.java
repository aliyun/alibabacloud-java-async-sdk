// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ModifyHybridPaidModuleSwitchRequest} extends {@link RequestModel}
 *
 * <p>ModifyHybridPaidModuleSwitchRequest</p>
 */
public class ModifyHybridPaidModuleSwitchRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HybridSwitch")
    private Integer hybridSwitch;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    private ModifyHybridPaidModuleSwitchRequest(Builder builder) {
        super(builder);
        this.hybridSwitch = builder.hybridSwitch;
        this.instanceId = builder.instanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyHybridPaidModuleSwitchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return hybridSwitch
     */
    public Integer getHybridSwitch() {
        return this.hybridSwitch;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    public static final class Builder extends Request.Builder<ModifyHybridPaidModuleSwitchRequest, Builder> {
        private Integer hybridSwitch; 
        private String instanceId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyHybridPaidModuleSwitchRequest request) {
            super(request);
            this.hybridSwitch = request.hybridSwitch;
            this.instanceId = request.instanceId;
        } 

        /**
         * <p>The switch for the hybrid billing feature. Valid values:</p>
         * <p><strong>0</strong>: Disabled.</p>
         * <p><strong>1</strong>: Enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder hybridSwitch(Integer hybridSwitch) {
            this.putQueryParameter("HybridSwitch", hybridSwitch);
            this.hybridSwitch = hybridSwitch;
            return this;
        }

        /**
         * <p>The hybrid billing instance ID.</p>
         * <blockquote>
         * <p>You can invoke the DescribeVersionConfig operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>sas-b5***</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        @Override
        public ModifyHybridPaidModuleSwitchRequest build() {
            return new ModifyHybridPaidModuleSwitchRequest(this);
        } 

    } 

}
