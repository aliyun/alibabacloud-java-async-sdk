// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link GetP2PTokenResponseBody} extends {@link TeaModel}
 *
 * <p>GetP2PTokenResponseBody</p>
 */
public class GetP2PTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("P2PToken")
    private String p2PToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetP2PTokenResponseBody(Builder builder) {
        this.p2PToken = builder.p2PToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetP2PTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return p2PToken
     */
    public String getP2PToken() {
        return this.p2PToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String p2PToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetP2PTokenResponseBody model) {
            this.p2PToken = model.p2PToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The short-lived P2P credential, which is valid for 10 minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef</p>
         */
        public Builder p2PToken(String p2PToken) {
            this.p2PToken = p2PToken;
            return this;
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

        public GetP2PTokenResponseBody build() {
            return new GetP2PTokenResponseBody(this);
        } 

    } 

}
