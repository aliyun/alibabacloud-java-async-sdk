// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210220.models;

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
 * {@link ClientUserLogoutRequest} extends {@link RequestModel}
 *
 * <p>ClientUserLogoutRequest</p>
 */
public class ClientUserLogoutRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientId")
    private String clientId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LoginToken")
    private String loginToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProfileRegion")
    private String profileRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SessionId")
    private String sessionId;

    private ClientUserLogoutRequest(Builder builder) {
        super(builder);
        this.clientId = builder.clientId;
        this.loginToken = builder.loginToken;
        this.officeSiteId = builder.officeSiteId;
        this.profileRegion = builder.profileRegion;
        this.sessionId = builder.sessionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ClientUserLogoutRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientId
     */
    public String getClientId() {
        return this.clientId;
    }

    /**
     * @return loginToken
     */
    public String getLoginToken() {
        return this.loginToken;
    }

    /**
     * @return officeSiteId
     */
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    /**
     * @return profileRegion
     */
    public String getProfileRegion() {
        return this.profileRegion;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    public static final class Builder extends Request.Builder<ClientUserLogoutRequest, Builder> {
        private String clientId; 
        private String loginToken; 
        private String officeSiteId; 
        private String profileRegion; 
        private String sessionId; 

        private Builder() {
            super();
        } 

        private Builder(ClientUserLogoutRequest request) {
            super(request);
            this.clientId = request.clientId;
            this.loginToken = request.loginToken;
            this.officeSiteId = request.officeSiteId;
            this.profileRegion = request.profileRegion;
            this.sessionId = request.sessionId;
        } 

        /**
         * <p>The client ID.</p>
         * 
         * <strong>example:</strong>
         * <p>eac19bef-1e45-4190-a03a-4ea74b****</p>
         */
        public Builder clientId(String clientId) {
            this.putQueryParameter("ClientId", clientId);
            this.clientId = clientId;
            return this;
        }

        /**
         * <p>The logon token. This parameter is required. If this parameter is not specified or is left empty, the API returns InvalidParameter.loginToken (HTTP 400). You can call the GetLoginToken or GetStsToken operation to obtain a valid credential.</p>
         * 
         * <strong>example:</strong>
         * <p>v22369636c721ba6b3ddb1683341016775c3f63e4d0e78f120f9a0544ed826b7af7daf747c402f0d0730b52f451b70****</p>
         */
        public Builder loginToken(String loginToken) {
            this.putQueryParameter("LoginToken", loginToken);
            this.loginToken = loginToken;
            return this;
        }

        /**
         * <p>The office network ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong+dir-643067****</p>
         */
        public Builder officeSiteId(String officeSiteId) {
            this.putQueryParameter("OfficeSiteId", officeSiteId);
            this.officeSiteId = officeSiteId;
            return this;
        }

        /**
         * <p>The site to which the account belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn_hangzhou</p>
         */
        public Builder profileRegion(String profileRegion) {
            this.putQueryParameter("ProfileRegion", profileRegion);
            this.profileRegion = profileRegion;
            return this;
        }

        /**
         * <p>The ID of the logon session.</p>
         * 
         * <strong>example:</strong>
         * <p>597e869d-ea14-4b83-9490-714f68****</p>
         */
        public Builder sessionId(String sessionId) {
            this.putQueryParameter("SessionId", sessionId);
            this.sessionId = sessionId;
            return this;
        }

        @Override
        public ClientUserLogoutRequest build() {
            return new ClientUserLogoutRequest(this);
        } 

    } 

}
