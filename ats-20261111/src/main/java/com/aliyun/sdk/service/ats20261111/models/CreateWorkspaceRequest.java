// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ats20261111.models;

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
 * {@link CreateWorkspaceRequest} extends {@link RequestModel}
 *
 * <p>CreateWorkspaceRequest</p>
 */
public class CreateWorkspaceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerVSwitchIds")
    private java.util.List<String> customerVSwitchIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerVpcId")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String customerVpcId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerVpcRegion")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String customerVpcRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(maxLength = 2000)
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 128, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProbeTargets")
    private java.util.List<ProbeTargets> probeTargets;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityGroupHintIds")
    private java.util.List<String> securityGroupHintIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TestSubnetMode")
    private String testSubnetMode;

    private CreateWorkspaceRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.customerVSwitchIds = builder.customerVSwitchIds;
        this.customerVpcId = builder.customerVpcId;
        this.customerVpcRegion = builder.customerVpcRegion;
        this.description = builder.description;
        this.name = builder.name;
        this.probeTargets = builder.probeTargets;
        this.securityGroupHintIds = builder.securityGroupHintIds;
        this.testSubnetMode = builder.testSubnetMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateWorkspaceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return customerVSwitchIds
     */
    public java.util.List<String> getCustomerVSwitchIds() {
        return this.customerVSwitchIds;
    }

    /**
     * @return customerVpcId
     */
    public String getCustomerVpcId() {
        return this.customerVpcId;
    }

    /**
     * @return customerVpcRegion
     */
    public String getCustomerVpcRegion() {
        return this.customerVpcRegion;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return probeTargets
     */
    public java.util.List<ProbeTargets> getProbeTargets() {
        return this.probeTargets;
    }

    /**
     * @return securityGroupHintIds
     */
    public java.util.List<String> getSecurityGroupHintIds() {
        return this.securityGroupHintIds;
    }

    /**
     * @return testSubnetMode
     */
    public String getTestSubnetMode() {
        return this.testSubnetMode;
    }

    public static final class Builder extends Request.Builder<CreateWorkspaceRequest, Builder> {
        private String clientToken; 
        private java.util.List<String> customerVSwitchIds; 
        private String customerVpcId; 
        private String customerVpcRegion; 
        private String description; 
        private String name; 
        private java.util.List<ProbeTargets> probeTargets; 
        private java.util.List<String> securityGroupHintIds; 
        private String testSubnetMode; 

        private Builder() {
            super();
        } 

        private Builder(CreateWorkspaceRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.customerVSwitchIds = request.customerVSwitchIds;
            this.customerVpcId = request.customerVpcId;
            this.customerVpcRegion = request.customerVpcRegion;
            this.description = request.description;
            this.name = request.name;
            this.probeTargets = request.probeTargets;
            this.securityGroupHintIds = request.securityGroupHintIds;
            this.testSubnetMode = request.testSubnetMode;
        } 

        /**
         * <p>客户端生成的幂等标识。同一次操作重试时复用原值。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>login-regression-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>客户V交换机 ID 列表。</p>
         */
        public Builder customerVSwitchIds(java.util.List<String> customerVSwitchIds) {
            String customerVSwitchIdsShrink = shrink(customerVSwitchIds, "CustomerVSwitchIds", "json");
            this.putQueryParameter("CustomerVSwitchIds", customerVSwitchIdsShrink);
            this.customerVSwitchIds = customerVSwitchIds;
            return this;
        }

        /**
         * <p>客户VPC ID。</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1example00000000001</p>
         */
        public Builder customerVpcId(String customerVpcId) {
            this.putQueryParameter("CustomerVpcId", customerVpcId);
            this.customerVpcId = customerVpcId;
            return this;
        }

        /**
         * <p>客户VPC地域。</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder customerVpcRegion(String customerVpcRegion) {
            this.putQueryParameter("CustomerVpcRegion", customerVpcRegion);
            this.customerVpcRegion = customerVpcRegion;
            return this;
        }

        /**
         * <p>对该条目内容或用途的说明。</p>
         * 
         * <strong>example:</strong>
         * <p>验证测试环境中的登录功能</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>探测目标列表。</p>
         */
        public Builder probeTargets(java.util.List<ProbeTargets> probeTargets) {
            String probeTargetsShrink = shrink(probeTargets, "ProbeTargets", "json");
            this.putQueryParameter("ProbeTargets", probeTargetsShrink);
            this.probeTargets = probeTargets;
            return this;
        }

        /**
         * <p>安全分组提示 ID 列表。</p>
         */
        public Builder securityGroupHintIds(java.util.List<String> securityGroupHintIds) {
            String securityGroupHintIdsShrink = shrink(securityGroupHintIds, "SecurityGroupHintIds", "json");
            this.putQueryParameter("SecurityGroupHintIds", securityGroupHintIdsShrink);
            this.securityGroupHintIds = securityGroupHintIds;
            return this;
        }

        /**
         * <p>测试子网模式。</p>
         * 
         * <strong>example:</strong>
         * <p>SELECTED</p>
         */
        public Builder testSubnetMode(String testSubnetMode) {
            this.putQueryParameter("TestSubnetMode", testSubnetMode);
            this.testSubnetMode = testSubnetMode;
            return this;
        }

        @Override
        public CreateWorkspaceRequest build() {
            return new CreateWorkspaceRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateWorkspaceRequest} extends {@link TeaModel}
     *
     * <p>CreateWorkspaceRequest</p>
     */
    public static class ProbeTargets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Address")
        @com.aliyun.core.annotation.Validation(required = true)
        private String address;

        @com.aliyun.core.annotation.NameInMap("Port")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long port;

        private ProbeTargets(Builder builder) {
            this.address = builder.address;
            this.port = builder.port;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProbeTargets create() {
            return builder().build();
        }

        /**
         * @return address
         */
        public String getAddress() {
            return this.address;
        }

        /**
         * @return port
         */
        public Long getPort() {
            return this.port;
        }

        public static final class Builder {
            private String address; 
            private Long port; 

            private Builder() {
            } 

            private Builder(ProbeTargets model) {
                this.address = model.address;
                this.port = model.port;
            } 

            /**
             * <p>地址。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>app.example.com</p>
             */
            public Builder address(String address) {
                this.address = address;
                return this;
            }

            /**
             * <p>TCP 探测的目标端口。</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>443</p>
             */
            public Builder port(Long port) {
                this.port = port;
                return this;
            }

            public ProbeTargets build() {
                return new ProbeTargets(this);
            } 

        } 

    }
}
