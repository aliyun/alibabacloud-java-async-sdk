// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rocketmq20220801.models;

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
 * {@link CreateInstanceRequest} extends {@link RequestModel}
 *
 * <p>CreateInstanceRequest</p>
 */
public class CreateInstanceRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("aclInfo")
    private AclInfo aclInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("autoRenew")
    private Boolean autoRenew;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("autoRenewPeriod")
    private Integer autoRenewPeriod;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("commodityCode")
    @Deprecated
    private String commodityCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("instanceName")
    private String instanceName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("networkInfo")
    @com.aliyun.core.annotation.Validation(required = true)
    private NetworkInfo networkInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("paymentType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String paymentType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("period")
    private Integer period;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("periodUnit")
    private String periodUnit;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("productInfo")
    private ProductInfo productInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("remark")
    private String remark;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("seriesCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String seriesCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("serviceCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("subSeriesCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String subSeriesCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.List<Tags> tags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateInstanceRequest(Builder builder) {
        super(builder);
        this.aclInfo = builder.aclInfo;
        this.autoRenew = builder.autoRenew;
        this.autoRenewPeriod = builder.autoRenewPeriod;
        this.commodityCode = builder.commodityCode;
        this.instanceName = builder.instanceName;
        this.networkInfo = builder.networkInfo;
        this.paymentType = builder.paymentType;
        this.period = builder.period;
        this.periodUnit = builder.periodUnit;
        this.productInfo = builder.productInfo;
        this.remark = builder.remark;
        this.resourceGroupId = builder.resourceGroupId;
        this.seriesCode = builder.seriesCode;
        this.serviceCode = builder.serviceCode;
        this.subSeriesCode = builder.subSeriesCode;
        this.tags = builder.tags;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aclInfo
     */
    public AclInfo getAclInfo() {
        return this.aclInfo;
    }

    /**
     * @return autoRenew
     */
    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    /**
     * @return autoRenewPeriod
     */
    public Integer getAutoRenewPeriod() {
        return this.autoRenewPeriod;
    }

    /**
     * @return commodityCode
     */
    public String getCommodityCode() {
        return this.commodityCode;
    }

    /**
     * @return instanceName
     */
    public String getInstanceName() {
        return this.instanceName;
    }

    /**
     * @return networkInfo
     */
    public NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    /**
     * @return paymentType
     */
    public String getPaymentType() {
        return this.paymentType;
    }

    /**
     * @return period
     */
    public Integer getPeriod() {
        return this.period;
    }

    /**
     * @return periodUnit
     */
    public String getPeriodUnit() {
        return this.periodUnit;
    }

    /**
     * @return productInfo
     */
    public ProductInfo getProductInfo() {
        return this.productInfo;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return seriesCode
     */
    public String getSeriesCode() {
        return this.seriesCode;
    }

    /**
     * @return serviceCode
     */
    public String getServiceCode() {
        return this.serviceCode;
    }

    /**
     * @return subSeriesCode
     */
    public String getSubSeriesCode() {
        return this.subSeriesCode;
    }

    /**
     * @return tags
     */
    public java.util.List<Tags> getTags() {
        return this.tags;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateInstanceRequest, Builder> {
        private AclInfo aclInfo; 
        private Boolean autoRenew; 
        private Integer autoRenewPeriod; 
        private String commodityCode; 
        private String instanceName; 
        private NetworkInfo networkInfo; 
        private String paymentType; 
        private Integer period; 
        private String periodUnit; 
        private ProductInfo productInfo; 
        private String remark; 
        private String resourceGroupId; 
        private String seriesCode; 
        private String serviceCode; 
        private String subSeriesCode; 
        private java.util.List<Tags> tags; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateInstanceRequest request) {
            super(request);
            this.aclInfo = request.aclInfo;
            this.autoRenew = request.autoRenew;
            this.autoRenewPeriod = request.autoRenewPeriod;
            this.commodityCode = request.commodityCode;
            this.instanceName = request.instanceName;
            this.networkInfo = request.networkInfo;
            this.paymentType = request.paymentType;
            this.period = request.period;
            this.periodUnit = request.periodUnit;
            this.productInfo = request.productInfo;
            this.remark = request.remark;
            this.resourceGroupId = request.resourceGroupId;
            this.seriesCode = request.seriesCode;
            this.serviceCode = request.serviceCode;
            this.subSeriesCode = request.subSeriesCode;
            this.tags = request.tags;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The access control information.</p>
         */
        public Builder aclInfo(AclInfo aclInfo) {
            this.putBodyParameter("aclInfo", aclInfo);
            this.aclInfo = aclInfo;
            return this;
        }

        /**
         * <p>Specifies whether to enable auto-renewal. This parameter takes effect only when the billing method of the instance is set to Subscription.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder autoRenew(Boolean autoRenew) {
            this.putBodyParameter("autoRenew", autoRenew);
            this.autoRenew = autoRenew;
            return this;
        }

        /**
         * <p>The auto-renewal epoch. This parameter takes effect only when auto-renewal is enabled. Unit: months.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>By month: 1, 2, 3, 6, and 12.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder autoRenewPeriod(Integer autoRenewPeriod) {
            this.putBodyParameter("autoRenewPeriod", autoRenewPeriod);
            this.autoRenewPeriod = autoRenewPeriod;
            return this;
        }

        /**
         * <p>The commodity code.</p>
         * <p>&lt;props=&quot;china&quot;&gt;- ons_rmqsub_public_cn: Subscription instance</p>
         * <p>&lt;props=&quot;china&quot;&gt;- ons_rmqpost_public_cn: Pay-as-you-go instance</p>
         * <p>&lt;props=&quot;china&quot;&gt;- ons_rmqsrvlesspost_public_cn: Serverless instance</p>
         * <p>&lt;props=&quot;intl&quot;&gt;- ons_rmqpost_public_intl: Pay-as-you-go</p>
         * <p>&lt;props=&quot;intl&quot;&gt;- ons_rmqsub_public_intl: Subscription
         * &lt;props=&quot;intl&quot;&gt;- ons_rmqsrvlesspost_public_intl: Serverless instance
         * This parameter is required for Serverless instances.</p>
         * 
         * <strong>example:</strong>
         * <p>ons_ rmqpost_public_cn</p>
         */
        public Builder commodityCode(String commodityCode) {
            this.putBodyParameter("commodityCode", commodityCode);
            this.commodityCode = commodityCode;
            return this;
        }

        /**
         * <p>The name of the instance to be created.</p>
         * <p>If you do not specify this parameter, the instance ID is used as the instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>rmq-cn-72u3048uxxx</p>
         */
        public Builder instanceName(String instanceName) {
            this.putBodyParameter("instanceName", instanceName);
            this.instanceName = instanceName;
            return this;
        }

        /**
         * <p>The network configuration information.</p>
         * <p>This parameter is required.</p>
         */
        public Builder networkInfo(NetworkInfo networkInfo) {
            this.putBodyParameter("networkInfo", networkInfo);
            this.networkInfo = networkInfo;
            return this;
        }

        /**
         * <p>The billing method of the instance. ApsaraMQ for RocketMQ supports subscription and pay-as-you-go billing methods.</p>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/427234.html">Billable methods</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Subscription</p>
         */
        public Builder paymentType(String paymentType) {
            this.putBodyParameter("paymentType", paymentType);
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>The subscription duration. This parameter takes effect only when the billing method of the instance is set to Subscription.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li><p>By month: 1, 2, 3, 4, 5, and 6.</p>
         * </li>
         * <li><p>By year: 1, 2, and 3.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder period(Integer period) {
            this.putBodyParameter("period", period);
            this.period = period;
            return this;
        }

        /**
         * <p>The minimum unit of the subscription duration.</p>
         * 
         * <strong>example:</strong>
         * <p>Month</p>
         */
        public Builder periodUnit(String periodUnit) {
            this.putBodyParameter("periodUnit", periodUnit);
            this.periodUnit = periodUnit;
            return this;
        }

        /**
         * <p>The specification information of the instance.</p>
         */
        public Builder productInfo(ProductInfo productInfo) {
            this.putBodyParameter("productInfo", productInfo);
            this.productInfo = productInfo;
            return this;
        }

        /**
         * <p>The remarks of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>This is the remark for test.</p>
         */
        public Builder remark(String remark) {
            this.putBodyParameter("remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aekzy6pist7uuna</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putBodyParameter("resourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The primary series code of the instance. For more information about the differences between primary series, see <a href="https://help.aliyun.com/document_detail/444722.html">Product selection</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder seriesCode(String seriesCode) {
            this.putBodyParameter("seriesCode", seriesCode);
            this.seriesCode = seriesCode;
            return this;
        }

        /**
         * <p>The service code of the service to which the instance belongs. The service code for ApsaraMQ for RocketMQ is rmq.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rmq</p>
         */
        public Builder serviceCode(String serviceCode) {
            this.putBodyParameter("serviceCode", serviceCode);
            this.serviceCode = serviceCode;
            return this;
        }

        /**
         * <p>The subseries code of the instance. For more information about the differences between subseries, see <a href="https://help.aliyun.com/document_detail/444722.html">Product selection</a>.</p>
         * <p>If the primary series is set to ultimate (Platinum Edition), the subseries can only be set to cluster_ha (Cluster High-availability Edition).</p>
         * <blockquote>
         * <p>Notice: After the instance is created, the subseries cannot be changed.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cluster_ha</p>
         */
        public Builder subSeriesCode(String subSeriesCode) {
            this.putBodyParameter("subSeriesCode", subSeriesCode);
            this.subSeriesCode = subSeriesCode;
            return this;
        }

        /**
         * <p>The list of resource tags.</p>
         */
        public Builder tags(java.util.List<Tags> tags) {
            this.putBodyParameter("tags", tags);
            this.tags = tags;
            return this;
        }

        /**
         * <p>Ensures the idempotence of the request. The value is generated by the client and must be unique across different requests. The value can be up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>c2c5d1274a8d4317a13bc5b0d4******</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateInstanceRequest build() {
            return new CreateInstanceRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateInstanceRequest</p>
     */
    public static class AclInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("defaultVpcAuthFree")
        private Boolean defaultVpcAuthFree;

        private AclInfo(Builder builder) {
            this.defaultVpcAuthFree = builder.defaultVpcAuthFree;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AclInfo create() {
            return builder().build();
        }

        /**
         * @return defaultVpcAuthFree
         */
        public Boolean getDefaultVpcAuthFree() {
            return this.defaultVpcAuthFree;
        }

        public static final class Builder {
            private Boolean defaultVpcAuthFree; 

            private Builder() {
            } 

            private Builder(AclInfo model) {
                this.defaultVpcAuthFree = model.defaultVpcAuthFree;
            } 

            /**
             * <p>Specifies whether to enable password-free access for VPC connections under the intelligent identity recognition type.</p>
             * <ul>
             * <li>true: Enables password-free access.</li>
             * <li>false: Disables password-free access.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder defaultVpcAuthFree(Boolean defaultVpcAuthFree) {
                this.defaultVpcAuthFree = defaultVpcAuthFree;
                return this;
            }

            public AclInfo build() {
                return new AclInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateInstanceRequest</p>
     */
    public static class InternetInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("flowOutBandwidth")
        private Integer flowOutBandwidth;

        @com.aliyun.core.annotation.NameInMap("flowOutType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String flowOutType;

        @com.aliyun.core.annotation.NameInMap("internetSpec")
        @com.aliyun.core.annotation.Validation(required = true)
        private String internetSpec;

        @com.aliyun.core.annotation.NameInMap("ipWhitelist")
        @Deprecated
        private java.util.List<String> ipWhitelist;

        private InternetInfo(Builder builder) {
            this.flowOutBandwidth = builder.flowOutBandwidth;
            this.flowOutType = builder.flowOutType;
            this.internetSpec = builder.internetSpec;
            this.ipWhitelist = builder.ipWhitelist;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InternetInfo create() {
            return builder().build();
        }

        /**
         * @return flowOutBandwidth
         */
        public Integer getFlowOutBandwidth() {
            return this.flowOutBandwidth;
        }

        /**
         * @return flowOutType
         */
        public String getFlowOutType() {
            return this.flowOutType;
        }

        /**
         * @return internetSpec
         */
        public String getInternetSpec() {
            return this.internetSpec;
        }

        /**
         * @return ipWhitelist
         */
        public java.util.List<String> getIpWhitelist() {
            return this.ipWhitelist;
        }

        public static final class Builder {
            private Integer flowOutBandwidth; 
            private String flowOutType; 
            private String internetSpec; 
            private java.util.List<String> ipWhitelist; 

            private Builder() {
            } 

            private Builder(InternetInfo model) {
                this.flowOutBandwidth = model.flowOutBandwidth;
                this.flowOutType = model.flowOutType;
                this.internetSpec = model.internetSpec;
                this.ipWhitelist = model.ipWhitelist;
            } 

            /**
             * <p>The Internet bandwidth. Unit: Mbit/s.</p>
             * <p>This parameter is required only when the Internet billing method is pay-by-bandwidth.</p>
             * <p>Valid values: 1 to 1000.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder flowOutBandwidth(Integer flowOutBandwidth) {
                this.flowOutBandwidth = flowOutBandwidth;
                return this;
            }

            /**
             * <p>The Internet billing method.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>uninvolved</p>
             */
            public Builder flowOutType(String flowOutType) {
                this.flowOutType = flowOutType;
                return this;
            }

            /**
             * <p>Specifies whether to enable public network access.</p>
             * <p>By default, instances support VPC access. If public network access is enabled, ApsaraMQ for RocketMQ (MSMQ) queue charges for public network downstream bandwidth. For billing details, see <a href="https://help.aliyun.com/document_detail/427240.html">Public network access fees</a>.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>disable</p>
             */
            public Builder internetSpec(String internetSpec) {
                this.internetSpec = internetSpec;
                return this;
            }

            /**
             * <p>The IP address whitelist for public network access. Only public network endpoints support IP address whitelists. VPC endpoints do not support this feature.</p>
             * <ul>
             * <li>If you do not configure an IP address whitelist, all CIDR blocks are allowed to access the ApsaraMQ for RocketMQ (MSMQ) queue broker over the public network by default.</li>
             * <li>If you configure an IP address whitelist, only the IP addresses in the whitelist are allowed to access the ApsaraMQ for RocketMQ (MSMQ) queue broker over the public network.</li>
             * </ul>
             */
            public Builder ipWhitelist(java.util.List<String> ipWhitelist) {
                this.ipWhitelist = ipWhitelist;
                return this;
            }

            public InternetInfo build() {
                return new InternetInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateInstanceRequest</p>
     */
    public static class VSwitches extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("vSwitchId")
        private String vSwitchId;

        private VSwitches(Builder builder) {
            this.vSwitchId = builder.vSwitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VSwitches create() {
            return builder().build();
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public static final class Builder {
            private String vSwitchId; 

            private Builder() {
            } 

            private Builder(VSwitches model) {
                this.vSwitchId = model.vSwitchId;
            } 

            /**
             * <p>The ID of the vSwitch to which the instance is associated.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-uf6gwtbn6etadpv*******</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            public VSwitches build() {
                return new VSwitches(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateInstanceRequest</p>
     */
    public static class VpcInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("securityGroupIds")
        private String securityGroupIds;

        @com.aliyun.core.annotation.NameInMap("vSwitchId")
        @Deprecated
        private String vSwitchId;

        @com.aliyun.core.annotation.NameInMap("vSwitches")
        private java.util.List<VSwitches> vSwitches;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String vpcId;

        private VpcInfo(Builder builder) {
            this.securityGroupIds = builder.securityGroupIds;
            this.vSwitchId = builder.vSwitchId;
            this.vSwitches = builder.vSwitches;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VpcInfo create() {
            return builder().build();
        }

        /**
         * @return securityGroupIds
         */
        public String getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        /**
         * @return vSwitches
         */
        public java.util.List<VSwitches> getVSwitches() {
            return this.vSwitches;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String securityGroupIds; 
            private String vSwitchId; 
            private java.util.List<VSwitches> vSwitches; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(VpcInfo model) {
                this.securityGroupIds = model.securityGroupIds;
                this.vSwitchId = model.vSwitchId;
                this.vSwitches = model.vSwitches;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The IDs of the security groups.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-bp17hpmgz96tvnsdy6so</p>
             */
            public Builder securityGroupIds(String securityGroupIds) {
                this.securityGroupIds = securityGroupIds;
                return this;
            }

            /**
             * <p>The ID of the vSwitch to which the instance is associated. If multiple vSwitches are specified, separate the IDs with vertical bars (|).</p>
             * <blockquote>
             * <p>After an ApsaraMQ for RocketMQ (MSMQ) queue instance is created, the selected vSwitch cannot be changed. To change the associated vSwitch, you must release the purchased ApsaraMQ for RocketMQ (MSMQ) queue instance and purchase a new one.</p>
             * </blockquote>
             * <p><notice>This field is deprecated. Use the vSwitches field instead.</notice></p>
             * 
             * <strong>example:</strong>
             * <p>vsw-uf6gwtbn6etadpv*******</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            /**
             * <p>The list of vSwitches.</p>
             * <blockquote>
             * <p>After an ApsaraMQ for RocketMQ (MSMQ) queue instance is created, the selected vSwitch cannot be changed. To change the associated vSwitch, you must release the purchased ApsaraMQ for RocketMQ (MSMQ) queue instance and purchase a new one.</p>
             * </blockquote>
             * <p><notice>Required field. Because the vSwitchId field is deprecated, use this field to configure the vSwitch Settings.</notice></p>
             */
            public Builder vSwitches(java.util.List<VSwitches> vSwitches) {
                this.vSwitches = vSwitches;
                return this;
            }

            /**
             * <p>The ID of the VPC to which the instance to be created is associated.</p>
             * <blockquote>
             * <p>After an ApsaraMQ for RocketMQ (MSMQ) queue instance is created, the selected VPC cannot be changed. To change the associated VPC, you must release the purchased ApsaraMQ for RocketMQ (MSMQ) queue instance and purchase a new one.</p>
             * </blockquote>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-wz9qt50xhtj9krb******</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public VpcInfo build() {
                return new VpcInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateInstanceRequest</p>
     */
    public static class NetworkInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("internetInfo")
        @com.aliyun.core.annotation.Validation(required = true)
        private InternetInfo internetInfo;

        @com.aliyun.core.annotation.NameInMap("vpcInfo")
        @com.aliyun.core.annotation.Validation(required = true)
        private VpcInfo vpcInfo;

        private NetworkInfo(Builder builder) {
            this.internetInfo = builder.internetInfo;
            this.vpcInfo = builder.vpcInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetworkInfo create() {
            return builder().build();
        }

        /**
         * @return internetInfo
         */
        public InternetInfo getInternetInfo() {
            return this.internetInfo;
        }

        /**
         * @return vpcInfo
         */
        public VpcInfo getVpcInfo() {
            return this.vpcInfo;
        }

        public static final class Builder {
            private InternetInfo internetInfo; 
            private VpcInfo vpcInfo; 

            private Builder() {
            } 

            private Builder(NetworkInfo model) {
                this.internetInfo = model.internetInfo;
                this.vpcInfo = model.vpcInfo;
            } 

            /**
             * <p>The public network configuration information.</p>
             * <p>This parameter is required.</p>
             */
            public Builder internetInfo(InternetInfo internetInfo) {
                this.internetInfo = internetInfo;
                return this;
            }

            /**
             * <p>The VPC configuration information.</p>
             * <p>This parameter is required.</p>
             */
            public Builder vpcInfo(VpcInfo vpcInfo) {
                this.vpcInfo = vpcInfo;
                return this;
            }

            public NetworkInfo build() {
                return new NetworkInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateInstanceRequest</p>
     */
    public static class ProductInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("adaptiveElasticity")
        private Boolean adaptiveElasticity;

        @com.aliyun.core.annotation.NameInMap("autoScaling")
        private Boolean autoScaling;

        @com.aliyun.core.annotation.NameInMap("capacityType")
        private String capacityType;

        @com.aliyun.core.annotation.NameInMap("chipType")
        private String chipType;

        @com.aliyun.core.annotation.NameInMap("drReplicationMode")
        private String drReplicationMode;

        @com.aliyun.core.annotation.NameInMap("messageRetentionTime")
        private Integer messageRetentionTime;

        @com.aliyun.core.annotation.NameInMap("msgProcessSpec")
        private String msgProcessSpec;

        @com.aliyun.core.annotation.NameInMap("provisionedCapacity")
        private Long provisionedCapacity;

        @com.aliyun.core.annotation.NameInMap("sendReceiveRatio")
        private Float sendReceiveRatio;

        @com.aliyun.core.annotation.NameInMap("storageEncryption")
        private Boolean storageEncryption;

        @com.aliyun.core.annotation.NameInMap("storageSecretKey")
        private String storageSecretKey;

        @com.aliyun.core.annotation.NameInMap("traceOn")
        private Boolean traceOn;

        private ProductInfo(Builder builder) {
            this.adaptiveElasticity = builder.adaptiveElasticity;
            this.autoScaling = builder.autoScaling;
            this.capacityType = builder.capacityType;
            this.chipType = builder.chipType;
            this.drReplicationMode = builder.drReplicationMode;
            this.messageRetentionTime = builder.messageRetentionTime;
            this.msgProcessSpec = builder.msgProcessSpec;
            this.provisionedCapacity = builder.provisionedCapacity;
            this.sendReceiveRatio = builder.sendReceiveRatio;
            this.storageEncryption = builder.storageEncryption;
            this.storageSecretKey = builder.storageSecretKey;
            this.traceOn = builder.traceOn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProductInfo create() {
            return builder().build();
        }

        /**
         * @return adaptiveElasticity
         */
        public Boolean getAdaptiveElasticity() {
            return this.adaptiveElasticity;
        }

        /**
         * @return autoScaling
         */
        public Boolean getAutoScaling() {
            return this.autoScaling;
        }

        /**
         * @return capacityType
         */
        public String getCapacityType() {
            return this.capacityType;
        }

        /**
         * @return chipType
         */
        public String getChipType() {
            return this.chipType;
        }

        /**
         * @return drReplicationMode
         */
        public String getDrReplicationMode() {
            return this.drReplicationMode;
        }

        /**
         * @return messageRetentionTime
         */
        public Integer getMessageRetentionTime() {
            return this.messageRetentionTime;
        }

        /**
         * @return msgProcessSpec
         */
        public String getMsgProcessSpec() {
            return this.msgProcessSpec;
        }

        /**
         * @return provisionedCapacity
         */
        public Long getProvisionedCapacity() {
            return this.provisionedCapacity;
        }

        /**
         * @return sendReceiveRatio
         */
        public Float getSendReceiveRatio() {
            return this.sendReceiveRatio;
        }

        /**
         * @return storageEncryption
         */
        public Boolean getStorageEncryption() {
            return this.storageEncryption;
        }

        /**
         * @return storageSecretKey
         */
        public String getStorageSecretKey() {
            return this.storageSecretKey;
        }

        /**
         * @return traceOn
         */
        public Boolean getTraceOn() {
            return this.traceOn;
        }

        public static final class Builder {
            private Boolean adaptiveElasticity; 
            private Boolean autoScaling; 
            private String capacityType; 
            private String chipType; 
            private String drReplicationMode; 
            private Integer messageRetentionTime; 
            private String msgProcessSpec; 
            private Long provisionedCapacity; 
            private Float sendReceiveRatio; 
            private Boolean storageEncryption; 
            private String storageSecretKey; 
            private Boolean traceOn; 

            private Builder() {
            } 

            private Builder(ProductInfo model) {
                this.adaptiveElasticity = model.adaptiveElasticity;
                this.autoScaling = model.autoScaling;
                this.capacityType = model.capacityType;
                this.chipType = model.chipType;
                this.drReplicationMode = model.drReplicationMode;
                this.messageRetentionTime = model.messageRetentionTime;
                this.msgProcessSpec = model.msgProcessSpec;
                this.provisionedCapacity = model.provisionedCapacity;
                this.sendReceiveRatio = model.sendReceiveRatio;
                this.storageEncryption = model.storageEncryption;
                this.storageSecretKey = model.storageSecretKey;
                this.traceOn = model.traceOn;
            } 

            /**
             * <p>Specifies whether to enable the adaptive elasticity capability. A value of true indicates that the capability is enabled, and a value of false indicates that the capability is disabled.</p>
             */
            public Builder adaptiveElasticity(Boolean adaptiveElasticity) {
                this.adaptiveElasticity = adaptiveElasticity;
                return this;
            }

            /**
             * <p>Specifies is the burstable elastic capability beyond the base specification enabled.</p>
             * <p>After you enable the burstable elastic capability, ApsaraMQ for RocketMQ allows the instance to exceed the TPS limit of the base specification within a certain range. You are charged additional fees for the burstable specification that exceeds the base specification. For more information about billing, see <a href="https://help.aliyun.com/document_detail/427237.html">Computing capability fees</a>.</p>
             * <blockquote>
             * <p>Only instances of specific specifications support the burstable elastic specification capability. For more information about the supported instances, see <a href="https://help.aliyun.com/document_detail/444715.html">Instance specifications</a>.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoScaling(Boolean autoScaling) {
                this.autoScaling = autoScaling;
                return this;
            }

            /**
             * <p>The capacity mode.</p>
             * 
             * <strong>example:</strong>
             * <p>provisioned</p>
             */
            public Builder capacityType(String capacityType) {
                this.capacityType = capacityType;
                return this;
            }

            /**
             * <p>The CPU architecture. This parameter is supported only by non-Serverless instances (subscription and pay-as-you-go instances). Among them, only Professional Edition and Platinum Edition instances support Hygon.</p>
             * 
             * <strong>example:</strong>
             * <p>general</p>
             */
            public Builder chipType(String chipType) {
                this.chipType = chipType;
                return this;
            }

            /**
             * <p>The cross-region replication mode.</p>
             * 
             * <strong>example:</strong>
             * <p>async_cross_az</p>
             */
            public Builder drReplicationMode(String drReplicationMode) {
                this.drReplicationMode = drReplicationMode;
                return this;
            }

            /**
             * <p>The message retention period. Unit: hours.</p>
             * <p>For more information about the valid values, see the limit value for the message retention period in Resource quotas in <a href="https://help.aliyun.com/document_detail/440347.html">Limits</a>.</p>
             * <p>The log broker in ApsaraMQ for RocketMQ is fully serverless and elastic, and you are charged based on the actual storage space used. You can control the storage capacity of messages by adjusting the message retention period. For more information, see <a href="https://help.aliyun.com/document_detail/427238.html">Storage fees</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>72</p>
             */
            public Builder messageRetentionTime(Integer messageRetentionTime) {
                this.messageRetentionTime = messageRetentionTime;
                return this;
            }

            /**
             * <p>The computing specification for sending and receiving messages. For more information about the maximum TPS for sending and receiving messages, see <a href="https://help.aliyun.com/document_detail/444715.html">Instance specifications</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>rmq.s2.2xlarge</p>
             */
            public Builder msgProcessSpec(String msgProcessSpec) {
                this.msgProcessSpec = msgProcessSpec;
                return this;
            }

            /**
             * <p>The provisioned capacity.</p>
             * 
             * <strong>example:</strong>
             * <p>5000</p>
             */
            public Builder provisionedCapacity(Long provisionedCapacity) {
                this.provisionedCapacity = provisionedCapacity;
                return this;
            }

            /**
             * <p>The ratio of the message sending TPS to the total message sending and receiving TPS of the instance.</p>
             * <p>For example, if the maximum message sending and receiving TPS of the instance is 1,000 messages per second and the message sending ratio is 0.8, the maximum message sending TPS is 800 messages per second, and the maximum message receiving TPS is 200 messages per second.</p>
             * <p>Valid values: 0.05 to 0.95. Default value: 0.5.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder sendReceiveRatio(Float sendReceiveRatio) {
                this.sendReceiveRatio = sendReceiveRatio;
                return this;
            }

            /**
             * <p>Specifies whether to enable storage encryption.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder storageEncryption(Boolean storageEncryption) {
                this.storageEncryption = storageEncryption;
                return this;
            }

            /**
             * <p>The storage encryption key.</p>
             * 
             * <strong>example:</strong>
             * <p>key-abcdefgh12345678ijkl</p>
             */
            public Builder storageSecretKey(String storageSecretKey) {
                this.storageSecretKey = storageSecretKey;
                return this;
            }

            /**
             * <p>Specifies whether to enable the message trace feature. Valid values: true: enables the message trace feature. false: disables the message trace feature. This parameter takes effect only for Serverless instances. If you enable the message trace feature, you are charged for message traces. For more information about billing, see the Serverless billing documentation. For pay-as-you-go and subscription instances, this parameter does not take effect, and the message trace feature is enabled by default regardless of the parameter value.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder traceOn(Boolean traceOn) {
                this.traceOn = traceOn;
                return this;
            }

            public ProductInfo build() {
                return new ProductInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreateInstanceRequest</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The key of the resource tag.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the resource tag.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxValue</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
}
