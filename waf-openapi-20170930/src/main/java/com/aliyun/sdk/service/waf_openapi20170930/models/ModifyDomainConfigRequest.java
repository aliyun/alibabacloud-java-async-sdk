// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930.models;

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
 * {@link ModifyDomainConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyDomainConfigRequest</p>
 */
public class ModifyDomainConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Caller")
    @com.aliyun.core.annotation.Validation(required = true)
    private String caller;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpPort")
    private String httpPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpToUserIp")
    private Integer httpToUserIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpsPort")
    private String httpsPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HttpsRedirect")
    private Integer httpsRedirect;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsAccessProduct")
    private Integer isAccessProduct;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsNonStandardPort")
    private Integer isNonStandardPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoadBalancing")
    private Integer loadBalancing;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Protocols")
    @com.aliyun.core.annotation.Validation(required = true)
    private String protocols;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RsType")
    private Integer rsType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIps")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceIps;

    private ModifyDomainConfigRequest(Builder builder) {
        super(builder);
        this.caller = builder.caller;
        this.domain = builder.domain;
        this.httpPort = builder.httpPort;
        this.httpToUserIp = builder.httpToUserIp;
        this.httpsPort = builder.httpsPort;
        this.httpsRedirect = builder.httpsRedirect;
        this.instanceId = builder.instanceId;
        this.isAccessProduct = builder.isAccessProduct;
        this.isNonStandardPort = builder.isNonStandardPort;
        this.loadBalancing = builder.loadBalancing;
        this.protocols = builder.protocols;
        this.region = builder.region;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.rsType = builder.rsType;
        this.sourceIps = builder.sourceIps;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDomainConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return caller
     */
    public String getCaller() {
        return this.caller;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return httpPort
     */
    public String getHttpPort() {
        return this.httpPort;
    }

    /**
     * @return httpToUserIp
     */
    public Integer getHttpToUserIp() {
        return this.httpToUserIp;
    }

    /**
     * @return httpsPort
     */
    public String getHttpsPort() {
        return this.httpsPort;
    }

    /**
     * @return httpsRedirect
     */
    public Integer getHttpsRedirect() {
        return this.httpsRedirect;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return isAccessProduct
     */
    public Integer getIsAccessProduct() {
        return this.isAccessProduct;
    }

    /**
     * @return isNonStandardPort
     */
    public Integer getIsNonStandardPort() {
        return this.isNonStandardPort;
    }

    /**
     * @return loadBalancing
     */
    public Integer getLoadBalancing() {
        return this.loadBalancing;
    }

    /**
     * @return protocols
     */
    public String getProtocols() {
        return this.protocols;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return rsType
     */
    public Integer getRsType() {
        return this.rsType;
    }

    /**
     * @return sourceIps
     */
    public String getSourceIps() {
        return this.sourceIps;
    }

    public static final class Builder extends Request.Builder<ModifyDomainConfigRequest, Builder> {
        private String caller; 
        private String domain; 
        private String httpPort; 
        private Integer httpToUserIp; 
        private String httpsPort; 
        private Integer httpsRedirect; 
        private String instanceId; 
        private Integer isAccessProduct; 
        private Integer isNonStandardPort; 
        private Integer loadBalancing; 
        private String protocols; 
        private String region; 
        private Long resourceOwnerId; 
        private Integer rsType; 
        private String sourceIps; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDomainConfigRequest request) {
            super(request);
            this.caller = request.caller;
            this.domain = request.domain;
            this.httpPort = request.httpPort;
            this.httpToUserIp = request.httpToUserIp;
            this.httpsPort = request.httpsPort;
            this.httpsRedirect = request.httpsRedirect;
            this.instanceId = request.instanceId;
            this.isAccessProduct = request.isAccessProduct;
            this.isNonStandardPort = request.isNonStandardPort;
            this.loadBalancing = request.loadBalancing;
            this.protocols = request.protocols;
            this.region = request.region;
            this.resourceOwnerId = request.resourceOwnerId;
            this.rsType = request.rsType;
            this.sourceIps = request.sourceIps;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder caller(String caller) {
            this.putQueryParameter("Caller", caller);
            this.caller = caller;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * HttpPort.
         */
        public Builder httpPort(String httpPort) {
            this.putQueryParameter("HttpPort", httpPort);
            this.httpPort = httpPort;
            return this;
        }

        /**
         * HttpToUserIp.
         */
        public Builder httpToUserIp(Integer httpToUserIp) {
            this.putQueryParameter("HttpToUserIp", httpToUserIp);
            this.httpToUserIp = httpToUserIp;
            return this;
        }

        /**
         * HttpsPort.
         */
        public Builder httpsPort(String httpsPort) {
            this.putQueryParameter("HttpsPort", httpsPort);
            this.httpsPort = httpsPort;
            return this;
        }

        /**
         * HttpsRedirect.
         */
        public Builder httpsRedirect(Integer httpsRedirect) {
            this.putQueryParameter("HttpsRedirect", httpsRedirect);
            this.httpsRedirect = httpsRedirect;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * IsAccessProduct.
         */
        public Builder isAccessProduct(Integer isAccessProduct) {
            this.putQueryParameter("IsAccessProduct", isAccessProduct);
            this.isAccessProduct = isAccessProduct;
            return this;
        }

        /**
         * IsNonStandardPort.
         */
        public Builder isNonStandardPort(Integer isNonStandardPort) {
            this.putQueryParameter("IsNonStandardPort", isNonStandardPort);
            this.isNonStandardPort = isNonStandardPort;
            return this;
        }

        /**
         * LoadBalancing.
         */
        public Builder loadBalancing(Integer loadBalancing) {
            this.putQueryParameter("LoadBalancing", loadBalancing);
            this.loadBalancing = loadBalancing;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder protocols(String protocols) {
            this.putQueryParameter("Protocols", protocols);
            this.protocols = protocols;
            return this;
        }

        /**
         * Region.
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * RsType.
         */
        public Builder rsType(Integer rsType) {
            this.putQueryParameter("RsType", rsType);
            this.rsType = rsType;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder sourceIps(String sourceIps) {
            this.putQueryParameter("SourceIps", sourceIps);
            this.sourceIps = sourceIps;
            return this;
        }

        @Override
        public ModifyDomainConfigRequest build() {
            return new ModifyDomainConfigRequest(this);
        } 

    } 

}
