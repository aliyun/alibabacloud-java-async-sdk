// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link DeleteAgentSessionResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteAgentSessionResponseBody</p>
 */
public class DeleteAgentSessionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("deleted")
    private Boolean deleted;

    @com.aliyun.core.annotation.NameInMap("detail")
    private java.util.Map<String, ?> detail;

    @com.aliyun.core.annotation.NameInMap("env")
    private String env;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("sessionId")
    private String sessionId;

    private DeleteAgentSessionResponseBody(Builder builder) {
        this.code = builder.code;
        this.deleted = builder.deleted;
        this.detail = builder.detail;
        this.env = builder.env;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.sessionId = builder.sessionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAgentSessionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return deleted
     */
    public Boolean getDeleted() {
        return this.deleted;
    }

    /**
     * @return detail
     */
    public java.util.Map<String, ?> getDetail() {
        return this.detail;
    }

    /**
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    public static final class Builder {
        private String code; 
        private Boolean deleted; 
        private java.util.Map<String, ?> detail; 
        private String env; 
        private String message; 
        private String requestId; 
        private String sessionId; 

        private Builder() {
        } 

        private Builder(DeleteAgentSessionResponseBody model) {
            this.code = model.code;
            this.deleted = model.deleted;
            this.detail = model.detail;
            this.env = model.env;
            this.message = model.message;
            this.requestId = model.requestId;
            this.sessionId = model.sessionId;
        } 

        /**
         * <p>The POP response code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>Indicates whether the CodeAgent sandbox session was successfully deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder deleted(Boolean deleted) {
            this.deleted = deleted;
            return this;
        }

        /**
         * <p>The details of the deletion result returned by CodeAgent.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;success&quot;:true,&quot;message&quot;:&quot;Session exampleSessionId was deleted (state=Conv Idle, sandbox=sandbox-example)&quot;}</p>
         */
        public Builder detail(java.util.Map<String, ?> detail) {
            this.detail = detail;
            return this;
        }

        /**
         * <p>The identifier of the CodeAgent environment where the delete operation was actually performed.</p>
         * 
         * <strong>example:</strong>
         * <p>prod</p>
         */
        public Builder env(String env) {
            this.env = env;
            return this;
        }

        /**
         * <p>The response message. The value is success if the request is successful, or an error description if the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID, used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the session for which the delete operation was performed.</p>
         * 
         * <strong>example:</strong>
         * <p>exampleSessionId</p>
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public DeleteAgentSessionResponseBody build() {
            return new DeleteAgentSessionResponseBody(this);
        } 

    } 

}
