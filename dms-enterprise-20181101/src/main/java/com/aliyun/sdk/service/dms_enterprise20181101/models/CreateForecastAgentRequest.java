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
 * {@link CreateForecastAgentRequest} extends {@link RequestModel}
 *
 * <p>CreateForecastAgentRequest</p>
 */
public class CreateForecastAgentRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataRegion")
    private String dataRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    private CreateForecastAgentRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.dataRegion = builder.dataRegion;
        this.dryRun = builder.dryRun;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateForecastAgentRequest create() {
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
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public static final class Builder extends Request.Builder<CreateForecastAgentRequest, Builder> {
        private String regionId; 
        private String dataRegion; 
        private Boolean dryRun; 

        private Builder() {
            super();
        } 

        private Builder(CreateForecastAgentRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.dataRegion = request.dataRegion;
            this.dryRun = request.dryRun;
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
         * <p>Specifies whether to enable the DryRun mode. Valid values:</p>
         * <ul>
         * <li>true: enables the DryRun mode.</li>
         * <li>false (default): disables the DryRun mode.</li>
         * </ul>
         * <p>The DryRun mode is used to test API calls and verify whether you have the required permissions on the corresponding resources and whether the request parameters are correctly configured. When the DryRun mode is enabled, KMS always returns a failure and the failure reason. The failure reasons include the following:</p>
         * <ul>
         * <li>DryRunOperationError: The request would succeed if the DryRun parameter is not specified.</li>
         * <li>ValidationError: The parameters specified in the request are invalid.</li>
         * <li>AccessDeniedError: You are not authorized to perform this operation on the KMS resource.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        @Override
        public CreateForecastAgentRequest build() {
            return new CreateForecastAgentRequest(this);
        } 

    } 

}
