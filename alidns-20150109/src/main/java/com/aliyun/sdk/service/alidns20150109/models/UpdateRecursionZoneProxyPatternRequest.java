// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link UpdateRecursionZoneProxyPatternRequest} extends {@link RequestModel}
 *
 * <p>UpdateRecursionZoneProxyPatternRequest</p>
 */
public class UpdateRecursionZoneProxyPatternRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProxyPattern")
    private String proxyPattern;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    private String zoneId;

    private UpdateRecursionZoneProxyPatternRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.proxyPattern = builder.proxyPattern;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateRecursionZoneProxyPatternRequest create() {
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
     * @return proxyPattern
     */
    public String getProxyPattern() {
        return this.proxyPattern;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<UpdateRecursionZoneProxyPatternRequest, Builder> {
        private String clientToken; 
        private String proxyPattern; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateRecursionZoneProxyPatternRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.proxyPattern = request.proxyPattern;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can generate the value on the client side. Ensure that the value is unique across different requests and does not exceed 64 ASCII characters in length.</p>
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
         * <p>Specifies whether to enable the recursive proxy for subdomains. Valid values:</p>
         * <ul>
         * <li>zone: Disabled. When a query is made for a non-existent subdomain under the domain name, NXDOMAIN is directly returned to indicate that the subdomain does not exist.</li>
         * <li>record: Enabled. When a query is made for a non-existent subdomain under the domain name, the system sequentially queries the forwarding and recursive modules, and responds to the resolution request with the final resolution result.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>record</p>
         */
        public Builder proxyPattern(String proxyPattern) {
            this.putQueryParameter("ProxyPattern", proxyPattern);
            this.proxyPattern = proxyPattern;
            return this;
        }

        /**
         * <p>The ID of the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>173671468000011</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public UpdateRecursionZoneProxyPatternRequest build() {
            return new UpdateRecursionZoneProxyPatternRequest(this);
        } 

    } 

}
