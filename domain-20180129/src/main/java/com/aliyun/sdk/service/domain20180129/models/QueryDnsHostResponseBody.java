// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.domain20180129.models;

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
 * {@link QueryDnsHostResponseBody} extends {@link TeaModel}
 *
 * <p>QueryDnsHostResponseBody</p>
 */
public class QueryDnsHostResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DnsHostList")
    private java.util.List<DnsHostList> dnsHostList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private QueryDnsHostResponseBody(Builder builder) {
        this.dnsHostList = builder.dnsHostList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryDnsHostResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dnsHostList
     */
    public java.util.List<DnsHostList> getDnsHostList() {
        return this.dnsHostList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<DnsHostList> dnsHostList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryDnsHostResponseBody model) {
            this.dnsHostList = model.dnsHostList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The DNS host information.</p>
         */
        public Builder dnsHostList(java.util.List<DnsHostList> dnsHostList) {
            this.dnsHostList = dnsHostList;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>18A313DD-3AF3-40AA-84F9-56BA45DC511F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public QueryDnsHostResponseBody build() {
            return new QueryDnsHostResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryDnsHostResponseBody} extends {@link TeaModel}
     *
     * <p>QueryDnsHostResponseBody</p>
     */
    public static class DnsHostList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DnsName")
        private String dnsName;

        @com.aliyun.core.annotation.NameInMap("IpList")
        private java.util.List<String> ipList;

        private DnsHostList(Builder builder) {
            this.dnsName = builder.dnsName;
            this.ipList = builder.ipList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DnsHostList create() {
            return builder().build();
        }

        /**
         * @return dnsName
         */
        public String getDnsName() {
            return this.dnsName;
        }

        /**
         * @return ipList
         */
        public java.util.List<String> getIpList() {
            return this.ipList;
        }

        public static final class Builder {
            private String dnsName; 
            private java.util.List<String> ipList; 

            private Builder() {
            } 

            private Builder(DnsHostList model) {
                this.dnsName = model.dnsName;
                this.ipList = model.ipList;
            } 

            /**
             * <p>The DNS name.</p>
             * 
             * <strong>example:</strong>
             * <p>ns3</p>
             */
            public Builder dnsName(String dnsName) {
                this.dnsName = dnsName;
                return this;
            }

            /**
             * <p>The list of IP addresses corresponding to the DNS host.</p>
             */
            public Builder ipList(java.util.List<String> ipList) {
                this.ipList = ipList;
                return this;
            }

            public DnsHostList build() {
                return new DnsHostList(this);
            } 

        } 

    }
}
