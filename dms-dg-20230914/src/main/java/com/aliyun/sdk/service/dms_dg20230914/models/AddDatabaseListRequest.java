// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms_dg20230914.models;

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
 * {@link AddDatabaseListRequest} extends {@link RequestModel}
 *
 * <p>AddDatabaseListRequest</p>
 */
public class AddDatabaseListRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DatabaseString")
    @com.aliyun.core.annotation.Validation(required = true)
    private String databaseString;

    private AddDatabaseListRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.databaseString = builder.databaseString;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddDatabaseListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return databaseString
     */
    public String getDatabaseString() {
        return this.databaseString;
    }

    public static final class Builder extends Request.Builder<AddDatabaseListRequest, Builder> {
        private String clientToken; 
        private String databaseString; 

        private Builder() {
            super();
        } 

        private Builder(AddDatabaseListRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.databaseString = request.databaseString;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request. The client generates the token. The token must be unique across different requests, is case-sensitive, and can be up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>ETnLKlblzczshOTUbOCzxxxx</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The information about the databases to be added.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;host&quot;:&quot;127.0.0.1&quot;,&quot;port&quot;:&quot;3306&quot;,&quot;gatewayId&quot;:&quot;dg-xsdasdasdas****&quot;}]</p>
         */
        public Builder databaseString(String databaseString) {
            this.putBodyParameter("DatabaseString", databaseString);
            this.databaseString = databaseString;
            return this;
        }

        @Override
        public AddDatabaseListRequest build() {
            return new AddDatabaseListRequest(this);
        } 

    } 

}
