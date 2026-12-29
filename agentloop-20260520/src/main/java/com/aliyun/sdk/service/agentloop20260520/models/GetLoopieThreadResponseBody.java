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
 * {@link GetLoopieThreadResponseBody} extends {@link TeaModel}
 *
 * <p>GetLoopieThreadResponseBody</p>
 */
public class GetLoopieThreadResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("attributes")
    private java.util.Map<String, String> attributes;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    @com.aliyun.core.annotation.NameInMap("variables")
    private Variables variables;

    @com.aliyun.core.annotation.NameInMap("version")
    private Long version;

    private GetLoopieThreadResponseBody(Builder builder) {
        this.attributes = builder.attributes;
        this.createTime = builder.createTime;
        this.requestId = builder.requestId;
        this.status = builder.status;
        this.threadId = builder.threadId;
        this.title = builder.title;
        this.updateTime = builder.updateTime;
        this.variables = builder.variables;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLoopieThreadResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attributes
     */
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    /**
     * @return variables
     */
    public Variables getVariables() {
        return this.variables;
    }

    /**
     * @return version
     */
    public Long getVersion() {
        return this.version;
    }

    public static final class Builder {
        private java.util.Map<String, String> attributes; 
        private String createTime; 
        private String requestId; 
        private String status; 
        private String threadId; 
        private String title; 
        private String updateTime; 
        private Variables variables; 
        private Long version; 

        private Builder() {
        } 

        private Builder(GetLoopieThreadResponseBody model) {
            this.attributes = model.attributes;
            this.createTime = model.createTime;
            this.requestId = model.requestId;
            this.status = model.status;
            this.threadId = model.threadId;
            this.title = model.title;
            this.updateTime = model.updateTime;
            this.variables = model.variables;
            this.version = model.version;
        } 

        /**
         * <p>The thread attributes. For a global assistant thread, the entry_type is global_assistant. The agentspace and business_region fields represent the business workspace and region, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}</p>
         */
        public Builder attributes(java.util.Map<String, String> attributes) {
            this.attributes = attributes;
            return this;
        }

        /**
         * <p>The time when the thread was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:00:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The thread status, such as active or archived. The status of a thread with completed conversations may be archived. If the status is not set, this field may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The thread ID.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-abc123</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        /**
         * <p>The thread title.</p>
         * 
         * <strong>example:</strong>
         * <p>Query dataset</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * <p>The time when the thread was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T08:05:00Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The project and workspace information associated with the thread.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;project&quot;:&quot;demo-project&quot;,&quot;workspace&quot;:&quot;demo-workspace&quot;}</p>
         */
        public Builder variables(Variables variables) {
            this.variables = variables;
            return this;
        }

        /**
         * <p>The thread version number. The server generates this value when a thread is created or updated. The value may be a 19-digit integer. Read this value as a 64-bit signed integer.</p>
         * 
         * <strong>example:</strong>
         * <p>1796112300000000000</p>
         */
        public Builder version(Long version) {
            this.version = version;
            return this;
        }

        public GetLoopieThreadResponseBody build() {
            return new GetLoopieThreadResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetLoopieThreadResponseBody} extends {@link TeaModel}
     *
     * <p>GetLoopieThreadResponseBody</p>
     */
    public static class Variables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Variables(Builder builder) {
            this.project = builder.project;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Variables create() {
            return builder().build();
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String project; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Variables model) {
                this.project = model.project;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The project name.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The workspace name.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-workspace</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Variables build() {
                return new Variables(this);
            } 

        } 

    }
}
