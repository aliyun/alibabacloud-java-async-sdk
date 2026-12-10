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
 * {@link GetTestObjectCaseRequest} extends {@link RequestModel}
 *
 * <p>GetTestObjectCaseRequest</p>
 */
public class GetTestObjectCaseRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CaseId")
    @com.aliyun.core.annotation.Validation(required = true, maximum = 9007199254740991D, minimum = 1)
    private Long caseId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CaseVersion")
    @com.aliyun.core.annotation.Validation(required = true, maximum = 9007199254740991D, minimum = 1)
    private Long caseVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContentDigest")
    private String contentDigest;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TestObjectRef")
    @com.aliyun.core.annotation.Validation(required = true)
    private TestObjectRef testObjectRef;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private GetTestObjectCaseRequest(Builder builder) {
        super(builder);
        this.caseId = builder.caseId;
        this.caseVersion = builder.caseVersion;
        this.contentDigest = builder.contentDigest;
        this.testObjectRef = builder.testObjectRef;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTestObjectCaseRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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

    public static final class Builder extends Request.Builder<GetTestObjectCaseRequest, Builder> {
        private Long caseId; 
        private Long caseVersion; 
        private String contentDigest; 
        private TestObjectRef testObjectRef; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(GetTestObjectCaseRequest request) {
            super(request);
            this.caseId = request.caseId;
            this.caseVersion = request.caseVersion;
            this.contentDigest = request.contentDigest;
            this.testObjectRef = request.testObjectRef;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>对象管理用例的数值 ID。</p>
         * <p>This parameter is required.</p>
         */
        public Builder caseId(Long caseId) {
            this.putQueryParameter("CaseId", caseId);
            this.caseId = caseId;
            return this;
        }

        /**
         * <p>不可变用例版本号。</p>
         * <p>This parameter is required.</p>
         */
        public Builder caseVersion(Long caseVersion) {
            this.putQueryParameter("CaseVersion", caseVersion);
            this.caseVersion = caseVersion;
            return this;
        }

        /**
         * <p>该用例版本的 SHA-256 内容摘要。</p>
         */
        public Builder contentDigest(String contentDigest) {
            this.putQueryParameter("ContentDigest", contentDigest);
            this.contentDigest = contentDigest;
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
        public GetTestObjectCaseRequest build() {
            return new GetTestObjectCaseRequest(this);
        } 

    } 

    /**
     * 
     * {@link GetTestObjectCaseRequest} extends {@link TeaModel}
     *
     * <p>GetTestObjectCaseRequest</p>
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
