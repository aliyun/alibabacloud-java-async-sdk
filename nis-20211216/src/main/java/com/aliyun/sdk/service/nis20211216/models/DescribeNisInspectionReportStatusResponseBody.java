// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link DescribeNisInspectionReportStatusResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNisInspectionReportStatusResponseBody</p>
 */
public class DescribeNisInspectionReportStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.NameInMap("InspectionProject")
    private String inspectionProject;

    @com.aliyun.core.annotation.NameInMap("InspectionReportId")
    private String inspectionReportId;

    @com.aliyun.core.annotation.NameInMap("InspectionTaskId")
    private String inspectionTaskId;

    @com.aliyun.core.annotation.NameInMap("InspectionTaskName")
    private String inspectionTaskName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    private DescribeNisInspectionReportStatusResponseBody(Builder builder) {
        this.endTime = builder.endTime;
        this.inspectionProject = builder.inspectionProject;
        this.inspectionReportId = builder.inspectionReportId;
        this.inspectionTaskId = builder.inspectionTaskId;
        this.inspectionTaskName = builder.inspectionTaskName;
        this.requestId = builder.requestId;
        this.startTime = builder.startTime;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNisInspectionReportStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return inspectionProject
     */
    public String getInspectionProject() {
        return this.inspectionProject;
    }

    /**
     * @return inspectionReportId
     */
    public String getInspectionReportId() {
        return this.inspectionReportId;
    }

    /**
     * @return inspectionTaskId
     */
    public String getInspectionTaskId() {
        return this.inspectionTaskId;
    }

    /**
     * @return inspectionTaskName
     */
    public String getInspectionTaskName() {
        return this.inspectionTaskName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String endTime; 
        private String inspectionProject; 
        private String inspectionReportId; 
        private String inspectionTaskId; 
        private String inspectionTaskName; 
        private String requestId; 
        private String startTime; 
        private String status; 

        private Builder() {
        } 

        private Builder(DescribeNisInspectionReportStatusResponseBody model) {
            this.endTime = model.endTime;
            this.inspectionProject = model.inspectionProject;
            this.inspectionReportId = model.inspectionReportId;
            this.inspectionTaskId = model.inspectionTaskId;
            this.inspectionTaskName = model.inspectionTaskName;
            this.requestId = model.requestId;
            this.startTime = model.startTime;
            this.status = model.status;
        } 

        /**
         * <p>The end time in the yyyy-MM-ddTHH:mm:ssZ format, which follows the ISO 8601 standard in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-18T04:06:43Z</p>
         */
        public Builder endTime(String endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The category of the inspection plan used by the inspection task.</p>
         * 
         * <strong>example:</strong>
         * <p>basic</p>
         */
        public Builder inspectionProject(String inspectionProject) {
            this.inspectionProject = inspectionProject;
            return this;
        }

        /**
         * <p>The ID of the inspection report.</p>
         * 
         * <strong>example:</strong>
         * <p>nir-2ca527b8de114ba4afb9</p>
         */
        public Builder inspectionReportId(String inspectionReportId) {
            this.inspectionReportId = inspectionReportId;
            return this;
        }

        /**
         * <p>The ID of the inspection task.</p>
         * 
         * <strong>example:</strong>
         * <p>ni-8svmpe0yso****r7fh79</p>
         */
        public Builder inspectionTaskId(String inspectionTaskId) {
            this.inspectionTaskId = inspectionTaskId;
            return this;
        }

        /**
         * <p>The name of the inspection task.</p>
         * 
         * <strong>example:</strong>
         * <p>Default</p>
         */
        public Builder inspectionTaskName(String inspectionTaskName) {
            this.inspectionTaskName = inspectionTaskName;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>A7F0D6EC-E19E-58AC-AC9F-08036763960F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The start time in the yyyy-MM-ddTHH:mm:ssZ format, which follows the ISO 8601 standard in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-18T04:00:12Z</p>
         */
        public Builder startTime(String startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The status of the inspection report.</p>
         * 
         * <strong>example:</strong>
         * <p>Finish</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public DescribeNisInspectionReportStatusResponseBody build() {
            return new DescribeNisInspectionReportStatusResponseBody(this);
        } 

    } 

}
