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
 * {@link OperateThirdAppSecretsResponseBody} extends {@link TeaModel}
 *
 * <p>OperateThirdAppSecretsResponseBody</p>
 */
public class OperateThirdAppSecretsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Secret")
    private String secret;

    private OperateThirdAppSecretsResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.secret = builder.secret;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperateThirdAppSecretsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return secret
     */
    public String getSecret() {
        return this.secret;
    }

    public static final class Builder {
        private String requestId; 
        private String secret; 

        private Builder() {
        } 

        private Builder(OperateThirdAppSecretsResponseBody model) {
            this.requestId = model.requestId;
            this.secret = model.secret;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The third-party application key returned by this operation.</p>
         * 
         * <strong>example:</strong>
         * <p>a1B2************************z9Y8</p>
         */
        public Builder secret(String secret) {
            this.secret = secret;
            return this;
        }

        public OperateThirdAppSecretsResponseBody build() {
            return new OperateThirdAppSecretsResponseBody(this);
        } 

    } 

}
