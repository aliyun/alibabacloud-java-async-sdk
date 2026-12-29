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
 * {@link ListLoopieThreadsResponseBody} extends {@link TeaModel}
 *
 * <p>ListLoopieThreadsResponseBody</p>
 */
public class ListLoopieThreadsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    @com.aliyun.core.annotation.NameInMap("threads")
    private java.util.List<Threads> threads;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private ListLoopieThreadsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.threadId = builder.threadId;
        this.threads = builder.threads;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListLoopieThreadsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
    }

    /**
     * @return threads
     */
    public java.util.List<Threads> getThreads() {
        return this.threads;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private String threadId; 
        private java.util.List<Threads> threads; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(ListLoopieThreadsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.threadId = model.threadId;
            this.threads = model.threads;
            this.total = model.total;
        } 

        /**
         * <p>The maximum number of records to return per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. If this value is not empty, use it as the nextToken parameter in the next request. If this value is not returned or is empty, stop pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>token-example-002</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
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
         * <p>A reserved field. Ignore this field. To read the ID of each session in the list, use the threadId field in the threads array.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-abc123</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        /**
         * <p>The list of sessions on the current page. The list may be empty after filtering. Even so, check the nextToken value.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;threadId&quot;:&quot;thread-abc123&quot;,&quot;title&quot;:&quot;Query dataset&quot;,&quot;status&quot;:&quot;active&quot;,&quot;createTime&quot;:&quot;2026-12-01T08:00:00Z&quot;,&quot;updateTime&quot;:&quot;2026-12-01T08:05:00Z&quot;,&quot;version&quot;:1796112300000000000,&quot;variables&quot;:{&quot;project&quot;:&quot;demo-project&quot;,&quot;workspace&quot;:&quot;demo-workspace&quot;},&quot;attributes&quot;:{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}}]</p>
         */
        public Builder threads(java.util.List<Threads> threads) {
            this.threads = threads;
            return this;
        }

        /**
         * <p>This field is not returned in the current version. Determine whether to continue pagination based on the nextToken value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public ListLoopieThreadsResponseBody build() {
            return new ListLoopieThreadsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListLoopieThreadsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLoopieThreadsResponseBody</p>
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
    /**
     * 
     * {@link ListLoopieThreadsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLoopieThreadsResponseBody</p>
     */
    public static class Threads extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("attributes")
        private java.util.Map<String, String> attributes;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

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

        private Threads(Builder builder) {
            this.attributes = builder.attributes;
            this.createTime = builder.createTime;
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

        public static Threads create() {
            return builder().build();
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
            private String status; 
            private String threadId; 
            private String title; 
            private String updateTime; 
            private Variables variables; 
            private Long version; 

            private Builder() {
            } 

            private Builder(Threads model) {
                this.attributes = model.attributes;
                this.createTime = model.createTime;
                this.status = model.status;
                this.threadId = model.threadId;
                this.title = model.title;
                this.updateTime = model.updateTime;
                this.variables = model.variables;
                this.version = model.version;
            } 

            /**
             * <p>The session attributes. For global assistant sessions, the entry_type attribute is global_assistant. The agentspace and business_region attributes indicate the business workspace and region, respectively.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}</p>
             */
            public Builder attributes(java.util.Map<String, String> attributes) {
                this.attributes = attributes;
                return this;
            }

            /**
             * <p>The time when the session was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T08:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The session status, such as active or archived. Sessions with completed conversations may have the archived status. This field may be empty if the status is not set.</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The session ID.</p>
             * 
             * <strong>example:</strong>
             * <p>thread-abc123</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            /**
             * <p>The session title.</p>
             * 
             * <strong>example:</strong>
             * <p>Query dataset</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The time when the session was last updated.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T08:05:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The information about the project and workspace associated with the session.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;project&quot;:&quot;demo-project&quot;,&quot;workspace&quot;:&quot;demo-workspace&quot;}</p>
             */
            public Builder variables(Variables variables) {
                this.variables = variables;
                return this;
            }

            /**
             * <p>The session version number. The server generates this value when creating or updating a session. The value may be a 19-digit integer. Read this value as a 64-bit signed integer.</p>
             * 
             * <strong>example:</strong>
             * <p>1796112300000000000</p>
             */
            public Builder version(Long version) {
                this.version = version;
                return this;
            }

            public Threads build() {
                return new Threads(this);
            } 

        } 

    }
}
