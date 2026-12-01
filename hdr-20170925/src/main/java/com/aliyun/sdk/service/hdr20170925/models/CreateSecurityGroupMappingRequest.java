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
 * {@link CreateSecurityGroupMappingRequest} extends {@link RequestModel}
 *
 * <p>CreateSecurityGroupMappingRequest</p>
 */
public class CreateSecurityGroupMappingRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("PrimaryInfrastructureId")
    private String primaryInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PrimarySecurityGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String primarySecurityGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondaryInfrastructureId")
    private String secondaryInfrastructureId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecondarySecurityGroupId")
    private String secondarySecurityGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sitePairId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SiteScopeType")
    private String siteScopeType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ZoneMappingId")
    private String zoneMappingId;

    private CreateSecurityGroupMappingRequest(Builder builder) {
        super(builder);
        this.autoCreateSecurityGroup = builder.autoCreateSecurityGroup;
        this.autoSyncRule = builder.autoSyncRule;
        this.createSecurityGroupName = builder.createSecurityGroupName;
        this.primaryInfrastructureId = builder.primaryInfrastructureId;
        this.primarySecurityGroupId = builder.primarySecurityGroupId;
        this.secondaryInfrastructureId = builder.secondaryInfrastructureId;
        this.secondarySecurityGroupId = builder.secondarySecurityGroupId;
        this.sitePairId = builder.sitePairId;
        this.siteScopeType = builder.siteScopeType;
        this.zoneMappingId = builder.zoneMappingId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSecurityGroupMappingRequest create() {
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
     * @return primaryInfrastructureId
     */
    public String getPrimaryInfrastructureId() {
        return this.primaryInfrastructureId;
    }

    /**
     * @return primarySecurityGroupId
     */
    public String getPrimarySecurityGroupId() {
        return this.primarySecurityGroupId;
    }

    /**
     * @return secondaryInfrastructureId
     */
    public String getSecondaryInfrastructureId() {
        return this.secondaryInfrastructureId;
    }

    /**
     * @return secondarySecurityGroupId
     */
    public String getSecondarySecurityGroupId() {
        return this.secondarySecurityGroupId;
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

    /**
     * @return zoneMappingId
     */
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

    public static final class Builder extends Request.Builder<CreateSecurityGroupMappingRequest, Builder> {
        private Boolean autoCreateSecurityGroup; 
        private Boolean autoSyncRule; 
        private String createSecurityGroupName; 
        private String primaryInfrastructureId; 
        private String primarySecurityGroupId; 
        private String secondaryInfrastructureId; 
        private String secondarySecurityGroupId; 
        private String sitePairId; 
        private String siteScopeType; 
        private String zoneMappingId; 

        private Builder() {
            super();
        } 

        private Builder(CreateSecurityGroupMappingRequest request) {
            super(request);
            this.autoCreateSecurityGroup = request.autoCreateSecurityGroup;
            this.autoSyncRule = request.autoSyncRule;
            this.createSecurityGroupName = request.createSecurityGroupName;
            this.primaryInfrastructureId = request.primaryInfrastructureId;
            this.primarySecurityGroupId = request.primarySecurityGroupId;
            this.secondaryInfrastructureId = request.secondaryInfrastructureId;
            this.secondarySecurityGroupId = request.secondarySecurityGroupId;
            this.sitePairId = request.sitePairId;
            this.siteScopeType = request.siteScopeType;
            this.zoneMappingId = request.zoneMappingId;
        } 

        /**
         * <p>Specifies whether to create the security group for the disaster recovery site by copying the security group from the production site.</p>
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
         * <p>The name specified during the automatic creation of the security group for the disaster recovery site. If not specified, the name of the production site security group is used.</p>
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
         * <p>The infrastructure ID of the production site. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-000ycsaug4umgcaacgmu</p>
         */
        public Builder primaryInfrastructureId(String primaryInfrastructureId) {
            this.putBodyParameter("PrimaryInfrastructureId", primaryInfrastructureId);
            this.primaryInfrastructureId = primaryInfrastructureId;
            return this;
        }

        /**
         * <p>The security group ID of the production site.</p>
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
         * <p>The infrastructure ID of the disaster recovery site. Used for non-cloud disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>is-0005jzh1nb1tnjhhjnt1</p>
         */
        public Builder secondaryInfrastructureId(String secondaryInfrastructureId) {
            this.putBodyParameter("SecondaryInfrastructureId", secondaryInfrastructureId);
            this.secondaryInfrastructureId = secondaryInfrastructureId;
            return this;
        }

        /**
         * <p>The security group ID of the disaster recovery site.</p>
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
         * <p>The site pair ID.</p>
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
         * <p>PRODUCT: non-cloud to aliyun, DR: product site on aliyun, also disaster site, DRILL</p>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        public Builder siteScopeType(String siteScopeType) {
            this.putBodyParameter("SiteScopeType", siteScopeType);
            this.siteScopeType = siteScopeType;
            return this;
        }

        /**
         * <p>The zone mapping ID.</p>
         * 
         * <strong>example:</strong>
         * <p>zm-000zdtbvh5vnhdbbdhnv</p>
         */
        public Builder zoneMappingId(String zoneMappingId) {
            this.putBodyParameter("ZoneMappingId", zoneMappingId);
            this.zoneMappingId = zoneMappingId;
            return this;
        }

        @Override
        public CreateSecurityGroupMappingRequest build() {
            return new CreateSecurityGroupMappingRequest(this);
        } 

    } 

}
