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
 * {@link GetInventoryExportTaskStatusRequest} extends {@link RequestModel}
 *
 * <p>GetInventoryExportTaskStatusRequest</p>
 */
public class GetInventoryExportTaskStatusRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExportTaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long exportTaskId;

    private GetInventoryExportTaskStatusRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.exportTaskId = builder.exportTaskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetInventoryExportTaskStatusRequest create() {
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
     * @return exportTaskId
     */
    public Long getExportTaskId() {
        return this.exportTaskId;
    }

    public static final class Builder extends Request.Builder<GetInventoryExportTaskStatusRequest, Builder> {
        private String regionId; 
        private Long exportTaskId; 

        private Builder() {
            super();
        } 

        private Builder(GetInventoryExportTaskStatusRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.exportTaskId = request.exportTaskId;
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
         * <p>The ID of the asynchronous export task, which is returned by AsyncExportInventoryKnowledge or AsyncExportInventoryAsset.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>501</p>
         */
        public Builder exportTaskId(Long exportTaskId) {
            this.putQueryParameter("ExportTaskId", exportTaskId);
            this.exportTaskId = exportTaskId;
            return this;
        }

        @Override
        public GetInventoryExportTaskStatusRequest build() {
            return new GetInventoryExportTaskStatusRequest(this);
        } 

    } 

}
