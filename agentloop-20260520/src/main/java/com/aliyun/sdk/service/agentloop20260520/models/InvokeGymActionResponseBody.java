// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link InvokeGymActionResponseBody} extends {@link TeaModel}
 *
 * <p>InvokeGymActionResponseBody</p>
 */
public class InvokeGymActionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("action")
    private String action;

    @com.aliyun.core.annotation.NameInMap("gym")
    private Gym gym;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("triggerId")
    private String triggerId;

    private InvokeGymActionResponseBody(Builder builder) {
        this.action = builder.action;
        this.gym = builder.gym;
        this.requestId = builder.requestId;
        this.triggerId = builder.triggerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InvokeGymActionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * @return gym
     */
    public Gym getGym() {
        return this.gym;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return triggerId
     */
    public String getTriggerId() {
        return this.triggerId;
    }

    public static final class Builder {
        private String action; 
        private Gym gym; 
        private String requestId; 
        private String triggerId; 

        private Builder() {
        } 

        private Builder(InvokeGymActionResponseBody model) {
            this.action = model.action;
            this.gym = model.gym;
            this.requestId = model.requestId;
            this.triggerId = model.triggerId;
        } 

        /**
         * <p>The name of the accepted gym action.</p>
         * 
         * <strong>example:</strong>
         * <p>smoke</p>
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * <p>The snapshot of the gym resource after the action is accepted. The assets are omitted.</p>
         */
        public Builder gym(Gym gym) {
            this.gym = gym;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The trigger ID of the current action. You can use this ID to query the execution result in the gym.actions list of the GetGym response.</p>
         * 
         * <strong>example:</strong>
         * <p>smoke-001</p>
         */
        public Builder triggerId(String triggerId) {
            this.triggerId = triggerId;
            return this;
        }

        public InvokeGymActionResponseBody build() {
            return new InvokeGymActionResponseBody(this);
        } 

    } 

}
