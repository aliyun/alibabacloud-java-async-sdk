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
 * {@link DeleteSamlIdpMetadataRequest} extends {@link RequestModel}
 *
 * <p>DeleteSamlIdpMetadataRequest</p>
 */
public class DeleteSamlIdpMetadataRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IdpId")
    private String idpId;

    private DeleteSamlIdpMetadataRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.idpId = builder.idpId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSamlIdpMetadataRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return idpId
     */
    public String getIdpId() {
        return this.idpId;
    }

    public static final class Builder extends Request.Builder<DeleteSamlIdpMetadataRequest, Builder> {
        private String businessChannel; 
        private String idpId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSamlIdpMetadataRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.idpId = request.idpId;
        } 

        /**
         * <p>The business channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putBodyParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The ID of the SAML identity source whose metadata you want to delete.</p>
         * 
         * <strong>example:</strong>
         * <p>idp-hlyexfvwert9m8****</p>
         */
        public Builder idpId(String idpId) {
            this.putBodyParameter("IdpId", idpId);
            this.idpId = idpId;
            return this;
        }

        @Override
        public DeleteSamlIdpMetadataRequest build() {
            return new DeleteSamlIdpMetadataRequest(this);
        } 

    } 

}
