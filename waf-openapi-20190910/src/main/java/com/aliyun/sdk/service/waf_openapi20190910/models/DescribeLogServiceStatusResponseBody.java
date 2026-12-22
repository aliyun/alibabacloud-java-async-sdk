// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeLogServiceStatusResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeLogServiceStatusResponseBody</p>
 */
public class DescribeLogServiceStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DomainStatus")
    private java.util.List<DomainStatus> domainStatus;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeLogServiceStatusResponseBody(Builder builder) {
        this.domainStatus = builder.domainStatus;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeLogServiceStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domainStatus
     */
    public java.util.List<DomainStatus> getDomainStatus() {
        return this.domainStatus;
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
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<DomainStatus> domainStatus; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeLogServiceStatusResponseBody model) {
            this.domainStatus = model.domainStatus;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The log collection status of the domain names, indicating whether log collection is enabled.</p>
         */
        public Builder domainStatus(java.util.List<DomainStatus> domainStatus) {
            this.domainStatus = domainStatus;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-6B19****5EB0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of returned entries.</p>
         * 
         * <strong>example:</strong>
         * <p>63</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeLogServiceStatusResponseBody build() {
            return new DescribeLogServiceStatusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeLogServiceStatusResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeLogServiceStatusResponseBody</p>
     */
    public static class DomainStatus extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Domain")
        private String domain;

        @com.aliyun.core.annotation.NameInMap("SlsLogActive")
        private Integer slsLogActive;

        private DomainStatus(Builder builder) {
            this.domain = builder.domain;
            this.slsLogActive = builder.slsLogActive;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DomainStatus create() {
            return builder().build();
        }

        /**
         * @return domain
         */
        public String getDomain() {
            return this.domain;
        }

        /**
         * @return slsLogActive
         */
        public Integer getSlsLogActive() {
            return this.slsLogActive;
        }

        public static final class Builder {
            private String domain; 
            private Integer slsLogActive; 

            private Builder() {
            } 

            private Builder(DomainStatus model) {
                this.domain = model.domain;
                this.slsLogActive = model.slsLogActive;
            } 

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.aliyun.com">www.aliyun.com</a></p>
             */
            public Builder domain(String domain) {
                this.domain = domain;
                return this;
            }

            /**
             * <p>Indicates whether log collection is enabled for the domain name. Valid values:</p>
             * <ul>
             * <li><strong>1</strong>: enabled.</li>
             * <li><strong>0</strong>: disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder slsLogActive(Integer slsLogActive) {
                this.slsLogActive = slsLogActive;
                return this;
            }

            public DomainStatus build() {
                return new DomainStatus(this);
            } 

        } 

    }
}
