// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starrocks20221019.models;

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
 * {@link ListOperationHistoryRequest} extends {@link RequestModel}
 *
 * <p>ListOperationHistoryRequest</p>
 */
public class ListOperationHistoryRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationId")
    private String operationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationStatus")
    private String operationStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperationType")
    private String operationType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(maximum = 10000, minimum = 1)
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 100000, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private Long startTime;

    private ListOperationHistoryRequest(Builder builder) {
        super(builder);
        this.endTime = builder.endTime;
        this.instanceId = builder.instanceId;
        this.operationId = builder.operationId;
        this.operationStatus = builder.operationStatus;
        this.operationType = builder.operationType;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.startTime = builder.startTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListOperationHistoryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return operationId
     */
    public String getOperationId() {
        return this.operationId;
    }

    /**
     * @return operationStatus
     */
    public String getOperationStatus() {
        return this.operationStatus;
    }

    /**
     * @return operationType
     */
    public String getOperationType() {
        return this.operationType;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    public static final class Builder extends Request.Builder<ListOperationHistoryRequest, Builder> {
        private Long endTime; 
        private String instanceId; 
        private String operationId; 
        private String operationStatus; 
        private String operationType; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Long startTime; 

        private Builder() {
            super();
        } 

        private Builder(ListOperationHistoryRequest request) {
            super(request);
            this.endTime = request.endTime;
            this.instanceId = request.instanceId;
            this.operationId = request.operationId;
            this.operationStatus = request.operationStatus;
            this.operationType = request.operationType;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.startTime = request.startTime;
        } 

        /**
         * <p>The end time of the operation. The time is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1742179008000</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c-b25e21e24388****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The operation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>op-f49743caa809****</p>
         */
        public Builder operationId(String operationId) {
            this.putQueryParameter("OperationId", operationId);
            this.operationId = operationId;
            return this;
        }

        /**
         * <p>The operation status. Valid values:</p>
         * <ul>
         * <li>COMPLETED: completed</li>
         * <li>TERMINATED: terminated</li>
         * <li>HUMAN_PROCESSING: pending manual processing</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        public Builder operationStatus(String operationStatus) {
            this.putQueryParameter("OperationStatus", operationStatus);
            this.operationStatus = operationStatus;
            return this;
        }

        /**
         * <p>The operation type. Valid values:</p>
         * <ul>
         * <li>trial_to_official: upgrade from the trial edition to the standard edition</li>
         * <li>upgrade_version: version upgrade</li>
         * <li>update_configuration: configuration update</li>
         * <li>update_public_network_status: update the public network status</li>
         * <li>create_cluster: create a cluster</li>
         * <li>delete_cluster: delete a cluster</li>
         * <li>disable_cluster: stop a cluster</li>
         * <li>enable_cluster: recover a cluster</li>
         * <li>restart_cluster: restart a cluster</li>
         * <li>migrate_cluster: migrate a cluster</li>
         * <li>renew_cluster: cluster renewal</li>
         * <li>modify_charge_type: change the billing method</li>
         * <li>UPGRADE: upgrade a cluster</li>
         * <li>DOWNGRADE: downgrade a cluster</li>
         * <li>create_node_group: create a node group</li>
         * <li>delete_node_group: delete a node group</li>
         * <li>disable_node_group: stop a node group</li>
         * <li>enable_node_group: recover a node group</li>
         * <li>sre_operation: perform O&amp;M on a cluster</li>
         * <li>resource_change: resource change</li>
         * <li>disable_postpaid_resource: disable pay-as-you-go resources</li>
         * <li>enable_postpaid_resource: recover pay-as-you-go resources</li>
         * <li>restart_node_group: restart a compute group</li>
         * <li>enable_ha_cluster: enable high availability (HA) for a cluster to keep it active</li>
         * <li>restart_node: restart a node</li>
         * <li>backup: data backup</li>
         * <li>delete_backup: delete a data backup</li>
         * <li>cancel_backup_task: cancel a data backup task</li>
         * <li>modify_timezone: change the system time zone</li>
         * <li>restore: recover data</li>
         * <li>switch_az: switch the primary and secondary active zones</li>
         * <li>rollback_upgrade_version: roll back a version upgrade</li>
         * <li>scale_out_fe: scale out FE nodes</li>
         * <li>scale_in_fe: scale in FE nodes</li>
         * <li>upgrade_fe_cu: upgrade FE CU specifications</li>
         * <li>downgrade_fe_cu: decrease the quota of FE CU specifications</li>
         * <li>increase_fe_disk_size: increase the FE disk size</li>
         * <li>decrease_fe_disk_size: decrease the FE disk size</li>
         * <li>increase_fe_disk_number: increase the number of FE disks</li>
         * <li>decrease_fe_disk_number: decrease the number of FE disks</li>
         * <li>upgrade_fe_disk_performance_level: upgrade the FE disk performance level (PL)</li>
         * <li>downgrade_fe_disk_performance_level: decrease the quota of the FE disk performance level (PL)</li>
         * <li>create_agent: create an agent</li>
         * <li>upgrade_agent_cu: upgrade agent CU specifications</li>
         * <li>scale_out_be: scale out BE nodes</li>
         * <li>scale_in_be: scale in BE nodes</li>
         * <li>upgrade_be_cu: upgrade BE CU specifications</li>
         * <li>downgrade_be_cu: decrease the quota of BE CU specifications</li>
         * <li>increase_be_disk_size: increase the BE disk size</li>
         * <li>decrease_be_disk_size: decrease the BE disk size</li>
         * <li>increase_be_disk_number: increase the number of BE disks</li>
         * <li>decrease_be_disk_number: decrease the number of BE disks</li>
         * <li>upgrade_be_disk_performance_level: upgrade the BE disk performance level (PL)</li>
         * <li>downgrade_be_disk_performance_level: decrease the quota of the BE disk performance level (PL)</li>
         * <li>upgrade_be_spec_type: upgrade the BE specification type</li>
         * <li>downgrade_be_spec_type: decrease the quota of the BE specification type</li>
         * <li>scale_out_cn: scale out CN nodes</li>
         * <li>scale_in_cn: scale in CN nodes</li>
         * <li>upgrade_cn_cu: upgrade CN CU specifications</li>
         * <li>downgrade_cn_cu: decrease the quota of CN CU specifications</li>
         * <li>increase_cn_disk_size: increase the CN disk size</li>
         * <li>decrease_cn_disk_size: decrease the CN disk size</li>
         * <li>increase_cn_disk_number: increase the number of CN disks</li>
         * <li>decrease_cn_disk_number: decrease the number of CN disks</li>
         * <li>upgrade_cn_disk_performance: upgrade the CN disk performance level (PL)</li>
         * <li>downgrade_cn_disk_performance: decrease the quota of the CN disk performance level (PL)</li>
         * <li>upgrade_cn_spec_type: upgrade the CN specification type</li>
         * <li>downgrade_cn_spec_type: decrease the quota of the CN specification type</li>
         * <li>elastic_scale_out_cn: elastically scale out CN nodes</li>
         * <li>elastic_scale_in_cn: elastically scale in CN nodes</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>update_configuration</p>
         */
        public Builder operationType(String operationType) {
            this.putQueryParameter("OperationType", operationType);
            this.operationType = operationType;
            return this;
        }

        /**
         * <p>The page number. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in a paging query. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The start time of the operation. The time is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1742179008000</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        @Override
        public ListOperationHistoryRequest build() {
            return new ListOperationHistoryRequest(this);
        } 

    } 

}
