// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aligenieoauth2_1_0.models;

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
 * {@link OAuth2TokenEndpointResponseBody} extends {@link TeaModel}
 *
 * <p>OAuth2TokenEndpointResponseBody</p>
 */
public class OAuth2TokenEndpointResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessToken")
    private String accessToken;

    @com.aliyun.core.annotation.NameInMap("ExpiresIn")
    private Long expiresIn;

    @com.aliyun.core.annotation.NameInMap("RefreshToken")
    private String refreshToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Scope")
    private String scope;

    @com.aliyun.core.annotation.NameInMap("TokenType")
    private String tokenType;

    private OAuth2TokenEndpointResponseBody(Builder builder) {
        this.accessToken = builder.accessToken;
        this.expiresIn = builder.expiresIn;
        this.refreshToken = builder.refreshToken;
        this.requestId = builder.requestId;
        this.scope = builder.scope;
        this.tokenType = builder.tokenType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OAuth2TokenEndpointResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessToken
     */
    public String getAccessToken() {
        return this.accessToken;
    }

    /**
     * @return expiresIn
     */
    public Long getExpiresIn() {
        return this.expiresIn;
    }

    /**
     * @return refreshToken
     */
    public String getRefreshToken() {
        return this.refreshToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scope
     */
    public String getScope() {
        return this.scope;
    }

    /**
     * @return tokenType
     */
    public String getTokenType() {
        return this.tokenType;
    }

    public static final class Builder {
        private String accessToken; 
        private Long expiresIn; 
        private String refreshToken; 
        private String requestId; 
        private String scope; 
        private String tokenType; 

        private Builder() {
        } 

        private Builder(OAuth2TokenEndpointResponseBody model) {
            this.accessToken = model.accessToken;
            this.expiresIn = model.expiresIn;
            this.refreshToken = model.refreshToken;
            this.requestId = model.requestId;
            this.scope = model.scope;
            this.tokenType = model.tokenType;
        } 

        /**
         * <p>The token issued by Tmall Genie to your application.</p>
         * 
         * <strong>example:</strong>
         * <p>UJMiksSwuMJvwXrJLULMykSw6qZ6VqaxOkN4qd5cW1Q4HhsLxvUR5xVOIv1WB3br5LoP20lPa8xiYLSMbt8JqHACXdSdw7fNkhRTIHnadxWW5jfDg7BELUB0FcFfPiv0</p>
         */
        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        /**
         * <p>The remaining lifecycle of the access token, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>604799</p>
         */
        public Builder expiresIn(Long expiresIn) {
            this.expiresIn = expiresIn;
            return this;
        }

        /**
         * <p>A token that can be used to obtain a new access token.</p>
         * 
         * <strong>example:</strong>
         * <p>zsEcmaUeb8-NZW4IIUDD7qdgBNflrj6fH8BXJYbW9iXihZTgvbcr1_utC9p5HJLn_lXVwhfivBTgUQZBCGvGl5lxqaxFhmFtt-OrBduFQKL9x8p2lpEMKlxuKHZZZJ3A</p>
         */
        public Builder refreshToken(String refreshToken) {
            this.refreshToken = refreshToken;
            return this;
        }

        /**
         * <p>Request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>4070039E-5822-1F32-9295-1D2883E48BA5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The permission scope granted by the access_token, represented as a space-separated list of case-sensitive strings.</p>
         * 
         * <strong>example:</strong>
         * <p>aligenie:user:basic:read aligenie:iot:scene:read</p>
         */
        public Builder scope(String scope) {
            this.scope = scope;
            return this;
        }

        /**
         * <p>The type of the returned token. Currently, the value of this field is always set to Bearer.</p>
         * 
         * <strong>example:</strong>
         * <p>Bearer</p>
         */
        public Builder tokenType(String tokenType) {
            this.tokenType = tokenType;
            return this;
        }

        public OAuth2TokenEndpointResponseBody build() {
            return new OAuth2TokenEndpointResponseBody(this);
        } 

    } 

}
