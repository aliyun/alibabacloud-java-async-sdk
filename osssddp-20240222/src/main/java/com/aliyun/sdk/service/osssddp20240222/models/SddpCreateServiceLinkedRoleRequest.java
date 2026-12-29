// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpCreateServiceLinkedRoleRequest} extends {@link RequestModel}
 *
 * <p>SddpCreateServiceLinkedRoleRequest</p>
 */
public class SddpCreateServiceLinkedRoleRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    private SddpCreateServiceLinkedRoleRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.lang = builder.lang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpCreateServiceLinkedRoleRequest create() {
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
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    public static final class Builder extends Request.Builder<SddpCreateServiceLinkedRoleRequest, Builder> {
        private String regionId; 
        private String lang; 

        private Builder() {
            super();
        } 

        private Builder(SddpCreateServiceLinkedRoleRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.lang = request.lang;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The language of the localizable text in the response. Common values include zh_cn for Simplified Chinese and en_us for English.</p>
         * 
         * <strong>example:</strong>
         * <p>zh_cn</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        @Override
        public SddpCreateServiceLinkedRoleRequest build() {
            return new SddpCreateServiceLinkedRoleRequest(this);
        } 

    } 

}
