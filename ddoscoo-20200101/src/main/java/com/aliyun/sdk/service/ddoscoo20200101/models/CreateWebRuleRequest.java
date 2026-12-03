// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ddoscoo20200101.models;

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
 * {@link CreateWebRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateWebRuleRequest</p>
 */
public class CreateWebRuleRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DefenseId")
    private String defenseId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpsExt")
    private String httpsExt;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIds")
    private java.util.List<String> instanceIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RsType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer rsType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Rules")
    @com.aliyun.core.annotation.Validation(required = true)
    private String rules;

    private CreateWebRuleRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.defenseId = builder.defenseId;
        this.domain = builder.domain;
        this.httpsExt = builder.httpsExt;
        this.instanceIds = builder.instanceIds;
        this.resourceGroupId = builder.resourceGroupId;
        this.rsType = builder.rsType;
        this.rules = builder.rules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateWebRuleRequest create() {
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
     * @return defenseId
     */
    public String getDefenseId() {
        return this.defenseId;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return httpsExt
     */
    public String getHttpsExt() {
        return this.httpsExt;
    }

    /**
     * @return instanceIds
     */
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return rsType
     */
    public Integer getRsType() {
        return this.rsType;
    }

    /**
     * @return rules
     */
    public String getRules() {
        return this.rules;
    }

    public static final class Builder extends Request.Builder<CreateWebRuleRequest, Builder> {
        private String regionId; 
        private String defenseId; 
        private String domain; 
        private String httpsExt; 
        private java.util.List<String> instanceIds; 
        private String resourceGroupId; 
        private Integer rsType; 
        private String rules; 

        private Builder() {
            super();
        } 

        private Builder(CreateWebRuleRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.defenseId = request.defenseId;
            this.domain = request.domain;
            this.httpsExt = request.httpsExt;
            this.instanceIds = request.instanceIds;
            this.resourceGroupId = request.resourceGroupId;
            this.rsType = request.rsType;
            this.rules = request.rules;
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
         * <p>The protection ID to be associated. This parameter applies to scenarios where other cloud services, such as Object Storage Service (OSS), are integrated with Anti-DDoS Pro and Anti-DDoS Premium.</p>
         * <blockquote>
         * <p>This parameter is in internal testing. Do not use it for now.</p>
         * </blockquote>
         * <p>Example: If your OSS service is integrated with Anti-DDoS Pro and Anti-DDoS Premium, Anti-DDoS Pro and Anti-DDoS Premium allocates an IP resource pool to the OSS production account. Each IP resource corresponds to a unique protection ID. A protection ID is a CNAME address that is parsed to the corresponding IP Address of Anti-DDoS Proxy instance by default. Protection IDs, which are CNAME addresses, can be parsed to reuse the same IP address for flexible scheduling.</p>
         * <blockquote>
         * <p>You cannot specify both <strong>InstanceIds</strong> and <strong>DefenseId</strong> at the same time.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testid</p>
         */
        public Builder defenseId(String defenseId) {
            this.putQueryParameter("DefenseId", defenseId);
            this.defenseId = defenseId;
            return this;
        }

        /**
         * <p>The domain name of the website that you want to add to Anti-DDoS Pro and Anti-DDoS Premium for protection.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example.aliyundoc.com</p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>The advanced HTTPS settings. These settings take effect only when the website protocol type supports HTTPS, which means <strong>ProxyType</strong> includes <strong>https</strong>. The value is a string that represents a JSON struct. The JSON struct contains the following fields:</p>
         * <ul>
         * <li><p><strong>Http2https</strong>: Integer | Optional | Specifies whether to enable the forcible redirect feature for HTTPS. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled). Default value: <strong>0</strong>.</p>
         * <p>  This setting applies when your website supports both HTTP and HTTPS. After you enable this setting, all HTTP requests are forcibly redirected to HTTPS requests, and the default redirect port is 443.</p>
         * </li>
         * <li><p><strong>Https2http</strong>: Integer | Optional | Specifies whether to enable the HTTP back-to-origin feature. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled). Default value: <strong>0</strong>.</p>
         * <p>  This setting applies when your website does not support HTTPS back-to-origin. After you enable this setting, all HTTPS requests are forwarded to the origin server over HTTP (WebSocket requests are forwarded over WebSocket), and the default back-to-origin port is 80.</p>
         * </li>
         * <li><p><strong>Http2</strong>: Integer | Optional | Specifies whether to enable HTTP/2. Valid values: <strong>0</strong> (disabled) and <strong>1</strong> (enabled). Default value: <strong>0</strong>.</p>
         * <p>  After you enable this setting, the protocol version is HTTP/2.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Http2&quot;:1,&quot;Http2https&quot;:1,&quot;Https2http&quot;:1}</p>
         */
        public Builder httpsExt(String httpsExt) {
            this.putQueryParameter("HttpsExt", httpsExt);
            this.httpsExt = httpsExt;
            return this;
        }

        /**
         * <p>The IDs of the Anti-DDoS Pro or Anti-DDoS Premium instances to be associated.</p>
         */
        public Builder instanceIds(java.util.List<String> instanceIds) {
            this.putQueryParameter("InstanceIds", instanceIds);
            this.instanceIds = instanceIds;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the Anti-DDoS Pro or Anti-DDoS Premium instance belongs in Resource Management. Default value: null, which indicates the default resource group.</p>
         * <p>For more information about resource groups, see <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm2pz25js****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The address type of the origin server. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: the IP address of the origin server.</li>
         * <li><strong>1</strong>: the domain name of the origin server. This value is typically used when other proxy services, such as WAF, are deployed between the origin server and Anti-DDoS Pro or Anti-DDoS Premium. It specifically refers to the redirect address of the proxy service, such as the CNAME address of WAF.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder rsType(Integer rsType) {
            this.putQueryParameter("RsType", rsType);
            this.rsType = rsType;
            return this;
        }

        /**
         * <p>The detailed configuration of the forwarding rule for website services. The value is a string that represents a JSON array. Each element in the JSON array is a JSON struct that contains the following fields:</p>
         * <ul>
         * <li><p><strong>ProxyRules</strong>: JSON array | Required | The information about the origin server, including the port number and server address. Each element in the array is a JSON struct that contains the following fields:</p>
         * <ul>
         * <li><strong>ProxyPort</strong>: Integer | Required | The port number corresponding to the protocol.</li>
         * <li><strong>RealServers</strong>: String array | Required | The server addresses.</li>
         * </ul>
         * </li>
         * <li><p><strong>ProxyType</strong>: String | Required | The protocol type of the website. Valid values: <strong>http</strong>, <strong>https</strong>, <strong>websocket</strong>, and <strong>websockets</strong>.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;ProxyRules&quot;:[{&quot;ProxyPort&quot;:443,&quot;RealServers&quot;:[&quot;192.1.XX.XX&quot;]}],&quot;ProxyType&quot;:&quot;https&quot;}]</p>
         */
        public Builder rules(String rules) {
            this.putQueryParameter("Rules", rules);
            this.rules = rules;
            return this;
        }

        @Override
        public CreateWebRuleRequest build() {
            return new CreateWebRuleRequest(this);
        } 

    } 

}
