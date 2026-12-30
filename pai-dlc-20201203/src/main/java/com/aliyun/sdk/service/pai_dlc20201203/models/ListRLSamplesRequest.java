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
 * {@link ListRLSamplesRequest} extends {@link RequestModel}
 *
 * <p>ListRLSamplesRequest</p>
 */
public class ListRLSamplesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    private String endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GlobalStep")
    private Long globalStep;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    @com.aliyun.core.annotation.Validation(maximum = 1000000, minimum = 1)
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 1)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    private String startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Task")
    private String task;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrajectoryKind")
    private String trajectoryKind;

    private ListRLSamplesRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.endTime = builder.endTime;
        this.globalStep = builder.globalStep;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.startTime = builder.startTime;
        this.task = builder.task;
        this.trajectoryKind = builder.trajectoryKind;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListRLSamplesRequest create() {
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
     * @return globalStep
     */
    public Long getGlobalStep() {
        return this.globalStep;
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
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return task
     */
    public String getTask() {
        return this.task;
    }

    /**
     * @return trajectoryKind
     */
    public String getTrajectoryKind() {
        return this.trajectoryKind;
    }

    public static final class Builder extends Request.Builder<ListRLSamplesRequest, Builder> {
        private String jobId; 
        private String endTime; 
        private Long globalStep; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String startTime; 
        private String task; 
        private String trajectoryKind; 

        private Builder() {
            super();
        } 

        private Builder(ListRLSamplesRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.endTime = request.endTime;
            this.globalStep = request.globalStep;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.startTime = request.startTime;
            this.task = request.task;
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
         * <p>The end time of the query window in UTC RFC 3339 format. Default value: now.</p>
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
         * <p>Filters evaluation reward events by global step. The value must be a non-negative integer. 0 is a valid value. This parameter can be specified together with Task. If this parameter is specified and TrajectoryKind is set to train, an empty list is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder globalStep(Long globalStep) {
            this.putQueryParameter("GlobalStep", globalStep);
            this.globalStep = globalStep;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. This parameter must be provided together with PageSize. If neither is provided, the default values PageNumber=1 and PageSize=10 are used.</p>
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
         * <p>The number of entries per page. Maximum value: 1000. This parameter must be provided together with PageNumber. If neither is provided, the default value 10 is used.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The start time of the query window in UTC RFC 3339 format. Default value: EndTime-7d.</p>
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
         * <p>Filters evaluation reward events by exact match of the full task path. The value can be up to 512 characters in length and cannot contain vertical lines or control characters. This parameter can be specified together with GlobalStep. If this parameter is specified and TrajectoryKind is set to train, an empty list is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>math_opensource/train/cot/aime25</p>
         */
        public Builder task(String task) {
            this.putQueryParameter("Task", task);
            this.task = task;
            return this;
        }

        /**
         * <p>The trajectory type. The value is case-sensitive. Set the value to train to select training sampling trajectories, or eval to select evaluation trajectories. If this parameter is omitted or left empty, both types of trajectories are returned.</p>
         * 
         * <strong>example:</strong>
         * <p>train</p>
         */
        public Builder trajectoryKind(String trajectoryKind) {
            this.putQueryParameter("TrajectoryKind", trajectoryKind);
            this.trajectoryKind = trajectoryKind;
            return this;
        }

        @Override
        public ListRLSamplesRequest build() {
            return new ListRLSamplesRequest(this);
        } 

    } 

}
