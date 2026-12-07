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
 * {@link StopSyncRequest} extends {@link RequestModel}
 *
 * <p>StopSyncRequest</p>
 */
public class StopSyncRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdDomain")
    private String adDomain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IdpId")
    private String idpId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    private StopSyncRequest(Builder builder) {
        super(builder);
        this.adDomain = builder.adDomain;
        this.businessChannel = builder.businessChannel;
        this.idpId = builder.idpId;
        this.officeSiteId = builder.officeSiteId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StopSyncRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return adDomain
     */
    public String getAdDomain() {
        return this.adDomain;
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

    /**
     * @return officeSiteId
     */
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    public static final class Builder extends Request.Builder<StopSyncRequest, Builder> {
        private String adDomain; 
        private String businessChannel; 
        private String idpId; 
        private String officeSiteId; 

        private Builder() {
            super();
        } 

        private Builder(StopSyncRequest request) {
            super(request);
            this.adDomain = request.adDomain;
            this.businessChannel = request.businessChannel;
            this.idpId = request.idpId;
            this.officeSiteId = request.officeSiteId;
        } 

        /**
         * <p>The enterprise AD domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>ad.example.com</p>
         */
        public Builder adDomain(String adDomain) {
            this.putQueryParameter("AdDomain", adDomain);
            this.adDomain = adDomain;
            return this;
        }

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The ID of the identity provider.</p>
         * 
         * <strong>example:</strong>
         * <p>idp-hlyexfvwert9m8****</p>
         */
        public Builder idpId(String idpId) {
            this.putQueryParameter("IdpId", idpId);
            this.idpId = idpId;
            return this;
        }

        /**
         * <p>The ID of the office network.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-363353****</p>
         */
        public Builder officeSiteId(String officeSiteId) {
            this.putQueryParameter("OfficeSiteId", officeSiteId);
            this.officeSiteId = officeSiteId;
            return this;
        }

        @Override
        public StopSyncRequest build() {
            return new StopSyncRequest(this);
        } 

    } 

}
