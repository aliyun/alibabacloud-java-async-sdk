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
 * {@link ListPipelineDraftsResponseBody} extends {@link TeaModel}
 *
 * <p>ListPipelineDraftsResponseBody</p>
 */
public class ListPipelineDraftsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("drafts")
    private java.util.List<Drafts> drafts;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListPipelineDraftsResponseBody(Builder builder) {
        this.drafts = builder.drafts;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPipelineDraftsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return drafts
     */
    public java.util.List<Drafts> getDrafts() {
        return this.drafts;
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

    public static final class Builder {
        private java.util.List<Drafts> drafts; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListPipelineDraftsResponseBody model) {
            this.drafts = model.drafts;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of draft summaries.</p>
         */
        public Builder drafts(java.util.List<Drafts> drafts) {
            this.drafts = drafts;
            return this;
        }

        /**
         * <p>The maximum number of results returned in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The reserved token for the next page. The current version always returns an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-3D4E-5F6G-7H8I9J0K1L2M</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListPipelineDraftsResponseBody build() {
            return new ListPipelineDraftsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPipelineDraftsResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelineDraftsResponseBody</p>
     */
    public static class Drafts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("draftId")
        private String draftId;

        @com.aliyun.core.annotation.NameInMap("draftType")
        private String draftType;

        @com.aliyun.core.annotation.NameInMap("pipelineName")
        private String pipelineName;

        @com.aliyun.core.annotation.NameInMap("summary")
        private Object summary;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private Drafts(Builder builder) {
            this.createTime = builder.createTime;
            this.draftId = builder.draftId;
            this.draftType = builder.draftType;
            this.pipelineName = builder.pipelineName;
            this.summary = builder.summary;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Drafts create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return draftId
         */
        public String getDraftId() {
            return this.draftId;
        }

        /**
         * @return draftType
         */
        public String getDraftType() {
            return this.draftType;
        }

        /**
         * @return pipelineName
         */
        public String getPipelineName() {
            return this.pipelineName;
        }

        /**
         * @return summary
         */
        public Object getSummary() {
            return this.summary;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String createTime; 
            private String draftId; 
            private String draftType; 
            private String pipelineName; 
            private Object summary; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Drafts model) {
                this.createTime = model.createTime;
                this.draftId = model.draftId;
                this.draftType = model.draftType;
                this.pipelineName = model.pipelineName;
                this.summary = model.summary;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The time when the draft was created. The time is in the UTC RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-10T02:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The unique identifier of the draft. For published snapshots, the value is in the published:<pipelineName> format.</p>
             * 
             * <strong>example:</strong>
             * <p>published:my-pipeline</p>
             */
            public Builder draftId(String draftId) {
                this.draftId = draftId;
                return this;
            }

            /**
             * <p>The draft type. Valid values: DRAFT and PUBLISHED.</p>
             * 
             * <strong>example:</strong>
             * <p>PUBLISHED</p>
             */
            public Builder draftType(String draftType) {
                this.draftType = draftType;
                return this;
            }

            /**
             * <p>The name of the associated pipeline. An empty string is returned for newly created drafts.</p>
             * 
             * <strong>example:</strong>
             * <p>my-pipeline</p>
             */
            public Builder pipelineName(String pipelineName) {
                this.pipelineName = pipelineName;
                return this;
            }

            /**
             * <p>The lightweight JSON summary used to display the draft, which includes information such as the source, number of fields, and time.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;rowModel&quot;:&quot;trace&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;,&quot;totalFields&quot;:0,&quot;pickerRecordCount&quot;:0,&quot;previewNames&quot;:&quot;&quot;,&quot;hasEntryState&quot;:false,&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
             */
            public Builder summary(Object summary) {
                this.summary = summary;
                return this;
            }

            /**
             * <p>The time when the draft was last saved. The time is in the UTC RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-10T02:05:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Drafts build() {
                return new Drafts(this);
            } 

        } 

    }
}
