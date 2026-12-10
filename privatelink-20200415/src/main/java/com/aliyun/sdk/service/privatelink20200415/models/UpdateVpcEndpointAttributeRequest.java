// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.privatelink20200415.models;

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
 * {@link UpdateVpcEndpointAttributeRequest} extends {@link RequestModel}
 *
 * <p>UpdateVpcEndpointAttributeRequest</p>
 */
public class UpdateVpcEndpointAttributeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AddressIpVersion")
    private String addressIpVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CrossRegionBandwidth")
    private Integer crossRegionBandwidth;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointDescription")
    private String endpointDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String endpointId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndpointName")
    private String endpointName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LinkType")
    private String linkType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyDocument")
    private String policyDocument;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResetPolicy")
    private Boolean resetPolicy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneAffinityEnabled")
    private Boolean zoneAffinityEnabled;

    private UpdateVpcEndpointAttributeRequest(Builder builder) {
        super(builder);
        this.addressIpVersion = builder.addressIpVersion;
        this.clientToken = builder.clientToken;
        this.crossRegionBandwidth = builder.crossRegionBandwidth;
        this.dryRun = builder.dryRun;
        this.endpointDescription = builder.endpointDescription;
        this.endpointId = builder.endpointId;
        this.endpointName = builder.endpointName;
        this.linkType = builder.linkType;
        this.policyDocument = builder.policyDocument;
        this.regionId = builder.regionId;
        this.resetPolicy = builder.resetPolicy;
        this.zoneAffinityEnabled = builder.zoneAffinityEnabled;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateVpcEndpointAttributeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addressIpVersion
     */
    public String getAddressIpVersion() {
        return this.addressIpVersion;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return crossRegionBandwidth
     */
    public Integer getCrossRegionBandwidth() {
        return this.crossRegionBandwidth;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return endpointDescription
     */
    public String getEndpointDescription() {
        return this.endpointDescription;
    }

    /**
     * @return endpointId
     */
    public String getEndpointId() {
        return this.endpointId;
    }

    /**
     * @return endpointName
     */
    public String getEndpointName() {
        return this.endpointName;
    }

    /**
     * @return linkType
     */
    public String getLinkType() {
        return this.linkType;
    }

    /**
     * @return policyDocument
     */
    public String getPolicyDocument() {
        return this.policyDocument;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resetPolicy
     */
    public Boolean getResetPolicy() {
        return this.resetPolicy;
    }

    /**
     * @return zoneAffinityEnabled
     */
    public Boolean getZoneAffinityEnabled() {
        return this.zoneAffinityEnabled;
    }

    public static final class Builder extends Request.Builder<UpdateVpcEndpointAttributeRequest, Builder> {
        private String addressIpVersion; 
        private String clientToken; 
        private Integer crossRegionBandwidth; 
        private Boolean dryRun; 
        private String endpointDescription; 
        private String endpointId; 
        private String endpointName; 
        private String linkType; 
        private String policyDocument; 
        private String regionId; 
        private Boolean resetPolicy; 
        private Boolean zoneAffinityEnabled; 

        private Builder() {
            super();
        } 

        private Builder(UpdateVpcEndpointAttributeRequest request) {
            super(request);
            this.addressIpVersion = request.addressIpVersion;
            this.clientToken = request.clientToken;
            this.crossRegionBandwidth = request.crossRegionBandwidth;
            this.dryRun = request.dryRun;
            this.endpointDescription = request.endpointDescription;
            this.endpointId = request.endpointId;
            this.endpointName = request.endpointName;
            this.linkType = request.linkType;
            this.policyDocument = request.policyDocument;
            this.regionId = request.regionId;
            this.resetPolicy = request.resetPolicy;
            this.zoneAffinityEnabled = request.zoneAffinityEnabled;
        } 

        /**
         * <p>The IP version. Valid values:</p>
         * <ul>
         * <li><strong>IPv4</strong>: IPv4.</li>
         * <li><strong>DualStack</strong>: dual-stack.<blockquote>
         * <p>To use dual-stack endpoints, both the associated endpoint service and the VPC where the endpoint resides must support dual-stack.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>IPv4</p>
         */
        public Builder addressIpVersion(String addressIpVersion) {
            this.putQueryParameter("AddressIpVersion", addressIpVersion);
            this.addressIpVersion = addressIpVersion;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can use the client to generate the value, but you must make sure that it is unique among different requests. The <strong>ClientToken</strong> parameter can contain only ASCII characters.</p>
         * 
         * <strong>example:</strong>
         * <p>0ED8D006-F706-4D23-88ED-E11ED28DCAC0</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The cross-region bandwidth. This parameter is required only when the endpoint and the endpoint service are in different regions. Unit: Mbit/s. Valid values:</p>
         * <ul>
         * <li><strong>Minimum value</strong>: 100.</li>
         * <li><strong>Maximum value</strong>: limited by the quota of the current account. For more information, see <a href="https://www.alibabacloud.com/help/en/privatelink/quotas-and-limits">Quotas and limits</a>.<blockquote>
         * <p>To specify this parameter, make sure that you are operating on a cross-region endpoint.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder crossRegionBandwidth(Integer crossRegionBandwidth) {
            this.putQueryParameter("CrossRegionBandwidth", crossRegionBandwidth);
            this.crossRegionBandwidth = crossRegionBandwidth;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: performs a dry run and does not update the properties of the endpoint. The system checks whether the required parameters are specified, the request format is valid, and the service limits are met. If the request fails the dry run, an error message is returned. If the request passes the dry run, the <code>DryRunOperation</code> error code is returned.</li>
         * <li><strong>false</strong> (default): sends a normal request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The description of the endpoint.</p>
         * <p>The description must be 2 to 256 characters in length and cannot start with <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>This is my Endpoint.</p>
         */
        public Builder endpointDescription(String endpointDescription) {
            this.putQueryParameter("EndpointDescription", endpointDescription);
            this.endpointDescription = endpointDescription;
            return this;
        }

        /**
         * <p>The ID of the endpoint that you want to update.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-hp33b2e43fays7s8****</p>
         */
        public Builder endpointId(String endpointId) {
            this.putQueryParameter("EndpointId", endpointId);
            this.endpointId = endpointId;
            return this;
        }

        /**
         * <p>The name of the endpoint. The name must be 2 to 128 characters in length, start with a letter or a Chinese character, and can contain digits, hyphens (-), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder endpointName(String endpointName) {
            this.putQueryParameter("EndpointName", endpointName);
            this.endpointName = endpointName;
            return this;
        }

        /**
         * <p>The link type for the cross-region bandwidth of the endpoint. This parameter takes effect only for cross-region endpoints. If this parameter is not specified, the default value is Gold. Valid values:</p>
         * <ul>
         * <li>Platinum: Platinum.</li>
         * <li>Gold: Gold.</li>
         * </ul>
         * <p>If you need other link types, contact your account manager.</p>
         * 
         * <strong>example:</strong>
         * <p>Gold</p>
         */
        public Builder linkType(String linkType) {
            this.putQueryParameter("LinkType", linkType);
            this.linkType = linkType;
            return this;
        }

        /**
         * <p>The Resource Access Management (RAM) access policy. For more information about access policy definitions, see <a href="https://help.aliyun.com/document_detail/93738.html">Basic elements of access policies</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;Version&quot;: &quot;1&quot;,
         *   &quot;Statement&quot;: [
         *     {
         *       &quot;Effect&quot;: &quot;Allow&quot;,
         *       &quot;Action&quot;: [
         *         &quot;oss:List*&quot;,
         *         &quot;oss:PutObject&quot;,
         *         &quot;oss:GetObject&quot;
         *       ],
         *       &quot;Resource&quot;: [
         *         &quot;acs:oss:oss-<em>:</em>:pvl-policy-test/policy-test.txt&quot;
         *       ],
         *       &quot;Principal&quot;: {
         *         &quot;RAM&quot;: [
         *           &quot;acs:ram::14199xxxxxx:*&quot;
         *         ]
         *       }
         *     }
         *   ]
         * }</p>
         */
        public Builder policyDocument(String policyDocument) {
            this.putQueryParameter("PolicyDocument", policyDocument);
            this.policyDocument = policyDocument;
            return this;
        }

        /**
         * <p>The region ID of the endpoint that you want to update. You can call the <a href="https://help.aliyun.com/document_detail/120468.html">DescribeRegions</a> operation to query region IDs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eu-west-1</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Resets the policy to the default policy.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder resetPolicy(Boolean resetPolicy) {
            this.putQueryParameter("ResetPolicy", resetPolicy);
            this.resetPolicy = resetPolicy;
            return this;
        }

        /**
         * <p>Specifies whether to support nearest access resolution for the endpoint domain name of the connected service. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: yes.</li>
         * <li><strong>false</strong>: no.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder zoneAffinityEnabled(Boolean zoneAffinityEnabled) {
            this.putQueryParameter("ZoneAffinityEnabled", zoneAffinityEnabled);
            this.zoneAffinityEnabled = zoneAffinityEnabled;
            return this;
        }

        @Override
        public UpdateVpcEndpointAttributeRequest build() {
            return new UpdateVpcEndpointAttributeRequest(this);
        } 

    } 

}
