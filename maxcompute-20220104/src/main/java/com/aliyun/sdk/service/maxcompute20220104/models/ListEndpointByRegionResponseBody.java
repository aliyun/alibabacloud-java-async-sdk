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
 * {@link ListEndpointByRegionResponseBody} extends {@link TeaModel}
 *
 * <p>ListEndpointByRegionResponseBody</p>
 */
public class ListEndpointByRegionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListEndpointByRegionResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListEndpointByRegionResponseBody create() {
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
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListEndpointByRegionResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The MaxCompute service and Tunnel endpoints for various network types in the region.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidArgument</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The HTTP status code returned when the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>EFAB5AA9-394A-5B28-81FB-A32F03C4DD13</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListEndpointByRegionResponseBody build() {
            return new ListEndpointByRegionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListEndpointByRegionResponseBody} extends {@link TeaModel}
     *
     * <p>ListEndpointByRegionResponseBody</p>
     */
    public static class Classic extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mcEndpoint")
        private String mcEndpoint;

        @com.aliyun.core.annotation.NameInMap("tunnelEndpoint")
        private String tunnelEndpoint;

        private Classic(Builder builder) {
            this.mcEndpoint = builder.mcEndpoint;
            this.tunnelEndpoint = builder.tunnelEndpoint;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Classic create() {
            return builder().build();
        }

        /**
         * @return mcEndpoint
         */
        public String getMcEndpoint() {
            return this.mcEndpoint;
        }

        /**
         * @return tunnelEndpoint
         */
        public String getTunnelEndpoint() {
            return this.tunnelEndpoint;
        }

        public static final class Builder {
            private String mcEndpoint; 
            private String tunnelEndpoint; 

            private Builder() {
            } 

            private Builder(Classic model) {
                this.mcEndpoint = model.mcEndpoint;
                this.tunnelEndpoint = model.tunnelEndpoint;
            } 

            /**
             * <p>The endpoint used to access the MaxCompute service over the Alibaba Cloud product interconnect network.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://service.cn-hangzhou-intranet.maxcompute.aliyun-inc.com/api">https://service.cn-hangzhou-intranet.maxcompute.aliyun-inc.com/api</a></p>
             */
            public Builder mcEndpoint(String mcEndpoint) {
                this.mcEndpoint = mcEndpoint;
                return this;
            }

            /**
             * <p>The endpoint used for Tunnel data transfer over the Alibaba Cloud product interconnect network.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://dt.cn-hangzhou-intranet.maxcompute.aliyun-inc.com">https://dt.cn-hangzhou-intranet.maxcompute.aliyun-inc.com</a></p>
             */
            public Builder tunnelEndpoint(String tunnelEndpoint) {
                this.tunnelEndpoint = tunnelEndpoint;
                return this;
            }

            public Classic build() {
                return new Classic(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListEndpointByRegionResponseBody} extends {@link TeaModel}
     *
     * <p>ListEndpointByRegionResponseBody</p>
     */
    public static class External extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mcEndpoint")
        private String mcEndpoint;

        @com.aliyun.core.annotation.NameInMap("tunnelEndpoint")
        private String tunnelEndpoint;

        private External(Builder builder) {
            this.mcEndpoint = builder.mcEndpoint;
            this.tunnelEndpoint = builder.tunnelEndpoint;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static External create() {
            return builder().build();
        }

        /**
         * @return mcEndpoint
         */
        public String getMcEndpoint() {
            return this.mcEndpoint;
        }

        /**
         * @return tunnelEndpoint
         */
        public String getTunnelEndpoint() {
            return this.tunnelEndpoint;
        }

        public static final class Builder {
            private String mcEndpoint; 
            private String tunnelEndpoint; 

            private Builder() {
            } 

            private Builder(External model) {
                this.mcEndpoint = model.mcEndpoint;
                this.tunnelEndpoint = model.tunnelEndpoint;
            } 

            /**
             * <p>The endpoint for public network access to the MaxCompute service.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://service.cn-hangzhou.maxcompute.aliyun.com/api">https://service.cn-hangzhou.maxcompute.aliyun.com/api</a></p>
             */
            public Builder mcEndpoint(String mcEndpoint) {
                this.mcEndpoint = mcEndpoint;
                return this;
            }

            /**
             * <p>The endpoint used for Tunnel data transfer over the Internet.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://dt.cn-hangzhou.maxcompute.aliyun.com">https://dt.cn-hangzhou.maxcompute.aliyun.com</a></p>
             */
            public Builder tunnelEndpoint(String tunnelEndpoint) {
                this.tunnelEndpoint = tunnelEndpoint;
                return this;
            }

            public External build() {
                return new External(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListEndpointByRegionResponseBody} extends {@link TeaModel}
     *
     * <p>ListEndpointByRegionResponseBody</p>
     */
    public static class Vpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mcEndpoint")
        private String mcEndpoint;

        @com.aliyun.core.annotation.NameInMap("tunnelEndpoint")
        private String tunnelEndpoint;

        private Vpc(Builder builder) {
            this.mcEndpoint = builder.mcEndpoint;
            this.tunnelEndpoint = builder.tunnelEndpoint;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Vpc create() {
            return builder().build();
        }

        /**
         * @return mcEndpoint
         */
        public String getMcEndpoint() {
            return this.mcEndpoint;
        }

        /**
         * @return tunnelEndpoint
         */
        public String getTunnelEndpoint() {
            return this.tunnelEndpoint;
        }

        public static final class Builder {
            private String mcEndpoint; 
            private String tunnelEndpoint; 

            private Builder() {
            } 

            private Builder(Vpc model) {
                this.mcEndpoint = model.mcEndpoint;
                this.tunnelEndpoint = model.tunnelEndpoint;
            } 

            /**
             * <p>The endpoint used to access the MaxCompute service over a VPC.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://service.cn-hangzhou-vpc.maxcompute.aliyun-inc.com/api">https://service.cn-hangzhou-vpc.maxcompute.aliyun-inc.com/api</a></p>
             */
            public Builder mcEndpoint(String mcEndpoint) {
                this.mcEndpoint = mcEndpoint;
                return this;
            }

            /**
             * <p>The endpoint used for Tunnel data transfer over a VPC.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://dt.cn-hangzhou-vpc.maxcompute.aliyun-inc.com">https://dt.cn-hangzhou-vpc.maxcompute.aliyun-inc.com</a></p>
             */
            public Builder tunnelEndpoint(String tunnelEndpoint) {
                this.tunnelEndpoint = tunnelEndpoint;
                return this;
            }

            public Vpc build() {
                return new Vpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListEndpointByRegionResponseBody} extends {@link TeaModel}
     *
     * <p>ListEndpointByRegionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("classic")
        private Classic classic;

        @com.aliyun.core.annotation.NameInMap("external")
        private External external;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("vpc")
        private Vpc vpc;

        private Data(Builder builder) {
            this.classic = builder.classic;
            this.external = builder.external;
            this.region = builder.region;
            this.vpc = builder.vpc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return classic
         */
        public Classic getClassic() {
            return this.classic;
        }

        /**
         * @return external
         */
        public External getExternal() {
            return this.external;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return vpc
         */
        public Vpc getVpc() {
            return this.vpc;
        }

        public static final class Builder {
            private Classic classic; 
            private External external; 
            private String region; 
            private Vpc vpc; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.classic = model.classic;
                this.external = model.external;
                this.region = model.region;
                this.vpc = model.vpc;
            } 

            /**
             * <p>The MaxCompute service and Tunnel endpoints for the Alibaba Cloud product interconnect network. The API retains the classic field name.</p>
             */
            public Builder classic(Classic classic) {
                this.classic = classic;
                return this;
            }

            /**
             * <p>The MaxCompute service and Tunnel endpoints for the Internet.</p>
             */
            public Builder external(External external) {
                this.external = external;
                return this;
            }

            /**
             * <p>The ID of the MaxCompute region to which these endpoints belong.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The MaxCompute service and Tunnel endpoints for Virtual Private Cloud (VPC).</p>
             */
            public Builder vpc(Vpc vpc) {
                this.vpc = vpc;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
