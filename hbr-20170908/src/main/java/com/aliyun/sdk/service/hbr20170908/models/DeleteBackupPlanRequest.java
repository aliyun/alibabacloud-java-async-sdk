// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link DeleteBackupPlanRequest} extends {@link RequestModel}
 *
 * <p>DeleteBackupPlanRequest</p>
 */
public class DeleteBackupPlanRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Edition")
    private String edition;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PlanId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String planId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequireNoRunningJobs")
    private Boolean requireNoRunningJobs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceType")
    private String sourceType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VaultId")
    private String vaultId;

    private DeleteBackupPlanRequest(Builder builder) {
        super(builder);
        this.edition = builder.edition;
        this.planId = builder.planId;
        this.requireNoRunningJobs = builder.requireNoRunningJobs;
        this.sourceType = builder.sourceType;
        this.vaultId = builder.vaultId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteBackupPlanRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return edition
     */
    public String getEdition() {
        return this.edition;
    }

    /**
     * @return planId
     */
    public String getPlanId() {
        return this.planId;
    }

    /**
     * @return requireNoRunningJobs
     */
    public Boolean getRequireNoRunningJobs() {
        return this.requireNoRunningJobs;
    }

    /**
     * @return sourceType
     */
    public String getSourceType() {
        return this.sourceType;
    }

    /**
     * @return vaultId
     */
    public String getVaultId() {
        return this.vaultId;
    }

    public static final class Builder extends Request.Builder<DeleteBackupPlanRequest, Builder> {
        private String edition; 
        private String planId; 
        private Boolean requireNoRunningJobs; 
        private String sourceType; 
        private String vaultId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteBackupPlanRequest request) {
            super(request);
            this.edition = request.edition;
            this.planId = request.planId;
            this.requireNoRunningJobs = request.requireNoRunningJobs;
            this.sourceType = request.sourceType;
            this.vaultId = request.vaultId;
        } 

        /**
         * <p>The edition type. Valid values: BASIC and STANDARD. Default value: STANDARD.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        public Builder edition(String edition) {
            this.putQueryParameter("Edition", edition);
            this.edition = edition;
            return this;
        }

        /**
         * <p>The ID of the backup plan.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>plan-*********************</p>
         */
        public Builder planId(String planId) {
            this.putQueryParameter("PlanId", planId);
            this.planId = planId;
            return this;
        }

        /**
         * <p>Specifies whether to require that no jobs are running.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder requireNoRunningJobs(Boolean requireNoRunningJobs) {
            this.putQueryParameter("RequireNoRunningJobs", requireNoRunningJobs);
            this.requireNoRunningJobs = requireNoRunningJobs;
            return this;
        }

        /**
         * <p>The data source type. Valid values:</p>
         * <ul>
         * <li><strong>ECS_FILE</strong>: ECS files.</li>
         * <li><strong>OSS</strong>: Alibaba Cloud OSS.</li>
         * <li><strong>NAS</strong>: Alibaba Cloud NAS.</li>
         * <li><strong>UDM_ECS</strong>: ECS instances.</li>
         * <li><strong>OTS</strong>: Alibaba Cloud Tablestore.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ECS_FILE</p>
         */
        public Builder sourceType(String sourceType) {
            this.putQueryParameter("SourceType", sourceType);
            this.sourceType = sourceType;
            return this;
        }

        /**
         * <p>The ID of the backup vault. This parameter is required when SourceType is not set to UDM_ECS.</p>
         * 
         * <strong>example:</strong>
         * <p>v-*********************</p>
         */
        public Builder vaultId(String vaultId) {
            this.putQueryParameter("VaultId", vaultId);
            this.vaultId = vaultId;
            return this;
        }

        @Override
        public DeleteBackupPlanRequest build() {
            return new DeleteBackupPlanRequest(this);
        } 

    } 

}
