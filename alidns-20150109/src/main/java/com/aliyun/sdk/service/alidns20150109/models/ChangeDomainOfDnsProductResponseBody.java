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
 * {@link ChangeDomainOfDnsProductResponseBody} extends {@link TeaModel}
 *
 * <p>ChangeDomainOfDnsProductResponseBody</p>
 */
public class ChangeDomainOfDnsProductResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OriginalDomain")
    private String originalDomain;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ChangeDomainOfDnsProductResponseBody(Builder builder) {
        this.originalDomain = builder.originalDomain;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChangeDomainOfDnsProductResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return originalDomain
     */
    public String getOriginalDomain() {
        return this.originalDomain;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String originalDomain; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ChangeDomainOfDnsProductResponseBody model) {
            this.originalDomain = model.originalDomain;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The originally bound domain name. If this value is empty, it indicates the first binding.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder originalDomain(String originalDomain) {
            this.originalDomain = originalDomain;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ChangeDomainOfDnsProductResponseBody build() {
            return new ChangeDomainOfDnsProductResponseBody(this);
        } 

    } 

}
