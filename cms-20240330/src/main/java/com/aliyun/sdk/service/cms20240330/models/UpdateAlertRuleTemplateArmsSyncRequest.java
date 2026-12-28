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
 * {@link UpdateAlertRuleTemplateArmsSyncRequest} extends {@link RequestModel}
 *
 * <p>UpdateAlertRuleTemplateArmsSyncRequest</p>
 */
public class UpdateAlertRuleTemplateArmsSyncRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("syncRegionId")
    private String syncRegionId;

    private UpdateAlertRuleTemplateArmsSyncRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.lang = builder.lang;
        this.syncRegionId = builder.syncRegionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAlertRuleTemplateArmsSyncRequest create() {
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

    public static final class Builder extends Request.Builder<UpdateAlertRuleTemplateArmsSyncRequest, Builder> {
        private String regionId; 
        private String lang; 
        private String syncRegionId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAlertRuleTemplateArmsSyncRequest request) {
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
         * <p>The business source (monitoring type). Valid values:</p>
         * <ul>
         * <li>CI: CloudInsight.</li>
         * <li>CMS_ENT: Hybrid Cloud Monitoring.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CMS_ENT</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The region ID used to synchronize ARMS alert rule templates.</p>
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
        public UpdateAlertRuleTemplateArmsSyncRequest build() {
            return new UpdateAlertRuleTemplateArmsSyncRequest(this);
        } 

    } 

}
