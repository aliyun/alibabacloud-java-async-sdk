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
 * {@link GetMmsNetworkBandwidthResponseBody} extends {@link TeaModel}
 *
 * <p>GetMmsNetworkBandwidthResponseBody</p>
 */
public class GetMmsNetworkBandwidthResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetMmsNetworkBandwidthResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMmsNetworkBandwidthResponseBody create() {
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

        private Builder(GetMmsNetworkBandwidthResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The NetworkLink bandwidth query results.</p>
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

        public GetMmsNetworkBandwidthResponseBody build() {
            return new GetMmsNetworkBandwidthResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMmsNetworkBandwidthResponseBody} extends {@link TeaModel}
     *
     * <p>GetMmsNetworkBandwidthResponseBody</p>
     */
    public static class Detail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("in")
        private Double in;

        @com.aliyun.core.annotation.NameInMap("out")
        private Double out;

        @com.aliyun.core.annotation.NameInMap("time")
        private Long time;

        private Detail(Builder builder) {
            this.in = builder.in;
            this.out = builder.out;
            this.time = builder.time;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Detail create() {
            return builder().build();
        }

        /**
         * @return in
         */
        public Double getIn() {
            return this.in;
        }

        /**
         * @return out
         */
        public Double getOut() {
            return this.out;
        }

        /**
         * @return time
         */
        public Long getTime() {
            return this.time;
        }

        public static final class Builder {
            private Double in; 
            private Double out; 
            private Long time; 

            private Builder() {
            } 

            private Builder(Detail model) {
                this.in = model.in;
                this.out = model.out;
                this.time = model.time;
            } 

            /**
             * <p>The inbound bandwidth, in bit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>2000000</p>
             */
            public Builder in(Double in) {
                this.in = in;
                return this;
            }

            /**
             * <p>The outbound bandwidth, in bit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000</p>
             */
            public Builder out(Double out) {
                this.out = out;
                return this;
            }

            /**
             * <p>The timestamp of the data point, specified as a UNIX timestamp in seconds. Adjacent data points are 60 seconds apart.</p>
             * 
             * <strong>example:</strong>
             * <p>1744272600</p>
             */
            public Builder time(Long time) {
                this.time = time;
                return this;
            }

            public Detail build() {
                return new Detail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMmsNetworkBandwidthResponseBody} extends {@link TeaModel}
     *
     * <p>GetMmsNetworkBandwidthResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("detail")
        private java.util.List<Detail> detail;

        @com.aliyun.core.annotation.NameInMap("inAvg")
        private String inAvg;

        @com.aliyun.core.annotation.NameInMap("maxBandwidth")
        private Double maxBandwidth;

        @com.aliyun.core.annotation.NameInMap("networklink")
        private String networklink;

        @com.aliyun.core.annotation.NameInMap("outAvg")
        private String outAvg;

        private Data(Builder builder) {
            this.detail = builder.detail;
            this.inAvg = builder.inAvg;
            this.maxBandwidth = builder.maxBandwidth;
            this.networklink = builder.networklink;
            this.outAvg = builder.outAvg;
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

        /**
         * @return inAvg
         */
        public String getInAvg() {
            return this.inAvg;
        }

        /**
         * @return maxBandwidth
         */
        public Double getMaxBandwidth() {
            return this.maxBandwidth;
        }

        /**
         * @return networklink
         */
        public String getNetworklink() {
            return this.networklink;
        }

        /**
         * @return outAvg
         */
        public String getOutAvg() {
            return this.outAvg;
        }

        public static final class Builder {
            private java.util.List<Detail> detail; 
            private String inAvg; 
            private Double maxBandwidth; 
            private String networklink; 
            private String outAvg; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.detail = model.detail;
                this.inAvg = model.inAvg;
                this.maxBandwidth = model.maxBandwidth;
                this.networklink = model.networklink;
                this.outAvg = model.outAvg;
            } 

            /**
             * <p>The per-minute inbound and outbound bandwidth details.</p>
             */
            public Builder detail(java.util.List<Detail> detail) {
                this.detail = detail;
                return this;
            }

            /**
             * <p>The average inbound bandwidth within the query range, in bit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>2000000</p>
             */
            public Builder inAvg(String inAvg) {
                this.inAvg = inAvg;
                return this;
            }

            /**
             * <p>The effective maximum bandwidth of the NetworkLink, in bit/s. This field may not be returned when the upstream maximum bandwidth query is unavailable.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000000</p>
             */
            public Builder maxBandwidth(Double maxBandwidth) {
                this.maxBandwidth = maxBandwidth;
                return this;
            }

            /**
             * <p>The queried NetworkLink.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-uf6k8qhqykigh8xv1qbe8:cn-shanghai</p>
             */
            public Builder networklink(String networklink) {
                this.networklink = networklink;
                return this;
            }

            /**
             * <p>The average outbound bandwidth within the query range, in bit/s.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000</p>
             */
            public Builder outAvg(String outAvg) {
                this.outAvg = outAvg;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
