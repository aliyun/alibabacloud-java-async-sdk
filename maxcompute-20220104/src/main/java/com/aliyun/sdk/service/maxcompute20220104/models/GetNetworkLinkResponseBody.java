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
 * {@link GetNetworkLinkResponseBody} extends {@link TeaModel}
 *
 * <p>GetNetworkLinkResponseBody</p>
 */
public class GetNetworkLinkResponseBody extends TeaModel {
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

    private GetNetworkLinkResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetNetworkLinkResponseBody create() {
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

        private Builder(GetNetworkLinkResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The business data of the network connectivity.</p>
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
         * <p>The HTTP status code of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The unique identifier of the API request. You can use this ID to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>0be3e0aa16667684362147582e038f</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetNetworkLinkResponseBody build() {
            return new GetNetworkLinkResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetNetworkLinkResponseBody} extends {@link TeaModel}
     *
     * <p>GetNetworkLinkResponseBody</p>
     */
    public static class PassthroughProperties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("securityGroup")
        private String securityGroup;

        @com.aliyun.core.annotation.NameInMap("vSwitchId")
        private String vSwitchId;

        private PassthroughProperties(Builder builder) {
            this.securityGroup = builder.securityGroup;
            this.vSwitchId = builder.vSwitchId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PassthroughProperties create() {
            return builder().build();
        }

        /**
         * @return securityGroup
         */
        public String getSecurityGroup() {
            return this.securityGroup;
        }

        /**
         * @return vSwitchId
         */
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public static final class Builder {
            private String securityGroup; 
            private String vSwitchId; 

            private Builder() {
            } 

            private Builder(PassthroughProperties model) {
                this.securityGroup = model.securityGroup;
                this.vSwitchId = model.vSwitchId;
            } 

            /**
             * <p>The ID of the security group used by the passthrough connection.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-2ze9v7m3p6k8x4t1s2ab</p>
             */
            public Builder securityGroup(String securityGroup) {
                this.securityGroup = securityGroup;
                return this;
            }

            /**
             * <p>The ID of the vSwitch used by the passthrough connection.</p>
             * 
             * <strong>example:</strong>
             * <p>vsw-2ze9v7m3p6k8x4t1s2ab</p>
             */
            public Builder vSwitchId(String vSwitchId) {
                this.vSwitchId = vSwitchId;
                return this;
            }

            public PassthroughProperties build() {
                return new PassthroughProperties(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetNetworkLinkResponseBody} extends {@link TeaModel}
     *
     * <p>GetNetworkLinkResponseBody</p>
     */
    public static class ReverseaccessProperties extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("target")
        private String target;

        @com.aliyun.core.annotation.NameInMap("zoneId")
        private String zoneId;

        private ReverseaccessProperties(Builder builder) {
            this.target = builder.target;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReverseaccessProperties create() {
            return builder().build();
        }

        /**
         * @return target
         */
        public String getTarget() {
            return this.target;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String target; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(ReverseaccessProperties model) {
                this.target = model.target;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The destination IP address or domain name and port for reverse access. Multiple destinations are separated by semicolons.</p>
             * 
             * <strong>example:</strong>
             * <p>192.0.2.10:443</p>
             */
            public Builder target(String target) {
                this.target = target;
                return this;
            }

            /**
             * <p>The active zone ID of the reverse access network connectivity.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing-a</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public ReverseaccessProperties build() {
                return new ReverseaccessProperties(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetNetworkLinkResponseBody} extends {@link TeaModel}
     *
     * <p>GetNetworkLinkResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("passthroughProperties")
        private PassthroughProperties passthroughProperties;

        @com.aliyun.core.annotation.NameInMap("region")
        private String region;

        @com.aliyun.core.annotation.NameInMap("reverseaccessProperties")
        private ReverseaccessProperties reverseaccessProperties;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("vpcId")
        private String vpcId;

        private Data(Builder builder) {
            this.createTime = builder.createTime;
            this.name = builder.name;
            this.passthroughProperties = builder.passthroughProperties;
            this.region = builder.region;
            this.reverseaccessProperties = builder.reverseaccessProperties;
            this.status = builder.status;
            this.type = builder.type;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return passthroughProperties
         */
        public PassthroughProperties getPassthroughProperties() {
            return this.passthroughProperties;
        }

        /**
         * @return region
         */
        public String getRegion() {
            return this.region;
        }

        /**
         * @return reverseaccessProperties
         */
        public ReverseaccessProperties getReverseaccessProperties() {
            return this.reverseaccessProperties;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private Long createTime; 
            private String name; 
            private PassthroughProperties passthroughProperties; 
            private String region; 
            private ReverseaccessProperties reverseaccessProperties; 
            private String status; 
            private String type; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.createTime = model.createTime;
                this.name = model.name;
                this.passthroughProperties = model.passthroughProperties;
                this.region = model.region;
                this.reverseaccessProperties = model.reverseaccessProperties;
                this.status = model.status;
                this.type = model.type;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The creation time of the network connectivity. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1661914382000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The name of the network connectivity.</p>
             * 
             * <strong>example:</strong>
             * <p>analytics-vpc-link</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The network configurations of the passthrough network connectivity, including the vSwitch and security group.</p>
             */
            public Builder passthroughProperties(PassthroughProperties passthroughProperties) {
                this.passthroughProperties = passthroughProperties;
                return this;
            }

            /**
             * <p>The region ID of the network connectivity.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder region(String region) {
                this.region = region;
                return this;
            }

            /**
             * <p>The configurations of the reverse access network connectivity, including the destination address and active zone.</p>
             */
            public Builder reverseaccessProperties(ReverseaccessProperties reverseaccessProperties) {
                this.reverseaccessProperties = reverseaccessProperties;
                return this;
            }

            /**
             * <p>The current status of the network connectivity.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of the network connectivity, such as PASSTHROUGH or reverse access (REVERSEACCESS).</p>
             * 
             * <strong>example:</strong>
             * <p>PASSTHROUGH</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The ID of the VPC associated with the network connectivity.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-2ze9v7m3p6k8x4t1s2ab</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
