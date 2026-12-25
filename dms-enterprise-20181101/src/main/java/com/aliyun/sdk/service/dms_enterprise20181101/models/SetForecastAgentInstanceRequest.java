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
 * {@link SetForecastAgentInstanceRequest} extends {@link RequestModel}
 *
 * <p>SetForecastAgentInstanceRequest</p>
 */
public class SetForecastAgentInstanceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataRegion")
    private String dataRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceUuid")
    private String instanceUuid;

    private SetForecastAgentInstanceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dataRegion = builder.dataRegion;
        this.instanceUuid = builder.instanceUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetForecastAgentInstanceRequest create() {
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
     * @return dataRegion
     */
    public String getDataRegion() {
        return this.dataRegion;
    }

    /**
     * @return instanceUuid
     */
    public String getInstanceUuid() {
        return this.instanceUuid;
    }

    public static final class Builder extends Request.Builder<SetForecastAgentInstanceRequest, Builder> {
        private String regionId; 
        private String dataRegion; 
        private String instanceUuid; 

        private Builder() {
            super();
        } 

        private Builder(SetForecastAgentInstanceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dataRegion = request.dataRegion;
            this.instanceUuid = request.instanceUuid;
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
         * <p>The region where the data lake resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder dataRegion(String dataRegion) {
            this.putQueryParameter("DataRegion", dataRegion);
            this.dataRegion = dataRegion;
            return this;
        }

        /**
         * <p>The unique identifier of the database backup client for the destination server to be restored.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeUniBackupDatabase~~">DescribeUniBackupDatabase</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>v1dhf8mn8i298s</p>
         */
        public Builder instanceUuid(String instanceUuid) {
            this.putQueryParameter("InstanceUuid", instanceUuid);
            this.instanceUuid = instanceUuid;
            return this;
        }

        @Override
        public SetForecastAgentInstanceRequest build() {
            return new SetForecastAgentInstanceRequest(this);
        } 

    } 

}
