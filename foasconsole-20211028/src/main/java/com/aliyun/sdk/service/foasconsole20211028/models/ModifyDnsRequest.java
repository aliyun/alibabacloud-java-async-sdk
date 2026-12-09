// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.foasconsole20211028.models;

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
 * {@link ModifyDnsRequest} extends {@link RequestModel}
 *
 * <p>ModifyDnsRequest</p>
 */
public class ModifyDnsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    private String clusterId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HostAliases")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<HostAliases> hostAliases;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    private ModifyDnsRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.hostAliases = builder.hostAliases;
        this.instanceId = builder.instanceId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDnsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return hostAliases
     */
    public java.util.List<HostAliases> getHostAliases() {
        return this.hostAliases;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<ModifyDnsRequest, Builder> {
        private String clusterId; 
        private java.util.List<HostAliases> hostAliases; 
        private String instanceId; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDnsRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.hostAliases = request.hostAliases;
            this.instanceId = request.instanceId;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a6f35c0ff7****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putBodyParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The list of mappings between hostnames and IP addresses.</p>
         * <p>This parameter is required.</p>
         */
        public Builder hostAliases(java.util.List<HostAliases> hostAliases) {
            String hostAliasesShrink = shrink(hostAliases, "HostAliases", "json");
            this.putBodyParameter("HostAliases", hostAliasesShrink);
            this.hostAliases = hostAliases;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>f-cn-wwo36qj****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putBodyParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The region ID of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public ModifyDnsRequest build() {
            return new ModifyDnsRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyDnsRequest} extends {@link TeaModel}
     *
     * <p>ModifyDnsRequest</p>
     */
    public static class HostAliases extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HostNames")
        private java.util.List<String> hostNames;

        @com.aliyun.core.annotation.NameInMap("Ip")
        private String ip;

        private HostAliases(Builder builder) {
            this.hostNames = builder.hostNames;
            this.ip = builder.ip;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HostAliases create() {
            return builder().build();
        }

        /**
         * @return hostNames
         */
        public java.util.List<String> getHostNames() {
            return this.hostNames;
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        public static final class Builder {
            private java.util.List<String> hostNames; 
            private String ip; 

            private Builder() {
            } 

            private Builder(HostAliases model) {
                this.hostNames = model.hostNames;
                this.ip = model.ip;
            } 

            /**
             * <p>The list of hostnames mapped to the IP address.</p>
             */
            public Builder hostNames(java.util.List<String> hostNames) {
                this.hostNames = hostNames;
                return this;
            }

            /**
             * <p>The IP address corresponding to the hostname.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.20</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            public HostAliases build() {
                return new HostAliases(this);
            } 

        } 

    }
}
