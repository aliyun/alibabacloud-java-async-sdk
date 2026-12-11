// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.vpc20160428.models;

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
 * {@link GetAvailableVSwitchCidrResponseBody} extends {@link TeaModel}
 *
 * <p>GetAvailableVSwitchCidrResponseBody</p>
 */
public class GetAvailableVSwitchCidrResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AvailableCidrs")
    private java.util.List<AvailableCidrs> availableCidrs;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private String totalCount;

    private GetAvailableVSwitchCidrResponseBody(Builder builder) {
        this.availableCidrs = builder.availableCidrs;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAvailableVSwitchCidrResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return availableCidrs
     */
    public java.util.List<AvailableCidrs> getAvailableCidrs() {
        return this.availableCidrs;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public String getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<AvailableCidrs> availableCidrs; 
        private String requestId; 
        private String totalCount; 

        private Builder() {
        } 

        private Builder(GetAvailableVSwitchCidrResponseBody model) {
            this.availableCidrs = model.availableCidrs;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of available vSwitch CIDR blocks.</p>
         */
        public Builder availableCidrs(java.util.List<AvailableCidrs> availableCidrs) {
            this.availableCidrs = availableCidrs;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>C6532AA8-D0F7-497F-A8EE-094126D441F5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(String totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public GetAvailableVSwitchCidrResponseBody build() {
            return new GetAvailableVSwitchCidrResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAvailableVSwitchCidrResponseBody} extends {@link TeaModel}
     *
     * <p>GetAvailableVSwitchCidrResponseBody</p>
     */
    public static class AvailableCidrs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CidrBlock")
        private String cidrBlock;

        @com.aliyun.core.annotation.NameInMap("IpamScopeId")
        private String ipamScopeId;

        private AvailableCidrs(Builder builder) {
            this.cidrBlock = builder.cidrBlock;
            this.ipamScopeId = builder.ipamScopeId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AvailableCidrs create() {
            return builder().build();
        }

        /**
         * @return cidrBlock
         */
        public String getCidrBlock() {
            return this.cidrBlock;
        }

        /**
         * @return ipamScopeId
         */
        public String getIpamScopeId() {
            return this.ipamScopeId;
        }

        public static final class Builder {
            private String cidrBlock; 
            private String ipamScopeId; 

            private Builder() {
            } 

            private Builder(AvailableCidrs model) {
                this.cidrBlock = model.cidrBlock;
                this.ipamScopeId = model.ipamScopeId;
            } 

            /**
             * <p>The available vSwitch CIDR block.</p>
             * 
             * <strong>example:</strong>
             * <p>172.16.0.0/24</p>
             */
            public Builder cidrBlock(String cidrBlock) {
                this.cidrBlock = cidrBlock;
                return this;
            }

            /**
             * <p>The instance ID of the IPAM applicable scope.</p>
             * <p>If the specified VPC is in an IPAM applicable scope where vSwitch conflict detection is enabled, this information is included in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>ipam-scope-glfmcyldpm8lsy****</p>
             */
            public Builder ipamScopeId(String ipamScopeId) {
                this.ipamScopeId = ipamScopeId;
                return this;
            }

            public AvailableCidrs build() {
                return new AvailableCidrs(this);
            } 

        } 

    }
}
