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
 * {@link CreateNetworkRulesRequest} extends {@link RequestModel}
 *
 * <p>CreateNetworkRulesRequest</p>
 */
public class CreateNetworkRulesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpMode")
    private String ipMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NetworkRules")
    @com.aliyun.core.annotation.Validation(required = true)
    private String networkRules;

    private CreateNetworkRulesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.ipMode = builder.ipMode;
        this.networkRules = builder.networkRules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateNetworkRulesRequest create() {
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
     * @return ipMode
     */
    public String getIpMode() {
        return this.ipMode;
    }

    /**
     * @return networkRules
     */
    public String getNetworkRules() {
        return this.networkRules;
    }

    public static final class Builder extends Request.Builder<CreateNetworkRulesRequest, Builder> {
        private String regionId; 
        private String ipMode; 
        private String networkRules; 

        private Builder() {
            super();
        } 

        private Builder(CreateNetworkRulesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.ipMode = request.ipMode;
            this.networkRules = request.networkRules;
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
         * <p>The IP forwarding mode. Valid values:</p>
         * <ul>
         * <li><strong>v6tov4</strong>: forwards requests from IPv6 clients to IPv4 origin servers.</li>
         * <li><strong>fnat</strong>: forwards requests to origin servers that use the same IP version as the clients. Specifically, requests from IPv4 clients are forwarded to IPv4 origin servers, and requests from IPv6 clients are forwarded to IPv6 origin servers.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>fnat</p>
         */
        public Builder ipMode(String ipMode) {
            this.putQueryParameter("IpMode", ipMode);
            this.ipMode = ipMode;
            return this;
        }

        /**
         * <p>The details of the port forwarding rules, expressed as a string in JSON format. The structure is as follows:</p>
         * <ul>
         * <li><strong>InstanceId</strong>: String type, required. The Anti-DDoS Pro or Anti-DDoS Premium instance ID.</li>
         * <li><strong>Protocol</strong>: String type, required. The forwarding protocol type. Valid values: <strong>tcp</strong> and <strong>udp</strong>.</li>
         * <li><strong>FrontendPort</strong>: Integer type, required. The redirection port.</li>
         * <li><strong>BackendPort</strong>: Integer type, required. The origin server port.</li>
         * <li><strong>RealServers</strong>: JSON array type, required. The IP addresses of the origin server. A maximum of 20 IP addresses are supported.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;InstanceId&quot;:&quot;ddoscoo-cn-mp91j1ao****&quot;,&quot;Protocol&quot;:&quot;tcp&quot;,&quot;FrontendPort&quot;:8080,&quot;BackendPort&quot;:8080,&quot;RealServers&quot;:[&quot;1.1.1.1&quot;,&quot;2.2.2.2&quot;]}]</p>
         */
        public Builder networkRules(String networkRules) {
            this.putQueryParameter("NetworkRules", networkRules);
            this.networkRules = networkRules;
            return this;
        }

        @Override
        public CreateNetworkRulesRequest build() {
            return new CreateNetworkRulesRequest(this);
        } 

    } 

}
