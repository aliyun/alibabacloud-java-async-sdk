// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link ListInstancesRequest} extends {@link RequestModel}
 *
 * <p>ListInstancesRequest</p>
 */
public class ListInstancesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Env")
    private String env;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ListQuery")
    private ListQuery listQuery;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    private ListInstancesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.env = builder.env;
        this.listQuery = builder.listQuery;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return listQuery
     */
    public ListQuery getListQuery() {
        return this.listQuery;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    public static final class Builder extends Request.Builder<ListInstancesRequest, Builder> {
        private String regionId; 
        private String env; 
        private ListQuery listQuery; 
        private Long opTenantId; 
        private String opUserId; 

        private Builder() {
            super();
        } 

        private Builder(ListInstancesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.env = request.env;
            this.listQuery = request.listQuery;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The environment identifier. Valid values:</p>
         * <ul>
         * <li>DEV: Development environment. </li>
         * <li>PROD: Production environment. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PROD</p>
         */
        public Builder env(String env) {
            this.putQueryParameter("Env", env);
            this.env = env;
            return this;
        }

        /**
         * <p>The query request.</p>
         */
        public Builder listQuery(ListQuery listQuery) {
            String listQueryShrink = shrink(listQuery, "ListQuery", "json");
            this.putBodyParameter("ListQuery", listQueryShrink);
            this.listQuery = listQuery;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operator ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        @Override
        public ListInstancesRequest build() {
            return new ListInstancesRequest(this);
        } 

    } 

    /**
     * 
     * {@link ListInstancesRequest} extends {@link TeaModel}
     *
     * <p>ListInstancesRequest</p>
     */
    public static class ListQuery extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizType")
        private String bizType;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("FlowId")
        private String flowId;

        @com.aliyun.core.annotation.NameInMap("MaxBizDate")
        private String maxBizDate;

        @com.aliyun.core.annotation.NameInMap("MaxRunDate")
        private String maxRunDate;

        @com.aliyun.core.annotation.NameInMap("MinBizDate")
        private String minBizDate;

        @com.aliyun.core.annotation.NameInMap("MinRunDate")
        private String minRunDate;

        @com.aliyun.core.annotation.NameInMap("NodeId")
        private String nodeId;

        @com.aliyun.core.annotation.NameInMap("OwnerList")
        private java.util.List<String> ownerList;

        @com.aliyun.core.annotation.NameInMap("Page")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("PriorityList")
        private java.util.List<String> priorityList;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("RunStatusList")
        private java.util.List<String> runStatusList;

        @com.aliyun.core.annotation.NameInMap("SchedulePaused")
        private Boolean schedulePaused;

        @com.aliyun.core.annotation.NameInMap("SchedulePeriodList")
        private java.util.List<String> schedulePeriodList;

        @com.aliyun.core.annotation.NameInMap("ScheduleType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String scheduleType;

        @com.aliyun.core.annotation.NameInMap("SearchText")
        private String searchText;

        @com.aliyun.core.annotation.NameInMap("SubBizTypeList")
        private java.util.List<String> subBizTypeList;

        @com.aliyun.core.annotation.NameInMap("TagList")
        private java.util.List<String> tagList;

        private ListQuery(Builder builder) {
            this.bizType = builder.bizType;
            this.bizUnitId = builder.bizUnitId;
            this.flowId = builder.flowId;
            this.maxBizDate = builder.maxBizDate;
            this.maxRunDate = builder.maxRunDate;
            this.minBizDate = builder.minBizDate;
            this.minRunDate = builder.minRunDate;
            this.nodeId = builder.nodeId;
            this.ownerList = builder.ownerList;
            this.page = builder.page;
            this.pageSize = builder.pageSize;
            this.priorityList = builder.priorityList;
            this.projectId = builder.projectId;
            this.runStatusList = builder.runStatusList;
            this.schedulePaused = builder.schedulePaused;
            this.schedulePeriodList = builder.schedulePeriodList;
            this.scheduleType = builder.scheduleType;
            this.searchText = builder.searchText;
            this.subBizTypeList = builder.subBizTypeList;
            this.tagList = builder.tagList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ListQuery create() {
            return builder().build();
        }

        /**
         * @return bizType
         */
        public String getBizType() {
            return this.bizType;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return flowId
         */
        public String getFlowId() {
            return this.flowId;
        }

        /**
         * @return maxBizDate
         */
        public String getMaxBizDate() {
            return this.maxBizDate;
        }

        /**
         * @return maxRunDate
         */
        public String getMaxRunDate() {
            return this.maxRunDate;
        }

        /**
         * @return minBizDate
         */
        public String getMinBizDate() {
            return this.minBizDate;
        }

        /**
         * @return minRunDate
         */
        public String getMinRunDate() {
            return this.minRunDate;
        }

        /**
         * @return nodeId
         */
        public String getNodeId() {
            return this.nodeId;
        }

        /**
         * @return ownerList
         */
        public java.util.List<String> getOwnerList() {
            return this.ownerList;
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return priorityList
         */
        public java.util.List<String> getPriorityList() {
            return this.priorityList;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return runStatusList
         */
        public java.util.List<String> getRunStatusList() {
            return this.runStatusList;
        }

        /**
         * @return schedulePaused
         */
        public Boolean getSchedulePaused() {
            return this.schedulePaused;
        }

        /**
         * @return schedulePeriodList
         */
        public java.util.List<String> getSchedulePeriodList() {
            return this.schedulePeriodList;
        }

        /**
         * @return scheduleType
         */
        public String getScheduleType() {
            return this.scheduleType;
        }

        /**
         * @return searchText
         */
        public String getSearchText() {
            return this.searchText;
        }

        /**
         * @return subBizTypeList
         */
        public java.util.List<String> getSubBizTypeList() {
            return this.subBizTypeList;
        }

        /**
         * @return tagList
         */
        public java.util.List<String> getTagList() {
            return this.tagList;
        }

        public static final class Builder {
            private String bizType; 
            private Long bizUnitId; 
            private String flowId; 
            private String maxBizDate; 
            private String maxRunDate; 
            private String minBizDate; 
            private String minRunDate; 
            private String nodeId; 
            private java.util.List<String> ownerList; 
            private Integer page; 
            private Integer pageSize; 
            private java.util.List<String> priorityList; 
            private Long projectId; 
            private java.util.List<String> runStatusList; 
            private Boolean schedulePaused; 
            private java.util.List<String> schedulePeriodList; 
            private String scheduleType; 
            private String searchText; 
            private java.util.List<String> subBizTypeList; 
            private java.util.List<String> tagList; 

            private Builder() {
            } 

            private Builder(ListQuery model) {
                this.bizType = model.bizType;
                this.bizUnitId = model.bizUnitId;
                this.flowId = model.flowId;
                this.maxBizDate = model.maxBizDate;
                this.maxRunDate = model.maxRunDate;
                this.minBizDate = model.minBizDate;
                this.minRunDate = model.minRunDate;
                this.nodeId = model.nodeId;
                this.ownerList = model.ownerList;
                this.page = model.page;
                this.pageSize = model.pageSize;
                this.priorityList = model.priorityList;
                this.projectId = model.projectId;
                this.runStatusList = model.runStatusList;
                this.schedulePaused = model.schedulePaused;
                this.schedulePeriodList = model.schedulePeriodList;
                this.scheduleType = model.scheduleType;
                this.searchText = model.searchText;
                this.subBizTypeList = model.subBizTypeList;
                this.tagList = model.tagList;
            } 

            /**
             * <p>The business type. Valid values:</p>
             * <ul>
             * <li>SCRIPT: Script instance.</li>
             * <li>LOGICAL_TABLE: Logical table.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SCRIPT</p>
             */
            public Builder bizType(String bizType) {
                this.bizType = bizType;
                return this;
            }

            /**
             * <p>The business unit ID. This parameter is required when you query aggregate logical tables.</p>
             * 
             * <strong>example:</strong>
             * <p>6232322111</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The task flow ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1021</p>
             */
            public Builder flowId(String flowId) {
                this.flowId = flowId;
                return this;
            }

            /**
             * <p>The end business date and time. The time format must comply with the partition format specified by the business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-31</p>
             */
            public Builder maxBizDate(String maxBizDate) {
                this.maxBizDate = maxBizDate;
                return this;
            }

            /**
             * <p>The maximum instance run time, in the YYYY-MM-DD format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-31</p>
             */
            public Builder maxRunDate(String maxRunDate) {
                this.maxRunDate = maxRunDate;
                return this;
            }

            /**
             * <p>The start business date and time. The time format must comply with the partition format specified by the business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-30</p>
             */
            public Builder minBizDate(String minBizDate) {
                this.minBizDate = minBizDate;
                return this;
            }

            /**
             * <p>The minimum instance run time, in the YYYY-MM-DD format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-05-30</p>
             */
            public Builder minRunDate(String minRunDate) {
                this.minRunDate = minRunDate;
                return this;
            }

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>n_23131</p>
             */
            public Builder nodeId(String nodeId) {
                this.nodeId = nodeId;
                return this;
            }

            /**
             * <p>The node owners.</p>
             */
            public Builder ownerList(java.util.List<String> ownerList) {
                this.ownerList = ownerList;
                return this;
            }

            /**
             * <p>The page number.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The number of records per page.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The priorities. Valid values:</p>
             * <ul>
             * <li>HIGHEST</li>
             * <li>HIGH</li>
             * <li>MIDDLE</li>
             * <li>LOW</li>
             * <li>LOWEST</li>
             * </ul>
             */
            public Builder priorityList(java.util.List<String> priorityList) {
                this.priorityList = priorityList;
                return this;
            }

            /**
             * <p>The project ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>131311111321</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The run status. Valid values:</p>
             * <ul>
             * <li>INIT: Initialization.</li>
             * <li>WAIT_SUBMISSION: Waiting for commit.</li>
             * <li>WAIT_SCHEDULE: Waiting for the scheduling time.</li>
             * <li>DISPATCH_BLOCKED: Throttled.</li>
             * <li>WAIT_RESOURCE: Waiting for scheduling resources.</li>
             * <li>RUNNING: Running.</li>
             * <li>SUCCESS: Succeeded.</li>
             * <li>FAILED: Failed.</li>
             * </ul>
             */
            public Builder runStatusList(java.util.List<String> runStatusList) {
                this.runStatusList = runStatusList;
                return this;
            }

            /**
             * <p>Specifies whether scheduling is paused.</p>
             */
            public Builder schedulePaused(Boolean schedulePaused) {
                this.schedulePaused = schedulePaused;
                return this;
            }

            /**
             * <p>The scheduling periods. Valid values:</p>
             * <ul>
             * <li>YEARLY</li>
             * <li>MONTHLY</li>
             * <li>WEEKLY</li>
             * <li>DAILY</li>
             * <li>HOURLY</li>
             * <li>MINUTELY</li>
             * </ul>
             */
            public Builder schedulePeriodList(java.util.List<String> schedulePeriodList) {
                this.schedulePeriodList = schedulePeriodList;
                return this;
            }

            /**
             * <p>The instance scheduling type. Valid values:</p>
             * <ul>
             * <li>NORMAL: Periodic instance.</li>
             * <li>MANUAL: Manual instance.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder scheduleType(String scheduleType) {
                this.scheduleType = scheduleType;
                return this;
            }

            /**
             * <p>The search text for fuzzy matching by node name or exact matching by node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>example-node</p>
             */
            public Builder searchText(String searchText) {
                this.searchText = searchText;
                return this;
            }

            /**
             * <p>The sub-business types. Valid values:</p>
             * <ul>
             * <li>MAX_COMPUTE_SQL</li>
             * <li>HIVE_SQL</li>
             * <li>SHELL</li>
             * <li>PYTHON</li>
             * <li>ONE_SERVICE_SQL</li>
             * <li>DATABASE_SQL</li>
             * </ul>
             */
            public Builder subBizTypeList(java.util.List<String> subBizTypeList) {
                this.subBizTypeList = subBizTypeList;
                return this;
            }

            /**
             * <p>The task tag filter list. Elements are numeric strings of task tag IDs, such as &quot;123&quot;. Filters the instance list by task tags. If this parameter is not specified or is empty, no filtering is applied and all instances are returned. If multiple tags are specified, instances matching any of the tags are returned (OR logic). Invalid elements, such as non-numeric values or values that exceed the maximum length, are ignored.</p>
             */
            public Builder tagList(java.util.List<String> tagList) {
                this.tagList = tagList;
                return this;
            }

            public ListQuery build() {
                return new ListQuery(this);
            } 

        } 

    }
}
