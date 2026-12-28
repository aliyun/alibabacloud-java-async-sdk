// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link GetRLFlowAnalysisRequest} extends {@link RequestModel}
 *
 * <p>GetRLFlowAnalysisRequest</p>
 */
public class GetRLFlowAnalysisRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrajectoryKind")
    private String trajectoryKind;

    private GetRLFlowAnalysisRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.endTime = builder.endTime;
        this.startTime = builder.startTime;
        this.trajectoryKind = builder.trajectoryKind;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetRLFlowAnalysisRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return endTime
     */
    public String getEndTime() {
        return this.endTime;
    }

    /**
     * @return startTime
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return trajectoryKind
     */
    public String getTrajectoryKind() {
        return this.trajectoryKind;
    }

    public static final class Builder extends Request.Builder<GetRLFlowAnalysisRequest, Builder> {
        private String jobId; 
        private String endTime; 
        private String startTime; 
        private String trajectoryKind; 

        private Builder() {
            super();
        } 

        private Builder(GetRLFlowAnalysisRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.endTime = request.endTime;
            this.startTime = request.startTime;
            this.trajectoryKind = request.trajectoryKind;
        } 

        /**
         * <p>The job ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc5yfk7eyg95lac</p>
         */
        public Builder jobId(String jobId) {
            this.putPathParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The end time of the query window in UTC RFC3339 format. Default value: the current time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-07T00:00:00Z</p>
         */
        public Builder endTime(String endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The start time of the query window in UTC RFC3339 format. Default value: EndTime minus 7 days.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-04T00:00:00Z</p>
         */
        public Builder startTime(String startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The trajectory type. The value is case-sensitive. Set to train to select training sampling trajectories, or eval to select evaluation trajectories. If this parameter is omitted or left empty, the evaluation process is analyzed when only evaluation trajectories exist in the window. Otherwise, the training process is analyzed.</p>
         * 
         * <strong>example:</strong>
         * <p>eval</p>
         */
        public Builder trajectoryKind(String trajectoryKind) {
            this.putQueryParameter("TrajectoryKind", trajectoryKind);
            this.trajectoryKind = trajectoryKind;
            return this;
        }

        @Override
        public GetRLFlowAnalysisRequest build() {
            return new GetRLFlowAnalysisRequest(this);
        } 

    } 

}
