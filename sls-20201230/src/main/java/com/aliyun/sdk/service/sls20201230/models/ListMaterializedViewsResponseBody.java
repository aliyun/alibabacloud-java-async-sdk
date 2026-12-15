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
 * {@link ListMaterializedViewsResponseBody} extends {@link TeaModel}
 *
 * <p>ListMaterializedViewsResponseBody</p>
 */
public class ListMaterializedViewsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("materializedViews")
    private java.util.List<String> materializedViews;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private ListMaterializedViewsResponseBody(Builder builder) {
        this.count = builder.count;
        this.materializedViews = builder.materializedViews;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListMaterializedViewsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return materializedViews
     */
    public java.util.List<String> getMaterializedViews() {
        return this.materializedViews;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Integer count; 
        private java.util.List<String> materializedViews; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(ListMaterializedViewsResponseBody model) {
            this.count = model.count;
            this.materializedViews = model.materializedViews;
            this.total = model.total;
        } 

        /**
         * <p>The number of items returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The list of materialized views.</p>
         */
        public Builder materializedViews(java.util.List<String> materializedViews) {
            this.materializedViews = materializedViews;
            return this;
        }

        /**
         * <p>The total number of items.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public ListMaterializedViewsResponseBody build() {
            return new ListMaterializedViewsResponseBody(this);
        } 

    } 

}
