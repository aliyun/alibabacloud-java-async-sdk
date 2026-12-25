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
 * {@link GetForecastAgentInstanceRequest} extends {@link RequestModel}
 *
 * <p>GetForecastAgentInstanceRequest</p>
 */
public class GetForecastAgentInstanceRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataRegion")
    private String dataRegion;

    private GetForecastAgentInstanceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dataRegion = builder.dataRegion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetForecastAgentInstanceRequest create() {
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

    public static final class Builder extends Request.Builder<GetForecastAgentInstanceRequest, Builder> {
        private String regionId; 
        private String dataRegion; 

        private Builder() {
            super();
        } 

        private Builder(GetForecastAgentInstanceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dataRegion = request.dataRegion;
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

        @Override
        public GetForecastAgentInstanceRequest build() {
            return new GetForecastAgentInstanceRequest(this);
        } 

    } 

}
