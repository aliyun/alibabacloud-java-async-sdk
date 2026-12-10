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
 * {@link GetTestObjectRequest} extends {@link RequestModel}
 *
 * <p>GetTestObjectRequest</p>
 */
public class GetTestObjectRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeOverviewMetrics")
    private Boolean includeOverviewMetrics;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TestObjectRef")
    @com.aliyun.core.annotation.Validation(required = true)
    private TestObjectRef testObjectRef;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private GetTestObjectRequest(Builder builder) {
        super(builder);
        this.includeOverviewMetrics = builder.includeOverviewMetrics;
        this.testObjectRef = builder.testObjectRef;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTestObjectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return includeOverviewMetrics
     */
    public Boolean getIncludeOverviewMetrics() {
        return this.includeOverviewMetrics;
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

    public static final class Builder extends Request.Builder<GetTestObjectRequest, Builder> {
        private Boolean includeOverviewMetrics; 
        private TestObjectRef testObjectRef; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(GetTestObjectRequest request) {
            super(request);
            this.includeOverviewMetrics = request.includeOverviewMetrics;
            this.testObjectRef = request.testObjectRef;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>请求 current_object 所选目标类型的功能覆盖与最近可见终态测试摘要。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeOverviewMetrics(Boolean includeOverviewMetrics) {
            this.putQueryParameter("IncludeOverviewMetrics", includeOverviewMetrics);
            this.includeOverviewMetrics = includeOverviewMetrics;
            return this;
        }

        /**
         * <p>测试对象引用。可从 ListTestObjects 获取。查询当前对象时使用类型和 ID，引用智能体快照时同时提供版本和摘要。</p>
         * <p>This parameter is required.</p>
         */
        public Builder testObjectRef(TestObjectRef testObjectRef) {
            String testObjectRefShrink = shrink(testObjectRef, "TestObjectRef", "json");
            this.putQueryParameter("TestObjectRef", testObjectRefShrink);
            this.testObjectRef = testObjectRef;
            return this;
        }

        /**
         * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public GetTestObjectRequest build() {
            return new GetTestObjectRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetTestObjectRequest} extends {@link TeaModel}
     *
     * <p>GetTestObjectRequest</p>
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
             * <p>固定智能体快照的 SHA-256 摘要，须与 Revision 匹配。引用当前对象时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>目标对象的 ID，可从 ListTestObjects 返回的同一引用中取得。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>agent</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>agent_snapshot</p>
             */
            public Builder refType(String refType) {
                this.refType = refType;
                return this;
            }

            /**
             * <p>固定智能体快照的版本号。引用当前对象时省略。</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
