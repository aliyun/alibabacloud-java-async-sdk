// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListRcaTasksRequest} extends {@link RequestModel}
 *
 * <p>ListRcaTasksRequest</p>
 */
public class ListRcaTasksRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertRuleId")
    private String alertRuleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("incidentUuid")
    private String incidentUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("taskId")
    private String taskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("transId")
    private String transId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private ListRcaTasksRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleId = builder.alertRuleId;
        this.incidentUuid = builder.incidentUuid;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.taskId = builder.taskId;
        this.transId = builder.transId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListRcaTasksRequest create() {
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
     * @return alertRuleId
     */
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    /**
     * @return incidentUuid
     */
    public String getIncidentUuid() {
        return this.incidentUuid;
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

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @return transId
     */
    public String getTransId() {
        return this.transId;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ListRcaTasksRequest, Builder> {
        private String regionId; 
        private String alertRuleId; 
        private String incidentUuid; 
        private Integer maxResults; 
        private String nextToken; 
        private String taskId; 
        private String transId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ListRcaTasksRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleId = request.alertRuleId;
            this.incidentUuid = request.incidentUuid;
            this.maxResults = request.maxResults;
            this.nextToken = request.nextToken;
            this.taskId = request.taskId;
            this.transId = request.transId;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>alertRuleId</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder alertRuleId(String alertRuleId) {
            this.putQueryParameter("alertRuleId", alertRuleId);
            this.alertRuleId = alertRuleId;
            return this;
        }

        /**
         * <p>incidentUuid</p>
         * 
         * <strong>example:</strong>
         * <p>incident-xxx</p>
         */
        public Builder incidentUuid(String incidentUuid) {
            this.putQueryParameter("incidentUuid", incidentUuid);
            this.incidentUuid = incidentUuid;
            return this;
        }

        /**
         * <p>The maximum number of nodes to return per page when paging is used in a paged query. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The paging cursor used for a paged query by event or alert. You can omit this parameter for the first query. To query the next page, pass the nextToken value from the previous response.</p>
         * 
         * <strong>example:</strong>
         * <p>cmNhLXBhZ2UtMi1zYW1wbGU=</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>taskId</p>
         * 
         * <strong>example:</strong>
         * <p>task-xxx</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("taskId", taskId);
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>transId</p>
         * 
         * <strong>example:</strong>
         * <p>trans-xxx</p>
         */
        public Builder transId(String transId) {
            this.putQueryParameter("transId", transId);
            this.transId = transId;
            return this;
        }

        /**
         * <p>The name of the workspace to which the tasks to query belong.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ListRcaTasksRequest build() {
            return new ListRcaTasksRequest(this);
        } 

    } 

}
