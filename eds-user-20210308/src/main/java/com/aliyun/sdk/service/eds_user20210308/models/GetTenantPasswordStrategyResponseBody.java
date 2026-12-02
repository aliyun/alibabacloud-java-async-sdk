// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link GetTenantPasswordStrategyResponseBody} extends {@link TeaModel}
 *
 * <p>GetTenantPasswordStrategyResponseBody</p>
 */
public class GetTenantPasswordStrategyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AlternativeChars")
    private java.util.List<String> alternativeChars;

    @com.aliyun.core.annotation.NameInMap("PasswordLength")
    private String passwordLength;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetTenantPasswordStrategyResponseBody(Builder builder) {
        this.alternativeChars = builder.alternativeChars;
        this.passwordLength = builder.passwordLength;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetTenantPasswordStrategyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alternativeChars
     */
    public java.util.List<String> getAlternativeChars() {
        return this.alternativeChars;
    }

    /**
     * @return passwordLength
     */
    public String getPasswordLength() {
        return this.passwordLength;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<String> alternativeChars; 
        private String passwordLength; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetTenantPasswordStrategyResponseBody model) {
            this.alternativeChars = model.alternativeChars;
            this.passwordLength = model.passwordLength;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of alternative characters in the password policy.</p>
         */
        public Builder alternativeChars(java.util.List<String> alternativeChars) {
            this.alternativeChars = alternativeChars;
            return this;
        }

        /**
         * <p>The password length required by the password policy.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder passwordLength(String passwordLength) {
            this.passwordLength = passwordLength;
            return this;
        }

        /**
         * <p>The unique ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetTenantPasswordStrategyResponseBody build() {
            return new GetTenantPasswordStrategyResponseBody(this);
        } 

    } 

}
