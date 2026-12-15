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
 * {@link CleanRoomCollaboratorSpec} extends {@link TeaModel}
 *
 * <p>CleanRoomCollaboratorSpec</p>
 */
public class CleanRoomCollaboratorSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("alias")
    @com.aliyun.core.annotation.Validation(required = true)
    private String alias;

    @com.aliyun.core.annotation.NameInMap("tenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long tenantId;

    private CleanRoomCollaboratorSpec(Builder builder) {
        this.alias = builder.alias;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomCollaboratorSpec create() {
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
     * @return tenantId
     */
    public Long getTenantId() {
        return this.tenantId;
    }

    public static final class Builder {
        private String alias; 
        private Long tenantId; 

        private Builder() {
        } 

        private Builder(CleanRoomCollaboratorSpec model) {
            this.alias = model.alias;
            this.tenantId = model.tenantId;
        } 

        /**
         * <p>The unique alias of the invited participant in the Clean Room. The alias must match the regular expression [a-z][a-z0-9_]{0,63}, cannot be the same as the alias of the creator or other participants, and cannot be modified after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>partner_b</p>
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud account of the invited collaborator. The value must be a positive integer and cannot be the same as the ID of the creator or other invited participants.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9876543210987654</p>
         */
        public Builder tenantId(Long tenantId) {
            this.tenantId = tenantId;
            return this;
        }

        public CleanRoomCollaboratorSpec build() {
            return new CleanRoomCollaboratorSpec(this);
        } 

    } 

}
