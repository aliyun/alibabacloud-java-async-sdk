// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_enterprise20181101.models;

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
 * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
 *
 * <p>ListLhTaskFlowAndScenarioResponseBody</p>
 */
public class ListLhTaskFlowAndScenarioResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("RawDAGList")
    private RawDAGList rawDAGList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ScenarioDAGList")
    private ScenarioDAGList scenarioDAGList;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListLhTaskFlowAndScenarioResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.rawDAGList = builder.rawDAGList;
        this.requestId = builder.requestId;
        this.scenarioDAGList = builder.scenarioDAGList;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListLhTaskFlowAndScenarioResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return rawDAGList
     */
    public RawDAGList getRawDAGList() {
        return this.rawDAGList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scenarioDAGList
     */
    public ScenarioDAGList getScenarioDAGList() {
        return this.scenarioDAGList;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String errorCode; 
        private String errorMessage; 
        private RawDAGList rawDAGList; 
        private String requestId; 
        private ScenarioDAGList scenarioDAGList; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListLhTaskFlowAndScenarioResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.rawDAGList = model.rawDAGList;
            this.requestId = model.requestId;
            this.scenarioDAGList = model.scenarioDAGList;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * RawDAGList.
         */
        public Builder rawDAGList(RawDAGList rawDAGList) {
            this.rawDAGList = rawDAGList;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>48602B78-0DDF-414C-8688-70CAB6070115</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * ScenarioDAGList.
         */
        public Builder scenarioDAGList(ScenarioDAGList scenarioDAGList) {
            this.scenarioDAGList = scenarioDAGList;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The request was successful.</li>
         * <li><strong>false</strong>: The request failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListLhTaskFlowAndScenarioResponseBody build() {
            return new ListLhTaskFlowAndScenarioResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
     *
     * <p>ListLhTaskFlowAndScenarioResponseBody</p>
     */
    public static class Dag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CanEdit")
        private Boolean canEdit;

        @com.aliyun.core.annotation.NameInMap("CreatorId")
        private String creatorId;

        @com.aliyun.core.annotation.NameInMap("CreatorNickName")
        private String creatorNickName;

        @com.aliyun.core.annotation.NameInMap("DagName")
        private String dagName;

        @com.aliyun.core.annotation.NameInMap("DagOwnerId")
        private String dagOwnerId;

        @com.aliyun.core.annotation.NameInMap("DagOwnerNickName")
        private String dagOwnerNickName;

        @com.aliyun.core.annotation.NameInMap("DataFlowId")
        private Long dataFlowId;

        @com.aliyun.core.annotation.NameInMap("DemoId")
        private String demoId;

        @com.aliyun.core.annotation.NameInMap("DeployId")
        private Long deployId;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsDeleted")
        private Boolean isDeleted;

        @com.aliyun.core.annotation.NameInMap("LatestInstanceStatus")
        private Integer latestInstanceStatus;

        @com.aliyun.core.annotation.NameInMap("LatestInstanceTime")
        private Integer latestInstanceTime;

        @com.aliyun.core.annotation.NameInMap("ScenarioId")
        private Long scenarioId;

        @com.aliyun.core.annotation.NameInMap("SpaceId")
        private Long spaceId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        private Dag(Builder builder) {
            this.canEdit = builder.canEdit;
            this.creatorId = builder.creatorId;
            this.creatorNickName = builder.creatorNickName;
            this.dagName = builder.dagName;
            this.dagOwnerId = builder.dagOwnerId;
            this.dagOwnerNickName = builder.dagOwnerNickName;
            this.dataFlowId = builder.dataFlowId;
            this.demoId = builder.demoId;
            this.deployId = builder.deployId;
            this.id = builder.id;
            this.isDeleted = builder.isDeleted;
            this.latestInstanceStatus = builder.latestInstanceStatus;
            this.latestInstanceTime = builder.latestInstanceTime;
            this.scenarioId = builder.scenarioId;
            this.spaceId = builder.spaceId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dag create() {
            return builder().build();
        }

        /**
         * @return canEdit
         */
        public Boolean getCanEdit() {
            return this.canEdit;
        }

        /**
         * @return creatorId
         */
        public String getCreatorId() {
            return this.creatorId;
        }

        /**
         * @return creatorNickName
         */
        public String getCreatorNickName() {
            return this.creatorNickName;
        }

        /**
         * @return dagName
         */
        public String getDagName() {
            return this.dagName;
        }

        /**
         * @return dagOwnerId
         */
        public String getDagOwnerId() {
            return this.dagOwnerId;
        }

        /**
         * @return dagOwnerNickName
         */
        public String getDagOwnerNickName() {
            return this.dagOwnerNickName;
        }

        /**
         * @return dataFlowId
         */
        public Long getDataFlowId() {
            return this.dataFlowId;
        }

        /**
         * @return demoId
         */
        public String getDemoId() {
            return this.demoId;
        }

        /**
         * @return deployId
         */
        public Long getDeployId() {
            return this.deployId;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isDeleted
         */
        public Boolean getIsDeleted() {
            return this.isDeleted;
        }

        /**
         * @return latestInstanceStatus
         */
        public Integer getLatestInstanceStatus() {
            return this.latestInstanceStatus;
        }

        /**
         * @return latestInstanceTime
         */
        public Integer getLatestInstanceTime() {
            return this.latestInstanceTime;
        }

        /**
         * @return scenarioId
         */
        public Long getScenarioId() {
            return this.scenarioId;
        }

        /**
         * @return spaceId
         */
        public Long getSpaceId() {
            return this.spaceId;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Boolean canEdit; 
            private String creatorId; 
            private String creatorNickName; 
            private String dagName; 
            private String dagOwnerId; 
            private String dagOwnerNickName; 
            private Long dataFlowId; 
            private String demoId; 
            private Long deployId; 
            private Long id; 
            private Boolean isDeleted; 
            private Integer latestInstanceStatus; 
            private Integer latestInstanceTime; 
            private Long scenarioId; 
            private Long spaceId; 
            private Integer status; 

            private Builder() {
            } 

            private Builder(Dag model) {
                this.canEdit = model.canEdit;
                this.creatorId = model.creatorId;
                this.creatorNickName = model.creatorNickName;
                this.dagName = model.dagName;
                this.dagOwnerId = model.dagOwnerId;
                this.dagOwnerNickName = model.dagOwnerNickName;
                this.dataFlowId = model.dataFlowId;
                this.demoId = model.demoId;
                this.deployId = model.deployId;
                this.id = model.id;
                this.isDeleted = model.isDeleted;
                this.latestInstanceStatus = model.latestInstanceStatus;
                this.latestInstanceTime = model.latestInstanceTime;
                this.scenarioId = model.scenarioId;
                this.spaceId = model.spaceId;
                this.status = model.status;
            } 

            /**
             * CanEdit.
             */
            public Builder canEdit(Boolean canEdit) {
                this.canEdit = canEdit;
                return this;
            }

            /**
             * CreatorId.
             */
            public Builder creatorId(String creatorId) {
                this.creatorId = creatorId;
                return this;
            }

            /**
             * CreatorNickName.
             */
            public Builder creatorNickName(String creatorNickName) {
                this.creatorNickName = creatorNickName;
                return this;
            }

            /**
             * DagName.
             */
            public Builder dagName(String dagName) {
                this.dagName = dagName;
                return this;
            }

            /**
             * DagOwnerId.
             */
            public Builder dagOwnerId(String dagOwnerId) {
                this.dagOwnerId = dagOwnerId;
                return this;
            }

            /**
             * DagOwnerNickName.
             */
            public Builder dagOwnerNickName(String dagOwnerNickName) {
                this.dagOwnerNickName = dagOwnerNickName;
                return this;
            }

            /**
             * DataFlowId.
             */
            public Builder dataFlowId(Long dataFlowId) {
                this.dataFlowId = dataFlowId;
                return this;
            }

            /**
             * DemoId.
             */
            public Builder demoId(String demoId) {
                this.demoId = demoId;
                return this;
            }

            /**
             * DeployId.
             */
            public Builder deployId(Long deployId) {
                this.deployId = deployId;
                return this;
            }

            /**
             * Id.
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * IsDeleted.
             */
            public Builder isDeleted(Boolean isDeleted) {
                this.isDeleted = isDeleted;
                return this;
            }

            /**
             * LatestInstanceStatus.
             */
            public Builder latestInstanceStatus(Integer latestInstanceStatus) {
                this.latestInstanceStatus = latestInstanceStatus;
                return this;
            }

            /**
             * LatestInstanceTime.
             */
            public Builder latestInstanceTime(Integer latestInstanceTime) {
                this.latestInstanceTime = latestInstanceTime;
                return this;
            }

            /**
             * ScenarioId.
             */
            public Builder scenarioId(Long scenarioId) {
                this.scenarioId = scenarioId;
                return this;
            }

            /**
             * SpaceId.
             */
            public Builder spaceId(Long spaceId) {
                this.spaceId = spaceId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            public Dag build() {
                return new Dag(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
     *
     * <p>ListLhTaskFlowAndScenarioResponseBody</p>
     */
    public static class RawDAGList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dag")
        private java.util.List<Dag> dag;

        private RawDAGList(Builder builder) {
            this.dag = builder.dag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RawDAGList create() {
            return builder().build();
        }

        /**
         * @return dag
         */
        public java.util.List<Dag> getDag() {
            return this.dag;
        }

        public static final class Builder {
            private java.util.List<Dag> dag; 

            private Builder() {
            } 

            private Builder(RawDAGList model) {
                this.dag = model.dag;
            } 

            /**
             * Dag.
             */
            public Builder dag(java.util.List<Dag> dag) {
                this.dag = dag;
                return this;
            }

            public RawDAGList build() {
                return new RawDAGList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
     *
     * <p>ListLhTaskFlowAndScenarioResponseBody</p>
     */
    public static class DagListDag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CanEdit")
        private Boolean canEdit;

        @com.aliyun.core.annotation.NameInMap("CreatorId")
        private String creatorId;

        @com.aliyun.core.annotation.NameInMap("CreatorNickName")
        private String creatorNickName;

        @com.aliyun.core.annotation.NameInMap("DagName")
        private String dagName;

        @com.aliyun.core.annotation.NameInMap("DagOwnerId")
        private String dagOwnerId;

        @com.aliyun.core.annotation.NameInMap("DagOwnerNickName")
        private String dagOwnerNickName;

        @com.aliyun.core.annotation.NameInMap("DataFlowId")
        private Long dataFlowId;

        @com.aliyun.core.annotation.NameInMap("DemoId")
        private String demoId;

        @com.aliyun.core.annotation.NameInMap("DeployId")
        private Long deployId;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsDeleted")
        private Boolean isDeleted;

        @com.aliyun.core.annotation.NameInMap("LatestInstanceStatus")
        private Integer latestInstanceStatus;

        @com.aliyun.core.annotation.NameInMap("LatestInstanceTime")
        private Integer latestInstanceTime;

        @com.aliyun.core.annotation.NameInMap("ScenarioId")
        private Long scenarioId;

        @com.aliyun.core.annotation.NameInMap("SpaceId")
        private Long spaceId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        private DagListDag(Builder builder) {
            this.canEdit = builder.canEdit;
            this.creatorId = builder.creatorId;
            this.creatorNickName = builder.creatorNickName;
            this.dagName = builder.dagName;
            this.dagOwnerId = builder.dagOwnerId;
            this.dagOwnerNickName = builder.dagOwnerNickName;
            this.dataFlowId = builder.dataFlowId;
            this.demoId = builder.demoId;
            this.deployId = builder.deployId;
            this.id = builder.id;
            this.isDeleted = builder.isDeleted;
            this.latestInstanceStatus = builder.latestInstanceStatus;
            this.latestInstanceTime = builder.latestInstanceTime;
            this.scenarioId = builder.scenarioId;
            this.spaceId = builder.spaceId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DagListDag create() {
            return builder().build();
        }

        /**
         * @return canEdit
         */
        public Boolean getCanEdit() {
            return this.canEdit;
        }

        /**
         * @return creatorId
         */
        public String getCreatorId() {
            return this.creatorId;
        }

        /**
         * @return creatorNickName
         */
        public String getCreatorNickName() {
            return this.creatorNickName;
        }

        /**
         * @return dagName
         */
        public String getDagName() {
            return this.dagName;
        }

        /**
         * @return dagOwnerId
         */
        public String getDagOwnerId() {
            return this.dagOwnerId;
        }

        /**
         * @return dagOwnerNickName
         */
        public String getDagOwnerNickName() {
            return this.dagOwnerNickName;
        }

        /**
         * @return dataFlowId
         */
        public Long getDataFlowId() {
            return this.dataFlowId;
        }

        /**
         * @return demoId
         */
        public String getDemoId() {
            return this.demoId;
        }

        /**
         * @return deployId
         */
        public Long getDeployId() {
            return this.deployId;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isDeleted
         */
        public Boolean getIsDeleted() {
            return this.isDeleted;
        }

        /**
         * @return latestInstanceStatus
         */
        public Integer getLatestInstanceStatus() {
            return this.latestInstanceStatus;
        }

        /**
         * @return latestInstanceTime
         */
        public Integer getLatestInstanceTime() {
            return this.latestInstanceTime;
        }

        /**
         * @return scenarioId
         */
        public Long getScenarioId() {
            return this.scenarioId;
        }

        /**
         * @return spaceId
         */
        public Long getSpaceId() {
            return this.spaceId;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        public static final class Builder {
            private Boolean canEdit; 
            private String creatorId; 
            private String creatorNickName; 
            private String dagName; 
            private String dagOwnerId; 
            private String dagOwnerNickName; 
            private Long dataFlowId; 
            private String demoId; 
            private Long deployId; 
            private Long id; 
            private Boolean isDeleted; 
            private Integer latestInstanceStatus; 
            private Integer latestInstanceTime; 
            private Long scenarioId; 
            private Long spaceId; 
            private Integer status; 

            private Builder() {
            } 

            private Builder(DagListDag model) {
                this.canEdit = model.canEdit;
                this.creatorId = model.creatorId;
                this.creatorNickName = model.creatorNickName;
                this.dagName = model.dagName;
                this.dagOwnerId = model.dagOwnerId;
                this.dagOwnerNickName = model.dagOwnerNickName;
                this.dataFlowId = model.dataFlowId;
                this.demoId = model.demoId;
                this.deployId = model.deployId;
                this.id = model.id;
                this.isDeleted = model.isDeleted;
                this.latestInstanceStatus = model.latestInstanceStatus;
                this.latestInstanceTime = model.latestInstanceTime;
                this.scenarioId = model.scenarioId;
                this.spaceId = model.spaceId;
                this.status = model.status;
            } 

            /**
             * CanEdit.
             */
            public Builder canEdit(Boolean canEdit) {
                this.canEdit = canEdit;
                return this;
            }

            /**
             * CreatorId.
             */
            public Builder creatorId(String creatorId) {
                this.creatorId = creatorId;
                return this;
            }

            /**
             * CreatorNickName.
             */
            public Builder creatorNickName(String creatorNickName) {
                this.creatorNickName = creatorNickName;
                return this;
            }

            /**
             * DagName.
             */
            public Builder dagName(String dagName) {
                this.dagName = dagName;
                return this;
            }

            /**
             * DagOwnerId.
             */
            public Builder dagOwnerId(String dagOwnerId) {
                this.dagOwnerId = dagOwnerId;
                return this;
            }

            /**
             * DagOwnerNickName.
             */
            public Builder dagOwnerNickName(String dagOwnerNickName) {
                this.dagOwnerNickName = dagOwnerNickName;
                return this;
            }

            /**
             * DataFlowId.
             */
            public Builder dataFlowId(Long dataFlowId) {
                this.dataFlowId = dataFlowId;
                return this;
            }

            /**
             * DemoId.
             */
            public Builder demoId(String demoId) {
                this.demoId = demoId;
                return this;
            }

            /**
             * DeployId.
             */
            public Builder deployId(Long deployId) {
                this.deployId = deployId;
                return this;
            }

            /**
             * Id.
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * IsDeleted.
             */
            public Builder isDeleted(Boolean isDeleted) {
                this.isDeleted = isDeleted;
                return this;
            }

            /**
             * LatestInstanceStatus.
             */
            public Builder latestInstanceStatus(Integer latestInstanceStatus) {
                this.latestInstanceStatus = latestInstanceStatus;
                return this;
            }

            /**
             * LatestInstanceTime.
             */
            public Builder latestInstanceTime(Integer latestInstanceTime) {
                this.latestInstanceTime = latestInstanceTime;
                return this;
            }

            /**
             * ScenarioId.
             */
            public Builder scenarioId(Long scenarioId) {
                this.scenarioId = scenarioId;
                return this;
            }

            /**
             * SpaceId.
             */
            public Builder spaceId(Long spaceId) {
                this.spaceId = spaceId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            public DagListDag build() {
                return new DagListDag(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
     *
     * <p>ListLhTaskFlowAndScenarioResponseBody</p>
     */
    public static class DagList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dag")
        private java.util.List<DagListDag> dag;

        private DagList(Builder builder) {
            this.dag = builder.dag;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DagList create() {
            return builder().build();
        }

        /**
         * @return dag
         */
        public java.util.List<DagListDag> getDag() {
            return this.dag;
        }

        public static final class Builder {
            private java.util.List<DagListDag> dag; 

            private Builder() {
            } 

            private Builder(DagList model) {
                this.dag = model.dag;
            } 

            /**
             * Dag.
             */
            public Builder dag(java.util.List<DagListDag> dag) {
                this.dag = dag;
                return this;
            }

            public DagList build() {
                return new DagList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
     *
     * <p>ListLhTaskFlowAndScenarioResponseBody</p>
     */
    public static class Scenario extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatorId")
        private String creatorId;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ScenarioName")
        private String scenarioName;

        private Scenario(Builder builder) {
            this.creatorId = builder.creatorId;
            this.description = builder.description;
            this.scenarioName = builder.scenarioName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scenario create() {
            return builder().build();
        }

        /**
         * @return creatorId
         */
        public String getCreatorId() {
            return this.creatorId;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return scenarioName
         */
        public String getScenarioName() {
            return this.scenarioName;
        }

        public static final class Builder {
            private String creatorId; 
            private String description; 
            private String scenarioName; 

            private Builder() {
            } 

            private Builder(Scenario model) {
                this.creatorId = model.creatorId;
                this.description = model.description;
                this.scenarioName = model.scenarioName;
            } 

            /**
             * CreatorId.
             */
            public Builder creatorId(String creatorId) {
                this.creatorId = creatorId;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * ScenarioName.
             */
            public Builder scenarioName(String scenarioName) {
                this.scenarioName = scenarioName;
                return this;
            }

            public Scenario build() {
                return new Scenario(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
     *
     * <p>ListLhTaskFlowAndScenarioResponseBody</p>
     */
    public static class ScenarioDAG extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DagList")
        private DagList dagList;

        @com.aliyun.core.annotation.NameInMap("Scenario")
        private Scenario scenario;

        private ScenarioDAG(Builder builder) {
            this.dagList = builder.dagList;
            this.scenario = builder.scenario;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScenarioDAG create() {
            return builder().build();
        }

        /**
         * @return dagList
         */
        public DagList getDagList() {
            return this.dagList;
        }

        /**
         * @return scenario
         */
        public Scenario getScenario() {
            return this.scenario;
        }

        public static final class Builder {
            private DagList dagList; 
            private Scenario scenario; 

            private Builder() {
            } 

            private Builder(ScenarioDAG model) {
                this.dagList = model.dagList;
                this.scenario = model.scenario;
            } 

            /**
             * DagList.
             */
            public Builder dagList(DagList dagList) {
                this.dagList = dagList;
                return this;
            }

            /**
             * Scenario.
             */
            public Builder scenario(Scenario scenario) {
                this.scenario = scenario;
                return this;
            }

            public ScenarioDAG build() {
                return new ScenarioDAG(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListLhTaskFlowAndScenarioResponseBody} extends {@link TeaModel}
     *
     * <p>ListLhTaskFlowAndScenarioResponseBody</p>
     */
    public static class ScenarioDAGList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ScenarioDAG")
        private java.util.List<ScenarioDAG> scenarioDAG;

        private ScenarioDAGList(Builder builder) {
            this.scenarioDAG = builder.scenarioDAG;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ScenarioDAGList create() {
            return builder().build();
        }

        /**
         * @return scenarioDAG
         */
        public java.util.List<ScenarioDAG> getScenarioDAG() {
            return this.scenarioDAG;
        }

        public static final class Builder {
            private java.util.List<ScenarioDAG> scenarioDAG; 

            private Builder() {
            } 

            private Builder(ScenarioDAGList model) {
                this.scenarioDAG = model.scenarioDAG;
            } 

            /**
             * ScenarioDAG.
             */
            public Builder scenarioDAG(java.util.List<ScenarioDAG> scenarioDAG) {
                this.scenarioDAG = scenarioDAG;
                return this;
            }

            public ScenarioDAGList build() {
                return new ScenarioDAGList(this);
            } 

        } 

    }
}
