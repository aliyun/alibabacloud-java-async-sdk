// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ims20190815.models;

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
 * {@link GetServiceCredentialRequest} extends {@link RequestModel}
 *
 * <p>GetServiceCredentialRequest</p>
 */
public class GetServiceCredentialRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ServiceCredentialId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String serviceCredentialId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserPrincipalName")
    private String userPrincipalName;

    private GetServiceCredentialRequest(Builder builder) {
        super(builder);
        this.serviceCredentialId = builder.serviceCredentialId;
        this.userPrincipalName = builder.userPrincipalName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetServiceCredentialRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return serviceCredentialId
     */
    public String getServiceCredentialId() {
        return this.serviceCredentialId;
    }

    /**
     * @return userPrincipalName
     */
    public String getUserPrincipalName() {
        return this.userPrincipalName;
    }

    public static final class Builder extends Request.Builder<GetServiceCredentialRequest, Builder> {
        private String serviceCredentialId; 
        private String userPrincipalName; 

        private Builder() {
            super();
        } 

        private Builder(GetServiceCredentialRequest request) {
            super(request);
            this.serviceCredentialId = request.serviceCredentialId;
            this.userPrincipalName = request.userPrincipalName;
        } 

        /**
         * <p>The ID of the service credential.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SC****************</p>
         */
        public Builder serviceCredentialId(String serviceCredentialId) {
            this.putQueryParameter("ServiceCredentialId", serviceCredentialId);
            this.serviceCredentialId = serviceCredentialId;
            return this;
        }

        /**
         * <p>The logon name of the Resource Access Management (RAM) user. If you do not specify this parameter, the service credential for the identity that invokes the API is retrieved.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:test@example.onaliyun.com">test@example.onaliyun.com</a></p>
         */
        public Builder userPrincipalName(String userPrincipalName) {
            this.putQueryParameter("UserPrincipalName", userPrincipalName);
            this.userPrincipalName = userPrincipalName;
            return this;
        }

        @Override
        public GetServiceCredentialRequest build() {
            return new GetServiceCredentialRequest(this);
        } 

    } 

}
