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
 * {@link SendAgentMessageResponseBody} extends {@link TeaModel}
 *
 * <p>SendAgentMessageResponseBody</p>
 */
public class SendAgentMessageResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SendAgentMessageResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendAgentMessageResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SendAgentMessageResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>700683DE-***-7DF9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SendAgentMessageResponseBody build() {
            return new SendAgentMessageResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SendAgentMessageResponseBody} extends {@link TeaModel}
     *
     * <p>SendAgentMessageResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EventId")
        private String eventId;

        private Data(Builder builder) {
            this.eventId = builder.eventId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return eventId
         */
        public String getEventId() {
            return this.eventId;
        }

        public static final class Builder {
            private String eventId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.eventId = model.eventId;
            } 

            /**
             * <p>The event ID of the user message.</p>
             * 
             * <strong>example:</strong>
             * <p>evt_00***2gh8</p>
             */
            public Builder eventId(String eventId) {
                this.eventId = eventId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
