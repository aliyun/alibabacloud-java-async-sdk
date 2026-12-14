// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam_developerapi20220225.models;

import com.aliyun.sdk.gateway.eiam.dev.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.eiam.dev.models.*;

/**
 * 
 * {@link ObtainJwtAuthenticationTokenByDerivedShortTokenRequest} extends {@link RequestModel}
 *
 * <p>ObtainJwtAuthenticationTokenByDerivedShortTokenRequest</p>
 */
public class ObtainJwtAuthenticationTokenByDerivedShortTokenRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("instanceId")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 64)
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("derivedShortToken")
    @com.aliyun.core.annotation.Validation(required = true)
    private String derivedShortToken;

    private ObtainJwtAuthenticationTokenByDerivedShortTokenRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.instanceId = builder.instanceId;
        this.derivedShortToken = builder.derivedShortToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObtainJwtAuthenticationTokenByDerivedShortTokenRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return derivedShortToken
     */
    public String getDerivedShortToken() {
        return this.derivedShortToken;
    }

    public static final class Builder extends Request.Builder<ObtainJwtAuthenticationTokenByDerivedShortTokenRequest, Builder> {
        private String regionId; 
        private String instanceId; 
        private String derivedShortToken; 

        private Builder() {
            super();
        } 

        private Builder(ObtainJwtAuthenticationTokenByDerivedShortTokenRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.instanceId = request.instanceId;
            this.derivedShortToken = request.derivedShortToken;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The plaintext of the derived short token for the JWT authentication token.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-Nx2vzxxxxxxxxxxxxxxxxx</p>
         */
        public Builder derivedShortToken(String derivedShortToken) {
            this.putBodyParameter("derivedShortToken", derivedShortToken);
            this.derivedShortToken = derivedShortToken;
            return this;
        }

        @Override
        public ObtainJwtAuthenticationTokenByDerivedShortTokenRequest build() {
            return new ObtainJwtAuthenticationTokenByDerivedShortTokenRequest(this);
        } 

    } 

}
