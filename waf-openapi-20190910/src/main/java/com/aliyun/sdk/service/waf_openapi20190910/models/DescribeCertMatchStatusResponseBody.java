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
 * {@link DescribeCertMatchStatusResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeCertMatchStatusResponseBody</p>
 */
public class DescribeCertMatchStatusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MatchStatus")
    private Boolean matchStatus;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeCertMatchStatusResponseBody(Builder builder) {
        this.matchStatus = builder.matchStatus;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeCertMatchStatusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return matchStatus
     */
    public Boolean getMatchStatus() {
        return this.matchStatus;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean matchStatus; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeCertMatchStatusResponseBody model) {
            this.matchStatus = model.matchStatus;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether the certificate and private key match.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder matchStatus(Boolean matchStatus) {
            this.matchStatus = matchStatus;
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

        public DescribeCertMatchStatusResponseBody build() {
            return new DescribeCertMatchStatusResponseBody(this);
        } 

    } 

}
