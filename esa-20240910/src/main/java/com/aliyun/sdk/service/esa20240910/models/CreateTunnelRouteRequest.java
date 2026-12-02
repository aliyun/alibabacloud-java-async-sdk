// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.esa20240910.models;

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
 * {@link CreateTunnelRouteRequest} extends {@link RequestModel}
 *
 * <p>CreateTunnelRouteRequest</p>
 */
public class CreateTunnelRouteRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(maxLength = 512)
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Endpoint")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 256)
    private String endpoint;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VSwitchIds")
    private java.util.List<String> vSwitchIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcId")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String vpcId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VpcTunnelId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long vpcTunnelId;

    private CreateTunnelRouteRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.endpoint = builder.endpoint;
        this.region = builder.region;
        this.type = builder.type;
        this.vSwitchIds = builder.vSwitchIds;
        this.vpcId = builder.vpcId;
        this.vpcTunnelId = builder.vpcTunnelId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateTunnelRouteRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return endpoint
     */
    public String getEndpoint() {
        return this.endpoint;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return vSwitchIds
     */
    public java.util.List<String> getVSwitchIds() {
        return this.vSwitchIds;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return vpcTunnelId
     */
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

    public static final class Builder extends Request.Builder<CreateTunnelRouteRequest, Builder> {
        private String description; 
        private String endpoint; 
        private String region; 
        private String type; 
        private java.util.List<String> vSwitchIds; 
        private String vpcId; 
        private Long vpcTunnelId; 

        private Builder() {
            super();
        } 

        private Builder(CreateTunnelRouteRequest request) {
            super(request);
            this.description = request.description;
            this.endpoint = request.endpoint;
            this.region = request.region;
            this.type = request.type;
            this.vSwitchIds = request.vSwitchIds;
            this.vpcId = request.vpcId;
            this.vpcTunnelId = request.vpcTunnelId;
        } 

        /**
         * <p>The description. It can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Production cluster</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The cloud resource identifier. For ECS, ALB, NLB, CLB, and ENI, this is the instance ID, up to 128 characters in length. For OSS, this is the bucket name, up to 128 characters in length. For IpTarget, this is the destination IP address in the VPC, up to 64 characters in length. For VpcDomain, this is the domain name that can be parsed in the VPC. For RDS, this is the internal endpoint of ApsaraDB RDS, up to 256 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1xxxxxxxx</p>
         */
        public Builder endpoint(String endpoint) {
            this.putQueryParameter("Endpoint", endpoint);
            this.endpoint = endpoint;
            return this;
        }

        /**
         * <p>The region where the cloud resource is located.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The cloud resource type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The vSwitch IDs. For IpTarget, VpcDomain, and RDS, you must specify 1 to 8 vSwitch IDs, each 1 to 64 characters in length. For other types, you can only omit this parameter or pass an empty array.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vsw-bp1xxxxxxxx&quot;]</p>
         */
        public Builder vSwitchIds(java.util.List<String> vSwitchIds) {
            String vSwitchIdsShrink = shrink(vSwitchIds, "VSwitchIds", "json");
            this.putQueryParameter("VSwitchIds", vSwitchIdsShrink);
            this.vSwitchIds = vSwitchIds;
            return this;
        }

        /**
         * <p>The VPC ID. This parameter is required only when Type is set to IpTarget, VpcDomain, or RDS.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1xxxxxxxx</p>
         */
        public Builder vpcId(String vpcId) {
            this.putQueryParameter("VpcId", vpcId);
            this.vpcId = vpcId;
            return this;
        }

        /**
         * <p>The VPC tunnel ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890</p>
         */
        public Builder vpcTunnelId(Long vpcTunnelId) {
            this.putQueryParameter("VpcTunnelId", vpcTunnelId);
            this.vpcTunnelId = vpcTunnelId;
            return this;
        }

        @Override
        public CreateTunnelRouteRequest build() {
            return new CreateTunnelRouteRequest(this);
        } 

    } 

}
