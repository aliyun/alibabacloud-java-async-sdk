// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link DescribeUdmSnapshotsRequest} extends {@link RequestModel}
 *
 * <p>DescribeUdmSnapshotsRequest</p>
 */
public class DescribeUdmSnapshotsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DiskId")
    private String diskId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SnapshotIds")
    @Deprecated
    private java.util.Map<String, ?> snapshotIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UdmRegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String udmRegionId;

    private DescribeUdmSnapshotsRequest(Builder builder) {
        super(builder);
        this.diskId = builder.diskId;
        this.endTime = builder.endTime;
        this.instanceId = builder.instanceId;
        this.jobId = builder.jobId;
        this.snapshotIds = builder.snapshotIds;
        this.sourceType = builder.sourceType;
        this.startTime = builder.startTime;
        this.udmRegionId = builder.udmRegionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUdmSnapshotsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return diskId
     */
    public String getDiskId() {
        return this.diskId;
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
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return snapshotIds
     */
    public java.util.Map<String, ?> getSnapshotIds() {
        return this.snapshotIds;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return udmRegionId
     */
    public String getUdmRegionId() {
        return this.udmRegionId;
    }

    public static final class Builder extends Request.Builder<DescribeUdmSnapshotsRequest, Builder> {
        private String diskId; 
        private Long endTime; 
        private String instanceId; 
        private String jobId; 
        private java.util.Map<String, ?> snapshotIds; 
        private String sourceType; 
        private Long startTime; 
        private String udmRegionId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeUdmSnapshotsRequest request) {
            super(request);
            this.diskId = request.diskId;
            this.endTime = request.endTime;
            this.instanceId = request.instanceId;
            this.jobId = request.jobId;
            this.snapshotIds = request.snapshotIds;
            this.sourceType = request.sourceType;
            this.startTime = request.startTime;
            this.udmRegionId = request.udmRegionId;
        } 

        /**
         * <p>The ID of the cloud disk.</p>
         * 
         * <strong>example:</strong>
         * <p>d-bp1560750pclffpzxy70</p>
         */
        public Builder diskId(String diskId) {
            this.putQueryParameter("DiskId", diskId);
            this.diskId = diskId;
            return this;
        }

        /**
         * <p>The end time of the query. The value is a UNIX timestamp in seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1643092168</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("EndTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The ECS instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp18x2k7sw925ir7ofh8</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The ID of the backup job.</p>
         * 
         * <strong>example:</strong>
         * <p>job-*********************</p>
         */
        public Builder jobId(String jobId) {
            this.putQueryParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The list of snapshot IDs. This parameter takes effect as a list of strings. Pass it in JSON array format, such as [&quot;s-xxx1&quot;,&quot;s-xxx2&quot;]. Passing it in object format returns a BadRequest error. Use JobId or InstanceId to filter and query snapshots.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;s-0xi5wj5<em><strong><strong>v3j3bh2gj5&quot;,&quot;s-0xi5wj5</strong></strong></em>v3j3bh2gj6&quot;]</p>
         */
        public Builder snapshotIds(java.util.Map<String, ?> snapshotIds) {
            String snapshotIdsShrink = shrink(snapshotIds, "SnapshotIds", "json");
            this.putBodyParameter("SnapshotIds", snapshotIdsShrink);
            this.snapshotIds = snapshotIds;
            return this;
        }

        /**
         * <p>The data source type. Valid values:</p>
         * <ul>
         * <li><strong>UDM_ECS</strong>: Instance backup.</li>
         * <li><strong>UDM_ECS_DISK</strong>: Cloud disk subtask for instance backup.</li>
         * <li><strong>UDM_DISK</strong>: Cloud disk backup.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>UDM_ECS</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The start time of the query. The value is a UNIX timestamp in seconds.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1642057551</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("StartTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The region ID of the instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder udmRegionId(String udmRegionId) {
            this.putQueryParameter("UdmRegionId", udmRegionId);
            this.udmRegionId = udmRegionId;
            return this;
        }

        @Override
        public DescribeUdmSnapshotsRequest build() {
            return new DescribeUdmSnapshotsRequest(this);
        } 

    } 

}
