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
 * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
 *
 * <p>ListTestObjectFeaturesResponseBody</p>
 */
public class ListTestObjectFeaturesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private ListTestObjectFeaturesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTestObjectFeaturesResponseBody create() {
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

        private Builder(ListTestObjectFeaturesResponseBody model) {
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

        public ListTestObjectFeaturesResponseBody build() {
            return new ListTestObjectFeaturesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectFeaturesResponseBody</p>
     */
    public static class Apis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessConfigKey")
        private String accessConfigKey;

        @com.aliyun.core.annotation.NameInMap("ConfigId")
        private String configId;

        @com.aliyun.core.annotation.NameInMap("DocumentedOnly")
        private Boolean documentedOnly;

        @com.aliyun.core.annotation.NameInMap("Method")
        @com.aliyun.core.annotation.Validation(required = true)
        private String method;

        @com.aliyun.core.annotation.NameInMap("OperationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("Path")
        @com.aliyun.core.annotation.Validation(required = true)
        private String path;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        private Apis(Builder builder) {
            this.accessConfigKey = builder.accessConfigKey;
            this.configId = builder.configId;
            this.documentedOnly = builder.documentedOnly;
            this.method = builder.method;
            this.operationId = builder.operationId;
            this.path = builder.path;
            this.targetId = builder.targetId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Apis create() {
            return builder().build();
        }

        /**
         * @return accessConfigKey
         */
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        /**
         * @return configId
         */
        public String getConfigId() {
            return this.configId;
        }

        /**
         * @return documentedOnly
         */
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        /**
         * @return method
         */
        public String getMethod() {
            return this.method;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        public static final class Builder {
            private String accessConfigKey; 
            private String configId; 
            private Boolean documentedOnly; 
            private String method; 
            private String operationId; 
            private String path; 
            private String targetId; 

            private Builder() {
            } 

            private Builder(Apis model) {
                this.accessConfigKey = model.accessConfigKey;
                this.configId = model.configId;
                this.documentedOnly = model.documentedOnly;
                this.method = model.method;
                this.operationId = model.operationId;
                this.path = model.path;
                this.targetId = model.targetId;
            } 

            /**
             * AccessConfigKey.
             */
            public Builder accessConfigKey(String accessConfigKey) {
                this.accessConfigKey = accessConfigKey;
                return this;
            }

            /**
             * ConfigId.
             */
            public Builder configId(String configId) {
                this.configId = configId;
                return this;
            }

            /**
             * DocumentedOnly.
             */
            public Builder documentedOnly(Boolean documentedOnly) {
                this.documentedOnly = documentedOnly;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder method(String method) {
                this.method = method;
                return this;
            }

            /**
             * OperationId.
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>对象下活动测试目标 UUID。</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            public Apis build() {
                return new Apis(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectFeaturesResponseBody</p>
     */
    public static class Operations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessConfigKey")
        private String accessConfigKey;

        @com.aliyun.core.annotation.NameInMap("ConfigId")
        private String configId;

        @com.aliyun.core.annotation.NameInMap("DocumentedOnly")
        private Boolean documentedOnly;

        @com.aliyun.core.annotation.NameInMap("Method")
        @com.aliyun.core.annotation.Validation(required = true)
        private String method;

        @com.aliyun.core.annotation.NameInMap("OperationId")
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("Path")
        @com.aliyun.core.annotation.Validation(required = true)
        private String path;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        private Operations(Builder builder) {
            this.accessConfigKey = builder.accessConfigKey;
            this.configId = builder.configId;
            this.documentedOnly = builder.documentedOnly;
            this.method = builder.method;
            this.operationId = builder.operationId;
            this.path = builder.path;
            this.targetId = builder.targetId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Operations create() {
            return builder().build();
        }

        /**
         * @return accessConfigKey
         */
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        /**
         * @return configId
         */
        public String getConfigId() {
            return this.configId;
        }

        /**
         * @return documentedOnly
         */
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        /**
         * @return method
         */
        public String getMethod() {
            return this.method;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        public static final class Builder {
            private String accessConfigKey; 
            private String configId; 
            private Boolean documentedOnly; 
            private String method; 
            private String operationId; 
            private String path; 
            private String targetId; 

            private Builder() {
            } 

            private Builder(Operations model) {
                this.accessConfigKey = model.accessConfigKey;
                this.configId = model.configId;
                this.documentedOnly = model.documentedOnly;
                this.method = model.method;
                this.operationId = model.operationId;
                this.path = model.path;
                this.targetId = model.targetId;
            } 

            /**
             * AccessConfigKey.
             */
            public Builder accessConfigKey(String accessConfigKey) {
                this.accessConfigKey = accessConfigKey;
                return this;
            }

            /**
             * ConfigId.
             */
            public Builder configId(String configId) {
                this.configId = configId;
                return this;
            }

            /**
             * DocumentedOnly.
             */
            public Builder documentedOnly(Boolean documentedOnly) {
                this.documentedOnly = documentedOnly;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder method(String method) {
                this.method = method;
                return this;
            }

            /**
             * OperationId.
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>对象下活动测试目标 UUID。</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            public Operations build() {
                return new Operations(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectFeaturesResponseBody</p>
     */
    public static class Scenarios extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Constraints")
        private java.util.List<String> constraints;

        @com.aliyun.core.annotation.NameInMap("Expected")
        private String expected;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Operations")
        private java.util.List<Operations> operations;

        @com.aliyun.core.annotation.NameInMap("RequiredAssertions")
        private java.util.List<String> requiredAssertions;

        private Scenarios(Builder builder) {
            this.constraints = builder.constraints;
            this.expected = builder.expected;
            this.id = builder.id;
            this.name = builder.name;
            this.operations = builder.operations;
            this.requiredAssertions = builder.requiredAssertions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scenarios create() {
            return builder().build();
        }

        /**
         * @return constraints
         */
        public java.util.List<String> getConstraints() {
            return this.constraints;
        }

        /**
         * @return expected
         */
        public String getExpected() {
            return this.expected;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return operations
         */
        public java.util.List<Operations> getOperations() {
            return this.operations;
        }

        /**
         * @return requiredAssertions
         */
        public java.util.List<String> getRequiredAssertions() {
            return this.requiredAssertions;
        }

        public static final class Builder {
            private java.util.List<String> constraints; 
            private String expected; 
            private String id; 
            private String name; 
            private java.util.List<Operations> operations; 
            private java.util.List<String> requiredAssertions; 

            private Builder() {
            } 

            private Builder(Scenarios model) {
                this.constraints = model.constraints;
                this.expected = model.expected;
                this.id = model.id;
                this.name = model.name;
                this.operations = model.operations;
                this.requiredAssertions = model.requiredAssertions;
            } 

            /**
             * Constraints.
             */
            public Builder constraints(java.util.List<String> constraints) {
                this.constraints = constraints;
                return this;
            }

            /**
             * Expected.
             */
            public Builder expected(String expected) {
                this.expected = expected;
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
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Operations.
             */
            public Builder operations(java.util.List<Operations> operations) {
                this.operations = operations;
                return this;
            }

            /**
             * RequiredAssertions.
             */
            public Builder requiredAssertions(java.util.List<String> requiredAssertions) {
                this.requiredAssertions = requiredAssertions;
                return this;
            }

            public Scenarios build() {
                return new Scenarios(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectFeaturesResponseBody</p>
     */
    public static class TargetScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Apis")
        private java.util.List<Apis> apis;

        @com.aliyun.core.annotation.NameInMap("ConfigIds")
        private java.util.List<String> configIds;

        @com.aliyun.core.annotation.NameInMap("Scenarios")
        private java.util.List<Scenarios> scenarios;

        @com.aliyun.core.annotation.NameInMap("TargetIds")
        private java.util.List<String> targetIds;

        private TargetScope(Builder builder) {
            this.apis = builder.apis;
            this.configIds = builder.configIds;
            this.scenarios = builder.scenarios;
            this.targetIds = builder.targetIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetScope create() {
            return builder().build();
        }

        /**
         * @return apis
         */
        public java.util.List<Apis> getApis() {
            return this.apis;
        }

        /**
         * @return configIds
         */
        public java.util.List<String> getConfigIds() {
            return this.configIds;
        }

        /**
         * @return scenarios
         */
        public java.util.List<Scenarios> getScenarios() {
            return this.scenarios;
        }

        /**
         * @return targetIds
         */
        public java.util.List<String> getTargetIds() {
            return this.targetIds;
        }

        public static final class Builder {
            private java.util.List<Apis> apis; 
            private java.util.List<String> configIds; 
            private java.util.List<Scenarios> scenarios; 
            private java.util.List<String> targetIds; 

            private Builder() {
            } 

            private Builder(TargetScope model) {
                this.apis = model.apis;
                this.configIds = model.configIds;
                this.scenarios = model.scenarios;
                this.targetIds = model.targetIds;
            } 

            /**
             * Apis.
             */
            public Builder apis(java.util.List<Apis> apis) {
                this.apis = apis;
                return this;
            }

            /**
             * ConfigIds.
             */
            public Builder configIds(java.util.List<String> configIds) {
                this.configIds = configIds;
                return this;
            }

            /**
             * Scenarios.
             */
            public Builder scenarios(java.util.List<Scenarios> scenarios) {
                this.scenarios = scenarios;
                return this;
            }

            /**
             * TargetIds.
             */
            public Builder targetIds(java.util.List<String> targetIds) {
                this.targetIds = targetIds;
                return this;
            }

            public TargetScope build() {
                return new TargetScope(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectFeaturesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        @com.aliyun.core.annotation.NameInMap("ModuleId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String moduleId;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Position")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long position;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("TargetScope")
        @com.aliyun.core.annotation.Validation(required = true)
        private TargetScope targetScope;

        private Items(Builder builder) {
            this.description = builder.description;
            this.id = builder.id;
            this.moduleId = builder.moduleId;
            this.name = builder.name;
            this.position = builder.position;
            this.revision = builder.revision;
            this.targetScope = builder.targetScope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return moduleId
         */
        public String getModuleId() {
            return this.moduleId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return position
         */
        public Long getPosition() {
            return this.position;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return targetScope
         */
        public TargetScope getTargetScope() {
            return this.targetScope;
        }

        public static final class Builder {
            private String description; 
            private String id; 
            private String moduleId; 
            private String name; 
            private Long position; 
            private Long revision; 
            private TargetScope targetScope; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.description = model.description;
                this.id = model.id;
                this.moduleId = model.moduleId;
                this.name = model.name;
                this.position = model.position;
                this.revision = model.revision;
                this.targetScope = model.targetScope;
            } 

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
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
             * <p>功能目录中的模块 UUID。</p>
             * <p>This parameter is required.</p>
             */
            public Builder moduleId(String moduleId) {
                this.moduleId = moduleId;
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
            public Builder position(Long position) {
                this.position = position;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>当前对象目标类型下的功能适用范围。</p>
             * <p>This parameter is required.</p>
             */
            public Builder targetScope(TargetScope targetScope) {
                this.targetScope = targetScope;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectFeaturesResponseBody</p>
     */
    public static class Modules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("ParentModuleId")
        private String parentModuleId;

        @com.aliyun.core.annotation.NameInMap("Position")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long position;

        private Modules(Builder builder) {
            this.id = builder.id;
            this.name = builder.name;
            this.parentModuleId = builder.parentModuleId;
            this.position = builder.position;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Modules create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return parentModuleId
         */
        public String getParentModuleId() {
            return this.parentModuleId;
        }

        /**
         * @return position
         */
        public Long getPosition() {
            return this.position;
        }

        public static final class Builder {
            private String id; 
            private String name; 
            private String parentModuleId; 
            private Long position; 

            private Builder() {
            } 

            private Builder(Modules model) {
                this.id = model.id;
                this.name = model.name;
                this.parentModuleId = model.parentModuleId;
                this.position = model.position;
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
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * ParentModuleId.
             */
            public Builder parentModuleId(String parentModuleId) {
                this.parentModuleId = parentModuleId;
                return this;
            }

            /**
             * <p>This parameter is required.</p>
             */
            public Builder position(Long position) {
                this.position = position;
                return this;
            }

            public Modules build() {
                return new Modules(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListTestObjectFeaturesResponseBody} extends {@link TeaModel}
     *
     * <p>ListTestObjectFeaturesResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CatalogRevision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long catalogRevision;

        @com.aliyun.core.annotation.NameInMap("FeatureMapStatus")
        @com.aliyun.core.annotation.Validation(required = true)
        private String featureMapStatus;

        @com.aliyun.core.annotation.NameInMap("HasMore")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("Items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("Modules")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Modules> modules;

        @com.aliyun.core.annotation.NameInMap("NextToken")
        private String nextToken;

        private Data(Builder builder) {
            this.catalogRevision = builder.catalogRevision;
            this.featureMapStatus = builder.featureMapStatus;
            this.hasMore = builder.hasMore;
            this.items = builder.items;
            this.maxResults = builder.maxResults;
            this.modules = builder.modules;
            this.nextToken = builder.nextToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return catalogRevision
         */
        public Long getCatalogRevision() {
            return this.catalogRevision;
        }

        /**
         * @return featureMapStatus
         */
        public String getFeatureMapStatus() {
            return this.featureMapStatus;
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
         * @return modules
         */
        public java.util.List<Modules> getModules() {
            return this.modules;
        }

        /**
         * @return nextToken
         */
        public String getNextToken() {
            return this.nextToken;
        }

        public static final class Builder {
            private Long catalogRevision; 
            private String featureMapStatus; 
            private Boolean hasMore; 
            private java.util.List<Items> items; 
            private Integer maxResults; 
            private java.util.List<Modules> modules; 
            private String nextToken; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.catalogRevision = model.catalogRevision;
                this.featureMapStatus = model.featureMapStatus;
                this.hasMore = model.hasMore;
                this.items = model.items;
                this.maxResults = model.maxResults;
                this.modules = model.modules;
                this.nextToken = model.nextToken;
            } 

            /**
             * <p>This parameter is required.</p>
             */
            public Builder catalogRevision(Long catalogRevision) {
                this.catalogRevision = catalogRevision;
                return this;
            }

            /**
             * <p>missing 表示对象尚无地图。current、stale、invalidated 表示已有地图的来源状态；empty、rebuild_required、unknown 分别表示空地图、需要重建、无法核验。</p>
             * <p>This parameter is required.</p>
             */
            public Builder featureMapStatus(String featureMapStatus) {
                this.featureMapStatus = featureMapStatus;
                return this;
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
             * <p>This parameter is required.</p>
             */
            public Builder modules(java.util.List<Modules> modules) {
                this.modules = modules;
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
