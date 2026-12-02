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
 * {@link UpdateSecurityGroupMappingRequest} extends {@link RequestModel}
 *
 * <p>UpdateSecurityGroupMappingRequest</p>
 */
public class UpdateSecurityGroupMappingRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoCreateSecurityGroup")
    private Boolean autoCreateSecurityGroup;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoSyncRule")
    private Boolean autoSyncRule;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CreateSecurityGroupName")
    private String createSecurityGroupName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DrInfrastructureId")
    private String drInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySecurityGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String primarySecurityGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ProductInfrastructureId")
    private String productInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySecurityGroupId")
    private String secondarySecurityGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecurityGroupMappingId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String securityGroupMappingId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SiteScopeType")
    private String siteScopeType;

    private UpdateSecurityGroupMappingRequest(Builder builder) {
        super(builder);
        this.autoCreateSecurityGroup = builder.autoCreateSecurityGroup;
        this.autoSyncRule = builder.autoSyncRule;
        this.createSecurityGroupName = builder.createSecurityGroupName;
        this.drInfrastructureId = builder.drInfrastructureId;
        this.primarySecurityGroupId = builder.primarySecurityGroupId;
        this.productInfrastructureId = builder.productInfrastructureId;
        this.secondarySecurityGroupId = builder.secondarySecurityGroupId;
        this.securityGroupMappingId = builder.securityGroupMappingId;
        this.sitePairId = builder.sitePairId;
        this.siteScopeType = builder.siteScopeType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSecurityGroupMappingRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoCreateSecurityGroup
     */
    public Boolean getAutoCreateSecurityGroup() {
        return this.autoCreateSecurityGroup;
    }

    /**
     * @return autoSyncRule
     */
    public Boolean getAutoSyncRule() {
        return this.autoSyncRule;
    }

    /**
     * @return createSecurityGroupName
     */
    public String getCreateSecurityGroupName() {
        return this.createSecurityGroupName;
    }

    /**
     * @return drInfrastructureId
     */
    public String getDrInfrastructureId() {
        return this.drInfrastructureId;
    }

    /**
     * @return primarySecurityGroupId
     */
    public String getPrimarySecurityGroupId() {
        return this.primarySecurityGroupId;
    }

    /**
     * @return productInfrastructureId
     */
    public String getProductInfrastructureId() {
        return this.productInfrastructureId;
    }

    /**
     * @return secondarySecurityGroupId
     */
    public String getSecondarySecurityGroupId() {
        return this.secondarySecurityGroupId;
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

    public static final class Builder extends Request.Builder<UpdateSecurityGroupMappingRequest, Builder> {
        private Boolean autoCreateSecurityGroup; 
        private Boolean autoSyncRule; 
        private String createSecurityGroupName; 
        private String drInfrastructureId; 
        private String primarySecurityGroupId; 
        private String productInfrastructureId; 
        private String secondarySecurityGroupId; 
        private String securityGroupMappingId; 
        private String sitePairId; 
        private String siteScopeType; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSecurityGroupMappingRequest request) {
            super(request);
            this.autoCreateSecurityGroup = request.autoCreateSecurityGroup;
            this.autoSyncRule = request.autoSyncRule;
            this.createSecurityGroupName = request.createSecurityGroupName;
            this.drInfrastructureId = request.drInfrastructureId;
            this.primarySecurityGroupId = request.primarySecurityGroupId;
            this.productInfrastructureId = request.productInfrastructureId;
            this.secondarySecurityGroupId = request.secondarySecurityGroupId;
            this.securityGroupMappingId = request.securityGroupMappingId;
            this.sitePairId = request.sitePairId;
            this.siteScopeType = request.siteScopeType;
        } 

        /**
         * <p>Specifies whether to create the disaster recovery site security group by copying the production site security group.</p>
         */
        public Builder autoCreateSecurityGroup(Boolean autoCreateSecurityGroup) {
            this.putBodyParameter("AutoCreateSecurityGroup", autoCreateSecurityGroup);
            this.autoCreateSecurityGroup = autoCreateSecurityGroup;
            return this;
        }

        /**
         * <p>Specifies whether to automatically synchronize security group rules. If set to true, changes to the rules at the production site are automatically synchronized to the disaster recovery site. Only synchronization from the production site to the disaster recovery site is supported.</p>
         */
        public Builder autoSyncRule(Boolean autoSyncRule) {
            this.putBodyParameter("AutoSyncRule", autoSyncRule);
            this.autoSyncRule = autoSyncRule;
            return this;
        }

        /**
         * <p>The name specified during the automatic creation of the disaster recovery site security group. If not specified, the name of the production site security group is used.</p>
         * 
         * <strong>example:</strong>
         * <p>newSG</p>
         */
        public Builder createSecurityGroupName(String createSecurityGroupName) {
            this.putBodyParameter("CreateSecurityGroupName", createSecurityGroupName);
            this.createSecurityGroupName = createSecurityGroupName;
            return this;
        }

        /**
         * <p>The ID of the disaster recovery site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-0005jzh1nb1tnjhhjnt1</p>
         */
        public Builder drInfrastructureId(String drInfrastructureId) {
            this.putBodyParameter("DrInfrastructureId", drInfrastructureId);
            this.drInfrastructureId = drInfrastructureId;
            return this;
        }

        /**
         * <p>The ID of the production site security group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp11lb79hvf513bp9z</p>
         */
        public Builder primarySecurityGroupId(String primarySecurityGroupId) {
            this.putBodyParameter("PrimarySecurityGroupId", primarySecurityGroupId);
            this.primarySecurityGroupId = primarySecurityGroupId;
            return this;
        }

        /**
         * <p>The ID of the production site infrastructure. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000ycsaug4umgcaacgmu</p>
         */
        public Builder productInfrastructureId(String productInfrastructureId) {
            this.putBodyParameter("ProductInfrastructureId", productInfrastructureId);
            this.productInfrastructureId = productInfrastructureId;
            return this;
        }

        /**
         * <p>The ID of the disaster recovery site security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-j6ccwmiks6qgcem0ka</p>
         */
        public Builder secondarySecurityGroupId(String secondarySecurityGroupId) {
            this.putBodyParameter("SecondarySecurityGroupId", secondarySecurityGroupId);
            this.secondarySecurityGroupId = secondarySecurityGroupId;
            return this;
        }

        /**
         * <p>The ID of the security group mapping.</p>
         * <p>This parameter is required.</p>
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
        public UpdateSecurityGroupMappingRequest build() {
            return new UpdateSecurityGroupMappingRequest(this);
        } 

    } 

}
