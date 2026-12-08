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
 * {@link SubmitAgentToolResultResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitAgentToolResultResponseBody</p>
 */
public class SubmitAgentToolResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SubmitAgentToolResultResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitAgentToolResultResponseBody create() {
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

        private Builder(SubmitAgentToolResultResponseBody model) {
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
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>700683DE-***-7DF9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SubmitAgentToolResultResponseBody build() {
            return new SubmitAgentToolResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitAgentToolResultResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitAgentToolResultResponseBody</p>
     */
    public static class Content extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Text")
        private String text;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Content(Builder builder) {
            this.text = builder.text;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Content create() {
            return builder().build();
        }

        /**
         * @return text
         */
        public String getText() {
            return this.text;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String text; 
            private String type; 

            private Builder() {
            } 

            private Builder(Content model) {
                this.text = model.text;
                this.type = model.type;
            } 

            /**
             * <p>The text content.</p>
             * 
             * <strong>example:</strong>
             * <p>Select Option 1: Use the basic edition of Cloud Backup for ECS file backup</p>
             */
            public Builder text(String text) {
                this.text = text;
                return this;
            }

            /**
             * <p>The content block type.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Content build() {
                return new Content(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitAgentToolResultResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitAgentToolResultResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private java.util.List<Content> content;

        @com.aliyun.core.annotation.NameInMap("CustomToolUseId")
        private String customToolUseId;

        @com.aliyun.core.annotation.NameInMap("EventId")
        private String eventId;

        @com.aliyun.core.annotation.NameInMap("IsError")
        private Boolean isError;

        @com.aliyun.core.annotation.NameInMap("ModelRequestStartId")
        private String modelRequestStartId;

        @com.aliyun.core.annotation.NameInMap("ProcessedTime")
        private Long processedTime;

        @com.aliyun.core.annotation.NameInMap("SessionId")
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Data(Builder builder) {
            this.content = builder.content;
            this.customToolUseId = builder.customToolUseId;
            this.eventId = builder.eventId;
            this.isError = builder.isError;
            this.modelRequestStartId = builder.modelRequestStartId;
            this.processedTime = builder.processedTime;
            this.sessionId = builder.sessionId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public java.util.List<Content> getContent() {
            return this.content;
        }

        /**
         * @return customToolUseId
         */
        public String getCustomToolUseId() {
            return this.customToolUseId;
        }

        /**
         * @return eventId
         */
        public String getEventId() {
            return this.eventId;
        }

        /**
         * @return isError
         */
        public Boolean getIsError() {
            return this.isError;
        }

        /**
         * @return modelRequestStartId
         */
        public String getModelRequestStartId() {
            return this.modelRequestStartId;
        }

        /**
         * @return processedTime
         */
        public Long getProcessedTime() {
            return this.processedTime;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private java.util.List<Content> content; 
            private String customToolUseId; 
            private String eventId; 
            private Boolean isError; 
            private String modelRequestStartId; 
            private Long processedTime; 
            private String sessionId; 
            private String type; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.content = model.content;
                this.customToolUseId = model.customToolUseId;
                this.eventId = model.eventId;
                this.isError = model.isError;
                this.modelRequestStartId = model.modelRequestStartId;
                this.processedTime = model.processedTime;
                this.sessionId = model.sessionId;
                this.type = model.type;
            } 

            /**
             * <p>The list of message content blocks.</p>
             */
            public Builder content(java.util.List<Content> content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The event ID of the associated custom tool calling invoke.</p>
             * 
             * <strong>example:</strong>
             * <p>evt_00***2gh8</p>
             */
            public Builder customToolUseId(String customToolUseId) {
                this.customToolUseId = customToolUseId;
                return this;
            }

            /**
             * <p>The event ID.</p>
             * 
             * <strong>example:</strong>
             * <p>evt_00***2gh8</p>
             */
            public Builder eventId(String eventId) {
                this.eventId = eventId;
                return this;
            }

            /**
             * <p>Indicates whether an execution error occurred.</p>
             */
            public Builder isError(Boolean isError) {
                this.isError = isError;
                return this;
            }

            /**
             * <p>The event ID of the associated model_request_start event.</p>
             * 
             * <strong>example:</strong>
             * <p>evt_01***d914</p>
             */
            public Builder modelRequestStartId(String modelRequestStartId) {
                this.modelRequestStartId = modelRequestStartId;
                return this;
            }

            /**
             * <p>The time when the event processing was completed, in epoch seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1764835200</p>
             */
            public Builder processedTime(Long processedTime) {
                this.processedTime = processedTime;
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
             * <p>The event type.</p>
             * 
             * <strong>example:</strong>
             * <p>user.custom_tool_result</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
