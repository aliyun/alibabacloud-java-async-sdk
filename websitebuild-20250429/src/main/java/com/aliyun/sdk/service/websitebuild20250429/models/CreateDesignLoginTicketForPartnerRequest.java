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
 * {@link CreateDesignLoginTicketForPartnerRequest} extends {@link RequestModel}
 *
 * <p>CreateDesignLoginTicketForPartnerRequest</p>
 */
public class CreateDesignLoginTicketForPartnerRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeliveryFlowId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String deliveryFlowId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DesignerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String designerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceBizId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceBizId;

    private CreateDesignLoginTicketForPartnerRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.deliveryFlowId = builder.deliveryFlowId;
        this.designerId = builder.designerId;
        this.instanceId = builder.instanceId;
        this.serviceBizId = builder.serviceBizId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDesignLoginTicketForPartnerRequest create() {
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
     * @return deliveryFlowId
     */
    public String getDeliveryFlowId() {
        return this.deliveryFlowId;
    }

    /**
     * @return designerId
     */
    public String getDesignerId() {
        return this.designerId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return serviceBizId
     */
    public String getServiceBizId() {
        return this.serviceBizId;
    }

    public static final class Builder extends Request.Builder<CreateDesignLoginTicketForPartnerRequest, Builder> {
        private String regionId; 
        private String deliveryFlowId; 
        private String designerId; 
        private String instanceId; 
        private String serviceBizId; 

        private Builder() {
            super();
        } 

        private Builder(CreateDesignLoginTicketForPartnerRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.deliveryFlowId = request.deliveryFlowId;
            this.designerId = request.designerId;
            this.instanceId = request.instanceId;
            this.serviceBizId = request.serviceBizId;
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
         * <p>Required. The ID of the delivery flow bound to the original design service order. This ID corresponds to the slug returned when querying the details of the design service order. Pass this parameter as an RPC query parameter. The value can be up to 128 characters in length and can contain only letters, digits, underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>flow-design-7291</p>
         */
        public Builder deliveryFlowId(String deliveryFlowId) {
            this.putQueryParameter("DeliveryFlowId", deliveryFlowId);
            this.deliveryFlowId = deliveryFlowId;
            return this;
        }

        /**
         * <p>Required. The identifier of the currently assigned designer verified by the partner server. Pass this parameter as an RPC query parameter. The value can be up to 128 characters in length and can contain only letters, digits, underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>designer-7321</p>
         */
        public Builder designerId(String designerId) {
            this.putQueryParameter("DesignerId", designerId);
            this.designerId = designerId;
            return this;
        }

        /**
         * <p>Required. The ID of the website instance associated with the original design service order. The ID must start with WS. Pass this parameter as an RPC query parameter. The value can be up to 64 characters in length and can contain only letters, digits, underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261218000000000001</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>Required. The ID of the original service order generated by Wanxiaozhi for the current design service. The ID must start with WD. Pass this parameter as an RPC query parameter. The value can be up to 64 characters in length and can contain only letters, digits, underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WD20261218000000000001</p>
         */
        public Builder serviceBizId(String serviceBizId) {
            this.putQueryParameter("ServiceBizId", serviceBizId);
            this.serviceBizId = serviceBizId;
            return this;
        }

        @Override
        public CreateDesignLoginTicketForPartnerRequest build() {
            return new CreateDesignLoginTicketForPartnerRequest(this);
        } 

    } 

}
