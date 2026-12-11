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
 * {@link RemoveCollaborationGroupAgentsResponseBody} extends {@link TeaModel}
 *
 * <p>RemoveCollaborationGroupAgentsResponseBody</p>
 */
public class RemoveCollaborationGroupAgentsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("affectedCount")
    private Long affectedCount;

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

    private RemoveCollaborationGroupAgentsResponseBody(Builder builder) {
        this.affectedCount = builder.affectedCount;
        this.code = builder.code;
        this.collaborationGroupId = builder.collaborationGroupId;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveCollaborationGroupAgentsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return affectedCount
     */
    public Long getAffectedCount() {
        return this.affectedCount;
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
        private Long affectedCount; 
        private String code; 
        private String collaborationGroupId; 
        private String message; 
        private String requestId; 
        private Long version; 

        private Builder() {
        } 

        private Builder(RemoveCollaborationGroupAgentsResponseBody model) {
            this.affectedCount = model.affectedCount;
            this.code = model.code;
            this.collaborationGroupId = model.collaborationGroupId;
            this.message = model.message;
            this.requestId = model.requestId;
            this.version = model.version;
        } 

        /**
         * <p>The actual number of digital employees added or removed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder affectedCount(Long affectedCount) {
            this.affectedCount = affectedCount;
            return this;
        }

        /**
         * <p>The business status code. A string value of 200 is returned upon success. Upon failure, an error code is returned to identify the cause.</p>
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
         * <p>The description of the business execution result. Upon failure, this field contains a description to help the caller identify the cause.</p>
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
         * <p>The optimistic lock version of the main table for the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder version(Long version) {
            this.version = version;
            return this;
        }

        public RemoveCollaborationGroupAgentsResponseBody build() {
            return new RemoveCollaborationGroupAgentsResponseBody(this);
        } 

    } 

}
