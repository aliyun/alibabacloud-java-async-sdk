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
 * {@link ModifySdnNameRequest} extends {@link RequestModel}
 *
 * <p>ModifySdnNameRequest</p>
 */
public class ModifySdnNameRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
    private String officeSiteId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OfficeSiteRegion")
    private String officeSiteRegion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SdnId")
    private String sdnId;

    private ModifySdnNameRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.officeSiteId = builder.officeSiteId;
        this.officeSiteRegion = builder.officeSiteRegion;
        this.sdnId = builder.sdnId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifySdnNameRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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

    /**
     * @return sdnId
     */
    public String getSdnId() {
        return this.sdnId;
    }

    public static final class Builder extends Request.Builder<ModifySdnNameRequest, Builder> {
        private String name; 
        private String officeSiteId; 
        private String officeSiteRegion; 
        private String sdnId; 

        private Builder() {
            super();
        } 

        private Builder(ModifySdnNameRequest request) {
            super(request);
            this.name = request.name;
            this.officeSiteId = request.officeSiteId;
            this.officeSiteRegion = request.officeSiteRegion;
            this.sdnId = request.sdnId;
        } 

        /**
         * <p>The name of the virtual leased line.</p>
         * 
         * <strong>example:</strong>
         * <p>Demo office leased line</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the workspace.</p>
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
         * <p>The region of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder officeSiteRegion(String officeSiteRegion) {
            this.putBodyParameter("OfficeSiteRegion", officeSiteRegion);
            this.officeSiteRegion = officeSiteRegion;
            return this;
        }

        /**
         * <p>The ID of the virtual leased line.</p>
         * 
         * <strong>example:</strong>
         * <p>sdn-bp103****</p>
         */
        public Builder sdnId(String sdnId) {
            this.putBodyParameter("SdnId", sdnId);
            this.sdnId = sdnId;
            return this;
        }

        @Override
        public ModifySdnNameRequest build() {
            return new ModifySdnNameRequest(this);
        } 

    } 

}
