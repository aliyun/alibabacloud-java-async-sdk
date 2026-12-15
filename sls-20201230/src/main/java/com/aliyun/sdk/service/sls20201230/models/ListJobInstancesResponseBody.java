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
 * {@link ListJobInstancesResponseBody} extends {@link TeaModel}
 *
 * <p>ListJobInstancesResponseBody</p>
 */
public class ListJobInstancesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("count")
    private String count;

    @com.aliyun.core.annotation.NameInMap("results")
    private java.util.List<JobInstance> results;

    @com.aliyun.core.annotation.NameInMap("total")
    private Long total;

    private ListJobInstancesResponseBody(Builder builder) {
        this.count = builder.count;
        this.results = builder.results;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListJobInstancesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return count
     */
    public String getCount() {
        return this.count;
    }

    /**
     * @return results
     */
    public java.util.List<JobInstance> getResults() {
        return this.results;
    }

    /**
     * @return total
     */
    public Long getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String count; 
        private java.util.List<JobInstance> results; 
        private Long total; 

        private Builder() {
        } 

        private Builder(ListJobInstancesResponseBody model) {
            this.count = model.count;
            this.results = model.results;
            this.total = model.total;
        } 

        /**
         * <p>The number of jobs returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder count(String count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The job configuration details.</p>
         */
        public Builder results(java.util.List<JobInstance> results) {
            this.results = results;
            return this;
        }

        /**
         * <p>The total number of records.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        public ListJobInstancesResponseBody build() {
            return new ListJobInstancesResponseBody(this);
        } 

    } 

}
