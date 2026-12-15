// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link ListContextModelsResponseBody} extends {@link TeaModel}
 *
 * <p>ListContextModelsResponseBody</p>
 */
public class ListContextModelsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("page")
    private Long page;

    @com.aliyun.core.annotation.NameInMap("size")
    private Long size;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListContextModelsResponseBody(Builder builder) {
        this.items = builder.items;
        this.page = builder.page;
        this.size = builder.size;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListContextModelsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return page
     */
    public Long getPage() {
        return this.page;
    }

    /**
     * @return size
     */
    public Long getSize() {
        return this.size;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private java.util.List<Items> items; 
        private Long page; 
        private Long size; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListContextModelsResponseBody model) {
            this.items = model.items;
            this.page = model.page;
            this.size = model.size;
            this.total = model.total;
        } 

        /**
         * <p>The list of context model summaries on the current page, sorted in descending order of update time. If no matches are found or the page number is out of bounds, an empty array [] is returned. The summaries do not include <code>sources</code> and <code>updatedAt</code>. To obtain complete information, call GetContextModel.</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The actual page number that takes effect. If the specified page number is less than 1, it is processed as 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Long page) {
            this.page = page;
            return this;
        }

        /**
         * <p>The actual page size that takes effect. If the specified value is less than 1, the default value 20 is used. If the specified value is greater than 1000, it is processed as 1000.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder size(Long size) {
            this.size = size;
            return this;
        }

        /**
         * <p>The total number of context models that meet the filter conditions. This value is not affected by pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListContextModelsResponseBody build() {
            return new ListContextModelsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListContextModelsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextModelsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private Items(Builder builder) {
            this.createdAt = builder.createdAt;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String createdAt; 
            private String description; 
            private String displayName; 
            private String name; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.createdAt = model.createdAt;
                this.description = model.description;
                this.displayName = model.displayName;
                this.name = model.name;
            } 

            /**
             * <p>The time when the model was created. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-07-09T05:33:37Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The description of the model. The description can be up to 1,024 characters in length. If no description is specified, an empty string &quot;&quot; is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>End-to-end coverage from order creation to payment</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name. If no display name is set, an empty string <code>&quot;&quot;</code> is returned, and the value is not backfilled with <code>name</code>. When displaying the name, use <code>displayName || name</code> as a fallback.</p>
             * 
             * <strong>example:</strong>
             * <p>Order analysis model</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>The identifier of the context model. The identifier is unique within the same Alibaba Cloud account and cannot be modified after creation. It can be passed as a path parameter to operations such as GetContextModel.</p>
             * 
             * <strong>example:</strong>
             * <p>orders</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
