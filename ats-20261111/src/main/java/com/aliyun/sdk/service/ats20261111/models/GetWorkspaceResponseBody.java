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
 * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
 *
 * <p>GetWorkspaceResponseBody</p>
 */
public class GetWorkspaceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private GetWorkspaceResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetWorkspaceResponseBody create() {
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

        private Builder(GetWorkspaceResponseBody model) {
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

        public GetWorkspaceResponseBody build() {
            return new GetWorkspaceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class ObjectTypes extends TeaModel {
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

        private ObjectTypes(Builder builder) {
            this.objectType = builder.objectType;
            this.supportsCaseGeneration = builder.supportsCaseGeneration;
            this.supportsConversationTesting = builder.supportsConversationTesting;
            this.supportsStructuredTesting = builder.supportsStructuredTesting;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ObjectTypes create() {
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

            private Builder(ObjectTypes model) {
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

            public ObjectTypes build() {
                return new ObjectTypes(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class Capabilities extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Actions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> actions;

        @com.aliyun.core.annotation.NameInMap("ObjectTypes")
        private java.util.List<ObjectTypes> objectTypes;

        @com.aliyun.core.annotation.NameInMap("ProtocolVersion")
        private String protocolVersion;

        @com.aliyun.core.annotation.NameInMap("RuntimeInputVersion")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long runtimeInputVersion;

        @com.aliyun.core.annotation.NameInMap("SupportsEventResume")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean supportsEventResume;

        @com.aliyun.core.annotation.NameInMap("UploadPurposes")
        private java.util.List<String> uploadPurposes;

        private Capabilities(Builder builder) {
            this.actions = builder.actions;
            this.objectTypes = builder.objectTypes;
            this.protocolVersion = builder.protocolVersion;
            this.runtimeInputVersion = builder.runtimeInputVersion;
            this.supportsEventResume = builder.supportsEventResume;
            this.uploadPurposes = builder.uploadPurposes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Capabilities create() {
            return builder().build();
        }

        /**
         * @return actions
         */
        public java.util.List<String> getActions() {
            return this.actions;
        }

        /**
         * @return objectTypes
         */
        public java.util.List<ObjectTypes> getObjectTypes() {
            return this.objectTypes;
        }

        /**
         * @return protocolVersion
         */
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        /**
         * @return runtimeInputVersion
         */
        public Long getRuntimeInputVersion() {
            return this.runtimeInputVersion;
        }

        /**
         * @return supportsEventResume
         */
        public Boolean getSupportsEventResume() {
            return this.supportsEventResume;
        }

        /**
         * @return uploadPurposes
         */
        public java.util.List<String> getUploadPurposes() {
            return this.uploadPurposes;
        }

        public static final class Builder {
            private java.util.List<String> actions; 
            private java.util.List<ObjectTypes> objectTypes; 
            private String protocolVersion; 
            private Long runtimeInputVersion; 
            private Boolean supportsEventResume; 
            private java.util.List<String> uploadPurposes; 

            private Builder() {
            } 

            private Builder(Capabilities model) {
                this.actions = model.actions;
                this.objectTypes = model.objectTypes;
                this.protocolVersion = model.protocolVersion;
                this.runtimeInputVersion = model.runtimeInputVersion;
                this.supportsEventResume = model.supportsEventResume;
                this.uploadPurposes = model.uploadPurposes;
            } 

            /**
             * <p>操作列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder actions(java.util.List<String> actions) {
                this.actions = actions;
                return this;
            }

            /**
             * <p>对象类型列表。</p>
             */
            public Builder objectTypes(java.util.List<ObjectTypes> objectTypes) {
                this.objectTypes = objectTypes;
                return this;
            }

            /**
             * <p>协议版本。</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder protocolVersion(String protocolVersion) {
                this.protocolVersion = protocolVersion;
                return this;
            }

            /**
             * <p>运行时输入版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder runtimeInputVersion(Long runtimeInputVersion) {
                this.runtimeInputVersion = runtimeInputVersion;
                return this;
            }

            /**
             * <p>是否支持事件恢复。</p>
             * <p>This parameter is required.</p>
             */
            public Builder supportsEventResume(Boolean supportsEventResume) {
                this.supportsEventResume = supportsEventResume;
                return this;
            }

            /**
             * <p>上传用途列表。</p>
             */
            public Builder uploadPurposes(java.util.List<String> uploadPurposes) {
                this.uploadPurposes = uploadPurposes;
                return this;
            }

            public Capabilities build() {
                return new Capabilities(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class Limits extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MaxInputCharacters")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long maxInputCharacters;

        @com.aliyun.core.annotation.NameInMap("MaxResponseBytes")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long maxResponseBytes;

        @com.aliyun.core.annotation.NameInMap("MaxResults")
        private Long maxResults;

        @com.aliyun.core.annotation.NameInMap("StreamMaxSeconds")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long streamMaxSeconds;

        private Limits(Builder builder) {
            this.maxInputCharacters = builder.maxInputCharacters;
            this.maxResponseBytes = builder.maxResponseBytes;
            this.maxResults = builder.maxResults;
            this.streamMaxSeconds = builder.streamMaxSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Limits create() {
            return builder().build();
        }

        /**
         * @return maxInputCharacters
         */
        public Long getMaxInputCharacters() {
            return this.maxInputCharacters;
        }

        /**
         * @return maxResponseBytes
         */
        public Long getMaxResponseBytes() {
            return this.maxResponseBytes;
        }

        /**
         * @return maxResults
         */
        public Long getMaxResults() {
            return this.maxResults;
        }

        /**
         * @return streamMaxSeconds
         */
        public Long getStreamMaxSeconds() {
            return this.streamMaxSeconds;
        }

        public static final class Builder {
            private Long maxInputCharacters; 
            private Long maxResponseBytes; 
            private Long maxResults; 
            private Long streamMaxSeconds; 

            private Builder() {
            } 

            private Builder(Limits model) {
                this.maxInputCharacters = model.maxInputCharacters;
                this.maxResponseBytes = model.maxResponseBytes;
                this.maxResults = model.maxResults;
                this.streamMaxSeconds = model.streamMaxSeconds;
            } 

            /**
             * <p>最大输入字符数。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxInputCharacters(Long maxInputCharacters) {
                this.maxInputCharacters = maxInputCharacters;
                return this;
            }

            /**
             * <p>最大响应字节数，单位为字节。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder maxResponseBytes(Long maxResponseBytes) {
                this.maxResponseBytes = maxResponseBytes;
                return this;
            }

            /**
             * <p>单页最多返回的记录数。</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder maxResults(Long maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>流最大秒数，单位为秒。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>60</p>
             */
            public Builder streamMaxSeconds(Long streamMaxSeconds) {
                this.streamMaxSeconds = streamMaxSeconds;
                return this;
            }

            public Limits build() {
                return new Limits(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class PrivateNetworkSetup extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SourceCidrs")
        private java.util.List<String> sourceCidrs;

        @com.aliyun.core.annotation.NameInMap("State")
        @com.aliyun.core.annotation.Validation(required = true)
        private String state;

        private PrivateNetworkSetup(Builder builder) {
            this.sourceCidrs = builder.sourceCidrs;
            this.state = builder.state;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivateNetworkSetup create() {
            return builder().build();
        }

        /**
         * @return sourceCidrs
         */
        public java.util.List<String> getSourceCidrs() {
            return this.sourceCidrs;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        public static final class Builder {
            private java.util.List<String> sourceCidrs; 
            private String state; 

            private Builder() {
            } 

            private Builder(PrivateNetworkSetup model) {
                this.sourceCidrs = model.sourceCidrs;
                this.state = model.state;
            } 

            /**
             * <p>探测或业务流量使用的源地址网段，采用 CIDR 表示。</p>
             */
            public Builder sourceCidrs(java.util.List<String> sourceCidrs) {
                this.sourceCidrs = sourceCidrs;
                return this;
            }

            /**
             * <p>状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PREPARING</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            public PrivateNetworkSetup build() {
                return new PrivateNetworkSetup(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class AffectedTasks extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String taskId;

        private AffectedTasks(Builder builder) {
            this.name = builder.name;
            this.taskId = builder.taskId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AffectedTasks create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        public static final class Builder {
            private String name; 
            private String taskId; 

            private Builder() {
            } 

            private Builder(AffectedTasks model) {
                this.name = model.name;
                this.taskId = model.taskId;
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
             * <p>任务 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>f627f57a-8eda-5120-aa65-a5548a5e21f1</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            public AffectedTasks build() {
                return new AffectedTasks(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class LatestAttempt extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("FinishedAt")
        private String finishedAt;

        @com.aliyun.core.annotation.NameInMap("Historical")
        @com.aliyun.core.annotation.Validation(required = true)
        private Boolean historical;

        @com.aliyun.core.annotation.NameInMap("OperationId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String operationId;

        @com.aliyun.core.annotation.NameInMap("StartedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String startedAt;

        @com.aliyun.core.annotation.NameInMap("Status")
        @com.aliyun.core.annotation.Validation(required = true)
        private String status;

        private LatestAttempt(Builder builder) {
            this.code = builder.code;
            this.finishedAt = builder.finishedAt;
            this.historical = builder.historical;
            this.operationId = builder.operationId;
            this.startedAt = builder.startedAt;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LatestAttempt create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return finishedAt
         */
        public String getFinishedAt() {
            return this.finishedAt;
        }

        /**
         * @return historical
         */
        public Boolean getHistorical() {
            return this.historical;
        }

        /**
         * @return operationId
         */
        public String getOperationId() {
            return this.operationId;
        }

        /**
         * @return startedAt
         */
        public String getStartedAt() {
            return this.startedAt;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String code; 
            private String finishedAt; 
            private Boolean historical; 
            private String operationId; 
            private String startedAt; 
            private String status; 

            private Builder() {
            } 

            private Builder(LatestAttempt model) {
                this.code = model.code;
                this.finishedAt = model.finishedAt;
                this.historical = model.historical;
                this.operationId = model.operationId;
                this.startedAt = model.startedAt;
                this.status = model.status;
            } 

            /**
             * <p>代码。</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceNotFound</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>结束时刻，示例使用 ISO 8601 格式。</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-12T00:00:00Z</p>
             */
            public Builder finishedAt(String finishedAt) {
                this.finishedAt = finishedAt;
                return this;
            }

            /**
             * <p>是否历史。</p>
             * <p>This parameter is required.</p>
             */
            public Builder historical(Boolean historical) {
                this.historical = historical;
                return this;
            }

            /**
             * <p>操作 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>b192404c-4acf-58b3-97d9-5012b0773661</p>
             */
            public Builder operationId(String operationId) {
                this.operationId = operationId;
                return this;
            }

            /**
             * <p>开始时刻，示例使用 ISO 8601 格式。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-11T00:00:00Z</p>
             */
            public Builder startedAt(String startedAt) {
                this.startedAt = startedAt;
                return this;
            }

            /**
             * <p>当前资源或操作的处理状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public LatestAttempt build() {
                return new LatestAttempt(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class ProbeTargets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Address")
        @com.aliyun.core.annotation.Validation(required = true)
        private String address;

        @com.aliyun.core.annotation.NameInMap("LatestAttempt")
        private LatestAttempt latestAttempt;

        @com.aliyun.core.annotation.NameInMap("Port")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long port;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String targetId;

        private ProbeTargets(Builder builder) {
            this.address = builder.address;
            this.latestAttempt = builder.latestAttempt;
            this.port = builder.port;
            this.targetId = builder.targetId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProbeTargets create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return latestAttempt
         */
        public LatestAttempt getLatestAttempt() {
            return this.latestAttempt;
        }

        /**
         * @return port
         */
        public Long getPort() {
            return this.port;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        public static final class Builder {
            private String address; 
            private LatestAttempt latestAttempt; 
            private Long port; 
            private String targetId; 

            private Builder() {
            } 

            private Builder(ProbeTargets model) {
                this.address = model.address;
                this.latestAttempt = model.latestAttempt;
                this.port = model.port;
                this.targetId = model.targetId;
            } 

            /**
             * <p>地址。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>app.example.com</p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>最新尝试。</p>
             */
            public Builder latestAttempt(LatestAttempt latestAttempt) {
                this.latestAttempt = latestAttempt;
                return this;
            }

            /**
             * <p>TCP 探测的目标端口。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>443</p>
             */
            public Builder port(Long port) {
                this.port = port;
                return this;
            }

            /**
             * <p>目标 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>a762c545-b02d-49e1-8ec7-5f820703b030</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            public ProbeTargets build() {
                return new ProbeTargets(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class Switches extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cidr")
        @com.aliyun.core.annotation.Validation(required = true)
        private String cidr;

        @com.aliyun.core.annotation.NameInMap("Id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        private Switches(Builder builder) {
            this.cidr = builder.cidr;
            this.id = builder.id;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Switches create() {
            return builder().build();
        }

        /**
         * @return cidr
         */
        public String getCidr() {
            return this.cidr;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        public static final class Builder {
            private String cidr; 
            private String id; 

            private Builder() {
            } 

            private Builder(Switches model) {
                this.cidr = model.cidr;
                this.id = model.id;
            } 

            /**
             * <p>网段。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.0/24</p>
             */
            public Builder cidr(String cidr) {
                this.cidr = cidr;
                return this;
            }

            /**
             * <p>所引用资源的标识，须与引用类型匹配。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            public Switches build() {
                return new Switches(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class TestNetwork extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AffectedTasks")
        private java.util.List<AffectedTasks> affectedTasks;

        @com.aliyun.core.annotation.NameInMap("Mode")
        @com.aliyun.core.annotation.Validation(required = true)
        private String mode;

        @com.aliyun.core.annotation.NameInMap("ProbeTargets")
        private java.util.List<ProbeTargets> probeTargets;

        @com.aliyun.core.annotation.NameInMap("ReadySwitchIds")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> readySwitchIds;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("RouteError")
        private String routeError;

        @com.aliyun.core.annotation.NameInMap("RouteRevision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long routeRevision;

        @com.aliyun.core.annotation.NameInMap("RouteState")
        @com.aliyun.core.annotation.Validation(required = true)
        private String routeState;

        @com.aliyun.core.annotation.NameInMap("SecurityGroupIds")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> securityGroupIds;

        @com.aliyun.core.annotation.NameInMap("Switches")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Switches> switches;

        @com.aliyun.core.annotation.NameInMap("VerifiedRouteRevision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long verifiedRouteRevision;

        private TestNetwork(Builder builder) {
            this.affectedTasks = builder.affectedTasks;
            this.mode = builder.mode;
            this.probeTargets = builder.probeTargets;
            this.readySwitchIds = builder.readySwitchIds;
            this.revision = builder.revision;
            this.routeError = builder.routeError;
            this.routeRevision = builder.routeRevision;
            this.routeState = builder.routeState;
            this.securityGroupIds = builder.securityGroupIds;
            this.switches = builder.switches;
            this.verifiedRouteRevision = builder.verifiedRouteRevision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TestNetwork create() {
            return builder().build();
        }

        /**
         * @return affectedTasks
         */
        public java.util.List<AffectedTasks> getAffectedTasks() {
            return this.affectedTasks;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return probeTargets
         */
        public java.util.List<ProbeTargets> getProbeTargets() {
            return this.probeTargets;
        }

        /**
         * @return readySwitchIds
         */
        public java.util.List<String> getReadySwitchIds() {
            return this.readySwitchIds;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        /**
         * @return routeError
         */
        public String getRouteError() {
            return this.routeError;
        }

        /**
         * @return routeRevision
         */
        public Long getRouteRevision() {
            return this.routeRevision;
        }

        /**
         * @return routeState
         */
        public String getRouteState() {
            return this.routeState;
        }

        /**
         * @return securityGroupIds
         */
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        /**
         * @return switches
         */
        public java.util.List<Switches> getSwitches() {
            return this.switches;
        }

        /**
         * @return verifiedRouteRevision
         */
        public Long getVerifiedRouteRevision() {
            return this.verifiedRouteRevision;
        }

        public static final class Builder {
            private java.util.List<AffectedTasks> affectedTasks; 
            private String mode; 
            private java.util.List<ProbeTargets> probeTargets; 
            private java.util.List<String> readySwitchIds; 
            private Long revision; 
            private String routeError; 
            private Long routeRevision; 
            private String routeState; 
            private java.util.List<String> securityGroupIds; 
            private java.util.List<Switches> switches; 
            private Long verifiedRouteRevision; 

            private Builder() {
            } 

            private Builder(TestNetwork model) {
                this.affectedTasks = model.affectedTasks;
                this.mode = model.mode;
                this.probeTargets = model.probeTargets;
                this.readySwitchIds = model.readySwitchIds;
                this.revision = model.revision;
                this.routeError = model.routeError;
                this.routeRevision = model.routeRevision;
                this.routeState = model.routeState;
                this.securityGroupIds = model.securityGroupIds;
                this.switches = model.switches;
                this.verifiedRouteRevision = model.verifiedRouteRevision;
            } 

            /**
             * <p>受影响的任务列表。</p>
             */
            public Builder affectedTasks(java.util.List<AffectedTasks> affectedTasks) {
                this.affectedTasks = affectedTasks;
                return this;
            }

            /**
             * <p>模式。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECTED</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>探测目标列表。</p>
             */
            public Builder probeTargets(java.util.List<ProbeTargets> probeTargets) {
                this.probeTargets = probeTargets;
                return this;
            }

            /**
             * <p>就绪交换机 ID 列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder readySwitchIds(java.util.List<String> readySwitchIds) {
                this.readySwitchIds = readySwitchIds;
                return this;
            }

            /**
             * <p>修订版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            /**
             * <p>路由错误。</p>
             * 
             * <strong>example:</strong>
             * <p>目标路由尚未就绪</p>
             */
            public Builder routeError(String routeError) {
                this.routeError = routeError;
                return this;
            }

            /**
             * <p>路由修订版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder routeRevision(Long routeRevision) {
                this.routeRevision = routeRevision;
                return this;
            }

            /**
             * <p>路由状态。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder routeState(String routeState) {
                this.routeState = routeState;
                return this;
            }

            /**
             * <p>安全分组 ID 列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder securityGroupIds(java.util.List<String> securityGroupIds) {
                this.securityGroupIds = securityGroupIds;
                return this;
            }

            /**
             * <p>交换机列表。</p>
             * <p>This parameter is required.</p>
             */
            public Builder switches(java.util.List<Switches> switches) {
                this.switches = switches;
                return this;
            }

            /**
             * <p>已验证路由修订版本。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder verifiedRouteRevision(Long verifiedRouteRevision) {
                this.verifiedRouteRevision = verifiedRouteRevision;
                return this;
            }

            public TestNetwork build() {
                return new TestNetwork(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Capabilities")
        @com.aliyun.core.annotation.Validation(required = true)
        private Capabilities capabilities;

        @com.aliyun.core.annotation.NameInMap("CustomerVpcId")
        private String customerVpcId;

        @com.aliyun.core.annotation.NameInMap("CustomerVpcRegion")
        private String customerVpcRegion;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Limits")
        @com.aliyun.core.annotation.Validation(required = true)
        private Limits limits;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("PrivateNetworkSetup")
        private PrivateNetworkSetup privateNetworkSetup;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private String revision;

        @com.aliyun.core.annotation.NameInMap("TestNetwork")
        private TestNetwork testNetwork;

        @com.aliyun.core.annotation.NameInMap("WorkspaceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String workspaceId;

        private Data(Builder builder) {
            this.capabilities = builder.capabilities;
            this.customerVpcId = builder.customerVpcId;
            this.customerVpcRegion = builder.customerVpcRegion;
            this.description = builder.description;
            this.limits = builder.limits;
            this.name = builder.name;
            this.privateNetworkSetup = builder.privateNetworkSetup;
            this.regionId = builder.regionId;
            this.revision = builder.revision;
            this.testNetwork = builder.testNetwork;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return capabilities
         */
        public Capabilities getCapabilities() {
            return this.capabilities;
        }

        /**
         * @return customerVpcId
         */
        public String getCustomerVpcId() {
            return this.customerVpcId;
        }

        /**
         * @return customerVpcRegion
         */
        public String getCustomerVpcRegion() {
            return this.customerVpcRegion;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return limits
         */
        public Limits getLimits() {
            return this.limits;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return privateNetworkSetup
         */
        public PrivateNetworkSetup getPrivateNetworkSetup() {
            return this.privateNetworkSetup;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return revision
         */
        public String getRevision() {
            return this.revision;
        }

        /**
         * @return testNetwork
         */
        public TestNetwork getTestNetwork() {
            return this.testNetwork;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private Capabilities capabilities; 
            private String customerVpcId; 
            private String customerVpcRegion; 
            private String description; 
            private Limits limits; 
            private String name; 
            private PrivateNetworkSetup privateNetworkSetup; 
            private String regionId; 
            private String revision; 
            private TestNetwork testNetwork; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.capabilities = model.capabilities;
                this.customerVpcId = model.customerVpcId;
                this.customerVpcRegion = model.customerVpcRegion;
                this.description = model.description;
                this.limits = model.limits;
                this.name = model.name;
                this.privateNetworkSetup = model.privateNetworkSetup;
                this.regionId = model.regionId;
                this.revision = model.revision;
                this.testNetwork = model.testNetwork;
                this.workspaceId = model.workspaceId;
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
             * <p>客户VPC ID。</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-bp1example00000000001</p>
             */
            public Builder customerVpcId(String customerVpcId) {
                this.customerVpcId = customerVpcId;
                return this;
            }

            /**
             * <p>客户VPC地域。</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder customerVpcRegion(String customerVpcRegion) {
                this.customerVpcRegion = customerVpcRegion;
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
             * <p>限制。</p>
             * <p>This parameter is required.</p>
             */
            public Builder limits(Limits limits) {
                this.limits = limits;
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
             * <p>工作空间私网接入准备状态。</p>
             */
            public Builder privateNetworkSetup(PrivateNetworkSetup privateNetworkSetup) {
                this.privateNetworkSetup = privateNetworkSetup;
                return this;
            }

            /**
             * <p>地域 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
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
             * <p>测试网络。</p>
             */
            public Builder testNetwork(TestNetwork testNetwork) {
                this.testNetwork = testNetwork;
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
                this.workspaceId = workspaceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
