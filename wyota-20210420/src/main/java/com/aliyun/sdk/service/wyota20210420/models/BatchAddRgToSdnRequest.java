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
 * {@link BatchAddRgToSdnRequest} extends {@link RequestModel}
 *
 * <p>BatchAddRgToSdnRequest</p>
 */
public class BatchAddRgToSdnRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteRegion")
    private String officeSiteRegion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResourceGroupIdJsonList")
    private String resourceGroupIdJsonList;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResourceGroupNameJsonList")
    private String resourceGroupNameJsonList;

    private BatchAddRgToSdnRequest(Builder builder) {
        super(builder);
        this.officeSiteId = builder.officeSiteId;
        this.officeSiteRegion = builder.officeSiteRegion;
        this.resourceGroupIdJsonList = builder.resourceGroupIdJsonList;
        this.resourceGroupNameJsonList = builder.resourceGroupNameJsonList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchAddRgToSdnRequest create() {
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
     * @return resourceGroupIdJsonList
     */
    public String getResourceGroupIdJsonList() {
        return this.resourceGroupIdJsonList;
    }

    /**
     * @return resourceGroupNameJsonList
     */
    public String getResourceGroupNameJsonList() {
        return this.resourceGroupNameJsonList;
    }

    public static final class Builder extends Request.Builder<BatchAddRgToSdnRequest, Builder> {
        private String officeSiteId; 
        private String officeSiteRegion; 
        private String resourceGroupIdJsonList; 
        private String resourceGroupNameJsonList; 

        private Builder() {
            super();
        } 

        private Builder(BatchAddRgToSdnRequest request) {
            super(request);
            this.officeSiteId = request.officeSiteId;
            this.officeSiteRegion = request.officeSiteRegion;
            this.resourceGroupIdJsonList = request.resourceGroupIdJsonList;
            this.resourceGroupNameJsonList = request.resourceGroupNameJsonList;
        } 

        /**
         * <p>The workspace ID.</p>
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
         * <p>The region of the workspace.</p>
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
         * <p>The list of resource group IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;rg-cyo0il2pzge1***&quot;]</p>
         */
        public Builder resourceGroupIdJsonList(String resourceGroupIdJsonList) {
            this.putBodyParameter("ResourceGroupIdJsonList", resourceGroupIdJsonList);
            this.resourceGroupIdJsonList = resourceGroupIdJsonList;
            return this;
        }

        /**
         * <p>The list of resource group names.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Test resource group&quot;]</p>
         */
        public Builder resourceGroupNameJsonList(String resourceGroupNameJsonList) {
            this.putBodyParameter("ResourceGroupNameJsonList", resourceGroupNameJsonList);
            this.resourceGroupNameJsonList = resourceGroupNameJsonList;
            return this;
        }

        @Override
        public BatchAddRgToSdnRequest build() {
            return new BatchAddRgToSdnRequest(this);
        } 

    } 

}
