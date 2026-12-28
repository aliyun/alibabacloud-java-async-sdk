// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link InstallCloudMonitorRequest} extends {@link RequestModel}
 *
 * <p>InstallCloudMonitorRequest</p>
 */
public class InstallCloudMonitorRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentAccessKey")
    private String agentAccessKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentSecretKey")
    private String agentSecretKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ArgusVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String argusVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceIdList")
    private java.util.List<String> instanceIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private java.util.List<String> uuidList;

    private InstallCloudMonitorRequest(Builder builder) {
        super(builder);
        this.agentAccessKey = builder.agentAccessKey;
        this.agentSecretKey = builder.agentSecretKey;
        this.argusVersion = builder.argusVersion;
        this.instanceIdList = builder.instanceIdList;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InstallCloudMonitorRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentAccessKey
     */
    public String getAgentAccessKey() {
        return this.agentAccessKey;
    }

    /**
     * @return agentSecretKey
     */
    public String getAgentSecretKey() {
        return this.agentSecretKey;
    }

    /**
     * @return argusVersion
     */
    public String getArgusVersion() {
        return this.argusVersion;
    }

    /**
     * @return instanceIdList
     */
    public java.util.List<String> getInstanceIdList() {
        return this.instanceIdList;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return uuidList
     */
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<InstallCloudMonitorRequest, Builder> {
        private String agentAccessKey; 
        private String agentSecretKey; 
        private String argusVersion; 
        private java.util.List<String> instanceIdList; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> uuidList; 

        private Builder() {
            super();
        } 

        private Builder(InstallCloudMonitorRequest request) {
            super(request);
            this.agentAccessKey = request.agentAccessKey;
            this.agentSecretKey = request.agentSecretKey;
            this.argusVersion = request.argusVersion;
            this.instanceIdList = request.instanceIdList;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>The AccessKey required to install the CloudMonitor agent. You can call the <a href="https://help.aliyun.com/document_detail/114948.html">DescribeMonitoringAgentAccessKey</a> operation to obtain this parameter.</p>
         * <blockquote>
         * <p>This parameter is required only when you install the CloudMonitor agent on a non-Alibaba Cloud server.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>usY*****R_U</p>
         */
        public Builder agentAccessKey(String agentAccessKey) {
            this.putQueryParameter("AgentAccessKey", agentAccessKey);
            this.agentAccessKey = agentAccessKey;
            return this;
        }

        /**
         * <p>The AccessKey secret required to install the CloudMonitor agent. You can call the <a href="https://help.aliyun.com/document_detail/114948.html">DescribeMonitoringAgentAccessKey</a> operation to obtain this parameter.</p>
         * <blockquote>
         * <p>This parameter is required only when you install the CloudMonitor agent on a non-Alibaba Cloud server.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>UCxF2R1sIO90XlU9****</p>
         */
        public Builder agentSecretKey(String agentSecretKey) {
            this.putQueryParameter("AgentSecretKey", agentSecretKey);
            this.agentSecretKey = agentSecretKey;
            return this;
        }

        /**
         * <p>The version of the CloudMonitor agent to be installed. You can obtain the latest CloudMonitor agent version from <a href="https://help.aliyun.com/document_detail/183431.html">Agent overview</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3.5.6</p>
         */
        public Builder argusVersion(String argusVersion) {
            this.putQueryParameter("ArgusVersion", argusVersion);
            this.argusVersion = argusVersion;
            return this;
        }

        /**
         * <p>The list of instance IDs of the servers on which you want to install the CloudMonitor agent. Separate multiple IDs with commas (,).</p>
         */
        public Builder instanceIdList(java.util.List<String> instanceIdList) {
            this.putQueryParameter("InstanceIdList", instanceIdList);
            this.instanceIdList = instanceIdList;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The list of UUIDs of the servers on which you want to install the CloudMonitor agent. Separate multiple UUIDs with commas (,).</p>
         */
        public Builder uuidList(java.util.List<String> uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public InstallCloudMonitorRequest build() {
            return new InstallCloudMonitorRequest(this);
        } 

    } 

}
