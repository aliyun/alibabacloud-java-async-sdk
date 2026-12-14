// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListEventLabelCacheValuesResponseBody} extends {@link TeaModel}
 *
 * <p>ListEventLabelCacheValuesResponseBody</p>
 */
public class ListEventLabelCacheValuesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("values")
    private java.util.List<String> values;

    private ListEventLabelCacheValuesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.requestId = builder.requestId;
        this.values = builder.values;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEventLabelCacheValuesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return values
     */
    public java.util.List<String> getValues() {
        return this.values;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String requestId; 
        private java.util.List<String> values; 

        private Builder() {
        } 

        private Builder(ListEventLabelCacheValuesResponseBody model) {
            this.maxResults = model.maxResults;
            this.requestId = model.requestId;
            this.values = model.values;
        } 

        /**
         * <p>The maximum number of results returned for the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>8FDE2569-626B-5176-9844-28877A*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of all matched tag values.</p>
         */
        public Builder values(java.util.List<String> values) {
            this.values = values;
            return this;
        }

        public ListEventLabelCacheValuesResponseBody build() {
            return new ListEventLabelCacheValuesResponseBody(this);
        } 

    } 

}
