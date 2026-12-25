// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GrantSwitchAgreementRequest} extends {@link RequestModel}
 *
 * <p>GrantSwitchAgreementRequest</p>
 */
public class GrantSwitchAgreementRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsAgree")
    private Boolean isAgree;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsConfirmed")
    private Boolean isConfirmed;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsImmediate")
    private Boolean isImmediate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private GrantSwitchAgreementRequest(Builder builder) {
        super(builder);
        this.isAgree = builder.isAgree;
        this.isConfirmed = builder.isConfirmed;
        this.isImmediate = builder.isImmediate;
        this.lang = builder.lang;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GrantSwitchAgreementRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return isAgree
     */
    public Boolean getIsAgree() {
        return this.isAgree;
    }

    /**
     * @return isConfirmed
     */
    public Boolean getIsConfirmed() {
        return this.isConfirmed;
    }

    /**
     * @return isImmediate
     */
    public Boolean getIsImmediate() {
        return this.isImmediate;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<GrantSwitchAgreementRequest, Builder> {
        private Boolean isAgree; 
        private Boolean isConfirmed; 
        private Boolean isImmediate; 
        private String lang; 
        private Long resourceDirectoryAccountId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(GrantSwitchAgreementRequest request) {
            super(request);
            this.isAgree = request.isAgree;
            this.isConfirmed = request.isConfirmed;
            this.isImmediate = request.isImmediate;
            this.lang = request.lang;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
        } 

        /**
         * <p>Specifies whether to agree to the data migration from the Hong Kong (China) region to the Singapore data center. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Agree.</li>
         * <li><strong>false</strong>: Disagree.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isAgree(Boolean isAgree) {
            this.putQueryParameter("IsAgree", isAgree);
            this.isAgree = isAgree;
            return this;
        }

        /**
         * <p>Specifies whether the user has confirmed the data migration from the Hong Kong (China) region to the Singapore data center. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Confirmed. The user has confirmed the data migration from the Hong Kong (China) region to the Singapore data center, and no notification pop-up is displayed subsequently.</li>
         * <li><strong>false</strong>: Not confirmed. The user has not confirmed the data migration from the Hong Kong (China) region to the Singapore data center, and the notification pop-up is still displayed subsequently.</li>
         * </ul>
         */
        public Builder isConfirmed(Boolean isConfirmed) {
            this.putQueryParameter("IsConfirmed", isConfirmed);
            this.isConfirmed = isConfirmed;
            return this;
        }

        /**
         * <p>Specifies whether to schedule the data migration from the Hong Kong (China) region to the Singapore data center within 24 hours. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Schedules the switchover within 24 hours.</li>
         * <li><strong>false</strong>: Does not schedule the switchover. For users who have cloud services in the Hong Kong (China) region, data migration is automatically completed on March 5, 2026. For users who do not have cloud services in the Hong Kong (China) region, data migration is automatically completed on November 17, 2025.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isImmediate(Boolean isImmediate) {
            this.putQueryParameter("IsImmediate", isImmediate);
            this.isImmediate = isImmediate;
            return this;
        }

        /**
         * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * ResourceDirectoryAccountId.
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The switchover type. Valid values:</p>
         * <ul>
         * <li><strong>sg_switch</strong>: Performs data migration from the Hong Kong (China) region to the Singapore data center.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sg_switch</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public GrantSwitchAgreementRequest build() {
            return new GrantSwitchAgreementRequest(this);
        } 

    } 

}
