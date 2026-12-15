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
 * {@link QueryContextModelResponseBody} extends {@link TeaModel}
 *
 * <p>QueryContextModelResponseBody</p>
 */
public class QueryContextModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<java.util.List<String>> data;

    @com.aliyun.core.annotation.NameInMap("header")
    private java.util.List<String> header;

    private QueryContextModelResponseBody(Builder builder) {
        this.data = builder.data;
        this.header = builder.header;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryContextModelResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<java.util.List<String>> getData() {
        return this.data;
    }

    /**
     * @return header
     */
    public java.util.List<String> getHeader() {
        return this.header;
    }

    public static final class Builder {
        private java.util.List<java.util.List<String>> data; 
        private java.util.List<String> header; 

        private Builder() {
        } 

        private Builder(QueryContextModelResponseBody model) {
            this.data = model.data;
            this.header = model.header;
        } 

        /**
         * <p>The array of result rows. Each row is an array whose elements correspond one-to-one in order with the header. An empty array [] is returned if no matches are found.</p>
         */
        public Builder data(java.util.List<java.util.List<String>> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The array of column names. The columns vary based on the projection in the SPL query. If no explicit projection is specified, the default columns are kind, metadata, schema, and spec.</p>
         */
        public Builder header(java.util.List<String> header) {
            this.header = header;
            return this;
        }

        public QueryContextModelResponseBody build() {
            return new QueryContextModelResponseBody(this);
        } 

    } 

}
