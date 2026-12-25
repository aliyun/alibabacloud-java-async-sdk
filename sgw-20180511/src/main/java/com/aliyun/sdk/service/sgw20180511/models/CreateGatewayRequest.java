// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link CreateGatewayRequest} extends {@link RequestModel}
 *
 * <p>CreateGatewayRequest</p>
 */
public class CreateGatewayRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Category")
    private String category;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GatewayClass")
    private String gatewayClass;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Location")
    @com.aliyun.core.annotation.Validation(required = true)
    private String location;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PostPaid")
    private Boolean postPaid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PublicNetworkBandwidth")
    private Integer publicNetworkBandwidth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReleaseAfterExpiration")
    private Boolean releaseAfterExpiration;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceRegionId")
    private String resourceRegionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecondaryVSwitchId")
    private String secondaryVSwitchId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageBundleId")
    private String storageBundleId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UntrustedEnvId")
    private String untrustedEnvId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UntrustedEnvInstanceType")
    private String untrustedEnvInstanceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    private CreateGatewayRequest(Builder builder) {
        super(builder);
        this.category = builder.category;
        this.description = builder.description;
        this.gatewayClass = builder.gatewayClass;
        this.location = builder.location;
        this.name = builder.name;
        this.postPaid = builder.postPaid;
        this.publicNetworkBandwidth = builder.publicNetworkBandwidth;
        this.releaseAfterExpiration = builder.releaseAfterExpiration;
        this.resourceRegionId = builder.resourceRegionId;
        this.secondaryVSwitchId = builder.secondaryVSwitchId;
        this.securityToken = builder.securityToken;
        this.storageBundleId = builder.storageBundleId;
        this.type = builder.type;
        this.untrustedEnvId = builder.untrustedEnvId;
        this.untrustedEnvInstanceType = builder.untrustedEnvInstanceType;
        this.vSwitchId = builder.vSwitchId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateGatewayRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return category
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return gatewayClass
     */
    public String getGatewayClass() {
        return this.gatewayClass;
    }

    /**
     * @return location
     */
    public String getLocation() {
        return this.location;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return postPaid
     */
    public Boolean getPostPaid() {
        return this.postPaid;
    }

    /**
     * @return publicNetworkBandwidth
     */
    public Integer getPublicNetworkBandwidth() {
        return this.publicNetworkBandwidth;
    }

    /**
     * @return releaseAfterExpiration
     */
    public Boolean getReleaseAfterExpiration() {
        return this.releaseAfterExpiration;
    }

    /**
     * @return resourceRegionId
     */
    public String getResourceRegionId() {
        return this.resourceRegionId;
    }

    /**
     * @return secondaryVSwitchId
     */
    public String getSecondaryVSwitchId() {
        return this.secondaryVSwitchId;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return storageBundleId
     */
    public String getStorageBundleId() {
        return this.storageBundleId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return untrustedEnvId
     */
    public String getUntrustedEnvId() {
        return this.untrustedEnvId;
    }

    /**
     * @return untrustedEnvInstanceType
     */
    public String getUntrustedEnvInstanceType() {
        return this.untrustedEnvInstanceType;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public static final class Builder extends Request.Builder<CreateGatewayRequest, Builder> {
        private String category; 
        private String description; 
        private String gatewayClass; 
        private String location; 
        private String name; 
        private Boolean postPaid; 
        private Integer publicNetworkBandwidth; 
        private Boolean releaseAfterExpiration; 
        private String resourceRegionId; 
        private String secondaryVSwitchId; 
        private String securityToken; 
        private String storageBundleId; 
        private String type; 
        private String untrustedEnvId; 
        private String untrustedEnvInstanceType; 
        private String vSwitchId; 

        private Builder() {
            super();
        } 

        private Builder(CreateGatewayRequest request) {
            super(request);
            this.category = request.category;
            this.description = request.description;
            this.gatewayClass = request.gatewayClass;
            this.location = request.location;
            this.name = request.name;
            this.postPaid = request.postPaid;
            this.publicNetworkBandwidth = request.publicNetworkBandwidth;
            this.releaseAfterExpiration = request.releaseAfterExpiration;
            this.resourceRegionId = request.resourceRegionId;
            this.secondaryVSwitchId = request.secondaryVSwitchId;
            this.securityToken = request.securityToken;
            this.storageBundleId = request.storageBundleId;
            this.type = request.type;
            this.untrustedEnvId = request.untrustedEnvId;
            this.untrustedEnvInstanceType = request.untrustedEnvInstanceType;
            this.vSwitchId = request.vSwitchId;
        } 

        /**
         * <p>The category of the gateway. Default value: <code>Aliyun</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>Aliyun</p>
         */
        public Builder category(String category) {
            this.putQueryParameter("Category", category);
            this.category = category;
            return this;
        }

        /**
         * <p>The description of the gateway. The description must be 0 to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>For testing</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The specifications of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://help.aliyun.com/document_detail/126872.html?spm=a2c4g.11186623.2.18.2d7376e8ZmSIJp#concept-126872-zh">Billable items and billing methods</a>.
         * &lt;props=&quot;intl&quot;&gt;The specifications of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://www.alibabacloud.com/help/zh/csg/billable-items-and-billing-methods">Billable items and billing methods</a>.</p>
         * <p>If your gateway is deployed in an on-premises data center, you can ignore this parameter.</p>
         * <p>If your gateway is deployed on Alibaba Cloud, valid values are:</p>
         * <ul>
         * <li><p>Basic: Basic</p>
         * </li>
         * <li><p>Standard: Standard</p>
         * </li>
         * <li><p>Enhanced: Enhanced</p>
         * </li>
         * <li><p>Advanced: Advanced</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Basic</p>
         */
        public Builder gatewayClass(String gatewayClass) {
            this.putQueryParameter("GatewayClass", gatewayClass);
            this.gatewayClass = gatewayClass;
            return this;
        }

        /**
         * <p>The location of the gateway. Valid values:</p>
         * <ul>
         * <li><p>Cloud: cloud gateway.</p>
         * </li>
         * <li><p>On_Premise: on-premises gateway.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud</p>
         */
        public Builder location(String location) {
            this.putQueryParameter("Location", location);
            this.location = location;
            return this;
        }

        /**
         * <p>The name of the gateway. The name must be 1 to 60 characters in length, start with a letter or a Chinese character, and can contain letters, Chinese characters, digits, underscores (_), hyphens (-), and periods (.).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alex***</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The billing method of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://help.aliyun.com/document_detail/126872.html?spm=a2c4g.11186623.2.18.2d7376e8ZmSIJp#concept-126872-zh">Billable items and billing methods</a>.
         * &lt;props=&quot;intl&quot;&gt;The billing method of the gateway. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://www.alibabacloud.com/help/zh/csg/billable-items-and-billing-methods">Billable items and billing methods</a>.
         * Valid values:</p>
         * <ul>
         * <li><p>true: pay-as-you-go.</p>
         * </li>
         * <li><p>false: subscription.</p>
         * </li>
         * </ul>
         * <p>Default value: false (subscription).</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder postPaid(Boolean postPaid) {
            this.putQueryParameter("PostPaid", postPaid);
            this.postPaid = postPaid;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The Internet bandwidth for data transmission. Unit: Mbit/s. Valid values: 5 to 200. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://help.aliyun.com/document_detail/126872.html?spm=a2c4g.11186623.2.18.2d7376e8ZmSIJp#concept-126872-zh">Billable items and billing methods</a>.
         * &lt;props=&quot;intl&quot;&gt;The Internet bandwidth for data transmission. Unit: Mbit/s. Valid values: 5 to 200. <strong>This parameter affects billing</strong>. <strong>For more information</strong>, see <a href="https://www.alibabacloud.com/help/zh/csg/billable-items-and-billing-methods">Billable items and billing methods</a>.</p>
         * <blockquote>
         * <ul>
         * <li>This parameter is supported only by cloud gateways. Ignore this parameter for on-premises gateways.</li>
         * <li>Configure this parameter only when you need to mount OSS buckets across regions.</li>
         * <li>If you set this parameter to 0 or leave it empty, the default value 5 is used.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder publicNetworkBandwidth(Integer publicNetworkBandwidth) {
            this.putQueryParameter("PublicNetworkBandwidth", publicNetworkBandwidth);
            this.publicNetworkBandwidth = publicNetworkBandwidth;
            return this;
        }

        /**
         * <p>Specifies whether to release the gateway upon expiration when the billing method is upfront. Valid values:</p>
         * <ul>
         * <li><p>true: The gateway undergoes automatic release and is directly accepted back upon expiration.</p>
         * </li>
         * <li><p>false: The billing method of the gateway is automatically changed to the pay-as-you-go pattern after the upfront billing expires.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder releaseAfterExpiration(Boolean releaseAfterExpiration) {
            this.putQueryParameter("ReleaseAfterExpiration", releaseAfterExpiration);
            this.releaseAfterExpiration = releaseAfterExpiration;
            return this;
        }

        /**
         * <p>The ID of the resource region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder resourceRegionId(String resourceRegionId) {
            this.putQueryParameter("ResourceRegionId", resourceRegionId);
            this.resourceRegionId = resourceRegionId;
            return this;
        }

        /**
         * <p>The ID of the vSwitch for the secondary node of the high-availability gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1krhkglx3nahcx9s***</p>
         */
        public Builder secondaryVSwitchId(String secondaryVSwitchId) {
            this.putQueryParameter("SecondaryVSwitchId", secondaryVSwitchId);
            this.secondaryVSwitchId = secondaryVSwitchId;
            return this;
        }

        /**
         * SecurityToken.
         */
        public Builder securityToken(String securityToken) {
            this.putQueryParameter("SecurityToken", securityToken);
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>The ID of the gateway cluster. This parameter is required if you do not specify the ResourceRegionId parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>sb-0001b2otnkdxrigeq***</p>
         */
        public Builder storageBundleId(String storageBundleId) {
            this.putQueryParameter("StorageBundleId", storageBundleId);
            this.storageBundleId = storageBundleId;
            return this;
        }

        /**
         * <p>The type of the gateway. Valid values:</p>
         * <ul>
         * <li><p>File: file gateway.</p>
         * </li>
         * <li><p>Iscsi: block gateway.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>File</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;Instance ID of the untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">CloudBox</a>) instance.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;Instance ID of the untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">CloudBox</a>) instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cb-2vcdsa32432***</p>
         */
        public Builder untrustedEnvId(String untrustedEnvId) {
            this.putQueryParameter("UntrustedEnvId", untrustedEnvId);
            this.untrustedEnvId = untrustedEnvId;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The actual specifications of the gateway in an untrusted (<a href="https://www.alibabacloud.com/help/en/csg/user-guide/whatis-csg-on-cloud-box">CloudBox</a>) scenario.</p>
         * <p>&lt;props=&quot;intl&quot;&gt;The actual specifications of the gateway in an untrusted (<a href="https://www.alibabacloud.com/help/zh/csg/product-overview/whatis-csg-on-cloud-box">CloudBox</a>) scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.g6.large</p>
         */
        public Builder untrustedEnvInstanceType(String untrustedEnvInstanceType) {
            this.putQueryParameter("UntrustedEnvInstanceType", untrustedEnvInstanceType);
            this.untrustedEnvInstanceType = untrustedEnvInstanceType;
            return this;
        }

        /**
         * <p>The ID of the vSwitch. If your gateway is deployed in an on-premises data center, you can ignore this parameter.</p>
         * <ul>
         * <li><p>The vSwitch must be in the same VPC as the Elastic Computing Service server that you want to mount.</p>
         * </li>
         * <li><p>If no gateway resources can be allocated in the active zone where the current vSwitch is deployed, create a vSwitch in another zone.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1krhkglx3nahkb9s***</p>
         */
        public Builder vSwitchId(String vSwitchId) {
            this.putQueryParameter("VSwitchId", vSwitchId);
            this.vSwitchId = vSwitchId;
            return this;
        }

        @Override
        public CreateGatewayRequest build() {
            return new CreateGatewayRequest(this);
        } 

    } 

}
