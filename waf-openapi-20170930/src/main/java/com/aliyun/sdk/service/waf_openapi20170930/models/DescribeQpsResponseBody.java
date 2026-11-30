// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20170930.models;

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
 * {@link DescribeQpsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeQpsResponseBody</p>
 */
public class DescribeQpsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Items")
    private Items items;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TimeScope")
    private TimeScope timeScope;

    private DescribeQpsResponseBody(Builder builder) {
        this.items = builder.items;
        this.requestId = builder.requestId;
        this.timeScope = builder.timeScope;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeQpsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return items
     */
    public Items getItems() {
        return this.items;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return timeScope
     */
    public TimeScope getTimeScope() {
        return this.timeScope;
    }

    public static final class Builder {
        private Items items; 
        private String requestId; 
        private TimeScope timeScope; 

        private Builder() {
        } 

        private Builder(DescribeQpsResponseBody model) {
            this.items = model.items;
            this.requestId = model.requestId;
            this.timeScope = model.timeScope;
        } 

        /**
         * Items.
         */
        public Builder items(Items items) {
            this.items = items;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * TimeScope.
         */
        public Builder timeScope(TimeScope timeScope) {
            this.timeScope = timeScope;
            return this;
        }

        public DescribeQpsResponseBody build() {
            return new DescribeQpsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeQpsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeQpsResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Qps")
        private java.util.List<String> qps;

        private Items(Builder builder) {
            this.qps = builder.qps;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return qps
         */
        public java.util.List<String> getQps() {
            return this.qps;
        }

        public static final class Builder {
            private java.util.List<String> qps; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.qps = model.qps;
            } 

            /**
             * Qps.
             */
            public Builder qps(java.util.List<String> qps) {
                this.qps = qps;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeQpsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeQpsResponseBody</p>
     */
    public static class TimeScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("End")
        private Long end;

        @com.aliyun.core.annotation.NameInMap("Start")
        private Long start;

        @com.aliyun.core.annotation.NameInMap("Step")
        private Integer step;

        private TimeScope(Builder builder) {
            this.end = builder.end;
            this.start = builder.start;
            this.step = builder.step;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimeScope create() {
            return builder().build();
        }

        /**
         * @return end
         */
        public Long getEnd() {
            return this.end;
        }

        /**
         * @return start
         */
        public Long getStart() {
            return this.start;
        }

        /**
         * @return step
         */
        public Integer getStep() {
            return this.step;
        }

        public static final class Builder {
            private Long end; 
            private Long start; 
            private Integer step; 

            private Builder() {
            } 

            private Builder(TimeScope model) {
                this.end = model.end;
                this.start = model.start;
                this.step = model.step;
            } 

            /**
             * End.
             */
            public Builder end(Long end) {
                this.end = end;
                return this;
            }

            /**
             * Start.
             */
            public Builder start(Long start) {
                this.start = start;
                return this;
            }

            /**
             * Step.
             */
            public Builder step(Integer step) {
                this.step = step;
                return this;
            }

            public TimeScope build() {
                return new TimeScope(this);
            } 

        } 

    }
}
