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
 * {@link UpdateOnlineDDLParamsRequest} extends {@link RequestModel}
 *
 * <p>UpdateOnlineDDLParamsRequest</p>
 */
public class UpdateOnlineDDLParamsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CleanStrategy")
    private String cleanStrategy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CopyChunkMode")
    private String copyChunkMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CopyChunkSize")
    private String copyChunkSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CutoverFailRetryTimes")
    private String cutoverFailRetryTimes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CutoverLockTimeSeconds")
    private String cutoverLockTimeSeconds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CutoverWindowEndTime")
    private String cutoverWindowEndTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CutoverWindowStartTime")
    private String cutoverWindowStartTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobDetailId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobDetailId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tid")
    @com.aliyun.core.annotation.Validation(minimum = 1)
    private Long tid;

    private UpdateOnlineDDLParamsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.cleanStrategy = builder.cleanStrategy;
        this.copyChunkMode = builder.copyChunkMode;
        this.copyChunkSize = builder.copyChunkSize;
        this.cutoverFailRetryTimes = builder.cutoverFailRetryTimes;
        this.cutoverLockTimeSeconds = builder.cutoverLockTimeSeconds;
        this.cutoverWindowEndTime = builder.cutoverWindowEndTime;
        this.cutoverWindowStartTime = builder.cutoverWindowStartTime;
        this.jobDetailId = builder.jobDetailId;
        this.tid = builder.tid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateOnlineDDLParamsRequest create() {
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
     * @return cleanStrategy
     */
    public String getCleanStrategy() {
        return this.cleanStrategy;
    }

    /**
     * @return copyChunkMode
     */
    public String getCopyChunkMode() {
        return this.copyChunkMode;
    }

    /**
     * @return copyChunkSize
     */
    public String getCopyChunkSize() {
        return this.copyChunkSize;
    }

    /**
     * @return cutoverFailRetryTimes
     */
    public String getCutoverFailRetryTimes() {
        return this.cutoverFailRetryTimes;
    }

    /**
     * @return cutoverLockTimeSeconds
     */
    public String getCutoverLockTimeSeconds() {
        return this.cutoverLockTimeSeconds;
    }

    /**
     * @return cutoverWindowEndTime
     */
    public String getCutoverWindowEndTime() {
        return this.cutoverWindowEndTime;
    }

    /**
     * @return cutoverWindowStartTime
     */
    public String getCutoverWindowStartTime() {
        return this.cutoverWindowStartTime;
    }

    /**
     * @return jobDetailId
     */
    public String getJobDetailId() {
        return this.jobDetailId;
    }

    /**
     * @return tid
     */
    public Long getTid() {
        return this.tid;
    }

    public static final class Builder extends Request.Builder<UpdateOnlineDDLParamsRequest, Builder> {
        private String regionId; 
        private String cleanStrategy; 
        private String copyChunkMode; 
        private String copyChunkSize; 
        private String cutoverFailRetryTimes; 
        private String cutoverLockTimeSeconds; 
        private String cutoverWindowEndTime; 
        private String cutoverWindowStartTime; 
        private String jobDetailId; 
        private Long tid; 

        private Builder() {
            super();
        } 

        private Builder(UpdateOnlineDDLParamsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.cleanStrategy = request.cleanStrategy;
            this.copyChunkMode = request.copyChunkMode;
            this.copyChunkSize = request.copyChunkSize;
            this.cutoverFailRetryTimes = request.cutoverFailRetryTimes;
            this.cutoverLockTimeSeconds = request.cutoverLockTimeSeconds;
            this.cutoverWindowEndTime = request.cutoverWindowEndTime;
            this.cutoverWindowStartTime = request.cutoverWindowStartTime;
            this.jobDetailId = request.jobDetailId;
            this.tid = request.tid;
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
         * <p>The cleanup strategy for the original table after table cutover is completed. Valid values:</p>
         * <ul>
         * <li>DROP: Automatically deletes the invalidated original table.</li>
         * <li>MOVE: Moves the invalidated original table to the test database for manual cleanup.</li>
         * <li>NOTHING: Retains the invalidated original table in the original database for manual cleanup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DROP</p>
         */
        public Builder cleanStrategy(String cleanStrategy) {
            this.putQueryParameter("CleanStrategy", cleanStrategy);
            this.cleanStrategy = cleanStrategy;
            return this;
        }

        /**
         * <p>The full copy strategy. Valid values:</p>
         * <ul>
         * <li>AUTO: DMS dynamically adjusts the single copy size based on database performance. Do not specify CopyChunkSize at the same time.</li>
         * <li>RUNNING: Copies data at a specified fixed size. You must specify CopyChunkSize at the same time.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        public Builder copyChunkMode(String copyChunkMode) {
            this.putQueryParameter("CopyChunkMode", copyChunkMode);
            this.copyChunkMode = copyChunkMode;
            return this;
        }

        /**
         * <p>The number of rows for a single full copy. Pass this parameter as a string of an integer. Valid values: 1 to 60000. Set this parameter only when CopyChunkMode is set to RUNNING, and you must specify this parameter together with CopyChunkMode. A larger number of rows per copy usually shortens the full copy time but has a greater impact on your business.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder copyChunkSize(String copyChunkSize) {
            this.putQueryParameter("CopyChunkSize", copyChunkSize);
            this.copyChunkSize = copyChunkSize;
            return this;
        }

        /**
         * <p>The number of retries when table cutover fails. Pass this parameter as a string of an integer. Valid values: 1 to 30.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder cutoverFailRetryTimes(String cutoverFailRetryTimes) {
            this.putQueryParameter("CutoverFailRetryTimes", cutoverFailRetryTimes);
            this.cutoverFailRetryTimes = cutoverFailRetryTimes;
            return this;
        }

        /**
         * <p>The lock timeout period during table cutover, in seconds. Pass this parameter as a string of an integer. Valid values: 1 to 30.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder cutoverLockTimeSeconds(String cutoverLockTimeSeconds) {
            this.putQueryParameter("CutoverLockTimeSeconds", cutoverLockTimeSeconds);
            this.cutoverLockTimeSeconds = cutoverLockTimeSeconds;
            return this;
        }

        /**
         * <p>The end time of the table cutover time window, in the HH:mm:ss format. You must specify this parameter together with CutoverWindowStartTime. The end time must be later than the start time by at least 30 minutes. Cross-day windows are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>13:00:00</p>
         */
        public Builder cutoverWindowEndTime(String cutoverWindowEndTime) {
            this.putQueryParameter("CutoverWindowEndTime", cutoverWindowEndTime);
            this.cutoverWindowEndTime = cutoverWindowEndTime;
            return this;
        }

        /**
         * <p>The start time of the table cutover time window, in the HH:mm:ss format. You must specify this parameter together with CutoverWindowEndTime. The end time must be later than the start time by at least 30 minutes. Cross-day windows are not supported. After the task meets the cutover conditions, the cutover is performed only within the specified window.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00:00</p>
         */
        public Builder cutoverWindowStartTime(String cutoverWindowStartTime) {
            this.putQueryParameter("CutoverWindowStartTime", cutoverWindowStartTime);
            this.cutoverWindowStartTime = cutoverWindowStartTime;
            return this;
        }

        /**
         * <p>The task details ID of the lock-free structure change SQL statement. Pass this parameter as a numeric string. You can call ListDBTaskSQLJobDetail to obtain this parameter. This parameter is the same as the JobDetailId in GetOnlineDDLProgress.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>15***</p>
         */
        public Builder jobDetailId(String jobDetailId) {
            this.putQueryParameter("JobDetailId", jobDetailId);
            this.jobDetailId = jobDetailId;
            return this;
        }

        /**
         * <p>The DMS tenant ID. You can view the tenant information by clicking the avatar in the upper-right corner of the DMS console. If this parameter is not specified, the default tenant to which the current caller belongs is used.</p>
         * 
         * <strong>example:</strong>
         * <p>3***</p>
         */
        public Builder tid(Long tid) {
            this.putQueryParameter("Tid", tid);
            this.tid = tid;
            return this;
        }

        @Override
        public UpdateOnlineDDLParamsRequest build() {
            return new UpdateOnlineDDLParamsRequest(this);
        } 

    } 

}
