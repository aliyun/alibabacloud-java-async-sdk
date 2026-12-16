// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link SaveAppProductAtomicRequest} extends {@link RequestModel}
 *
 * <p>SaveAppProductAtomicRequest</p>
 */
public class SaveAppProductAtomicRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CategoryIds")
    private java.util.List<String> categoryIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedRevision")
    private Long expectedRevision;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExternalSyncKey")
    private String externalSyncKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Product")
    private java.util.Map<String, ?> product;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductId")
    private String productId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Skus")
    private java.util.List<java.util.Map<String, ?>> skus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SyncMode")
    private String syncMode;

    private SaveAppProductAtomicRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.categoryIds = builder.categoryIds;
        this.clientToken = builder.clientToken;
        this.expectedRevision = builder.expectedRevision;
        this.externalSyncKey = builder.externalSyncKey;
        this.product = builder.product;
        this.productId = builder.productId;
        this.skus = builder.skus;
        this.syncMode = builder.syncMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SaveAppProductAtomicRequest create() {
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
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return categoryIds
     */
    public java.util.List<String> getCategoryIds() {
        return this.categoryIds;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return expectedRevision
     */
    public Long getExpectedRevision() {
        return this.expectedRevision;
    }

    /**
     * @return externalSyncKey
     */
    public String getExternalSyncKey() {
        return this.externalSyncKey;
    }

    /**
     * @return product
     */
    public java.util.Map<String, ?> getProduct() {
        return this.product;
    }

    /**
     * @return productId
     */
    public String getProductId() {
        return this.productId;
    }

    /**
     * @return skus
     */
    public java.util.List<java.util.Map<String, ?>> getSkus() {
        return this.skus;
    }

    /**
     * @return syncMode
     */
    public String getSyncMode() {
        return this.syncMode;
    }

    public static final class Builder extends Request.Builder<SaveAppProductAtomicRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private java.util.List<String> categoryIds; 
        private String clientToken; 
        private Long expectedRevision; 
        private String externalSyncKey; 
        private java.util.Map<String, ?> product; 
        private String productId; 
        private java.util.List<java.util.Map<String, ?>> skus; 
        private String syncMode; 

        private Builder() {
            super();
        } 

        private Builder(SaveAppProductAtomicRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.categoryIds = request.categoryIds;
            this.clientToken = request.clientToken;
            this.expectedRevision = request.expectedRevision;
            this.externalSyncKey = request.externalSyncKey;
            this.product = request.product;
            this.productId = request.productId;
            this.skus = request.skus;
            this.syncMode = request.syncMode;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The business ID of the target site. Use a site that the current account has permissions to manage and where the standard CMS is initialized.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261215090000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The list of category UUIDs to associate with the product.</p>
         */
        public Builder categoryIds(java.util.List<String> categoryIds) {
            String categoryIdsShrink = shrink(categoryIds, "CategoryIds", "json");
            this.putQueryParameter("CategoryIds", categoryIdsShrink);
            this.categoryIds = categoryIds;
            return this;
        }

        /**
         * <p>The idempotency token used to identify the same creation request. Keep the token and request content unchanged during retries.</p>
         * 
         * <strong>example:</strong>
         * <p>catalog-001-create-01</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Required when modifying a versioned record. Use the revision returned when reading the record. If a version conflict occurs, re-read the record first.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder expectedRevision(Long expectedRevision) {
            this.putQueryParameter("ExpectedRevision", expectedRevision);
            this.expectedRevision = expectedRevision;
            return this;
        }

        /**
         * <p>The synchronization identifier of the product in the external system, used for subsequent lookups by business key.</p>
         * 
         * <strong>example:</strong>
         * <p>catalog-001</p>
         */
        public Builder externalSyncKey(String externalSyncKey) {
            this.putQueryParameter("ExternalSyncKey", externalSyncKey);
            this.externalSyncKey = externalSyncKey;
            return this;
        }

        /**
         * <p>The writable fields of the product primary record. When creating a product, provide at least the title and slug.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;}</p>
         */
        public Builder product(java.util.Map<String, ?> product) {
            String productShrink = shrink(product, "Product", "json");
            this.putQueryParameter("Product", productShrink);
            this.product = product;
            return this;
        }

        /**
         * <p>The UUID of the product to update. Provide this parameter along with ExpectedRevision when updating a product. Omit both parameters when creating a product.</p>
         * 
         * <strong>example:</strong>
         * <p>c45ac3e8-e885-4b8f-91c9-b5b9a3103c21</p>
         */
        public Builder productId(String productId) {
            this.putQueryParameter("ProductId", productId);
            this.productId = productId;
            return this;
        }

        /**
         * <p>The product specification details. Each object describes a SKU and uses fields such as sku_code, spec_key, and price.</p>
         */
        public Builder skus(java.util.List<java.util.Map<String, ?>> skus) {
            String skusShrink = shrink(skus, "Skus", "json");
            this.putQueryParameter("Skus", skusShrink);
            this.skus = skus;
            return this;
        }

        /**
         * <p>The synchronization mode for child items. Use patch_children for partial updates and replace_children for full replacements. Provide all child items when performing a full replacement.</p>
         * 
         * <strong>example:</strong>
         * <p>patch_children</p>
         */
        public Builder syncMode(String syncMode) {
            this.putQueryParameter("SyncMode", syncMode);
            this.syncMode = syncMode;
            return this;
        }

        @Override
        public SaveAppProductAtomicRequest build() {
            return new SaveAppProductAtomicRequest(this);
        } 

    } 

}
