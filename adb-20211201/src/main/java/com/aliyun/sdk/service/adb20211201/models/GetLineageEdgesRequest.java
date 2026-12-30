// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link GetLineageEdgesRequest} extends {@link RequestModel}
 *
 * <p>GetLineageEdgesRequest</p>
 */
public class GetLineageEdgesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Direction")
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ObjectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String objectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecentSeconds")
    private Long recentSeconds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private GetLineageEdgesRequest(Builder builder) {
        super(builder);
        this.DBClusterId = builder.DBClusterId;
        this.direction = builder.direction;
        this.objectName = builder.objectName;
        this.recentSeconds = builder.recentSeconds;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLineageEdgesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return objectName
     */
    public String getObjectName() {
        return this.objectName;
    }

    /**
     * @return recentSeconds
     */
    public Long getRecentSeconds() {
        return this.recentSeconds;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<GetLineageEdgesRequest, Builder> {
        private String DBClusterId; 
        private String direction; 
        private String objectName; 
        private Long recentSeconds; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(GetLineageEdgesRequest request) {
            super(request);
            this.DBClusterId = request.DBClusterId;
            this.direction = request.direction;
            this.objectName = request.objectName;
            this.recentSeconds = request.recentSeconds;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The ID of the AnalyticDB for MySQL Data Lakehouse Edition cluster for which you want to query lineage information.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-bp1d8lbdj22rx****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The query direction. Default value: BOTH. This value queries both direct upstream and downstream relationships.</p>
         * 
         * <strong>example:</strong>
         * <p>BOTH</p>
         */
        public Builder direction(String direction) {
            this.putQueryParameter("Direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The canonical physical identifier of the lineage object. You can call the GetLineageObjectName operation to obtain this identifier.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE.adb.123456</p>
         */
        public Builder objectName(String objectName) {
            this.putQueryParameter("ObjectName", objectName);
            this.objectName = objectName;
            return this;
        }

        /**
         * <p>The time range in seconds within which lineage events occurred. The value must be a positive integer, including the start time. If this parameter is not specified, all recorded direct relationships are queried.</p>
         * 
         * <strong>example:</strong>
         * <p>604800</p>
         */
        public Builder recentSeconds(Long recentSeconds) {
            this.putQueryParameter("RecentSeconds", recentSeconds);
            this.recentSeconds = recentSeconds;
            return this;
        }

        /**
         * <p>The ID of the region where the target cluster is deployed. You can call the DescribeRegions operation to query supported regions.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public GetLineageEdgesRequest build() {
            return new GetLineageEdgesRequest(this);
        } 

    } 

}
