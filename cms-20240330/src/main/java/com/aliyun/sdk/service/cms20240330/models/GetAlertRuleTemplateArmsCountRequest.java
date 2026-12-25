// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetAlertRuleTemplateArmsCountRequest} extends {@link RequestModel}
 *
 * <p>GetAlertRuleTemplateArmsCountRequest</p>
 */
public class GetAlertRuleTemplateArmsCountRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("syncRegionId")
    private String syncRegionId;

    private GetAlertRuleTemplateArmsCountRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.lang = builder.lang;
        this.syncRegionId = builder.syncRegionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAlertRuleTemplateArmsCountRequest create() {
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

    /**
     * @return syncRegionId
     */
    public String getSyncRegionId() {
        return this.syncRegionId;
    }

    public static final class Builder extends Request.Builder<GetAlertRuleTemplateArmsCountRequest, Builder> {
        private String regionId; 
        private String lang; 
        private String syncRegionId; 

        private Builder() {
            super();
        } 

        private Builder(GetAlertRuleTemplateArmsCountRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.lang = request.lang;
            this.syncRegionId = request.syncRegionId;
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
         * <p>The optional language identifier. The number of templates is calculated based on the current account and the ARMS source region.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The ID of the source region where the ARMS alert rule templates to be queried are located. If this parameter is not specified, <code>cn-hangzhou</code> is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder syncRegionId(String syncRegionId) {
            this.putQueryParameter("syncRegionId", syncRegionId);
            this.syncRegionId = syncRegionId;
            return this;
        }

        @Override
        public GetAlertRuleTemplateArmsCountRequest build() {
            return new GetAlertRuleTemplateArmsCountRequest(this);
        } 

    } 

}
