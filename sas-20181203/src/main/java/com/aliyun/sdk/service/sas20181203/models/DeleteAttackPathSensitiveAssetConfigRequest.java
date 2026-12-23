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
 * {@link DeleteAttackPathSensitiveAssetConfigRequest} extends {@link RequestModel}
 *
 * <p>DeleteAttackPathSensitiveAssetConfigRequest</p>
 */
public class DeleteAttackPathSensitiveAssetConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AttackPathSensitiveAssetConfigId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String attackPathSensitiveAssetConfigId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private DeleteAttackPathSensitiveAssetConfigRequest(Builder builder) {
        super(builder);
        this.attackPathSensitiveAssetConfigId = builder.attackPathSensitiveAssetConfigId;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteAttackPathSensitiveAssetConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attackPathSensitiveAssetConfigId
     */
    public String getAttackPathSensitiveAssetConfigId() {
        return this.attackPathSensitiveAssetConfigId;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<DeleteAttackPathSensitiveAssetConfigRequest, Builder> {
        private String attackPathSensitiveAssetConfigId; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteAttackPathSensitiveAssetConfigRequest request) {
            super(request);
            this.attackPathSensitiveAssetConfigId = request.attackPathSensitiveAssetConfigId;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The ID of the attack path sensitive asset setting.</p>
         * <blockquote>
         * <p>You can call the <a href="~~GetAttackPathSensitiveAssetConfig~~">GetAttackPathSensitiveAssetConfig</a> operation with ConfigType set to asset_instance to query configured sensitive asset settings and obtain this ID.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>apsac-123</p>
         */
        public Builder attackPathSensitiveAssetConfigId(String attackPathSensitiveAssetConfigId) {
            this.putQueryParameter("AttackPathSensitiveAssetConfigId", attackPathSensitiveAssetConfigId);
            this.attackPathSensitiveAssetConfigId = attackPathSensitiveAssetConfigId;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource directory (folder) (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        @Override
        public DeleteAttackPathSensitiveAssetConfigRequest build() {
            return new DeleteAttackPathSensitiveAssetConfigRequest(this);
        } 

    } 

}
