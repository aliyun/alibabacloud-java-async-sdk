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
 * {@link ListElasticsearchIngestionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListElasticsearchIngestionsResponseBody</p>
 */
public class ListElasticsearchIngestionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("results")
    private java.util.List<ESIngestion> results;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private ListElasticsearchIngestionsResponseBody(Builder builder) {
        this.count = builder.count;
        this.results = builder.results;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListElasticsearchIngestionsResponseBody create() {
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
     * @return results
     */
    public java.util.List<ESIngestion> getResults() {
        return this.results;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private Integer count; 
        private java.util.List<ESIngestion> results; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(ListElasticsearchIngestionsResponseBody model) {
            this.count = model.count;
            this.results = model.results;
            this.total = model.total;
        } 

        /**
         * <p>The number of ES/OpenSearch import tasks listed.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The list of ES/OpenSearch import tasks.</p>
         */
        public Builder results(java.util.List<ESIngestion> results) {
            this.results = results;
            return this;
        }

        /**
         * <p>The total number of ES/OpenSearch import tasks in the specified project.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public ListElasticsearchIngestionsResponseBody build() {
            return new ListElasticsearchIngestionsResponseBody(this);
        } 

    } 

}
