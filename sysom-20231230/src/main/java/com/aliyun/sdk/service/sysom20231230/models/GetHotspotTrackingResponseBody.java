// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sysom20231230.models;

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
 * {@link GetHotspotTrackingResponseBody} extends {@link TeaModel}
 *
 * <p>GetHotspotTrackingResponseBody</p>
 */
public class GetHotspotTrackingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetHotspotTrackingResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetHotspotTrackingResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetHotspotTrackingResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>SysomOpenAPI.ServerError</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2D693121-C925-5154-8DF6-C09A8B369822</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetHotspotTrackingResponseBody build() {
            return new GetHotspotTrackingResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetHotspotTrackingResponseBody} extends {@link TeaModel}
     *
     * <p>GetHotspotTrackingResponseBody</p>
     */
    public static class Flame extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("columns")
        private java.util.List<String> columns;

        @com.aliyun.core.annotation.NameInMap("values")
        private java.util.List<java.util.List<String>> values;

        private Flame(Builder builder) {
            this.columns = builder.columns;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Flame create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<String> getColumns() {
            return this.columns;
        }

        /**
         * @return values
         */
        public java.util.List<java.util.List<String>> getValues() {
            return this.values;
        }

        public static final class Builder {
            private java.util.List<String> columns; 
            private java.util.List<java.util.List<String>> values; 

            private Builder() {
            } 

            private Builder(Flame model) {
                this.columns = model.columns;
                this.values = model.values;
            } 

            /**
             * <p>The list of column names.</p>
             */
            public Builder columns(java.util.List<String> columns) {
                this.columns = columns;
                return this;
            }

            /**
             * <p>The list of flame graph data.</p>
             */
            public Builder values(java.util.List<java.util.List<String>> values) {
                this.values = values;
                return this;
            }

            public Flame build() {
                return new Flame(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetHotspotTrackingResponseBody} extends {@link TeaModel}
     *
     * <p>GetHotspotTrackingResponseBody</p>
     */
    public static class Series extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("columns")
        private java.util.List<String> columns;

        @com.aliyun.core.annotation.NameInMap("values")
        private java.util.List<java.util.List<String>> values;

        private Series(Builder builder) {
            this.columns = builder.columns;
            this.values = builder.values;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Series create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<String> getColumns() {
            return this.columns;
        }

        /**
         * @return values
         */
        public java.util.List<java.util.List<String>> getValues() {
            return this.values;
        }

        public static final class Builder {
            private java.util.List<String> columns; 
            private java.util.List<java.util.List<String>> values; 

            private Builder() {
            } 

            private Builder(Series model) {
                this.columns = model.columns;
                this.values = model.values;
            } 

            /**
             * <p>The list of column names.</p>
             */
            public Builder columns(java.util.List<String> columns) {
                this.columns = columns;
                return this;
            }

            /**
             * <p>The list of hot spot time series data.</p>
             */
            public Builder values(java.util.List<java.util.List<String>> values) {
                this.values = values;
                return this;
            }

            public Series build() {
                return new Series(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetHotspotTrackingResponseBody} extends {@link TeaModel}
     *
     * <p>GetHotspotTrackingResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cgroup")
        private String cgroup;

        @com.aliyun.core.annotation.NameInMap("flame")
        private Flame flame;

        @com.aliyun.core.annotation.NameInMap("podScope")
        private String podScope;

        @com.aliyun.core.annotation.NameInMap("series")
        private Series series;

        @com.aliyun.core.annotation.NameInMap("table")
        private String table;

        private Data(Builder builder) {
            this.cgroup = builder.cgroup;
            this.flame = builder.flame;
            this.podScope = builder.podScope;
            this.series = builder.series;
            this.table = builder.table;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return cgroup
         */
        public String getCgroup() {
            return this.cgroup;
        }

        /**
         * @return flame
         */
        public Flame getFlame() {
            return this.flame;
        }

        /**
         * @return podScope
         */
        public String getPodScope() {
            return this.podScope;
        }

        /**
         * @return series
         */
        public Series getSeries() {
            return this.series;
        }

        /**
         * @return table
         */
        public String getTable() {
            return this.table;
        }

        public static final class Builder {
            private String cgroup; 
            private Flame flame; 
            private String podScope; 
            private Series series; 
            private String table; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.cgroup = model.cgroup;
                this.flame = model.flame;
                this.podScope = model.podScope;
                this.series = model.series;
                this.table = model.table;
            } 

            /**
             * <p>The name of the pod to query.</p>
             * 
             * <strong>example:</strong>
             * <p>sm-20--ee233716-be50-4fe5-83fb-b75ab0476105</p>
             */
            public Builder cgroup(String cgroup) {
                this.cgroup = cgroup;
                return this;
            }

            /**
             * <p>The flame graph data.</p>
             */
            public Builder flame(Flame flame) {
                this.flame = flame;
                return this;
            }

            /**
             * <p>The pod scope for the query.</p>
             * 
             * <strong>example:</strong>
             * <p>all</p>
             */
            public Builder podScope(String podScope) {
                this.podScope = podScope;
                return this;
            }

            /**
             * <p>The list of data.</p>
             */
            public Builder series(Series series) {
                this.series = series;
                return this;
            }

            /**
             * <p>The name of the table to query.</p>
             * 
             * <strong>example:</strong>
             * <p>prof_atp_java</p>
             */
            public Builder table(String table) {
                this.table = table;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
