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
 * {@link ListResourceRecordResponseBody} extends {@link TeaModel}
 *
 * <p>ListResourceRecordResponseBody</p>
 */
public class ListResourceRecordResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("count")
    private Long count;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<ResourceRecord> items;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListResourceRecordResponseBody(Builder builder) {
        this.count = builder.count;
        this.items = builder.items;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListResourceRecordResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return count
     */
    public Long getCount() {
        return this.count;
    }

    /**
     * @return items
     */
    public java.util.List<ResourceRecord> getItems() {
        return this.items;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Long count; 
        private java.util.List<ResourceRecord> items; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListResourceRecordResponseBody model) {
            this.count = model.count;
            this.items = model.items;
            this.total = model.total;
        } 

        /**
         * <p>The number of records returned.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The list of resource records.</p>
         */
        public Builder items(java.util.List<ResourceRecord> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The total number of records that match the specified conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>245</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListResourceRecordResponseBody build() {
            return new ListResourceRecordResponseBody(this);
        } 

    } 

}
