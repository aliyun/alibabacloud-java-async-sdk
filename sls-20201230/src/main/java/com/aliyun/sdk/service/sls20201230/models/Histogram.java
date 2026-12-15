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
 * {@link Histogram} extends {@link TeaModel}
 *
 * <p>Histogram</p>
 */
public class Histogram extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("count")
    private Long count;

    @com.aliyun.core.annotation.NameInMap("from")
    private Integer from;

    @com.aliyun.core.annotation.NameInMap("progress")
    private String progress;

    @com.aliyun.core.annotation.NameInMap("to")
    private Integer to;

    private Histogram(Builder builder) {
        this.count = builder.count;
        this.from = builder.from;
        this.progress = builder.progress;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Histogram create() {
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
     * @return from
     */
    public Integer getFrom() {
        return this.from;
    }

    /**
     * @return progress
     */
    public String getProgress() {
        return this.progress;
    }

    /**
     * @return to
     */
    public Integer getTo() {
        return this.to;
    }

    public static final class Builder {
        private Long count; 
        private Integer from; 
        private String progress; 
        private Integer to; 

        private Builder() {
        } 

        private Builder(Histogram model) {
            this.count = model.count;
            this.from = model.from;
            this.progress = model.progress;
            this.to = model.to;
        } 

        /**
         * <p>The number of logs that are generated during the subinterval.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder count(Long count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The start time of the subinterval. The value is a UNIX timestamp representing the number of seconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1409529600</p>
         */
        public Builder from(Integer from) {
            this.from = from;
            return this;
        }

        /**
         * <p>Indicates whether the query result in the subinterval is complete. Valid values:</p>
         * <ul>
         * <li>Complete: The query is successful, and the complete result is returned.</li>
         * <li>Incomplete: The query is successful, but the query result is incomplete. To obtain the complete result, you must repeat the request.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Complete</p>
         */
        public Builder progress(String progress) {
            this.progress = progress;
            return this;
        }

        /**
         * <p>The end time of the subinterval. The value is a UNIX timestamp representing the number of seconds that have elapsed since January 1, 1970, 00:00:00 UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1409569200</p>
         */
        public Builder to(Integer to) {
            this.to = to;
            return this;
        }

        public Histogram build() {
            return new Histogram(this);
        } 

    } 

}
