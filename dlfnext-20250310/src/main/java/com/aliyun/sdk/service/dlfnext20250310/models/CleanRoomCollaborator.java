// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomCollaborator} extends {@link TeaModel}
 *
 * <p>CleanRoomCollaborator</p>
 */
public class CleanRoomCollaborator extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alias")
    private String alias;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("createdBy")
    private String createdBy;

    @com.aliyun.core.annotation.NameInMap("role")
    private String role;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("tenantId")
    private Long tenantId;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Long updatedAt;

    @com.aliyun.core.annotation.NameInMap("updatedBy")
    private String updatedBy;

    private CleanRoomCollaborator(Builder builder) {
        this.alias = builder.alias;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.role = builder.role;
        this.status = builder.status;
        this.tenantId = builder.tenantId;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomCollaborator create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alias
     */
    public String getAlias() {
        return this.alias;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return createdBy
     */
    public String getCreatedBy() {
        return this.createdBy;
    }

    /**
     * @return role
     */
    public String getRole() {
        return this.role;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tenantId
     */
    public Long getTenantId() {
        return this.tenantId;
    }

    /**
     * @return updatedAt
     */
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    /**
     * @return updatedBy
     */
    public String getUpdatedBy() {
        return this.updatedBy;
    }

    public static final class Builder {
        private String alias; 
        private Long createdAt; 
        private String createdBy; 
        private String role; 
        private String status; 
        private Long tenantId; 
        private Long updatedAt; 
        private String updatedBy; 

        private Builder() {
        } 

        private Builder(CleanRoomCollaborator model) {
            this.alias = model.alias;
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.role = model.role;
            this.status = model.status;
            this.tenantId = model.tenantId;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
        } 

        /**
         * <p>参与方在 Clean Room 中的唯一别名，同时作为分析 SQL 中引用资产的数据库前缀（&lt;参与方别名&gt;.&lt;资产别名&gt;）。</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * <p>参与方记录创建时间，Unix 毫秒时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>邀请或添加该参与方的调用方主体 ARN。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>参与方角色，取值：CREATOR（创建者）、COLLABORATOR（协作方）。</p>
         * 
         * <strong>example:</strong>
         * <p>COLLABORATOR</p>
         */
        public Builder role(String role) {
            this.role = role;
            return this;
        }

        /**
         * <p>参与方当前加入状态，取值：INVITED（已邀请待加入）、JOINED（已加入）。</p>
         * 
         * <strong>example:</strong>
         * <p>JOINED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>参与方所属阿里云主账号 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder tenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>参与方状态最近一次更新时间，Unix 毫秒时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1735693200000</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>最近一次更新该参与方记录的调用方主体 ARN。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::9876543210987654:root</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        public CleanRoomCollaborator build() {
            return new CleanRoomCollaborator(this);
        } 

    } 

}
