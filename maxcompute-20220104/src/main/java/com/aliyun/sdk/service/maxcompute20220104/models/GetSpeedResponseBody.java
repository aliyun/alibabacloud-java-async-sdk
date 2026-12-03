// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetSpeedResponseBody} extends {@link TeaModel}
 *
 * <p>GetSpeedResponseBody</p>
 */
public class GetSpeedResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetSpeedResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSpeedResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetSpeedResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The migration speed statistics.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetSpeedResponseBody build() {
            return new GetSpeedResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSpeedResponseBody} extends {@link TeaModel}
     *
     * <p>GetSpeedResponseBody</p>
     */
    public static class Value extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("readSize")
        private Long readSize;

        @com.aliyun.core.annotation.NameInMap("size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("time")
        private String time;

        private Value(Builder builder) {
            this.readSize = builder.readSize;
            this.size = builder.size;
            this.time = builder.time;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Value create() {
            return builder().build();
        }

        /**
         * @return readSize
         */
        public Long getReadSize() {
            return this.readSize;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return time
         */
        public String getTime() {
            return this.time;
        }

        public static final class Builder {
            private Long readSize; 
            private Long size; 
            private String time; 

            private Builder() {
            } 

            private Builder(Value model) {
                this.readSize = model.readSize;
                this.size = model.size;
                this.time = model.time;
            } 

            /**
             * <p>The actual data volume read for completed migration tasks, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1048576000</p>
             */
            public Builder readSize(Long readSize) {
                this.readSize = readSize;
                return this;
            }

            /**
             * <p>The planned data volume of completed migration tasks, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>1073741824</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The statistical time. The format is yyyy-MM-dd when statistics are collected by day, and yyyy-MM-dd&quot;T&quot;HH when statistics are collected by hour.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-01-01</p>
             */
            public Builder time(String time) {
                this.time = time;
                return this;
            }

            public Value build() {
                return new Value(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSpeedResponseBody} extends {@link TeaModel}
     *
     * <p>GetSpeedResponseBody</p>
     */
    public static class Detail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("sourceId")
        private Long sourceId;

        @com.aliyun.core.annotation.NameInMap("sourceName")
        private String sourceName;

        @com.aliyun.core.annotation.NameInMap("value")
        private java.util.List<Value> value;

        private Detail(Builder builder) {
            this.sourceId = builder.sourceId;
            this.sourceName = builder.sourceName;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Detail create() {
            return builder().build();
        }

        /**
         * @return sourceId
         */
        public Long getSourceId() {
            return this.sourceId;
        }

        /**
         * @return sourceName
         */
        public String getSourceName() {
            return this.sourceName;
        }

        /**
         * @return value
         */
        public java.util.List<Value> getValue() {
            return this.value;
        }

        public static final class Builder {
            private Long sourceId; 
            private String sourceName; 
            private java.util.List<Value> value; 

            private Builder() {
            } 

            private Builder(Detail model) {
                this.sourceId = model.sourceId;
                this.sourceName = model.sourceName;
                this.value = model.value;
            } 

            /**
             * <p>The data source ID.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder sourceId(Long sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>The data source name.</p>
             * 
             * <strong>example:</strong>
             * <p>source_demo</p>
             */
            public Builder sourceName(String sourceName) {
                this.sourceName = sourceName;
                return this;
            }

            /**
             * <p>The list of migration data volumes aggregated by the specified granularity for the data source.</p>
             */
            public Builder value(java.util.List<Value> value) {
                this.value = value;
                return this;
            }

            public Detail build() {
                return new Detail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSpeedResponseBody} extends {@link TeaModel}
     *
     * <p>GetSpeedResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("detail")
        private java.util.List<Detail> detail;

        private Data(Builder builder) {
            this.detail = builder.detail;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return detail
         */
        public java.util.List<Detail> getDetail() {
            return this.detail;
        }

        public static final class Builder {
            private java.util.List<Detail> detail; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.detail = model.detail;
            } 

            /**
             * <p>The list of statistics on the migration data volume for each data source.</p>
             */
            public Builder detail(java.util.List<Detail> detail) {
                this.detail = detail;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
