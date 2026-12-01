// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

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
 * {@link ListNodeTypesRequest} extends {@link RequestModel}
 *
 * <p>ListNodeTypesRequest</p>
 */
public class ListNodeTypesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcceleratorType")
    private String acceleratorType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GPUType")
    private String GPUType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NodeTypes")
    private String nodeTypes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QuotaId")
    private String quotaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupIds")
    private String resourceGroupIds;

    private ListNodeTypesRequest(Builder builder) {
        super(builder);
        this.acceleratorType = builder.acceleratorType;
        this.GPUType = builder.GPUType;
        this.nodeTypes = builder.nodeTypes;
        this.quotaId = builder.quotaId;
        this.resourceGroupIds = builder.resourceGroupIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNodeTypesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acceleratorType
     */
    public String getAcceleratorType() {
        return this.acceleratorType;
    }

    /**
     * @return GPUType
     */
    public String getGPUType() {
        return this.GPUType;
    }

    /**
     * @return nodeTypes
     */
    public String getNodeTypes() {
        return this.nodeTypes;
    }

    /**
     * @return quotaId
     */
    public String getQuotaId() {
        return this.quotaId;
    }

    /**
     * @return resourceGroupIds
     */
    public String getResourceGroupIds() {
        return this.resourceGroupIds;
    }

    public static final class Builder extends Request.Builder<ListNodeTypesRequest, Builder> {
        private String acceleratorType; 
        private String GPUType; 
        private String nodeTypes; 
        private String quotaId; 
        private String resourceGroupIds; 

        private Builder() {
            super();
        } 

        private Builder(ListNodeTypesRequest request) {
            super(request);
            this.acceleratorType = request.acceleratorType;
            this.GPUType = request.GPUType;
            this.nodeTypes = request.nodeTypes;
            this.quotaId = request.quotaId;
            this.resourceGroupIds = request.resourceGroupIds;
        } 

        /**
         * <p>The accelerator type, such as CPU or GPU.</p>
         * 
         * <strong>example:</strong>
         * <p>GPU</p>
         */
        public Builder acceleratorType(String acceleratorType) {
            this.putQueryParameter("AcceleratorType", acceleratorType);
            this.acceleratorType = acceleratorType;
            return this;
        }

        /**
         * <p>The GPU type. Fuzzy match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>A10</p>
         */
        public Builder GPUType(String GPUType) {
            this.putQueryParameter("GPUType", GPUType);
            this.GPUType = GPUType;
            return this;
        }

        /**
         * <p>The list of resource node specifications, separated by commas. If this parameter is not specified, a list of machines for all resource node specifications is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs.c6.large,ecs.gn7i-c32g1.8xlarge</p>
         */
        public Builder nodeTypes(String nodeTypes) {
            this.putQueryParameter("NodeTypes", nodeTypes);
            this.nodeTypes = nodeTypes;
            return this;
        }

        /**
         * <p>The resource quota ID. You must specify either this parameter or the <code>ResourceGroupIds</code> parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>quota123</p>
         */
        public Builder quotaId(String quotaId) {
            this.putQueryParameter("QuotaId", quotaId);
            this.quotaId = quotaId;
            return this;
        }

        /**
         * <p>The list of resource group IDs, separated by commas. You must specify either this parameter or the <code>QuotaIds</code> parameter. Constraints: The <code>UserId</code> of the specified <code>ResourceGroupId</code> must match the <code>UserId</code> of the request. The types of the specified resource groups must be consistent. The VPCs recorded for the specified resource groups must be consistent.</p>
         * 
         * <strong>example:</strong>
         * <p>rg123,rg456</p>
         */
        public Builder resourceGroupIds(String resourceGroupIds) {
            this.putQueryParameter("ResourceGroupIds", resourceGroupIds);
            this.resourceGroupIds = resourceGroupIds;
            return this;
        }

        @Override
        public ListNodeTypesRequest build() {
            return new ListNodeTypesRequest(this);
        } 

    } 

}
