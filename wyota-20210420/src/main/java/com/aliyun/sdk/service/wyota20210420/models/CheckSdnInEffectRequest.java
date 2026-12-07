// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link CheckSdnInEffectRequest} extends {@link RequestModel}
 *
 * <p>CheckSdnInEffectRequest</p>
 */
public class CheckSdnInEffectRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteRegion")
    private String officeSiteRegion;

    private CheckSdnInEffectRequest(Builder builder) {
        super(builder);
        this.officeSiteId = builder.officeSiteId;
        this.officeSiteRegion = builder.officeSiteRegion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckSdnInEffectRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return officeSiteId
     */
    public String getOfficeSiteId() {
        return this.officeSiteId;
    }

    /**
     * @return officeSiteRegion
     */
    public String getOfficeSiteRegion() {
        return this.officeSiteRegion;
    }

    public static final class Builder extends Request.Builder<CheckSdnInEffectRequest, Builder> {
        private String officeSiteId; 
        private String officeSiteRegion; 

        private Builder() {
            super();
        } 

        private Builder(CheckSdnInEffectRequest request) {
            super(request);
            this.officeSiteId = request.officeSiteId;
            this.officeSiteRegion = request.officeSiteRegion;
        } 

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou+dir-363353****</p>
         */
        public Builder officeSiteId(String officeSiteId) {
            this.putBodyParameter("OfficeSiteId", officeSiteId);
            this.officeSiteId = officeSiteId;
            return this;
        }

        /**
         * <p>The workspace region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder officeSiteRegion(String officeSiteRegion) {
            this.putBodyParameter("OfficeSiteRegion", officeSiteRegion);
            this.officeSiteRegion = officeSiteRegion;
            return this;
        }

        @Override
        public CheckSdnInEffectRequest build() {
            return new CheckSdnInEffectRequest(this);
        } 

    } 

}
