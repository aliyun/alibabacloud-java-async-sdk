// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link ListPoliciesRequest} extends {@link RequestModel}
 *
 * <p>ListPoliciesRequest</p>
 */
public class ListPoliciesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("attachResourceId")
    private String attachResourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("attachResourceType")
    private String attachResourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("environmentId")
    @Deprecated
    private String environmentId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("gatewayId")
    private String gatewayId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("withAttachments")
    private Boolean withAttachments;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("withSystemPolicy")
    private Boolean withSystemPolicy;

    private ListPoliciesRequest(Builder builder) {
        super(builder);
        this.attachResourceId = builder.attachResourceId;
        this.attachResourceType = builder.attachResourceType;
        this.environmentId = builder.environmentId;
        this.gatewayId = builder.gatewayId;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.withAttachments = builder.withAttachments;
        this.withSystemPolicy = builder.withSystemPolicy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPoliciesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attachResourceId
     */
    public String getAttachResourceId() {
        return this.attachResourceId;
    }

    /**
     * @return attachResourceType
     */
    public String getAttachResourceType() {
        return this.attachResourceType;
    }

    /**
     * @return environmentId
     */
    public String getEnvironmentId() {
        return this.environmentId;
    }

    /**
     * @return gatewayId
     */
    public String getGatewayId() {
        return this.gatewayId;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return withAttachments
     */
    public Boolean getWithAttachments() {
        return this.withAttachments;
    }

    /**
     * @return withSystemPolicy
     */
    public Boolean getWithSystemPolicy() {
        return this.withSystemPolicy;
    }

    public static final class Builder extends Request.Builder<ListPoliciesRequest, Builder> {
        private String attachResourceId; 
        private String attachResourceType; 
        private String environmentId; 
        private String gatewayId; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Boolean withAttachments; 
        private Boolean withSystemPolicy; 

        private Builder() {
            super();
        } 

        private Builder(ListPoliciesRequest request) {
            super(request);
            this.attachResourceId = request.attachResourceId;
            this.attachResourceType = request.attachResourceType;
            this.environmentId = request.environmentId;
            this.gatewayId = request.gatewayId;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.withAttachments = request.withAttachments;
            this.withSystemPolicy = request.withSystemPolicy;
        } 

        /**
         * <p>The ID of the mount point. This parameter filters policies by the mounted resource.</p>
         * 
         * <strong>example:</strong>
         * <p>api-cq7l5s5lhtgi6qasrdc0</p>
         */
        public Builder attachResourceId(String attachResourceId) {
            this.putQueryParameter("attachResourceId", attachResourceId);
            this.attachResourceId = attachResourceId;
            return this;
        }

        /**
         * <p>The type of the mount point supported by the policy. Valid values:</p>
         * <ul>
         * <li>HttpApi: HttpApi.</li>
         * <li>Operation: The operation of the HTTP API.</li>
         * <li>GatewayRoute: Gateway route.</li>
         * <li>GatewayService: Gateway service.</li>
         * <li>GatewayServicePort: Gateway service port.</li>
         * <li>Domain: Gateway domain name.</li>
         * <li>Gateway: Gateway.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HttpApi</p>
         */
        public Builder attachResourceType(String attachResourceType) {
            this.putQueryParameter("attachResourceType", attachResourceType);
            this.attachResourceType = attachResourceType;
            return this;
        }

        /**
         * <p>The ID of the environment. This parameter filters policies by environment.</p>
         * 
         * <strong>example:</strong>
         * <p>env-cq7l5s5lhtgi6qasrdc0</p>
         */
        public Builder environmentId(String environmentId) {
            this.putQueryParameter("environmentId", environmentId);
            this.environmentId = environmentId;
            return this;
        }

        /**
         * <p>The ID of the gateway. This parameter filters policies by gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-cq2fm65lhtgm9nrrl7ag</p>
         */
        public Builder gatewayId(String gatewayId) {
            this.putQueryParameter("gatewayId", gatewayId);
            this.gatewayId = gatewayId;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Specifies whether to return mount information.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder withAttachments(Boolean withAttachments) {
            this.putQueryParameter("withAttachments", withAttachments);
            this.withAttachments = withAttachments;
            return this;
        }

        /**
         * <p>Specifies whether the policy is a system policy.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder withSystemPolicy(Boolean withSystemPolicy) {
            this.putQueryParameter("withSystemPolicy", withSystemPolicy);
            this.withSystemPolicy = withSystemPolicy;
            return this;
        }

        @Override
        public ListPoliciesRequest build() {
            return new ListPoliciesRequest(this);
        } 

    } 

}
