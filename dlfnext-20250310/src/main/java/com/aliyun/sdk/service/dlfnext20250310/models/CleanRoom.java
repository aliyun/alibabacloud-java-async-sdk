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
 * {@link CleanRoom} extends {@link TeaModel}
 *
 * <p>CleanRoom</p>
 */
public class CleanRoom extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("allowedRuntimes")
    private java.util.List<String> allowedRuntimes;

    @com.aliyun.core.annotation.NameInMap("callerAlias")
    private String callerAlias;

    @com.aliyun.core.annotation.NameInMap("callerCanExecute")
    private Boolean callerCanExecute;

    @com.aliyun.core.annotation.NameInMap("callerCanManage")
    private Boolean callerCanManage;

    @com.aliyun.core.annotation.NameInMap("callerStatus")
    private String callerStatus;

    @com.aliyun.core.annotation.NameInMap("cleanRoomId")
    private String cleanRoomId;

    @com.aliyun.core.annotation.NameInMap("cleanRoomName")
    private String cleanRoomName;

    @com.aliyun.core.annotation.NameInMap("collaborators")
    private java.util.List<CleanRoomCollaborator> collaborators;

    @com.aliyun.core.annotation.NameInMap("comment")
    private String comment;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("createdBy")
    private String createdBy;

    @com.aliyun.core.annotation.NameInMap("outputDestinations")
    private java.util.List<CleanRoomOutputDestination> outputDestinations;

    @com.aliyun.core.annotation.NameInMap("owner")
    private String owner;

    @com.aliyun.core.annotation.NameInMap("ownerTenantId")
    private Long ownerTenantId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Long updatedAt;

    @com.aliyun.core.annotation.NameInMap("updatedBy")
    private String updatedBy;

    private CleanRoom(Builder builder) {
        this.allowedRuntimes = builder.allowedRuntimes;
        this.callerAlias = builder.callerAlias;
        this.callerCanExecute = builder.callerCanExecute;
        this.callerCanManage = builder.callerCanManage;
        this.callerStatus = builder.callerStatus;
        this.cleanRoomId = builder.cleanRoomId;
        this.cleanRoomName = builder.cleanRoomName;
        this.collaborators = builder.collaborators;
        this.comment = builder.comment;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.outputDestinations = builder.outputDestinations;
        this.owner = builder.owner;
        this.ownerTenantId = builder.ownerTenantId;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.updatedBy = builder.updatedBy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoom create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allowedRuntimes
     */
    public java.util.List<String> getAllowedRuntimes() {
        return this.allowedRuntimes;
    }

    /**
     * @return callerAlias
     */
    public String getCallerAlias() {
        return this.callerAlias;
    }

    /**
     * @return callerCanExecute
     */
    public Boolean getCallerCanExecute() {
        return this.callerCanExecute;
    }

    /**
     * @return callerCanManage
     */
    public Boolean getCallerCanManage() {
        return this.callerCanManage;
    }

    /**
     * @return callerStatus
     */
    public String getCallerStatus() {
        return this.callerStatus;
    }

    /**
     * @return cleanRoomId
     */
    public String getCleanRoomId() {
        return this.cleanRoomId;
    }

    /**
     * @return cleanRoomName
     */
    public String getCleanRoomName() {
        return this.cleanRoomName;
    }

    /**
     * @return collaborators
     */
    public java.util.List<CleanRoomCollaborator> getCollaborators() {
        return this.collaborators;
    }

    /**
     * @return comment
     */
    public String getComment() {
        return this.comment;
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
     * @return outputDestinations
     */
    public java.util.List<CleanRoomOutputDestination> getOutputDestinations() {
        return this.outputDestinations;
    }

    /**
     * @return owner
     */
    public String getOwner() {
        return this.owner;
    }

    /**
     * @return ownerTenantId
     */
    public Long getOwnerTenantId() {
        return this.ownerTenantId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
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
        private java.util.List<String> allowedRuntimes; 
        private String callerAlias; 
        private Boolean callerCanExecute; 
        private Boolean callerCanManage; 
        private String callerStatus; 
        private String cleanRoomId; 
        private String cleanRoomName; 
        private java.util.List<CleanRoomCollaborator> collaborators; 
        private String comment; 
        private Long createdAt; 
        private String createdBy; 
        private java.util.List<CleanRoomOutputDestination> outputDestinations; 
        private String owner; 
        private Long ownerTenantId; 
        private String status; 
        private Long updatedAt; 
        private String updatedBy; 

        private Builder() {
        } 

        private Builder(CleanRoom model) {
            this.allowedRuntimes = model.allowedRuntimes;
            this.callerAlias = model.callerAlias;
            this.callerCanExecute = model.callerCanExecute;
            this.callerCanManage = model.callerCanManage;
            this.callerStatus = model.callerStatus;
            this.cleanRoomId = model.cleanRoomId;
            this.cleanRoomName = model.cleanRoomName;
            this.collaborators = model.collaborators;
            this.comment = model.comment;
            this.createdAt = model.createdAt;
            this.createdBy = model.createdBy;
            this.outputDestinations = model.outputDestinations;
            this.owner = model.owner;
            this.ownerTenantId = model.ownerTenantId;
            this.status = model.status;
            this.updatedAt = model.updatedAt;
            this.updatedBy = model.updatedBy;
        } 

        /**
         * <p>该 Clean Room 允许使用的计算运行时类型列表，创建后不可修改，当前支持 MANAGED_SANDBOX。</p>
         */
        public Builder allowedRuntimes(java.util.List<String> allowedRuntimes) {
            this.allowedRuntimes = allowedRuntimes;
            return this;
        }

        /**
         * <p>当前调用方所属账号在该 Clean Room 中的参与方别名。</p>
         * 
         * <strong>example:</strong>
         * <p>partner_a</p>
         */
        public Builder callerAlias(String callerAlias) {
            this.callerAlias = callerAlias;
            return this;
        }

        /**
         * <p>当前调用方是否拥有该 Clean Room 的分析运行权限（EXECUTE_CLEAN_ROOM_TASK），仅 GetCleanRoom 和 UpdateCleanRoom 返回。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder callerCanExecute(Boolean callerCanExecute) {
            this.callerCanExecute = callerCanExecute;
            return this;
        }

        /**
         * <p>当前调用方是否拥有该 Clean Room 的管理权限（主账号或具备租户管理权限的调用方返回 true），仅 GetCleanRoom 和 UpdateCleanRoom 返回。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder callerCanManage(Boolean callerCanManage) {
            this.callerCanManage = callerCanManage;
            return this;
        }

        /**
         * <p>当前调用方所属账号在该 Clean Room 中的成员状态，取值：INVITED（待接受邀请）、JOINED（已加入）。</p>
         * 
         * <strong>example:</strong>
         * <p>JOINED</p>
         */
        public Builder callerStatus(String callerStatus) {
            this.callerStatus = callerStatus;
            return this;
        }

        /**
         * <p>Clean Room 唯一标识，由服务端生成，格式为 cr- 加 UUID。</p>
         * 
         * <strong>example:</strong>
         * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder cleanRoomId(String cleanRoomId) {
            this.cleanRoomId = cleanRoomId;
            return this;
        }

        /**
         * <p>Clean Room 名称，在创建者账号内唯一，创建后不可修改。</p>
         * 
         * <strong>example:</strong>
         * <p>partner_analytics_room</p>
         */
        public Builder cleanRoomName(String cleanRoomName) {
            this.cleanRoomName = cleanRoomName;
            return this;
        }

        /**
         * <p>Clean Room 内全部参与方信息（含创建者与被邀请方），仅 GetCleanRoom 和 UpdateCleanRoom 返回。</p>
         */
        public Builder collaborators(java.util.List<CleanRoomCollaborator> collaborators) {
            this.collaborators = collaborators;
            return this;
        }

        /**
         * <p>Clean Room 备注信息，最长 256 个字符。</p>
         * 
         * <strong>example:</strong>
         * <p>多方联合营销分析空间</p>
         */
        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        /**
         * <p>Clean Room 创建时间，Unix 毫秒时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1735689600000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>创建该 Clean Room 的调用方主体 ARN。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder createdBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * <p>由空间创建者配置的分析结果输出目标列表，仅向已加入（JOINED）参与方在 GetCleanRoom 和 UpdateCleanRoom 中返回。</p>
         */
        public Builder outputDestinations(java.util.List<CleanRoomOutputDestination> outputDestinations) {
            this.outputDestinations = outputDestinations;
            return this;
        }

        /**
         * <p>创建该 Clean Room 的阿里云主体 ARN。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder owner(String owner) {
            this.owner = owner;
            return this;
        }

        /**
         * <p>创建该 Clean Room 的阿里云主账号 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder ownerTenantId(Long ownerTenantId) {
            this.ownerTenantId = ownerTenantId;
            return this;
        }

        /**
         * <p>Clean Room 当前状态，取值：ACTIVE（正常运行）。</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Clean Room 最近一次更新时间，Unix 毫秒时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1735693200000</p>
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>最近一次更新该 Clean Room 的调用方主体 ARN。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:root</p>
         */
        public Builder updatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
            return this;
        }

        public CleanRoom build() {
            return new CleanRoom(this);
        } 

    } 

}
