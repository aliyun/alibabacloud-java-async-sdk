// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20211001.models;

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
 * {@link ModifyResourceLogStatusRequest} extends {@link RequestModel}
 *
 * <p>ModifyResourceLogStatusRequest</p>
 */
public class ModifyResourceLogStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resource")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceManagerResourceGroupId")
    private String resourceManagerResourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TraceConfig")
    private TraceConfig traceConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TraceStatus")
    private Boolean traceStatus;

    private ModifyResourceLogStatusRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.instanceId = builder.instanceId;
        this.regionId = builder.regionId;
        this.resource = builder.resource;
        this.resourceManagerResourceGroupId = builder.resourceManagerResourceGroupId;
        this.status = builder.status;
        this.traceConfig = builder.traceConfig;
        this.traceStatus = builder.traceStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyResourceLogStatusRequest create() {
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
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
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

    /**
     * @return resource
     */
    public String getResource() {
        return this.resource;
    }

    /**
     * @return resourceManagerResourceGroupId
     */
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    /**
     * @return status
     */
    public Boolean getStatus() {
        return this.status;
    }

    /**
     * @return traceConfig
     */
    public TraceConfig getTraceConfig() {
        return this.traceConfig;
    }

    /**
     * @return traceStatus
     */
    public Boolean getTraceStatus() {
        return this.traceStatus;
    }

    public static final class Builder extends Request.Builder<ModifyResourceLogStatusRequest, Builder> {
        private String clientToken; 
        private Boolean dryRun; 
        private String instanceId; 
        private String regionId; 
        private String resource; 
        private String resourceManagerResourceGroupId; 
        private Boolean status; 
        private TraceConfig traceConfig; 
        private Boolean traceStatus; 

        private Builder() {
            super();
        } 

        private Builder(ModifyResourceLogStatusRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.instanceId = request.instanceId;
            this.regionId = request.regionId;
            this.resource = request.resource;
            this.resourceManagerResourceGroupId = request.resourceManagerResourceGroupId;
            this.status = request.status;
            this.traceConfig = request.traceConfig;
            this.traceStatus = request.traceStatus;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request. If you do not specify this parameter, idempotence is not verified. The value of this parameter is generated by the client and must be unique across different requests. We recommend that you use a UUID. The token must be 1 to 64 characters in length and can contain only letters, digits, and hyphens (-). It is case-sensitive.</p>
         * <ul>
         * <li><p>When you retry a request, use the same <strong>ClientToken</strong> and keep other business request parameters unchanged.</p>
         * </li>
         * <li><p>Within the idempotence validity period, if the original request has been successfully executed, a duplicate request returns the business result of the original request.</p>
         * </li>
         * <li><p>If the original request is being processed, the <strong>IdempotentRequestInProgress</strong> error is returned. Try again later.</p>
         * </li>
         * <li><p>If you use the same <strong>ClientToken</strong> but specify different business request parameters, the <strong>IdempotentParameterMismatch</strong> error is returned.</p>
         * </li>
         * <li><p>The idempotence record of a successful request is valid for <strong>10</strong> minutes. After the validity period expires, a duplicate request may be executed again.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to enable the dry run mode. If you do not specify this parameter, a normal request is initiated. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: A dry run request is initiated to check whether the request meets the execution conditions without performing the specified operation. If the dry run fails, the corresponding error code is returned. If the dry run succeeds, the error code Log.Control.DryRunOperation is returned.</li>
         * <li><strong>false</strong>: A normal request is initiated. If the check succeeds, the specified operation is performed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>Instance ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query instance ID of the WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf-cn-zz11zcl****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The region where the WAF instance resides. Valid values:</p>
         * <ul>
         * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
         * </li>
         * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The protected object to be modified.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alb-wewbb23dfsetetcic1242-0****</p>
         */
        public Builder resource(String resource) {
            this.putQueryParameter("Resource", resource);
            this.resource = resource;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm***q</p>
         */
        public Builder resourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
            this.putQueryParameter("ResourceManagerResourceGroupId", resourceManagerResourceGroupId);
            this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
            return this;
        }

        /**
         * <p>The enabling status of logging for the protected object. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: Enabled.</p>
         * </li>
         * <li><p><strong>false</strong>: Disabled.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder status(Boolean status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The Tracing Analysis configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Workspace&quot;:&quot;cms-test&quot;,&quot;RatePerMille&quot;:90}</p>
         */
        public Builder traceConfig(TraceConfig traceConfig) {
            String traceConfigShrink = shrink(traceConfig, "TraceConfig", "json");
            this.putQueryParameter("TraceConfig", traceConfigShrink);
            this.traceConfig = traceConfig;
            return this;
        }

        /**
         * <p>The Tracing Analysis status. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: Start.</p>
         * </li>
         * <li><p><strong>false</strong>: Shutdown.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <p>To start Tracing Analysis, you must enable logging for the protected object by setting <strong>Status</strong> to true.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder traceStatus(Boolean traceStatus) {
            this.putQueryParameter("TraceStatus", traceStatus);
            this.traceStatus = traceStatus;
            return this;
        }

        @Override
        public ModifyResourceLogStatusRequest build() {
            return new ModifyResourceLogStatusRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyResourceLogStatusRequest} extends {@link TeaModel}
     *
     * <p>ModifyResourceLogStatusRequest</p>
     */
    public static class TraceConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RatePerMille")
        @com.aliyun.core.annotation.Validation(maximum = 1000, minimum = 1)
        private Integer ratePerMille;

        @com.aliyun.core.annotation.NameInMap("Workspace")
        private String workspace;

        private TraceConfig(Builder builder) {
            this.ratePerMille = builder.ratePerMille;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TraceConfig create() {
            return builder().build();
        }

        /**
         * @return ratePerMille
         */
        public Integer getRatePerMille() {
            return this.ratePerMille;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private Integer ratePerMille; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(TraceConfig model) {
                this.ratePerMille = model.ratePerMille;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The Tracing Analysis sampling rate in permille.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder ratePerMille(Integer ratePerMille) {
                this.ratePerMille = ratePerMille;
                return this;
            }

            /**
             * <p>The CloudMonitor 2.0 workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>cms-test</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public TraceConfig build() {
                return new TraceConfig(this);
            } 

        } 

    }
}
