// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListAiAgentRegistrationsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAiAgentRegistrationsResponseBody</p>
 */
public class ListAiAgentRegistrationsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentList")
    private java.util.List<AgentList> agentList;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListAiAgentRegistrationsResponseBody(Builder builder) {
        this.agentList = builder.agentList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAiAgentRegistrationsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentList
     */
    public java.util.List<AgentList> getAgentList() {
        return this.agentList;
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
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<AgentList> agentList; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListAiAgentRegistrationsResponseBody model) {
            this.agentList = model.agentList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of enabled AI agent registration records returned on the current page.</p>
         */
        public Builder agentList(java.util.List<AgentList> agentList) {
            this.agentList = agentList;
            return this;
        }

        /**
         * <p>The actual maximum number of records returned per page used by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token used to query the next page. If a non-empty value is returned, pass it as is to the <code>nextToken</code> parameter in the next request. An empty string indicates that no more pages are available.</p>
         * 
         * <strong>example:</strong>
         * <p>c3lzOjIw</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>12A3B456-78CD-490E-90A1-00000000B002</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of registration records that meet the query conditions, returned in the first query. Subsequent pages return <code>-1</code>. You can use the total count returned on the first page.</p>
         * 
         * <strong>example:</strong>
         * <p>21</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAiAgentRegistrationsResponseBody build() {
            return new ListAiAgentRegistrationsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAiAgentRegistrationsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAiAgentRegistrationsResponseBody</p>
     */
    public static class AgentList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("descriptionEn")
        private String descriptionEn;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("nameEn")
        private String nameEn;

        @com.aliyun.core.annotation.NameInMap("rateLimitPerMin")
        private Integer rateLimitPerMin;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("uuid")
        private String uuid;

        private AgentList(Builder builder) {
            this.description = builder.description;
            this.descriptionEn = builder.descriptionEn;
            this.name = builder.name;
            this.nameEn = builder.nameEn;
            this.rateLimitPerMin = builder.rateLimitPerMin;
            this.source = builder.source;
            this.status = builder.status;
            this.uuid = builder.uuid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AgentList create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return descriptionEn
         */
        public String getDescriptionEn() {
            return this.descriptionEn;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nameEn
         */
        public String getNameEn() {
            return this.nameEn;
        }

        /**
         * @return rateLimitPerMin
         */
        public Integer getRateLimitPerMin() {
            return this.rateLimitPerMin;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return uuid
         */
        public String getUuid() {
            return this.uuid;
        }

        public static final class Builder {
            private String description; 
            private String descriptionEn; 
            private String name; 
            private String nameEn; 
            private Integer rateLimitPerMin; 
            private String source; 
            private String status; 
            private String uuid; 

            private Builder() {
            } 

            private Builder(AgentList model) {
                this.description = model.description;
                this.descriptionEn = model.descriptionEn;
                this.name = model.name;
                this.nameEn = model.nameEn;
                this.rateLimitPerMin = model.rateLimitPerMin;
                this.source = model.source;
                this.status = model.status;
                this.uuid = model.uuid;
            } 

            /**
             * <p>The main feature description of the AI agent.</p>
             * 
             * <strong>example:</strong>
             * <p>Automatically performs root cause analysis on alerts, generates analysis reports, and sends notifications</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The English feature description of the AI agent.</p>
             * 
             * <strong>example:</strong>
             * <p>Automatically performs root cause analysis on alerts, generates reports, and notifies.</p>
             */
            public Builder descriptionEn(String descriptionEn) {
                this.descriptionEn = descriptionEn;
                return this;
            }

            /**
             * <p>The primary display name of the AI agent.</p>
             * 
             * <strong>example:</strong>
             * <p>Intelligent Root Cause Analysis Agent</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The English display name of the AI agent.</p>
             * 
             * <strong>example:</strong>
             * <p>RCA Agent</p>
             */
            public Builder nameEn(String nameEn) {
                this.nameEn = nameEn;
                return this;
            }

            /**
             * <p>The maximum rate for delivering events to the AI agent, in events per minute.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder rateLimitPerMin(Integer rateLimitPerMin) {
                this.rateLimitPerMin = rateLimitPerMin;
                return this;
            }

            /**
             * <p>The source of the AI agent registration record. <code>SYSTEM</code> indicates a system-level registration.</p>
             * 
             * <strong>example:</strong>
             * <p>SYSTEM</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The registration status of the AI agent. <code>ACTIVE</code> indicates that the AI agent is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>ACTIVE</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The unique identifier of the AI agent.</p>
             * 
             * <strong>example:</strong>
             * <p>agent-rca-001</p>
             */
            public Builder uuid(String uuid) {
                this.uuid = uuid;
                return this;
            }

            public AgentList build() {
                return new AgentList(this);
            } 

        } 

    }
}
