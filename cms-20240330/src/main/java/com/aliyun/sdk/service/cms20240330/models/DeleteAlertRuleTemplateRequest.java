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
 * {@link DeleteAlertRuleTemplateRequest} extends {@link RequestModel}
 *
 * <p>DeleteAlertRuleTemplateRequest</p>
 */
public class DeleteAlertRuleTemplateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("forceDelete")
    private String forceDelete;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("id")
    private Long id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private DeleteAlertRuleTemplateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.forceDelete = builder.forceDelete;
        this.id = builder.id;
        this.lang = builder.lang;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAlertRuleTemplateRequest create() {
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
     * @return forceDelete
     */
    public String getForceDelete() {
        return this.forceDelete;
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<DeleteAlertRuleTemplateRequest, Builder> {
        private String regionId; 
        private String forceDelete; 
        private Long id; 
        private String lang; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(DeleteAlertRuleTemplateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.forceDelete = request.forceDelete;
            this.id = request.id;
            this.lang = request.lang;
            this.uuid = request.uuid;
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
         * <p>Specifies whether to force delete the custom alert rule template. If this parameter is set to <code>false</code>, the deletion is blocked if alert rule application records exist. If this parameter is set to <code>true</code>, this restriction is bypassed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder forceDelete(String forceDelete) {
            this.putQueryParameter("forceDelete", forceDelete);
            this.forceDelete = forceDelete;
            return this;
        }

        /**
         * <p>The primary key ID of the custom alert rule template to be deleted. The value must be a positive integer.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder id(Long id) {
            this.putQueryParameter("id", id);
            this.id = id;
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
         * <p>CI</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The template UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>template-12345678-1234-4abc-8def-123456789abc</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public DeleteAlertRuleTemplateRequest build() {
            return new DeleteAlertRuleTemplateRequest(this);
        } 

    } 

}
