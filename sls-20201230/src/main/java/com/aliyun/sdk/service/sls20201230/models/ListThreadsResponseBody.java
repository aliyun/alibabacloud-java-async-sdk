// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ListThreadsResponseBody} extends {@link TeaModel}
 *
 * <p>ListThreadsResponseBody</p>
 */
public class ListThreadsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("threadId")
    private String threadId;

    @com.aliyun.core.annotation.NameInMap("threads")
    private java.util.List<Threads> threads;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListThreadsResponseBody(Builder builder) {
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

    public static ListThreadsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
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
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Long maxResults; 
        private String nextToken; 
        private String requestId; 
        private String threadId; 
        private java.util.List<Threads> threads; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListThreadsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.threadId = model.threadId;
            this.threads = model.threads;
            this.total = model.total;
        } 

        /**
         * <p>The actual number of threads returned per page in the current query. This value is the same as the maxResults value in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination cursor for the next page. This field is not returned if no more results are available.</p>
         * 
         * <strong>example:</strong>
         * <p>e81493d42a7d212810e0ac****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request. You can use this ID to locate the call during troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>5B0A6B60BB6EE39764D458B5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>A reserved field for compatibility. This field is usually not returned. To obtain the thread list, read the threads field.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-tiirv9-irwdoal8t4rm</p>
         */
        public Builder threadId(String threadId) {
            this.threadId = threadId;
            return this;
        }

        /**
         * <p>The list of threads returned in the current response. The list contains up to maxResults threads. If no threads meet the conditions, an empty array is returned.</p>
         */
        public Builder threads(java.util.List<Threads> threads) {
            this.threads = threads;
            return this;
        }

        /**
         * <p>The total number of threads that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListThreadsResponseBody build() {
            return new ListThreadsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListThreadsResponseBody} extends {@link TeaModel}
     *
     * <p>ListThreadsResponseBody</p>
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
             * <p>The name of the Simple Log Service project associated with the thread.</p>
             * 
             * <strong>example:</strong>
             * <p>etl-dev</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The name of the workspace associated with the thread.</p>
             * 
             * <strong>example:</strong>
             * <p>order-workspace</p>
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
     * {@link ListThreadsResponseBody} extends {@link TeaModel}
     *
     * <p>ListThreadsResponseBody</p>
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
             * <p>The custom attributes of the thread. Both keys and values are strings.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;date&quot;:&quot;2026-08&quot;}</p>
             */
            public Builder attributes(java.util.Map<String, String> attributes) {
                this.attributes = attributes;
                return this;
            }

            /**
             * <p>The time when the thread was created. The time is in the ISO 8601 format with a time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-14T10:00:03+08:00</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The status of the thread. Valid values: active (the conversation can be continued), archived (the thread is archived), suspended (the thread is paused and waiting for additional input), failed (the execution failed), and cancelled (the thread is cancelled).</p>
             * 
             * <strong>example:</strong>
             * <p>active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the thread. You can use this ID to initiate a conversation, or query, modify, or delete the thread.</p>
             * 
             * <strong>example:</strong>
             * <p>thread-tiirv9-irwdoal8t4rm</p>
             */
            public Builder threadId(String threadId) {
                this.threadId = threadId;
                return this;
            }

            /**
             * <p>The title of the thread. The title is generated by the service based on the conversation content. You can modify the title by calling UpdateThread.</p>
             * 
             * <strong>example:</strong>
             * <p>Troubleshooting abnormal order volume</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The time when the thread was last updated. The format is the same as createTime.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-14T11:20:35+08:00</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The context variables of the thread.</p>
             */
            public Builder variables(Variables variables) {
                this.variables = variables;
                return this;
            }

            /**
             * <p>The version number of the thread. This number indicates the sequence in which the thread was modified.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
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
