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
 * {@link DescribeDomainNamesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDomainNamesResponseBody</p>
 */
public class DescribeDomainNamesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DomainNames")
    private DomainNames domainNames;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeDomainNamesResponseBody(Builder builder) {
        this.domainNames = builder.domainNames;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDomainNamesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domainNames
     */
    public DomainNames getDomainNames() {
        return this.domainNames;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private DomainNames domainNames; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeDomainNamesResponseBody model) {
            this.domainNames = model.domainNames;
            this.requestId = model.requestId;
        } 

        /**
         * DomainNames.
         */
        public Builder domainNames(DomainNames domainNames) {
            this.domainNames = domainNames;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeDomainNamesResponseBody build() {
            return new DescribeDomainNamesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeDomainNamesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeDomainNamesResponseBody</p>
     */
    public static class DomainNames extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DomainName")
        private java.util.List<String> domainName;

        private DomainNames(Builder builder) {
            this.domainName = builder.domainName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DomainNames create() {
            return builder().build();
        }

        /**
         * @return domainName
         */
        public java.util.List<String> getDomainName() {
            return this.domainName;
        }

        public static final class Builder {
            private java.util.List<String> domainName; 

            private Builder() {
            } 

            private Builder(DomainNames model) {
                this.domainName = model.domainName;
            } 

            /**
             * DomainName.
             */
            public Builder domainName(java.util.List<String> domainName) {
                this.domainName = domainName;
                return this;
            }

            public DomainNames build() {
                return new DomainNames(this);
            } 

        } 

    }
}
