// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cs20151215.models;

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
 * {@link ListSessionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListSessionsResponseBody</p>
 */
public class ListSessionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("max_results")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("next_token")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("sessions")
    private java.util.List<Sessions> sessions;

    @com.aliyun.core.annotation.NameInMap("total_count")
    private Integer totalCount;

    private ListSessionsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.sessions = builder.sessions;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSessionsResponseBody create() {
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
     * @return sessions
     */
    public java.util.List<Sessions> getSessions() {
        return this.sessions;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private java.util.List<Sessions> sessions; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListSessionsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.sessions = model.sessions;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of sessions to return per page for this query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. An empty value indicates that no more pages are available.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpZCI6MTAwfQ==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The list of sessions on the current page. An empty array is returned if no matching sessions are found.</p>
         */
        public Builder sessions(java.util.List<Sessions> sessions) {
            this.sessions = sessions;
            return this;
        }

        /**
         * <p>The total number of sessions that match the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListSessionsResponseBody build() {
            return new ListSessionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSessionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionsResponseBody</p>
     */
    public static class Sessions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("abstract")
        private java.util.Map<String, ?> _abstract;

        @com.aliyun.core.annotation.NameInMap("cluster_id")
        private String clusterId;

        @com.aliyun.core.annotation.NameInMap("context")
        private java.util.Map<String, ?> context;

        @com.aliyun.core.annotation.NameInMap("create_time")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("session_id")
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("update_time")
        private String updateTime;

        private Sessions(Builder builder) {
            this._abstract = builder._abstract;
            this.clusterId = builder.clusterId;
            this.context = builder.context;
            this.createTime = builder.createTime;
            this.mode = builder.mode;
            this.sessionId = builder.sessionId;
            this.source = builder.source;
            this.title = builder.title;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sessions create() {
            return builder().build();
        }

        /**
         * @return _abstract
         */
        public java.util.Map<String, ?> get_abstract() {
            return this._abstract;
        }

        /**
         * @return clusterId
         */
        public String getClusterId() {
            return this.clusterId;
        }

        /**
         * @return context
         */
        public java.util.Map<String, ?> getContext() {
            return this.context;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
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

        public static final class Builder {
            private java.util.Map<String, ?> _abstract; 
            private String clusterId; 
            private java.util.Map<String, ?> context; 
            private String createTime; 
            private String mode; 
            private String sessionId; 
            private String source; 
            private String title; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Sessions model) {
                this._abstract = model._abstract;
                this.clusterId = model.clusterId;
                this.context = model.context;
                this.createTime = model.createTime;
                this.mode = model.mode;
                this.sessionId = model.sessionId;
                this.source = model.source;
                this.title = model.title;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The session summary. The content varies based on the session source and may be empty if no summary is generated.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;title&quot;:&quot;Query cluster status&quot;}</p>
             */
            public Builder _abstract(java.util.Map<String, ?> _abstract) {
                this._abstract = _abstract;
                return this;
            }

            /**
             * <p>The ID of the cluster associated with the session. This field may not be returned if the session is not associated with a cluster or if the cluster information cannot be obtained.</p>
             * 
             * <strong>example:</strong>
             * <p>c0123456789abcdef0123456789abcdef</p>
             */
            public Builder clusterId(String clusterId) {
                this.clusterId = clusterId;
                return this;
            }

            /**
             * <p>The session context. The specific content varies based on the session scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cluster_id&quot;:&quot;c0123456789abcdef0123456789abcdef&quot;}</p>
             */
            public Builder context(java.util.Map<String, ?> context) {
                this.context = context;
                return this;
            }

            /**
             * <p>The time when the session was created. The time follows the RFC 3339 standard and is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-22T08:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The session mode. agent indicates the agent mode, and chat indicates the conversation mode.</p>
             * 
             * <strong>example:</strong>
             * <p>agent</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The session ID, which is used to identify a session.</p>
             * 
             * <strong>example:</strong>
             * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>The source of the session. For example, user indicates that the session is initiated by a user, and aiops-guard indicates that the session is initiated by AIOps Guard.</p>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The session title.</p>
             * 
             * <strong>example:</strong>
             * <p>Query cluster status</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The time when the session was last updated. The time follows the RFC 3339 standard and is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-22T08:01:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Sessions build() {
                return new Sessions(this);
            } 

        } 

    }
}
