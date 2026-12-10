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
 * {@link ListEventLabelCacheKeysResponseBody} extends {@link TeaModel}
 *
 * <p>ListEventLabelCacheKeysResponseBody</p>
 */
public class ListEventLabelCacheKeysResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("keys")
    private java.util.List<String> keys;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListEventLabelCacheKeysResponseBody(Builder builder) {
        this.keys = builder.keys;
        this.maxResults = builder.maxResults;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEventLabelCacheKeysResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return keys
     */
    public java.util.List<String> getKeys() {
        return this.keys;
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

    public static final class Builder {
        private java.util.List<String> keys; 
        private Integer maxResults; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListEventLabelCacheKeysResponseBody model) {
            this.keys = model.keys;
            this.maxResults = model.maxResults;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of all matched tag keys.</p>
         */
        public Builder keys(java.util.List<String> keys) {
            this.keys = keys;
            return this;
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
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>E5B1D3D4-BB28-5996-8AD2-***********</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListEventLabelCacheKeysResponseBody build() {
            return new ListEventLabelCacheKeysResponseBody(this);
        } 

    } 

}
