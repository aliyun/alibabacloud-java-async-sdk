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
 * {@link SetCollaborationGroupBusinessScopeResponseBody} extends {@link TeaModel}
 *
 * <p>SetCollaborationGroupBusinessScopeResponseBody</p>
 */
public class SetCollaborationGroupBusinessScopeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("collaborationGroupId")
    private String collaborationGroupId;

    @com.aliyun.core.annotation.NameInMap("mappingStatus")
    private String mappingStatus;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("scopeVersion")
    private Long scopeVersion;

    private SetCollaborationGroupBusinessScopeResponseBody(Builder builder) {
        this.code = builder.code;
        this.collaborationGroupId = builder.collaborationGroupId;
        this.mappingStatus = builder.mappingStatus;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.scopeVersion = builder.scopeVersion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetCollaborationGroupBusinessScopeResponseBody create() {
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
     * @return mappingStatus
     */
    public String getMappingStatus() {
        return this.mappingStatus;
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
     * @return scopeVersion
     */
    public Long getScopeVersion() {
        return this.scopeVersion;
    }

    public static final class Builder {
        private String code; 
        private String collaborationGroupId; 
        private String mappingStatus; 
        private String message; 
        private String requestId; 
        private Long scopeVersion; 

        private Builder() {
        } 

        private Builder(SetCollaborationGroupBusinessScopeResponseBody model) {
            this.code = model.code;
            this.collaborationGroupId = model.collaborationGroupId;
            this.mappingStatus = model.mappingStatus;
            this.message = model.message;
            this.requestId = model.requestId;
            this.scopeVersion = model.scopeVersion;
        } 

        /**
         * <p>The business status code. Returns the string 200 upon success, or an error code to identify the cause upon failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The ID of the collaboration space, such as cg_123456.</p>
         * 
         * <strong>example:</strong>
         * <p>cg_123456</p>
         */
        public Builder collaborationGroupId(String collaborationGroupId) {
            this.collaborationGroupId = collaborationGroupId;
            return this;
        }

        /**
         * <p>The synchronization status of row and column permission mappings.</p>
         * 
         * <strong>example:</strong>
         * <p>MAPPED</p>
         */
        public Builder mappingStatus(String mappingStatus) {
            this.mappingStatus = mappingStatus;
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
         * <p>The version of the business scope after saving.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder scopeVersion(Long scopeVersion) {
            this.scopeVersion = scopeVersion;
            return this;
        }

        public SetCollaborationGroupBusinessScopeResponseBody build() {
            return new SetCollaborationGroupBusinessScopeResponseBody(this);
        } 

    } 

}
