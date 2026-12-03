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
 * {@link ListTestObjectsResponseBody} extends {@link TeaModel}
 *
 * <p>ListTestObjectsResponseBody</p>
 */
public class ListTestObjectsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private ListTestObjectsResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTestObjectsResponseBody create() {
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

        private Builder(ListTestObjectsResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>请求的唯一标识，可用于定位本次调用。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListTestObjectsResponseBody build() {
            return new ListTestObjectsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListTestObjectsResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectsResponseBody</p>
     */
    public static class Capabilities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ObjectType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String objectType;

        @com.aliyun.core.annotation.NameInMap("SupportsCaseGeneration")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsCaseGeneration;

        @com.aliyun.core.annotation.NameInMap("SupportsConversationTesting")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsConversationTesting;

        @com.aliyun.core.annotation.NameInMap("SupportsStructuredTesting")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsStructuredTesting;

        private Capabilities(Builder builder) {
            this.objectType = builder.objectType;
            this.supportsCaseGeneration = builder.supportsCaseGeneration;
            this.supportsConversationTesting = builder.supportsConversationTesting;
            this.supportsStructuredTesting = builder.supportsStructuredTesting;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Capabilities create() {
            return builder().build();
        }

        /**
         * @return objectType
         */
        public String getObjectType() {
            return this.objectType;
        }

        /**
         * @return supportsCaseGeneration
         */
        public Boolean getSupportsCaseGeneration() {
            return this.supportsCaseGeneration;
        }

        /**
         * @return supportsConversationTesting
         */
        public Boolean getSupportsConversationTesting() {
            return this.supportsConversationTesting;
        }

        /**
         * @return supportsStructuredTesting
         */
        public Boolean getSupportsStructuredTesting() {
            return this.supportsStructuredTesting;
        }

        public static final class Builder {
            private String objectType; 
            private Boolean supportsCaseGeneration; 
            private Boolean supportsConversationTesting; 
            private Boolean supportsStructuredTesting; 

            private Builder() {
            } 

            private Builder(Capabilities model) {
                this.objectType = model.objectType;
                this.supportsCaseGeneration = model.supportsCaseGeneration;
                this.supportsConversationTesting = model.supportsConversationTesting;
                this.supportsStructuredTesting = model.supportsStructuredTesting;
            } 

            /**
             * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>web_app</p>
             */
            public Builder objectType(String objectType) {
                this.objectType = objectType;
                return this;
            }

            /**
             * <p>是否支持基于该对象生成测试用例。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsCaseGeneration(Boolean supportsCaseGeneration) {
                this.supportsCaseGeneration = supportsCaseGeneration;
                return this;
            }

            /**
             * <p>是否支持通过对话发起测试。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsConversationTesting(Boolean supportsConversationTesting) {
                this.supportsConversationTesting = supportsConversationTesting;
                return this;
            }

            /**
             * <p>是否支持使用结构化测试任务。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsStructuredTesting(Boolean supportsStructuredTesting) {
                this.supportsStructuredTesting = supportsStructuredTesting;
                return this;
            }

            public Capabilities build() {
                return new Capabilities(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectsResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectsResponseBody</p>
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
             * <p>web_app</p>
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
             * <p>current_object</p>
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
    /**
     * 
     * {@link ListTestObjectsResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Capabilities")
        @com.aliyun.core.annotation.Validation(required = true)
        private Capabilities capabilities;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Digest")
        @com.aliyun.core.annotation.Validation(required = true)
        private String digest;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private String revision;

        @com.aliyun.core.annotation.NameInMap("TestObjectRef")
        @com.aliyun.core.annotation.Validation(required = true)
        private TestObjectRef testObjectRef;

        private Items(Builder builder) {
            this.capabilities = builder.capabilities;
            this.description = builder.description;
            this.digest = builder.digest;
            this.name = builder.name;
            this.revision = builder.revision;
            this.testObjectRef = builder.testObjectRef;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return capabilities
         */
        public Capabilities getCapabilities() {
            return this.capabilities;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return digest
         */
        public String getDigest() {
            return this.digest;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return revision
         */
        public String getRevision() {
            return this.revision;
        }

        /**
         * @return testObjectRef
         */
        public TestObjectRef getTestObjectRef() {
            return this.testObjectRef;
        }

        public static final class Builder {
            private Capabilities capabilities; 
            private String description; 
            private String digest; 
            private String name; 
            private String revision; 
            private TestObjectRef testObjectRef; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.capabilities = model.capabilities;
                this.description = model.description;
                this.digest = model.digest;
                this.name = model.name;
                this.revision = model.revision;
                this.testObjectRef = model.testObjectRef;
            } 

            /**
             * <p>当前对象或工作空间支持的操作能力。</p>
             * <p>This parameter is required.</p>
             */
            public Builder capabilities(Capabilities capabilities) {
                this.capabilities = capabilities;
                return this;
            }

            /**
             * <p>对该条目内容或用途的说明。</p>
             * 
             * <strong>example:</strong>
             * <p>验证测试环境中的登录功能</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>引用内容的摘要，用于核对所引用的版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
             */
            public Builder digest(String digest) {
                this.digest = digest;
                return this;
            }

            /**
             * <p>名称。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>登录回归</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>修订版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(String revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>测试对象引用。可从 ListTestObjects 获取。查询当前对象时使用类型和 ID，引用智能体快照时同时提供版本和摘要。</p>
             * <p>This parameter is required.</p>
             */
            public Builder testObjectRef(TestObjectRef testObjectRef) {
                this.testObjectRef = testObjectRef;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectsResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectsResponseBody</p>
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
             * <p>是否还有下一页。为 true 时使用返回的 NextToken 继续查询。</p>
             * <p>This parameter is required.</p>
             */
            public Builder hasMore(Boolean hasMore) {
                this.hasMore = hasMore;
                return this;
            }

            /**
             * <p>本页查询返回的记录列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>单页最多返回的记录数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>分页令牌。继续查询时沿用上一页返回的值，并保持筛选条件一致。</p>
             * 
             * <strong>example:</strong>
             * <p>eyJwYWdlIjoyfQ</p>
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
