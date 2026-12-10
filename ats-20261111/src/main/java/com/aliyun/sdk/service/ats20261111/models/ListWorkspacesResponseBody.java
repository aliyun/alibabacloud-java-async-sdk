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
 * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
 *
 * <p>ListWorkspacesResponseBody</p>
 */
public class ListWorkspacesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    private ListWorkspacesResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListWorkspacesResponseBody create() {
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

        private Builder(ListWorkspacesResponseBody model) {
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

        public ListWorkspacesResponseBody build() {
            return new ListWorkspacesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspacesResponseBody</p>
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
     * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspacesResponseBody</p>
     */
    public static class LatestAttempt extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("FinishedAt")
        private String finishedAt;

        @com.aliyun.core.annotation.NameInMap("Historical")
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
     * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspacesResponseBody</p>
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
             * <p>探测目标的地址。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.1.23</p>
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
     * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspacesResponseBody</p>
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
             * <p>交换机 ID。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-bp1example00000000001</p>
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
     * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspacesResponseBody</p>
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
        private java.util.List<String> readySwitchIds;

        @com.aliyun.core.annotation.NameInMap("Revision")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long revision;

        @com.aliyun.core.annotation.NameInMap("RouteError")
        private String routeError;

        @com.aliyun.core.annotation.NameInMap("RouteRevision")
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
     * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspacesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomerVpcId")
        private String customerVpcId;

        @com.aliyun.core.annotation.NameInMap("CustomerVpcRegion")
        private String customerVpcRegion;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("RuntimeStatus")
        private String runtimeStatus;

        @com.aliyun.core.annotation.NameInMap("TestNetwork")
        private TestNetwork testNetwork;

        @com.aliyun.core.annotation.NameInMap("WorkspaceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String workspaceId;

        private Items(Builder builder) {
            this.customerVpcId = builder.customerVpcId;
            this.customerVpcRegion = builder.customerVpcRegion;
            this.description = builder.description;
            this.name = builder.name;
            this.regionId = builder.regionId;
            this.runtimeStatus = builder.runtimeStatus;
            this.testNetwork = builder.testNetwork;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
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
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return runtimeStatus
         */
        public String getRuntimeStatus() {
            return this.runtimeStatus;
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
            private String customerVpcId; 
            private String customerVpcRegion; 
            private String description; 
            private String name; 
            private String regionId; 
            private String runtimeStatus; 
            private TestNetwork testNetwork; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.customerVpcId = model.customerVpcId;
                this.customerVpcRegion = model.customerVpcRegion;
                this.description = model.description;
                this.name = model.name;
                this.regionId = model.regionId;
                this.runtimeStatus = model.runtimeStatus;
                this.testNetwork = model.testNetwork;
                this.workspaceId = model.workspaceId;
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
             * <p>工作空间运行环境的汇总状态。</p>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder runtimeStatus(String runtimeStatus) {
                this.runtimeStatus = runtimeStatus;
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
             * <p>工作空间的唯一标识，可用于查询该空间下的测试资源。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWorkspacesResponseBody} extends {@link TeaModel}
     *
     * <p>ListWorkspacesResponseBody</p>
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
