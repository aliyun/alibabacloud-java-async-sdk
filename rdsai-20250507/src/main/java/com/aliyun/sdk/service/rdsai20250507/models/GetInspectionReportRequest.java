// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link GetInspectionReportRequest} extends {@link RequestModel}
 *
 * <p>GetInspectionReportRequest</p>
 */
public class GetInspectionReportRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReportType")
    private String reportType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    private GetInspectionReportRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.reportType = builder.reportType;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetInspectionReportRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return reportType
     */
    public String getReportType() {
        return this.reportType;
    }

    /**
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder extends Request.Builder<GetInspectionReportRequest, Builder> {
        private String instanceId; 
        private String reportType; 
        private String taskId; 

        private Builder() {
            super();
        } 

        private Builder(GetInspectionReportRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.reportType = request.reportType;
            this.taskId = request.taskId;
        } 

        /**
         * <p>The ID of the inspected instance. If this parameter is not specified, the entire report is returned. If this parameter is specified, only the content for this instance is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-2zep6e5u6l2yu****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The report type. A value of mysql indicates the standard inspection compatibility type, and a value of rds_custom_report indicates the extended report type. This parameter is used to select the report query path.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql</p>
         */
        public Builder reportType(String reportType) {
            this.putQueryParameter("ReportType", reportType);
            this.reportType = reportType;
            return this;
        }

        /**
         * <p>The inspection report ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9d246af2-a0cd-4f69-857d-3785048f****</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        @Override
        public GetInspectionReportRequest build() {
            return new GetInspectionReportRequest(this);
        } 

    } 

}
