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
 * {@link GetDerivedIndexOptionsRequest} extends {@link RequestModel}
 *
 * <p>GetDerivedIndexOptionsRequest</p>
 */
public class GetDerivedIndexOptionsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long atomicIndexId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatPeriodId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long statPeriodId;

    private GetDerivedIndexOptionsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.atomicIndexId = builder.atomicIndexId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
        this.statPeriodId = builder.statPeriodId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDerivedIndexOptionsRequest create() {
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
     * @return atomicIndexId
     */
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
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

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return statPeriodId
     */
    public Long getStatPeriodId() {
        return this.statPeriodId;
    }

    public static final class Builder extends Request.Builder<GetDerivedIndexOptionsRequest, Builder> {
        private String regionId; 
        private Long atomicIndexId; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 
        private Long statPeriodId; 

        private Builder() {
            super();
        } 

        private Builder(GetDerivedIndexOptionsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.atomicIndexId = request.atomicIndexId;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
            this.statPeriodId = request.statPeriodId;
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
         * <p>Required. The ID of a native or derived atomic metric that has been submitted and to which you have view permissions. Use the same AtomicIndexId as the one used for creating the derived metric.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223528</p>
         */
        public Builder atomicIndexId(Long atomicIndexId) {
            this.putQueryParameter("AtomicIndexId", atomicIndexId);
            this.atomicIndexId = atomicIndexId;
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
         * <p>The ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>Required. The statistical period ID obtained from Data.Items[].StatPeriodId in the ListStatPeriods response. Select a daily, hourly, or minute-level period. Do not pass the period name or timeliness code.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>120024</p>
         */
        public Builder statPeriodId(Long statPeriodId) {
            this.putQueryParameter("StatPeriodId", statPeriodId);
            this.statPeriodId = statPeriodId;
            return this;
        }

        @Override
        public GetDerivedIndexOptionsRequest build() {
            return new GetDerivedIndexOptionsRequest(this);
        } 

    } 

}
