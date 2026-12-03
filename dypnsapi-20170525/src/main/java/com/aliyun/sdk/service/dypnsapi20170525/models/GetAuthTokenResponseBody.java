// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dypnsapi20170525.models;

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
 * {@link GetAuthTokenResponseBody} extends {@link TeaModel}
 *
 * <p>GetAuthTokenResponseBody</p>
 */
public class GetAuthTokenResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TokenInfo")
    private TokenInfo tokenInfo;

    private GetAuthTokenResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.tokenInfo = builder.tokenInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAuthTokenResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return tokenInfo
     */
    public TokenInfo getTokenInfo() {
        return this.tokenInfo;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private TokenInfo tokenInfo; 

        private Builder() {
        } 

        private Builder(GetAuthTokenResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.tokenInfo = model.tokenInfo;
        } 

        /**
         * <p>The status code.</p>
         * <ul>
         * <li><p>A value of OK indicates that the request is successful.</p>
         * </li>
         * <li><p>For other error codes, see <a href="https://help.aliyun.com/document_detail/85198.html">Server API response codes</a>.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The description of the status code.</p>
         * 
         * <strong>example:</strong>
         * <p>The request is successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8906582E-6722</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The struct.</p>
         */
        public Builder tokenInfo(TokenInfo tokenInfo) {
            this.tokenInfo = tokenInfo;
            return this;
        }

        public GetAuthTokenResponseBody build() {
            return new GetAuthTokenResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAuthTokenResponseBody} extends {@link TeaModel}
     *
     * <p>GetAuthTokenResponseBody</p>
     */
    public static class TokenInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessToken")
        private String accessToken;

        @com.aliyun.core.annotation.NameInMap("JwtToken")
        private String jwtToken;

        private TokenInfo(Builder builder) {
            this.accessToken = builder.accessToken;
            this.jwtToken = builder.jwtToken;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TokenInfo create() {
            return builder().build();
        }

        /**
         * @return accessToken
         */
        public String getAccessToken() {
            return this.accessToken;
        }

        /**
         * @return jwtToken
         */
        public String getJwtToken() {
            return this.jwtToken;
        }

        public static final class Builder {
            private String accessToken; 
            private String jwtToken; 

            private Builder() {
            } 

            private Builder(TokenInfo model) {
                this.accessToken = model.accessToken;
                this.jwtToken = model.jwtToken;
            } 

            /**
             * <p>The business authentication token.</p>
             * <blockquote>
             * <p>The AccessToken is valid for 10 minutes and can be reused within the validity period.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>agag****</p>
             */
            public Builder accessToken(String accessToken) {
                this.accessToken = accessToken;
                return this;
            }

            /**
             * <p>The API authentication token.</p>
             * <blockquote>
             * <p>The JwtToken is valid for 1 hour and can be reused within the validity period.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>aweghd****</p>
             */
            public Builder jwtToken(String jwtToken) {
                this.jwtToken = jwtToken;
                return this;
            }

            public TokenInfo build() {
                return new TokenInfo(this);
            } 

        } 

    }
}
