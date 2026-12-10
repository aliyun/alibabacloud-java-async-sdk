// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link ListFeatureDesignCasesResponseBody} extends {@link TeaModel}
 *
 * <p>ListFeatureDesignCasesResponseBody</p>
 */
public class ListFeatureDesignCasesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private ListFeatureDesignCasesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFeatureDesignCasesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListFeatureDesignCasesResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListFeatureDesignCasesResponseBody build() {
            return new ListFeatureDesignCasesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFeatureDesignCasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFeatureDesignCasesResponseBody</p>
     */
    public static class CaseRef extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CaseId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long caseId;

        @com.aliyun.core.annotation.NameInMap("CaseVersion")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long caseVersion;

        @com.aliyun.core.annotation.NameInMap("ContentDigest")
        @com.aliyun.core.annotation.Validation(required = true)
        private String contentDigest;

        @com.aliyun.core.annotation.NameInMap("GitCommit")
        @com.aliyun.core.annotation.Validation(required = true)
        private String gitCommit;

        @com.aliyun.core.annotation.NameInMap("GitPath")
        @com.aliyun.core.annotation.Validation(required = true)
        private String gitPath;

        @com.aliyun.core.annotation.NameInMap("WorkspaceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String workspaceId;

        private CaseRef(Builder builder) {
            this.caseId = builder.caseId;
            this.caseVersion = builder.caseVersion;
            this.contentDigest = builder.contentDigest;
            this.gitCommit = builder.gitCommit;
            this.gitPath = builder.gitPath;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CaseRef create() {
            return builder().build();
        }

        /**
         * @return caseId
         */
        public Long getCaseId() {
            return this.caseId;
        }

        /**
         * @return caseVersion
         */
        public Long getCaseVersion() {
            return this.caseVersion;
        }

        /**
         * @return contentDigest
         */
        public String getContentDigest() {
            return this.contentDigest;
        }

        /**
         * @return gitCommit
         */
        public String getGitCommit() {
            return this.gitCommit;
        }

        /**
         * @return gitPath
         */
        public String getGitPath() {
            return this.gitPath;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private Long caseId; 
            private Long caseVersion; 
            private String contentDigest; 
            private String gitCommit; 
            private String gitPath; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(CaseRef model) {
                this.caseId = model.caseId;
                this.caseVersion = model.caseVersion;
                this.contentDigest = model.contentDigest;
                this.gitCommit = model.gitCommit;
                this.gitPath = model.gitPath;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>对象管理用例的数值 ID。</p>
             * <p>This parameter is required.</p>
             */
            public Builder caseId(Long caseId) {
                this.caseId = caseId;
                return this;
            }

            /**
             * <p>不可变用例版本号。</p>
             * <p>This parameter is required.</p>
             */
            public Builder caseVersion(Long caseVersion) {
                this.caseVersion = caseVersion;
                return this;
            }

            /**
             * <p>该用例版本的 SHA-256 内容摘要。</p>
             * <p>This parameter is required.</p>
             */
            public Builder contentDigest(String contentDigest) {
                this.contentDigest = contentDigest;
                return this;
            }

            /**
             * <p>保存用例正文的固定 Git 提交。</p>
             * <p>This parameter is required.</p>
             */
            public Builder gitCommit(String gitCommit) {
                this.gitCommit = gitCommit;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder gitPath(String gitPath) {
                this.gitPath = gitPath;
                return this;
            }

            /**
             * <p>已授权工作空间 UUID。</p>
             * <p>This parameter is required.</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public CaseRef build() {
                return new CaseRef(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListFeatureDesignCasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFeatureDesignCasesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CaseRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private CaseRef caseRef;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("FeatureId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String featureId;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Priority")
        @com.aliyun.core.annotation.Validation(required = true)
        private String priority;

        @com.aliyun.core.annotation.NameInMap("RelationSource")
        @com.aliyun.core.annotation.Validation(required = true)
        private String relationSource;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Items(Builder builder) {
            this.caseRef = builder.caseRef;
            this.enabled = builder.enabled;
            this.featureId = builder.featureId;
            this.name = builder.name;
            this.priority = builder.priority;
            this.relationSource = builder.relationSource;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return caseRef
         */
        public CaseRef getCaseRef() {
            return this.caseRef;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return featureId
         */
        public String getFeatureId() {
            return this.featureId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return priority
         */
        public String getPriority() {
            return this.priority;
        }

        /**
         * @return relationSource
         */
        public String getRelationSource() {
            return this.relationSource;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private CaseRef caseRef; 
            private Boolean enabled; 
            private String featureId; 
            private String name; 
            private String priority; 
            private String relationSource; 
            private String type; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.caseRef = model.caseRef;
                this.enabled = model.enabled;
                this.featureId = model.featureId;
                this.name = model.name;
                this.priority = model.priority;
                this.relationSource = model.relationSource;
                this.type = model.type;
            } 

            /**
             * <p>该固定用例版本的已验证引用。</p>
             * <p>This parameter is required.</p>
             */
            public Builder caseRef(CaseRef caseRef) {
                this.caseRef = caseRef;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>功能目录中的真实功能 UUID。</p>
             * <p>This parameter is required.</p>
             */
            public Builder featureId(String featureId) {
                this.featureId = featureId;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder priority(String priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>用例版本与功能的显式关联来源。</p>
             * <p>This parameter is required.</p>
             */
            public Builder relationSource(String relationSource) {
                this.relationSource = relationSource;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListFeatureDesignCasesResponseBody} extends {@link TeaModel}
     *
     * <p>ListFeatureDesignCasesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HasMore")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("Items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        private Data(Builder builder) {
            this.hasMore = builder.hasMore;
            this.items = builder.items;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return hasMore
         */
        public Boolean getHasMore() {
            return this.hasMore;
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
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

        public static final class Builder {
            private Boolean hasMore; 
            private java.util.List<Items> items; 
            private Integer maxResults; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.hasMore = model.hasMore;
                this.items = model.items;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
            } 

            /**
             * <p>This parameter is required.</p>
             */
            public Builder hasMore(Boolean hasMore) {
                this.hasMore = hasMore;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>本页最多返回的条数，默认 20。</p>
             * <p>This parameter is required.</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
