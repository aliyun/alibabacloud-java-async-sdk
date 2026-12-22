// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link GetSummaryTableRequest} extends {@link RequestModel}
 *
 * <p>GetSummaryTableRequest</p>
 */
public class GetSummaryTableRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizUnitId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long bizUnitId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Env")
    private String env;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long modelId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    private GetSummaryTableRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizUnitId = builder.bizUnitId;
        this.env = builder.env;
        this.modelId = builder.modelId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSummaryTableRequest create() {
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
     * @return bizUnitId
     */
    public Long getBizUnitId() {
        return this.bizUnitId;
    }

    /**
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return modelId
     */
    public Long getModelId() {
        return this.modelId;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    public static final class Builder extends Request.Builder<GetSummaryTableRequest, Builder> {
        private String regionId; 
        private Long bizUnitId; 
        private String env; 
        private Long modelId; 
        private Long opTenantId; 
        private String opUserId; 

        private Builder() {
            super();
        } 

        private Builder(GetSummaryTableRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizUnitId = request.bizUnitId;
            this.env = request.env;
            this.modelId = request.modelId;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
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
         * <p>Required. The business unit ID. Use the BizUnitId from the same row as the ModelId returned by ListSummaryTables.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        public Builder bizUnitId(Long bizUnitId) {
            this.putQueryParameter("BizUnitId", bizUnitId);
            this.bizUnitId = bizUnitId;
            return this;
        }

        /**
         * <p>Optional. Default value: PROD. In Basic mode, only PROD (production environment) is supported. In Standard mode, you can select DEV (development environment) or PROD (production environment). Use the same environment for list and detail queries.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        public Builder env(String env) {
            this.putQueryParameter("Env", env);
            this.env = env;
            return this;
        }

        /**
         * <p>Required. The model ID. Use the ModelId from ListSummaryTables to specify the target aggregate table. Do not pass a derived metric ID or a statistical granularity ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223553</p>
         */
        public Builder modelId(Long modelId) {
            this.putQueryParameter("ModelId", modelId);
            this.modelId = modelId;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The operator user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        @Override
        public GetSummaryTableRequest build() {
            return new GetSummaryTableRequest(this);
        } 

    } 

}
