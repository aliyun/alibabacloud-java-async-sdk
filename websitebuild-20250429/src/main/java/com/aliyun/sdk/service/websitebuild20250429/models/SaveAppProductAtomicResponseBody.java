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
 * {@link SaveAppProductAtomicResponseBody} extends {@link TeaModel}
 *
 * <p>SaveAppProductAtomicResponseBody</p>
 */
public class SaveAppProductAtomicResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private SaveAppProductAtomicResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SaveAppProductAtomicResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SaveAppProductAtomicResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>SITE_ACCESS_DENIED</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The result of saving the product, its categories, and its specifications in a single transaction.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>No permissions to access the target site</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The unique identifier of the request. You can use this ID for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>2BF206B1-8ACB-48D1-9578-3BEF56881FC9</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful. For batch operations, also check the processing result of each record.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SaveAppProductAtomicResponseBody build() {
            return new SaveAppProductAtomicResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SaveAppProductAtomicResponseBody} extends {@link TeaModel}
     *
     * <p>SaveAppProductAtomicResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Created")
        private Boolean created;

        @com.aliyun.core.annotation.NameInMap("Product")
        private java.util.Map<String, ?> product;

        @com.aliyun.core.annotation.NameInMap("ProductCategoryLinks")
        private java.util.List<java.util.Map<String, ?>> productCategoryLinks;

        @com.aliyun.core.annotation.NameInMap("ProductSkus")
        private java.util.List<java.util.Map<String, ?>> productSkus;

        @com.aliyun.core.annotation.NameInMap("Revision")
        private Long revision;

        private Data(Builder builder) {
            this.created = builder.created;
            this.product = builder.product;
            this.productCategoryLinks = builder.productCategoryLinks;
            this.productSkus = builder.productSkus;
            this.revision = builder.revision;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return created
         */
        public Boolean getCreated() {
            return this.created;
        }

        /**
         * @return product
         */
        public java.util.Map<String, ?> getProduct() {
            return this.product;
        }

        /**
         * @return productCategoryLinks
         */
        public java.util.List<java.util.Map<String, ?>> getProductCategoryLinks() {
            return this.productCategoryLinks;
        }

        /**
         * @return productSkus
         */
        public java.util.List<java.util.Map<String, ?>> getProductSkus() {
            return this.productSkus;
        }

        /**
         * @return revision
         */
        public Long getRevision() {
            return this.revision;
        }

        public static final class Builder {
            private Boolean created; 
            private java.util.Map<String, ?> product; 
            private java.util.List<java.util.Map<String, ?>> productCategoryLinks; 
            private java.util.List<java.util.Map<String, ?>> productSkus; 
            private Long revision; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.created = model.created;
                this.product = model.product;
                this.productCategoryLinks = model.productCategoryLinks;
                this.productSkus = model.productSkus;
                this.revision = model.revision;
            } 

            /**
             * <p>Indicates whether a record was created.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder created(Boolean created) {
                this.created = created;
                return this;
            }

            /**
             * <p>The saved product main record.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;id&quot;:&quot;c45ac3e8-e885-4b8f-91c9-b5b9a3103c21&quot;,&quot;title&quot;:&quot;Recycled paper bag&quot;,&quot;slug&quot;:&quot;paper-bag&quot;,&quot;status&quot;:&quot;draft&quot;,&quot;revision&quot;:3}</p>
             */
            public Builder product(java.util.Map<String, ?> product) {
                this.product = product;
                return this;
            }

            /**
             * <p>The product-category association records returned in this save operation.</p>
             */
            public Builder productCategoryLinks(java.util.List<java.util.Map<String, ?>> productCategoryLinks) {
                this.productCategoryLinks = productCategoryLinks;
                return this;
            }

            /**
             * <p>The SKU records returned in this save operation.</p>
             */
            public Builder productSkus(java.util.List<java.util.Map<String, ?>> productSkus) {
                this.productSkus = productSkus;
                return this;
            }

            /**
             * <p>The record version number after the operation is completed. You can use this version number for the next version check.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder revision(Long revision) {
                this.revision = revision;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
