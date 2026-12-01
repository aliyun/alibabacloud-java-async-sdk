// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link RegisterServersRequest} extends {@link RequestModel}
 *
 * <p>RegisterServersRequest</p>
 */
public class RegisterServersRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentPort")
    private Integer agentPort;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServerInstancesInfo")
    private String serverInstancesInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    private RegisterServersRequest(Builder builder) {
        super(builder);
        this.agentPort = builder.agentPort;
        this.serverInstancesInfo = builder.serverInstancesInfo;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RegisterServersRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentPort
     */
    public Integer getAgentPort() {
        return this.agentPort;
    }

    /**
     * @return serverInstancesInfo
     */
    public String getServerInstancesInfo() {
        return this.serverInstancesInfo;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<RegisterServersRequest, Builder> {
        private Integer agentPort; 
        private String serverInstancesInfo; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(RegisterServersRequest request) {
            super(request);
            this.agentPort = request.agentPort;
            this.serverInstancesInfo = request.serverInstancesInfo;
            this.sitePairId = request.sitePairId;
        } 

        /**
         * <p>Agent service port. Default is 9080.</p>
         * 
         * <strong>example:</strong>
         * <p>9080</p>
         */
        public Builder agentPort(Integer agentPort) {
            this.putQueryParameter("AgentPort", agentPort);
            this.agentPort = agentPort;
            return this;
        }

        /**
         * <p>Server registration information</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;[{&quot;instanceId&quot;:&quot;i-uf60ngpe9sseu5gsgu45&quot;,&quot;privateIpAddress&quot;:&quot;192.168.1.198&quot;,&quot;osType&quot;:&quot;linux&quot;,&quot;osName&quot;:&quot;CentOS  7.8 64位&quot;,&quot;cpu&quot;:2,&quot;memory&quot;:4294967296,&quot;hostName&quot;:&quot;hdr-test&quot;}]&quot;</p>
         */
        public Builder serverInstancesInfo(String serverInstancesInfo) {
            this.putQueryParameter("ServerInstancesInfo", serverInstancesInfo);
            this.serverInstancesInfo = serverInstancesInfo;
            return this;
        }

        /**
         * <p>Site pair ID</p>
         * 
         * <strong>example:</strong>
         * <p>s-000cm9ax8sgzwujrzdwt</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putQueryParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        @Override
        public RegisterServersRequest build() {
            return new RegisterServersRequest(this);
        } 

    } 

}
