// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link GetAppServiceForPartnerRequest} extends {@link RequestModel}
 *
 * <p>GetAppServiceForPartnerRequest</p>
 */
public class GetAppServiceForPartnerRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    private GetAppServiceForPartnerRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.instanceId = builder.instanceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAppServiceForPartnerRequest create() {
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
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    public static final class Builder extends Request.Builder<GetAppServiceForPartnerRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private String instanceId; 

        private Builder() {
            super();
        } 

        private Builder(GetAppServiceForPartnerRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.instanceId = request.instanceId;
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
         * <p>Required. The ID of the original Wanxiaozhi design service order. The ID starts with WD. Pass this parameter as an RPC query parameter to query the design service order.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WD20261218000000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>Optional. The ID of the website instance. The ID starts with WS. Pass this parameter as an RPC query parameter. If provided, the instance must match the website attached to the design service order.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261218000000000001</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        @Override
        public GetAppServiceForPartnerRequest build() {
            return new GetAppServiceForPartnerRequest(this);
        } 

    } 

}
