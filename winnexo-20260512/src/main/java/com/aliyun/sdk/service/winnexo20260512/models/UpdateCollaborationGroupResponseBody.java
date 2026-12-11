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
 * {@link UpdateCollaborationGroupResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateCollaborationGroupResponseBody</p>
 */
public class UpdateCollaborationGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("collaborationGroupId")
    private String collaborationGroupId;

    @com.aliyun.core.annotation.NameInMap("goal")
    private String goal;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("version")
    private Long version;

    private UpdateCollaborationGroupResponseBody(Builder builder) {
        this.code = builder.code;
        this.collaborationGroupId = builder.collaborationGroupId;
        this.goal = builder.goal;
        this.message = builder.message;
        this.name = builder.name;
        this.requestId = builder.requestId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateCollaborationGroupResponseBody create() {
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
     * @return collaborationGroupId
     */
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    /**
     * @return goal
     */
    public String getGoal() {
        return this.goal;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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
        private String code; 
        private String collaborationGroupId; 
        private String goal; 
        private String message; 
        private String name; 
        private String requestId; 
        private Long version; 

        private Builder() {
        } 

        private Builder(UpdateCollaborationGroupResponseBody model) {
            this.code = model.code;
            this.collaborationGroupId = model.collaborationGroupId;
            this.goal = model.goal;
            this.message = model.message;
            this.name = model.name;
            this.requestId = model.requestId;
            this.version = model.version;
        } 

        /**
         * <p>The business status code. Returns the string 200 upon success. Use the error code to identify the cause upon failure.</p>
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
         * <p>The current workspace goal. Empty if not set.</p>
         * 
         * <strong>example:</strong>
         * <p>Follow up on key opportunities weekly</p>
         */
        public Builder goal(String goal) {
            this.goal = goal;
            return this;
        }

        /**
         * <p>The description of the business execution result. Contains a description for the caller to locate the cause upon failure.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The current workspace name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales collaboration workspace</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The tracking ID of the request, used to troubleshoot call issues.</p>
         * 
         * <strong>example:</strong>
         * <p>01900000-0000-7000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The optimistic locking version of the workspace main table.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder version(Long version) {
            this.version = version;
            return this;
        }

        public UpdateCollaborationGroupResponseBody build() {
            return new UpdateCollaborationGroupResponseBody(this);
        } 

    } 

}
