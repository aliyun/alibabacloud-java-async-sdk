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
 * {@link ListFeatureTestingReferencesRequest} extends {@link RequestModel}
 *
 * <p>ListFeatureTestingReferencesRequest</p>
 */
public class ListFeatureTestingReferencesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FeatureId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String featureId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    @com.aliyun.core.annotation.Validation(maximum = 100, minimum = 1)
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NextToken")
    @com.aliyun.core.annotation.Validation(maxLength = 8192, minLength = 1)
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReferenceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String referenceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TestObjectRef")
    @com.aliyun.core.annotation.Validation(required = true)
    private TestObjectRef testObjectRef;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private ListFeatureTestingReferencesRequest(Builder builder) {
        super(builder);
        this.featureId = builder.featureId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.referenceType = builder.referenceType;
        this.testObjectRef = builder.testObjectRef;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFeatureTestingReferencesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return featureId
     */
    public String getFeatureId() {
        return this.featureId;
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
     * @return referenceType
     */
    public String getReferenceType() {
        return this.referenceType;
    }

    /**
     * @return testObjectRef
     */
    public TestObjectRef getTestObjectRef() {
        return this.testObjectRef;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<ListFeatureTestingReferencesRequest, Builder> {
        private String featureId; 
        private Integer maxResults; 
        private String nextToken; 
        private String referenceType; 
        private TestObjectRef testObjectRef; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(ListFeatureTestingReferencesRequest request) {
            super(request);
            this.featureId = request.featureId;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.referenceType = request.referenceType;
            this.testObjectRef = request.testObjectRef;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>功能目录中的真实功能 UUID。</p>
         * <p>This parameter is required.</p>
         */
        public Builder featureId(String featureId) {
            this.putQueryParameter("FeatureId", featureId);
            this.featureId = featureId;
            return this;
        }

        /**
         * <p>本页最多返回的条数，默认 20。</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("MaxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("NextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>task_scope 读取已确认任务，execution 读取已持久化执行范围中的引用。</p>
         * <p>This parameter is required.</p>
         */
        public Builder referenceType(String referenceType) {
            this.putQueryParameter("ReferenceType", referenceType);
            this.referenceType = referenceType;
            return this;
        }

        /**
         * <p>ListTestObjects 或 GetTestObject 返回的 current_object 引用。</p>
         * <p>This parameter is required.</p>
         */
        public Builder testObjectRef(TestObjectRef testObjectRef) {
            String testObjectRefShrink = shrink(testObjectRef, "TestObjectRef", "json");
            this.putQueryParameter("TestObjectRef", testObjectRefShrink);
            this.testObjectRef = testObjectRef;
            return this;
        }

        /**
         * <p>已授权工作空间 UUID。</p>
         * <p>This parameter is required.</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public ListFeatureTestingReferencesRequest build() {
            return new ListFeatureTestingReferencesRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListFeatureTestingReferencesRequest} extends {@link TeaModel}
     *
     * <p>ListFeatureTestingReferencesRequest</p>
     */
    public static class TestObjectRef extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Digest")
        private String digest;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true, maxLength = 160, minLength = 1)
        private String id;

        @com.aliyun.core.annotation.NameInMap("ObjectType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("RefType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String refType;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(maximum = 9007199254740991D, minimum = 1)
        private Long revision;

        private TestObjectRef(Builder builder) {
            this.digest = builder.digest;
            this.id = builder.id;
            this.objectType = builder.objectType;
            this.refType = builder.refType;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TestObjectRef create() {
            return builder().build();
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return refType
         */
        public String getRefType() {
            return this.refType;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private String digest; 
            private String id; 
            private String objectType; 
            private String refType; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(TestObjectRef model) {
                this.digest = model.digest;
                this.id = model.id;
                this.objectType = model.objectType;
                this.refType = model.refType;
                this.revision = model.revision;
            } 

            /**
             * Digest.
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder refType(String refType) {
                this.refType = refType;
                return this;
            }

            /**
             * Revision.
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public TestObjectRef build() {
                return new TestObjectRef(this);
            } 

        } 

    }
}
