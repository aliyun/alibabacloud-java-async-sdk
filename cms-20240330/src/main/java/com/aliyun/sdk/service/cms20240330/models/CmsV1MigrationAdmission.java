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
 * {@link CmsV1MigrationAdmission} extends {@link TeaModel}
 *
 * <p>CmsV1MigrationAdmission</p>
 */
public class CmsV1MigrationAdmission extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("newMigrationAllowed")
    private Boolean newMigrationAllowed;

    @com.aliyun.core.annotation.NameInMap("policyRevision")
    private String policyRevision;

    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    private CmsV1MigrationAdmission(Builder builder) {
        this.newMigrationAllowed = builder.newMigrationAllowed;
        this.policyRevision = builder.policyRevision;
        this.reason = builder.reason;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CmsV1MigrationAdmission create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return newMigrationAllowed
     */
    public Boolean getNewMigrationAllowed() {
        return this.newMigrationAllowed;
    }

    /**
     * @return policyRevision
     */
    public String getPolicyRevision() {
        return this.policyRevision;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    public static final class Builder {
        private Boolean newMigrationAllowed; 
        private String policyRevision; 
        private String reason; 

        private Builder() {
        } 

        private Builder(CmsV1MigrationAdmission model) {
            this.newMigrationAllowed = model.newMigrationAllowed;
            this.policyRevision = model.policyRevision;
            this.reason = model.reason;
        } 

        /**
         * <p>对当前目标主账号实时判断的新迁移资格；不替代 RAM、账号归属与 Workspace 校验。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder newMigrationAllowed(Boolean newMigrationAllowed) {
            this.newMigrationAllowed = newMigrationAllowed;
            return this;
        }

        /**
         * <p>规范化策略的摘要，不包含 UID 名单，也不是授权凭据。</p>
         * 
         * <strong>example:</strong>
         * <p>03ac8b5b92cb9c2675119d64c31d2520c069647aa9b88979df1bb115472c02b4</p>
         */
        public Builder policyRevision(String policyRevision) {
            this.policyRevision = policyRevision;
            return this;
        }

        /**
         * <p>CMSV1_MIGRATION_NOT_ADMITTED 表示未放行；CMSV1_MIGRATION_POLICY_UNAVAILABLE 表示策略不可用。历史仍可查询。</p>
         * 
         * <strong>example:</strong>
         * <p>CMSV1_MIGRATION_NOT_ADMITTED</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public CmsV1MigrationAdmission build() {
            return new CmsV1MigrationAdmission(this);
        } 

    } 

}
