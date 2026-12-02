// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DeleteSecurityGroupMappingRequest} extends {@link RequestModel}
 *
 * <p>DeleteSecurityGroupMappingRequest</p>
 */
public class DeleteSecurityGroupMappingRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecurityGroupMappingId")
    private String securityGroupMappingId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SiteScopeType")
    private String siteScopeType;

    private DeleteSecurityGroupMappingRequest(Builder builder) {
        super(builder);
        this.securityGroupMappingId = builder.securityGroupMappingId;
        this.sitePairId = builder.sitePairId;
        this.siteScopeType = builder.siteScopeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSecurityGroupMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return securityGroupMappingId
     */
    public String getSecurityGroupMappingId() {
        return this.securityGroupMappingId;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    /**
     * @return siteScopeType
     */
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

    public static final class Builder extends Request.Builder<DeleteSecurityGroupMappingRequest, Builder> {
        private String securityGroupMappingId; 
        private String sitePairId; 
        private String siteScopeType; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSecurityGroupMappingRequest request) {
            super(request);
            this.securityGroupMappingId = request.securityGroupMappingId;
            this.sitePairId = request.sitePairId;
            this.siteScopeType = request.siteScopeType;
        } 

        /**
         * <p>The ID of the security group mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>nm-000s6m4oayoga6446ago</p>
         */
        public Builder securityGroupMappingId(String securityGroupMappingId) {
            this.putBodyParameter("SecurityGroupMappingId", securityGroupMappingId);
            this.securityGroupMappingId = securityGroupMappingId;
            return this;
        }

        /**
         * <p>The ID of the site pair.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putBodyParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        /**
         * <p>The resource mapping type. Valid values:</p>
         * <ul>
         * <li>DR: production to disaster recovery</li>
         * <li>DRILL: production to drill</li>
         * <li>PRODUCT: non-cloud to Alibaba Cloud
         * Default value: DR.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        public Builder siteScopeType(String siteScopeType) {
            this.putBodyParameter("SiteScopeType", siteScopeType);
            this.siteScopeType = siteScopeType;
            return this;
        }

        @Override
        public DeleteSecurityGroupMappingRequest build() {
            return new DeleteSecurityGroupMappingRequest(this);
        } 

    } 

}
