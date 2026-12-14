// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link DeleteCustomProxyServerRequest} extends {@link RequestModel}
 *
 * <p>DeleteCustomProxyServerRequest</p>
 */
public class DeleteCustomProxyServerRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteRegion")
    private String officeSiteRegion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProxyId")
    private String proxyId;

    private DeleteCustomProxyServerRequest(Builder builder) {
        super(builder);
        this.officeSiteId = builder.officeSiteId;
        this.officeSiteRegion = builder.officeSiteRegion;
        this.proxyId = builder.proxyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteCustomProxyServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return officeSiteId
     */
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    /**
     * @return officeSiteRegion
     */
    public String getOfficeSiteRegion() {
        return this.officeSiteRegion;
    }

    /**
     * @return proxyId
     */
    public String getProxyId() {
        return this.proxyId;
    }

    public static final class Builder extends Request.Builder<DeleteCustomProxyServerRequest, Builder> {
        private String officeSiteId; 
        private String officeSiteRegion; 
        private String proxyId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteCustomProxyServerRequest request) {
            super(request);
            this.officeSiteId = request.officeSiteId;
            this.officeSiteRegion = request.officeSiteRegion;
            this.proxyId = request.proxyId;
        } 

        /**
         * <p>The ID of the office network where the custom proxy is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-363353****</p>
         */
        public Builder officeSiteId(String officeSiteId) {
            this.putBodyParameter("OfficeSiteId", officeSiteId);
            this.officeSiteId = officeSiteId;
            return this;
        }

        /**
         * <p>The region ID of the office network where the custom proxy is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder officeSiteRegion(String officeSiteRegion) {
            this.putBodyParameter("OfficeSiteRegion", officeSiteRegion);
            this.officeSiteRegion = officeSiteRegion;
            return this;
        }

        /**
         * <p>The ID of the proxy.</p>
         * 
         * <strong>example:</strong>
         * <p>pxy-0jl0****************</p>
         */
        public Builder proxyId(String proxyId) {
            this.putBodyParameter("ProxyId", proxyId);
            this.proxyId = proxyId;
            return this;
        }

        @Override
        public DeleteCustomProxyServerRequest build() {
            return new DeleteCustomProxyServerRequest(this);
        } 

    } 

}
