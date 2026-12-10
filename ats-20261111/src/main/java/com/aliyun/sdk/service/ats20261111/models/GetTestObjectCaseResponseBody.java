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
 * {@link GetTestObjectCaseResponseBody} extends {@link TeaModel}
 *
 * <p>GetTestObjectCaseResponseBody</p>
 */
public class GetTestObjectCaseResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private GetTestObjectCaseResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTestObjectCaseResponseBody create() {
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

        private Builder(GetTestObjectCaseResponseBody model) {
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

        public GetTestObjectCaseResponseBody build() {
            return new GetTestObjectCaseResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetTestObjectCaseResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectCaseResponseBody</p>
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
     * {@link GetTestObjectCaseResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectCaseResponseBody</p>
     */
    public static class Content extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Expect")
        private Object expect;

        @com.aliyun.core.annotation.NameInMap("Input")
        private Object input;

        @com.aliyun.core.annotation.NameInMap("Parameters")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.Map<String, ?> parameters;

        @com.aliyun.core.annotation.NameInMap("ScriptRefs")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> scriptRefs;

        @com.aliyun.core.annotation.NameInMap("Steps")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<java.util.Map<String, ?>> steps;

        @com.aliyun.core.annotation.NameInMap("UnitTests")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<java.util.Map<String, ?>> unitTests;

        private Content(Builder builder) {
            this.expect = builder.expect;
            this.input = builder.input;
            this.parameters = builder.parameters;
            this.scriptRefs = builder.scriptRefs;
            this.steps = builder.steps;
            this.unitTests = builder.unitTests;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Content create() {
            return builder().build();
        }

        /**
         * @return expect
         */
        public Object getExpect() {
            return this.expect;
        }

        /**
         * @return input
         */
        public Object getInput() {
            return this.input;
        }

        /**
         * @return parameters
         */
        public java.util.Map<String, ?> getParameters() {
            return this.parameters;
        }

        /**
         * @return scriptRefs
         */
        public java.util.List<String> getScriptRefs() {
            return this.scriptRefs;
        }

        /**
         * @return steps
         */
        public java.util.List<java.util.Map<String, ?>> getSteps() {
            return this.steps;
        }

        /**
         * @return unitTests
         */
        public java.util.List<java.util.Map<String, ?>> getUnitTests() {
            return this.unitTests;
        }

        public static final class Builder {
            private Object expect; 
            private Object input; 
            private java.util.Map<String, ?> parameters; 
            private java.util.List<String> scriptRefs; 
            private java.util.List<java.util.Map<String, ?>> steps; 
            private java.util.List<java.util.Map<String, ?>> unitTests; 

            private Builder() {
            } 

            private Builder(Content model) {
                this.expect = model.expect;
                this.input = model.input;
                this.parameters = model.parameters;
                this.scriptRefs = model.scriptRefs;
                this.steps = model.steps;
                this.unitTests = model.unitTests;
            } 

            /**
             * Expect.
             */
            public Builder expect(Object expect) {
                this.expect = expect;
                return this;
            }

            /**
             * Input.
             */
            public Builder input(Object input) {
                this.input = input;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder parameters(java.util.Map<String, ?> parameters) {
                this.parameters = parameters;
                return this;
            }

            /**
             * <p>用例正文内的相对脚本引用。</p>
             * <p>This parameter is required.</p>
             */
            public Builder scriptRefs(java.util.List<String> scriptRefs) {
                this.scriptRefs = scriptRefs;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder steps(java.util.List<java.util.Map<String, ?>> steps) {
                this.steps = steps;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder unitTests(java.util.List<java.util.Map<String, ?>> unitTests) {
                this.unitTests = unitTests;
                return this;
            }

            public Content build() {
                return new Content(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectCaseResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectCaseResponseBody</p>
     */
    public static class DesignFeatures extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CurrentModuleId")
        private String currentModuleId;

        @com.aliyun.core.annotation.NameInMap("FeatureId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String featureId;

        @com.aliyun.core.annotation.NameInMap("RelationSource")
        @com.aliyun.core.annotation.Validation(required = true)
        private String relationSource;

        private DesignFeatures(Builder builder) {
            this.currentModuleId = builder.currentModuleId;
            this.featureId = builder.featureId;
            this.relationSource = builder.relationSource;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DesignFeatures create() {
            return builder().build();
        }

        /**
         * @return currentModuleId
         */
        public String getCurrentModuleId() {
            return this.currentModuleId;
        }

        /**
         * @return featureId
         */
        public String getFeatureId() {
            return this.featureId;
        }

        /**
         * @return relationSource
         */
        public String getRelationSource() {
            return this.relationSource;
        }

        public static final class Builder {
            private String currentModuleId; 
            private String featureId; 
            private String relationSource; 

            private Builder() {
            } 

            private Builder(DesignFeatures model) {
                this.currentModuleId = model.currentModuleId;
                this.featureId = model.featureId;
                this.relationSource = model.relationSource;
            } 

            /**
             * <p>功能目前所在的模块，归档时省略。</p>
             */
            public Builder currentModuleId(String currentModuleId) {
                this.currentModuleId = currentModuleId;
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
             * <p>用例版本与功能的显式关联来源。</p>
             * <p>This parameter is required.</p>
             */
            public Builder relationSource(String relationSource) {
                this.relationSource = relationSource;
                return this;
            }

            public DesignFeatures build() {
                return new DesignFeatures(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetTestObjectCaseResponseBody} extends {@link TeaModel}
     *
     * <p>GetTestObjectCaseResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CaseRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private CaseRef caseRef;

        @com.aliyun.core.annotation.NameInMap("Content")
        @com.aliyun.core.annotation.Validation(required = true)
        private Content content;

        @com.aliyun.core.annotation.NameInMap("Description")
        @com.aliyun.core.annotation.Validation(required = true)
        private String description;

        @com.aliyun.core.annotation.NameInMap("DesignFeatures")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<DesignFeatures> designFeatures;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Priority")
        @com.aliyun.core.annotation.Validation(required = true)
        private String priority;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Data(Builder builder) {
            this.caseRef = builder.caseRef;
            this.content = builder.content;
            this.description = builder.description;
            this.designFeatures = builder.designFeatures;
            this.enabled = builder.enabled;
            this.name = builder.name;
            this.priority = builder.priority;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return caseRef
         */
        public CaseRef getCaseRef() {
            return this.caseRef;
        }

        /**
         * @return content
         */
        public Content getContent() {
            return this.content;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return designFeatures
         */
        public java.util.List<DesignFeatures> getDesignFeatures() {
            return this.designFeatures;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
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
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private CaseRef caseRef; 
            private Content content; 
            private String description; 
            private java.util.List<DesignFeatures> designFeatures; 
            private Boolean enabled; 
            private String name; 
            private String priority; 
            private String type; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.caseRef = model.caseRef;
                this.content = model.content;
                this.description = model.description;
                this.designFeatures = model.designFeatures;
                this.enabled = model.enabled;
                this.name = model.name;
                this.priority = model.priority;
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
            public Builder content(Content content) {
                this.content = content;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>该固定版本已记录的功能设计关联，空数组表示无可见关联。</p>
             * <p>This parameter is required.</p>
             */
            public Builder designFeatures(java.util.List<DesignFeatures> designFeatures) {
                this.designFeatures = designFeatures;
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
             * <p>This parameter is required.</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
