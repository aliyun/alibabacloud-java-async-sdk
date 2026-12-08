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
 * {@link GymAction} extends {@link TeaModel}
 *
 * <p>GymAction</p>
 */
public class GymAction extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("action")
    private String action;

    @com.aliyun.core.annotation.NameInMap("failureReason")
    private String failureReason;

    @com.aliyun.core.annotation.NameInMap("params")
    private java.util.Map<String, ?> params;

    @com.aliyun.core.annotation.NameInMap("result")
    private java.util.Map<String, ?> result;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("triggerId")
    private String triggerId;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    private GymAction(Builder builder) {
        this.action = builder.action;
        this.failureReason = builder.failureReason;
        this.params = builder.params;
        this.result = builder.result;
        this.status = builder.status;
        this.triggerId = builder.triggerId;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GymAction create() {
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
     * @return failureReason
     */
    public String getFailureReason() {
        return this.failureReason;
    }

    /**
     * @return params
     */
    public java.util.Map<String, ?> getParams() {
        return this.params;
    }

    /**
     * @return result
     */
    public java.util.Map<String, ?> getResult() {
        return this.result;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return triggerId
     */
    public String getTriggerId() {
        return this.triggerId;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String action; 
        private String failureReason; 
        private java.util.Map<String, ?> params; 
        private java.util.Map<String, ?> result; 
        private String status; 
        private String triggerId; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(GymAction model) {
            this.action = model.action;
            this.failureReason = model.failureReason;
            this.params = model.params;
            this.result = model.result;
            this.status = model.status;
            this.triggerId = model.triggerId;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The action type name, such as smoke.</p>
         * 
         * <strong>example:</strong>
         * <p>smoke</p>
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * <p>The reason for the action failure. This field is omitted when the action is not in a failed state.</p>
         * 
         * <strong>example:</strong>
         * <p>No trace found for the sample</p>
         */
        public Builder failureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }

        /**
         * <p>The input parameters for the action. Sensitive information is filtered out. This field is optional and is omitted in ListGyms responses or when no parameters are provided.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;force&quot;:false}</p>
         */
        public Builder params(java.util.Map<String, ?> params) {
            this.params = params;
            return this;
        }

        /**
         * <p>The extended results related to the action, such as verifiedAt and traceVerified for smoke. This field is omitted in ListGyms responses or when no results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;verifiedAt&quot;:&quot;2026-11-30T08:45:00Z&quot;,&quot;traceVerified&quot;:true}</p>
         */
        public Builder result(java.util.Map<String, ?> result) {
            this.result = result;
            return this;
        }

        /**
         * <p>The action status. For example, for smoke, valid values are unverified, running, passed, or failed.</p>
         * 
         * <strong>example:</strong>
         * <p>passed</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The trigger ID of the latest action. This field is omitted during automatic runtime promotion.</p>
         * 
         * <strong>example:</strong>
         * <p>smoke-001</p>
         */
        public Builder triggerId(String triggerId) {
            this.triggerId = triggerId;
            return this;
        }

        /**
         * <p>The last update time of the action status in ISO 8601 format. This field is omitted if the action has not been executed or has no timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T08:45:00Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public GymAction build() {
            return new GymAction(this);
        } 

    } 

}
