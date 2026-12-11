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
 * {@link UpdateCollaborationGroupAgentsResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateCollaborationGroupAgentsResponseBody</p>
 */
public class UpdateCollaborationGroupAgentsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentNames")
    private java.util.List<String> agentNames;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("collaborationGroupId")
    private String collaborationGroupId;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("version")
    private Long version;

    private UpdateCollaborationGroupAgentsResponseBody(Builder builder) {
        this.agentNames = builder.agentNames;
        this.code = builder.code;
        this.collaborationGroupId = builder.collaborationGroupId;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCollaborationGroupAgentsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentNames
     */
    public java.util.List<String> getAgentNames() {
        return this.agentNames;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return collaborationGroupId
     */
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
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
     * @return version
     */
    public Long getVersion() {
        return this.version;
    }

    public static final class Builder {
        private java.util.List<String> agentNames; 
        private String code; 
        private String collaborationGroupId; 
        private String message; 
        private String requestId; 
        private Long version; 

        private Builder() {
        } 

        private Builder(UpdateCollaborationGroupAgentsResponseBody model) {
            this.agentNames = model.agentNames;
            this.code = model.code;
            this.collaborationGroupId = model.collaborationGroupId;
            this.message = model.message;
            this.requestId = model.requestId;
            this.version = model.version;
        } 

        /**
         * <p>The complete list of technical names of the digital employees after the update.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales_assistant&quot;]</p>
         */
        public Builder agentNames(java.util.List<String> agentNames) {
            this.agentNames = agentNames;
            return this;
        }

        /**
         * <p>The business status code. A string value of 200 is returned for success. For failures, use the error code to identify the cause.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The ID of the collaboration workspace, such as cg_123456.</p>
         * 
         * <strong>example:</strong>
         * <p>cg_123456</p>
         */
        public Builder collaborationGroupId(String collaborationGroupId) {
            this.collaborationGroupId = collaborationGroupId;
            return this;
        }

        /**
         * <p>The description of the business execution result. For failures, this field contains a description to help the caller locate the cause.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The tracking ID of the request, which is used to troubleshoot call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>01900000-0000-7000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The optimistic lock version of the workspace main table.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder version(Long version) {
            this.version = version;
            return this;
        }

        public UpdateCollaborationGroupAgentsResponseBody build() {
            return new UpdateCollaborationGroupAgentsResponseBody(this);
        } 

    } 

}
