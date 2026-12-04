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
 * {@link CreatePostpaidInstanceRequest} extends {@link RequestModel}
 *
 * <p>CreatePostpaidInstanceRequest</p>
 */
public class CreatePostpaidInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceManagerResourceGroupId")
    private String resourceManagerResourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SaleSpec")
    private SaleSpec saleSpec;

    private CreatePostpaidInstanceRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.resourceManagerResourceGroupId = builder.resourceManagerResourceGroupId;
        this.saleSpec = builder.saleSpec;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreatePostpaidInstanceRequest create() {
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
     * @return resourceManagerResourceGroupId
     */
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    /**
     * @return saleSpec
     */
    public SaleSpec getSaleSpec() {
        return this.saleSpec;
    }

    public static final class Builder extends Request.Builder<CreatePostpaidInstanceRequest, Builder> {
        private String regionId; 
        private String resourceManagerResourceGroupId; 
        private SaleSpec saleSpec; 

        private Builder() {
            super();
        } 

        private Builder(CreatePostpaidInstanceRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.resourceManagerResourceGroupId = request.resourceManagerResourceGroupId;
            this.saleSpec = request.saleSpec;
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
         * <p>The ID of the Alibaba Cloud resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm4gh****wela</p>
         */
        public Builder resourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
            this.putQueryParameter("ResourceManagerResourceGroupId", resourceManagerResourceGroupId);
            this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
            return this;
        }

        /**
         * <p>The sale features of the instance.</p>
         */
        public Builder saleSpec(SaleSpec saleSpec) {
            String saleSpecShrink = shrink(saleSpec, "SaleSpec", "json");
            this.putQueryParameter("SaleSpec", saleSpecShrink);
            this.saleSpec = saleSpec;
            return this;
        }

        @Override
        public CreatePostpaidInstanceRequest build() {
            return new CreatePostpaidInstanceRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreatePostpaidInstanceRequest} extends {@link TeaModel}
     *
     * <p>CreatePostpaidInstanceRequest</p>
     */
    public static class SaleSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LogService")
        private Boolean logService;

        @com.aliyun.core.annotation.NameInMap("LogStorage")
        private Double logStorage;

        private SaleSpec(Builder builder) {
            this.logService = builder.logService;
            this.logStorage = builder.logStorage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SaleSpec create() {
            return builder().build();
        }

        /**
         * @return logService
         */
        public Boolean getLogService() {
            return this.logService;
        }

        /**
         * @return logStorage
         */
        public Double getLogStorage() {
            return this.logStorage;
        }

        public static final class Builder {
            private Boolean logService; 
            private Double logStorage; 

            private Builder() {
            } 

            private Builder(SaleSpec model) {
                this.logService = model.logService;
                this.logStorage = model.logStorage;
            } 

            /**
             * <p>Specifies whether to enable Log Service.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder logService(Boolean logService) {
                this.logService = logService;
                return this;
            }

            /**
             * <p>The storage capacity of Log Service.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder logStorage(Double logStorage) {
                this.logStorage = logStorage;
                return this;
            }

            public SaleSpec build() {
                return new SaleSpec(this);
            } 

        } 

    }
}
