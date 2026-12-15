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
 * {@link QuerySourceModelResponseBody} extends {@link TeaModel}
 *
 * <p>QuerySourceModelResponseBody</p>
 */
public class QuerySourceModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<java.util.List<String>> data;

    @com.aliyun.core.annotation.NameInMap("header")
    private java.util.List<String> header;

    private QuerySourceModelResponseBody(Builder builder) {
        this.data = builder.data;
        this.header = builder.header;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QuerySourceModelResponseBody create() {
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

        private Builder(QuerySourceModelResponseBody model) {
            this.data = model.data;
            this.header = model.header;
        } 

        /**
         * <p>The data rows in the query result. If no data is matched, an empty array [] is returned.</p>
         */
        public Builder data(java.util.List<java.util.List<String>> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The column names matched by this query. The order corresponds one-to-one with the values in each data row. If no results are found, an empty array [] is returned.</p>
         */
        public Builder header(java.util.List<String> header) {
            this.header = header;
            return this;
        }

        public QuerySourceModelResponseBody build() {
            return new QuerySourceModelResponseBody(this);
        } 

    } 

}
