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
 * {@link GetAgentSessionResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentSessionResponseBody</p>
 */
public class GetAgentSessionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetAgentSessionResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentSessionResponseBody create() {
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

        private Builder(GetAgentSessionResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The session details.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>700683DE-***-7DF9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetAgentSessionResponseBody build() {
            return new GetAgentSessionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentSessionResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentSessionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArchivedTime")
        private Long archivedTime;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private Long createdTime;

        @com.aliyun.core.annotation.NameInMap("LastMessageTime")
        private Long lastMessageTime;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        private Data(Builder builder) {
            this.archivedTime = builder.archivedTime;
            this.createdTime = builder.createdTime;
            this.lastMessageTime = builder.lastMessageTime;
            this.sessionId = builder.sessionId;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return archivedTime
         */
        public Long getArchivedTime() {
            return this.archivedTime;
        }

        /**
         * @return createdTime
         */
        public Long getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return lastMessageTime
         */
        public Long getLastMessageTime() {
            return this.lastMessageTime;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private Long archivedTime; 
            private Long createdTime; 
            private Long lastMessageTime; 
            private String sessionId; 
            private String title; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.archivedTime = model.archivedTime;
                this.createdTime = model.createdTime;
                this.lastMessageTime = model.lastMessageTime;
                this.sessionId = model.sessionId;
                this.title = model.title;
            } 

            /**
             * <p>The archiving time in epoch seconds. A value of 0 indicates that the session is not archived.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder archivedTime(Long archivedTime) {
                this.archivedTime = archivedTime;
                return this;
            }

            /**
             * <p>The creation time in epoch seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1764835200</p>
             */
            public Builder createdTime(Long createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The last message time in epoch seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1764835200</p>
             */
            public Builder lastMessageTime(Long lastMessageTime) {
                this.lastMessageTime = lastMessageTime;
                return this;
            }

            /**
             * <p>The session ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sess_00***i62s</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>The session title.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS file *** consultation</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
