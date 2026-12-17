// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pvtz20180101.models;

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
 * {@link AddZoneRequest} extends {@link RequestModel}
 *
 * <p>AddZoneRequest</p>
 */
public class AddZoneRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DnsGroup")
    private String dnsGroup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProxyPattern")
    private String proxyPattern;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneName")
    private String zoneName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneTag")
    private String zoneTag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneType")
    private String zoneType;

    private AddZoneRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.dnsGroup = builder.dnsGroup;
        this.lang = builder.lang;
        this.proxyPattern = builder.proxyPattern;
        this.resourceGroupId = builder.resourceGroupId;
        this.zoneName = builder.zoneName;
        this.zoneTag = builder.zoneTag;
        this.zoneType = builder.zoneType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddZoneRequest create() {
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
     * @return dnsGroup
     */
    public String getDnsGroup() {
        return this.dnsGroup;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return proxyPattern
     */
    public String getProxyPattern() {
        return this.proxyPattern;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return zoneName
     */
    public String getZoneName() {
        return this.zoneName;
    }

    /**
     * @return zoneTag
     */
    public String getZoneTag() {
        return this.zoneTag;
    }

    /**
     * @return zoneType
     */
    public String getZoneType() {
        return this.zoneType;
    }

    public static final class Builder extends Request.Builder<AddZoneRequest, Builder> {
        private String clientToken; 
        private String dnsGroup; 
        private String lang; 
        private String proxyPattern; 
        private String resourceGroupId; 
        private String zoneName; 
        private String zoneTag; 
        private String zoneType; 

        private Builder() {
            super();
        } 

        private Builder(AddZoneRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.dnsGroup = request.dnsGroup;
            this.lang = request.lang;
            this.proxyPattern = request.proxyPattern;
            this.resourceGroupId = request.resourceGroupId;
            this.zoneName = request.zoneName;
            this.zoneTag = request.zoneTag;
            this.zoneType = request.zoneType;
        } 

        /**
         * <p>The client token that ensures the idempotence of the request. Generate a token on your client to ensure that the token is unique across different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>21079fa016944979537637959d09bc</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The location zone of the built-in authoritative zone. Valid values:</p>
         * <ul>
         * <li><strong>NORMAL_ZONE</strong>: Normal zone. DNS query responses are cached. The system queries the built-in authoritative normal zone only when a cache miss occurs. DNS record changes take effect based on the time-to-live (TTL). Custom line resolution and weighted resolution are not supported.</li>
         * <li><strong>FAST_ZONE</strong>: Fast zone. Recommended. The system directly responds to DNS queries with the lowest resolution latency. Record changes take effect in real time. Custom line resolution and weighted resolution are supported.</li>
         * </ul>
         * <p>Default value: <strong>NORMAL_ZONE</strong>.</p>
         * <blockquote>
         * <p>The built-in authoritative accelerated zone is located before the cache module, and resolution results are not cached. Enable <a href="https://help.aliyun.com/document_detail/2592999.html">NSCD for ECS</a> to reduce the increase in DNS queries caused by the lack of local cache, thereby avoiding excessive additional costs.                         </p>
         * </blockquote>
         * <blockquote>
         * <p>&lt;props=&quot;china&quot;&gt;Starting April 30, 2025 (UTC+8), when users who newly activate Alibaba Cloud DNS PrivateZone add a zone, the zone is set to an accelerated zone by default.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>FAST_ZONE</p>
         */
        public Builder dnsGroup(String dnsGroup) {
            this.putQueryParameter("DnsGroup", dnsGroup);
            this.dnsGroup = dnsGroup;
            return this;
        }

        /**
         * <p>The language of the response. Valid values:</p>
         * <ul>
         * <li><p><strong>zh</strong>: Chinese.</p>
         * </li>
         * <li><p><strong>en</strong>: English.</p>
         * </li>
         * </ul>
         * <p>Default value: <strong>en</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>Specifies whether to enable the recursive proxy for subdomains. Valid values:</p>
         * <ul>
         * <li><strong>ZONE</strong>: Disabled. When a DNS query is made for a non-existent subdomain under this domain name, NXDOMAIN is directly returned to indicate that the subdomain does not exist.</li>
         * <li><strong>RECORD</strong>: Enabled. When a DNS query is made for a non-existent subdomain under this domain name, the system sequentially queries the forwarding and recursive resolution modules, and responds to the DNS query with the final resolution result.</li>
         * </ul>
         * <p>Default value: <strong>ZONE</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>ZONE</p>
         */
        public Builder proxyPattern(String proxyPattern) {
            this.putQueryParameter("ProxyPattern", proxyPattern);
            this.proxyPattern = proxyPattern;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmykd63gt****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The name of the zone to add.</p>
         * 
         * <strong>example:</strong>
         * <p>example.com</p>
         */
        public Builder zoneName(String zoneName) {
            this.putQueryParameter("ZoneName", zoneName);
            this.zoneName = zoneName;
            return this;
        }

        /**
         * <p>This parameter is not available to users. Do not specify a value for this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>BLINK</p>
         */
        public Builder zoneTag(String zoneTag) {
            this.putQueryParameter("ZoneTag", zoneTag);
            this.zoneTag = zoneTag;
            return this;
        }

        /**
         * <p>This parameter is not available to users. Do not specify a value for this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>CLOUD_PRODUCT_ZONE</p>
         */
        public Builder zoneType(String zoneType) {
            this.putQueryParameter("ZoneType", zoneType);
            this.zoneType = zoneType;
            return this;
        }

        @Override
        public AddZoneRequest build() {
            return new AddZoneRequest(this);
        } 

    } 

}
