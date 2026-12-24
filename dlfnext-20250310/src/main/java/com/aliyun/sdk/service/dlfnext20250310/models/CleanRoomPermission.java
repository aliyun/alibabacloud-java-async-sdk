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
 * {@link CleanRoomPermission} extends {@link TeaModel}
 *
 * <p>CleanRoomPermission</p>
 */
public class CleanRoomPermission extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("principal")
    private String principal;

    @com.aliyun.core.annotation.NameInMap("privilege")
    private String privilege;

    private CleanRoomPermission(Builder builder) {
        this.principal = builder.principal;
        this.privilege = builder.privilege;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomPermission create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return principal
     */
    public String getPrincipal() {
        return this.principal;
    }

    /**
     * @return privilege
     */
    public String getPrivilege() {
        return this.privilege;
    }

    public static final class Builder {
        private String principal; 
        private String privilege; 

        private Builder() {
        } 

        private Builder(CleanRoomPermission model) {
            this.principal = model.principal;
            this.privilege = model.privilege;
        } 

        /**
         * <p>调用方所属账号内的 RAM 用户或 RAM 角色 ARN，格式为 acs:ram::<accountId>:user/<userName> 或 acs:ram::<accountId>:role/<roleName>。</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:user/analyst</p>
         */
        public Builder principal(String principal) {
            this.principal = principal;
            return this;
        }

        /**
         * <p>授予该主体的空间级权限，取值：BROWSE_CLEAN_ROOM（只读查看空间、资产、分析与运行记录）、EXECUTE_CLEAN_ROOM_TASK（可发起运行并隐含查看权限）、NONE（撤销权限，仅在设置权限时使用）。</p>
         * 
         * <strong>example:</strong>
         * <p>EXECUTE_CLEAN_ROOM_TASK</p>
         */
        public Builder privilege(String privilege) {
            this.privilege = privilege;
            return this;
        }

        public CleanRoomPermission build() {
            return new CleanRoomPermission(this);
        } 

    } 

}
