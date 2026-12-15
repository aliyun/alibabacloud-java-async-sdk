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
 * {@link ListNextResourceRecordResponseBody} extends {@link TeaModel}
 *
 * <p>ListNextResourceRecordResponseBody</p>
 */
public class ListNextResourceRecordResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<ResourceRecord> items;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Long maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListNextResourceRecordResponseBody(Builder builder) {
        this.items = builder.items;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNextResourceRecordResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public java.util.List<ResourceRecord> getItems() {
        return this.items;
    }

    /**
     * @return maxResults
     */
    public Long getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private java.util.List<ResourceRecord> items; 
        private Long maxResults; 
        private String nextToken; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListNextResourceRecordResponseBody model) {
            this.items = model.items;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.total = model.total;
        } 

        /**
         * <p>The list of resource records.</p>
         */
        public Builder items(java.util.List<ResourceRecord> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The maximum number of records returned in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Long maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. An empty value indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>t7F6JzTNNTjkq2tRBH8hR0a_NcuVYQWjbVwdFeuFhkylsUhrDl0JSofT5mrbI0oV&quot;</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The total number of records that match the filter criteria.</p>
         * 
         * <strong>example:</strong>
         * <p>245</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListNextResourceRecordResponseBody build() {
            return new ListNextResourceRecordResponseBody(this);
        } 

    } 

}
