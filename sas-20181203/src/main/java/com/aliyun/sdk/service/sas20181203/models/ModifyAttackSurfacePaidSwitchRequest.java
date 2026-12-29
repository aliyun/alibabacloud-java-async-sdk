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
 * {@link ModifyAttackSurfacePaidSwitchRequest} extends {@link RequestModel}
 *
 * <p>ModifyAttackSurfacePaidSwitchRequest</p>
 */
public class ModifyAttackSurfacePaidSwitchRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TotalSwitch")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer totalSwitch;

    private ModifyAttackSurfacePaidSwitchRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.totalSwitch = builder.totalSwitch;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyAttackSurfacePaidSwitchRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return totalSwitch
     */
    public Integer getTotalSwitch() {
        return this.totalSwitch;
    }

    public static final class Builder extends Request.Builder<ModifyAttackSurfacePaidSwitchRequest, Builder> {
        private String instanceId; 
        private Integer totalSwitch; 

        private Builder() {
            super();
        } 

        private Builder(ModifyAttackSurfacePaidSwitchRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.totalSwitch = request.totalSwitch;
        } 

        /**
         * <p>The ID of the Attack Surface Management (ASM) instance. Subscription instances (with the as- or asm- prefix) and pay-as-you-go instances (with the asm-postpaid- prefix) are supported. The system automatically routes requests based on the prefix.</p>
         * <blockquote>
         * <p>You can call the GetAttackSurfaceConfig operation to query the instance ID.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>asm-inst-001</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The master switch for elastic metering. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.
         * The switch is enabled only when the value is set to 1. Any other value is processed as 0 (Disabled).</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalSwitch(Integer totalSwitch) {
            this.putQueryParameter("TotalSwitch", totalSwitch);
            this.totalSwitch = totalSwitch;
            return this;
        }

        @Override
        public ModifyAttackSurfacePaidSwitchRequest build() {
            return new ModifyAttackSurfacePaidSwitchRequest(this);
        } 

    } 

}
