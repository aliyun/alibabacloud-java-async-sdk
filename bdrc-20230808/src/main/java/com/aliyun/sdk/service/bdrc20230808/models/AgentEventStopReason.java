// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bdrc20230808.models;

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
 * {@link AgentEventStopReason} extends {@link TeaModel}
 *
 * <p>AgentEventStopReason</p>
 */
public class AgentEventStopReason extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EventIds")
    private java.util.List<String> eventIds;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private AgentEventStopReason(Builder builder) {
        this.eventIds = builder.eventIds;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AgentEventStopReason create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventIds
     */
    public java.util.List<String> getEventIds() {
        return this.eventIds;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private java.util.List<String> eventIds; 
        private String type; 

        private Builder() {
        } 

        private Builder(AgentEventStopReason model) {
            this.eventIds = model.eventIds;
            this.type = model.type;
        } 

        /**
         * <p>The list of associated event IDs.</p>
         */
        public Builder eventIds(java.util.List<String> eventIds) {
            this.eventIds = eventIds;
            return this;
        }

        /**
         * <p>The type.</p>
         * 
         * <strong>example:</strong>
         * <p>requires_action</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public AgentEventStopReason build() {
            return new AgentEventStopReason(this);
        } 

    } 

}
