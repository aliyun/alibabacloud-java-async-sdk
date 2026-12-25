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
 * {@link CreateRcaTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateRcaTaskRequest</p>
 */
public class CreateRcaTaskRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertRuleId")
    private String alertRuleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("digitalEmployeeName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String digitalEmployeeName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("incidentUuid")
    private String incidentUuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("rcaRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String rcaRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("threadId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String threadId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("transId")
    private String transId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private CreateRcaTaskRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertRuleId = builder.alertRuleId;
        this.digitalEmployeeName = builder.digitalEmployeeName;
        this.incidentUuid = builder.incidentUuid;
        this.rcaRegionId = builder.rcaRegionId;
        this.threadId = builder.threadId;
        this.transId = builder.transId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateRcaTaskRequest create() {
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
     * @return digitalEmployeeName
     */
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    /**
     * @return incidentUuid
     */
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    /**
     * @return rcaRegionId
     */
    public String getRcaRegionId() {
        return this.rcaRegionId;
    }

    /**
     * @return threadId
     */
    public String getThreadId() {
        return this.threadId;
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

    public static final class Builder extends Request.Builder<CreateRcaTaskRequest, Builder> {
        private String regionId; 
        private String alertRuleId; 
        private String digitalEmployeeName; 
        private String incidentUuid; 
        private String rcaRegionId; 
        private String threadId; 
        private String transId; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(CreateRcaTaskRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertRuleId = request.alertRuleId;
            this.digitalEmployeeName = request.digitalEmployeeName;
            this.incidentUuid = request.incidentUuid;
            this.rcaRegionId = request.rcaRegionId;
            this.threadId = request.threadId;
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
         * <p>The name of the digital employee corresponding to <code>threadId</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>apsara-ops</p>
         */
        public Builder digitalEmployeeName(String digitalEmployeeName) {
            this.putQueryParameter("digitalEmployeeName", digitalEmployeeName);
            this.digitalEmployeeName = digitalEmployeeName;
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
         * <p>The region ID of the root cause analysis task. When initiating analysis by alert, the operation queries alert rules in this region.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder rcaRegionId(String rcaRegionId) {
            this.putQueryParameter("rcaRegionId", rcaRegionId);
            this.rcaRegionId = rcaRegionId;
            return this;
        }

        /**
         * <p>The ID of the digital employee conversation. Initiate a digital employee conversation first, and then pass the obtained conversation ID to this operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>thread-k8m3p2-6r0sq4bv1dz9c</p>
         */
        public Builder threadId(String threadId) {
            this.putQueryParameter("threadId", threadId);
            this.threadId = threadId;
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
         * <p>The name of the CloudMonitor workspace where the event or alert rule resides.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-rca-demo</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public CreateRcaTaskRequest build() {
            return new CreateRcaTaskRequest(this);
        } 

    } 

}
