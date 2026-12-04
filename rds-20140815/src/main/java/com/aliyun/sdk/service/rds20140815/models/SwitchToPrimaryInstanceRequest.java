// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link SwitchToPrimaryInstanceRequest} extends {@link RequestModel}
 *
 * <p>SwitchToPrimaryInstanceRequest</p>
 */
public class SwitchToPrimaryInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EffectiveTime")
    private String effectiveTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ForceSwitch")
    private Boolean forceSwitch;

    private SwitchToPrimaryInstanceRequest(Builder builder) {
        super(builder);
        this.DBInstanceId = builder.DBInstanceId;
        this.effectiveTime = builder.effectiveTime;
        this.forceSwitch = builder.forceSwitch;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SwitchToPrimaryInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return effectiveTime
     */
    public String getEffectiveTime() {
        return this.effectiveTime;
    }

    /**
     * @return forceSwitch
     */
    public Boolean getForceSwitch() {
        return this.forceSwitch;
    }

    public static final class Builder extends Request.Builder<SwitchToPrimaryInstanceRequest, Builder> {
        private String DBInstanceId; 
        private String effectiveTime; 
        private Boolean forceSwitch; 

        private Builder() {
            super();
        } 

        private Builder(SwitchToPrimaryInstanceRequest request) {
            super(request);
            this.DBInstanceId = request.DBInstanceId;
            this.effectiveTime = request.effectiveTime;
            this.forceSwitch = request.forceSwitch;
        } 

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rd-7xv8f2zcia0e4****</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The effective period. Valid values:</p>
         * <ul>
         * <li><strong>Immediate</strong>: Execute immediately.</li>
         * <li><strong>MaintainTime</strong>: Execute within the maintenance window.</li>
         * </ul>
         * <p>Default value: <strong>Immediate</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>Immediate</p>
         */
        public Builder effectiveTime(String effectiveTime) {
            this.putQueryParameter("EffectiveTime", effectiveTime);
            this.effectiveTime = effectiveTime;
            return this;
        }

        /**
         * <p>The switchover method. Valid values:</p>
         * <p><strong>true</strong>: forcible switchover.</p>
         * <p><strong>false</strong>: normal switchover.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder forceSwitch(Boolean forceSwitch) {
            this.putQueryParameter("ForceSwitch", forceSwitch);
            this.forceSwitch = forceSwitch;
            return this;
        }

        @Override
        public SwitchToPrimaryInstanceRequest build() {
            return new SwitchToPrimaryInstanceRequest(this);
        } 

    } 

}
