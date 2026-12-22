// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DescribePdnsAccountSummaryResponseBody} extends {@link TeaModel}
 *
 * <p>DescribePdnsAccountSummaryResponseBody</p>
 */
public class DescribePdnsAccountSummaryResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribePdnsAccountSummaryResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribePdnsAccountSummaryResponseBody create() {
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

        private Builder(DescribePdnsAccountSummaryResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The overview of Public DNS user data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The unique request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribePdnsAccountSummaryResponseBody build() {
            return new DescribePdnsAccountSummaryResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribePdnsAccountSummaryResponseBody} extends {@link TeaModel}
     *
     * <p>DescribePdnsAccountSummaryResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DomainCount")
        private Long domainCount;

        @com.aliyun.core.annotation.NameInMap("HttpCount")
        private Long httpCount;

        @com.aliyun.core.annotation.NameInMap("HttpsCount")
        private Long httpsCount;

        @com.aliyun.core.annotation.NameInMap("SubDomainCount")
        private Long subDomainCount;

        @com.aliyun.core.annotation.NameInMap("ThreatCount")
        private Long threatCount;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Long totalCount;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private Long userId;

        private Data(Builder builder) {
            this.domainCount = builder.domainCount;
            this.httpCount = builder.httpCount;
            this.httpsCount = builder.httpsCount;
            this.subDomainCount = builder.subDomainCount;
            this.threatCount = builder.threatCount;
            this.totalCount = builder.totalCount;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return domainCount
         */
        public Long getDomainCount() {
            return this.domainCount;
        }

        /**
         * @return httpCount
         */
        public Long getHttpCount() {
            return this.httpCount;
        }

        /**
         * @return httpsCount
         */
        public Long getHttpsCount() {
            return this.httpsCount;
        }

        /**
         * @return subDomainCount
         */
        public Long getSubDomainCount() {
            return this.subDomainCount;
        }

        /**
         * @return threatCount
         */
        public Long getThreatCount() {
            return this.threatCount;
        }

        /**
         * @return totalCount
         */
        public Long getTotalCount() {
            return this.totalCount;
        }

        /**
         * @return userId
         */
        public Long getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private Long domainCount; 
            private Long httpCount; 
            private Long httpsCount; 
            private Long subDomainCount; 
            private Long threatCount; 
            private Long totalCount; 
            private Long userId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.domainCount = model.domainCount;
                this.httpCount = model.httpCount;
                this.httpsCount = model.httpsCount;
                this.subDomainCount = model.subDomainCount;
                this.threatCount = model.threatCount;
                this.totalCount = model.totalCount;
                this.userId = model.userId;
            } 

            /**
             * <p>The number of domain names.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder domainCount(Long domainCount) {
                this.domainCount = domainCount;
                return this;
            }

            /**
             * <p>The number of HTTP requests.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder httpCount(Long httpCount) {
                this.httpCount = httpCount;
                return this;
            }

            /**
             * <p>The number of HTTPS requests.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder httpsCount(Long httpsCount) {
                this.httpsCount = httpsCount;
                return this;
            }

            /**
             * <p>The number of subdomains.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder subDomainCount(Long subDomainCount) {
                this.subDomainCount = subDomainCount;
                return this;
            }

            /**
             * <p>The number of threats.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder threatCount(Long threatCount) {
                this.threatCount = threatCount;
                return this;
            }

            /**
             * <p>The total number of requests.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder totalCount(Long totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            /**
             * <p>The Alibaba Cloud account ID.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder userId(Long userId) {
                this.userId = userId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
