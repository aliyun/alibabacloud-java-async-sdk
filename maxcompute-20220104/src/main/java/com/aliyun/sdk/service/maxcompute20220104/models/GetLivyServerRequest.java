// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link GetLivyServerRequest} extends {@link RequestModel}
 *
 * <p>GetLivyServerRequest</p>
 */
public class GetLivyServerRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("livyServerName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String livyServerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("refresh_token")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean refreshToken;

    private GetLivyServerRequest(Builder builder) {
        super(builder);
        this.livyServerName = builder.livyServerName;
        this.refreshToken = builder.refreshToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLivyServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return livyServerName
     */
    public String getLivyServerName() {
        return this.livyServerName;
    }

    /**
     * @return refreshToken
     */
    public Boolean getRefreshToken() {
        return this.refreshToken;
    }

    public static final class Builder extends Request.Builder<GetLivyServerRequest, Builder> {
        private String livyServerName; 
        private Boolean refreshToken; 

        private Builder() {
            super();
        } 

        private Builder(GetLivyServerRequest request) {
            super(request);
            this.livyServerName = request.livyServerName;
            this.refreshToken = request.refreshToken;
        } 

        /**
         * <p>The name of the Livy server to query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>livy-demo</p>
         */
        public Builder livyServerName(String livyServerName) {
            this.putPathParameter("livyServerName", livyServerName);
            this.livyServerName = livyServerName;
            return this;
        }

        /**
         * <p>Specifies whether to refresh the access token of the Livy server. If you set this parameter to true, a new token is generated. If this parameter is omitted or set to false, the server is directly queried.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder refreshToken(Boolean refreshToken) {
            this.putQueryParameter("refresh_token", refreshToken);
            this.refreshToken = refreshToken;
            return this;
        }

        @Override
        public GetLivyServerRequest build() {
            return new GetLivyServerRequest(this);
        } 

    } 

}
